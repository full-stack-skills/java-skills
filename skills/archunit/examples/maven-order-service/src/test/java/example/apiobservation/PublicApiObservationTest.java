package example.apiobservation;

import com.tngtech.archunit.ArchConfiguration;
import com.tngtech.archunit.core.domain.*;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import javax.tools.ToolProvider;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.*;
import java.util.stream.Collectors;
import static org.junit.jupiter.api.Assertions.*;

/** Test-local fixture observation only; never reflect on or execute fixture types. */
class PublicApiObservationTest {
    private static final Path INPUT = Path.of("src/test/resources/api");
    private static final Path OUTPUT = Path.of(Files.exists(Path.of("pom.xml")) ? "target" : "build", "api-observation");
    private static final Set<String> TYPES = Set.of("example.api.PublicApi", "example.api.VisibleType");
    private static final Set<String> FILES = Set.of("example/api/PublicApi.class", "example/api/VisibleType.class");
    private static final Map<String, Capture> CAPTURES = new TreeMap<>();
    private static final Properties PROFILE = new Properties();
    private static String profileHash;
    private static String ruleHash;
    private static final Path RULE = Path.of("src/test/java/example/apiobservation/PublicApiObservationTest.java");
    private record Capture(String side, Path sources, Path classes, Map<String,String> sourceHashes,
                           Map<String,String> classHashes) {}
    private record Surface(Map<String,String> publicSymbols, Map<String,String> allDeclared) {}

    @BeforeAll static void compileFreshFixtureOnlyInputs() throws Exception {
        PROFILE.load(Files.newBufferedReader(INPUT.resolve("profile.txt")));
        profileHash = hash(INPUT.resolve("profile.txt"));
        ruleHash = hash(RULE);
        assertEquals(PROFILE.getProperty("compiler"), System.getProperty("java.runtime.version"));
        assertEquals(PROFILE.getProperty("archunit"), JavaClass.class.getPackage().getImplementationVersion());
        assertNotNull(ToolProvider.getSystemJavaCompiler(), "A full pinned JDK is required");
        Files.createDirectories(OUTPUT);
        for (String side : List.of("before", "after", "legal")) {
            Path sources = INPUT.resolve(side);
            Map<String,String> sourceHashes = hashes(sources, ".java");
            verifySources(side, sourceHashes);
            Path classes = OUTPUT.resolve(side);
            if (Files.exists(classes)) try (var paths = Files.walk(classes)) {
                for (Path p : paths.sorted(Comparator.reverseOrder()).toList()) Files.delete(p);
            }
            Files.createDirectories(classes);
            Path empty = Files.createTempDirectory("api-empty-path-");
            List<String> args = new ArrayList<>(List.of("-proc:none", "--release", "21", "-g:none",
                "-classpath", empty.toString(), "-sourcepath", empty.toString(), "-d", classes.toString()));
            args.addAll(sourceHashes.keySet().stream().map(n -> sources.resolve(n).toString()).toList());
            System.out.println("COMPILE " + side + " " + args);
            try {
                assertEquals(0, ToolProvider.getSystemJavaCompiler().run(null, System.out, System.err,
                    args.toArray(String[]::new)), "fixture compilation must succeed");
            } finally { Files.delete(empty); }
            assertEquals(sourceHashes, hashes(sources, ".java"), "source changed during compilation");
            Capture capture = new Capture(side, sources, classes, Map.copyOf(sourceHashes),
                Map.copyOf(hashes(classes, ".class")));
            CAPTURES.put(side, capture);
            String binding = "side=" + side + "\nprofile.sha256=" + profileHash + "\ncompiler="
                + System.getProperty("java.runtime.version") + "\narchunit=1.4.1\nrule.sha256=" + ruleHash + "\nsource.sha256="
                + new TreeMap<>(capture.sourceHashes) + "\nclass.sha256=" + new TreeMap<>(capture.classHashes) + "\n";
            Files.writeString(OUTPUT.resolve(side + "-binding.txt"), binding);
            System.out.print(binding);
            Surface surface = observe(capture);
            String facts = "PUBLIC " + side + "\n" + lines(surface.publicSymbols)
                + "DECLARED " + side + "\n" + lines(surface.allDeclared);
            Files.writeString(OUTPUT.resolve(side + "-native.txt"), facts);
            System.out.print(facts);
        }
    }

    @Test void sameDescriptorPublicToPrivateIsSurfaceRemoval() throws Exception {
        Surface before = observe(CAPTURES.get("before")), after = observe(CAPTURES.get("after"));
        String key = "METHOD example.api.PublicApi#hide()V";
        assertEquals("[PUBLIC]", before.allDeclared.get(key));
        assertEquals("[PRIVATE]", after.allDeclared.get(key));
        assertTrue(before.publicSymbols.containsKey(key));
        assertFalse(after.publicSymbols.containsKey(key));
        Set<String> removed = new TreeSet<>(before.publicSymbols.keySet());
        removed.removeAll(after.publicSymbols.keySet());
        assertEquals(Set.of(key, "METHOD example.api.PublicApi#change(I)I", "CONSTRUCTOR example.api.PublicApi#<init>()V",
            "TYPE example.api.VisibleType", "CONSTRUCTOR example.api.VisibleType#<init>()V"), removed);
        System.out.println("PUBLIC REMOVED " + removed);
    }

    @Test void signatureOverloadAndModifiersAreNativeFacts() throws Exception {
        Surface before = observe(CAPTURES.get("before")), after = observe(CAPTURES.get("after"));
        assertEquals("[PUBLIC]", before.publicSymbols.get("TYPE example.api.PublicApi"));
        assertEquals("[FINAL, PUBLIC]", after.publicSymbols.get("TYPE example.api.PublicApi"));
        assertEquals("[FINAL, PUBLIC]", after.publicSymbols.get("FIELD example.api.PublicApi#valueI"));
        assertEquals("[PUBLIC, STATIC]", after.publicSymbols.get("METHOD example.api.PublicApi#stable()V"));
        assertTrue(after.publicSymbols.containsKey("METHOD example.api.PublicApi#convert(I)I"));
        assertTrue(after.publicSymbols.containsKey("METHOD example.api.PublicApi#convert(J)J"));
        assertFalse(before.publicSymbols.containsKey("METHOD example.api.PublicApi#convert(J)J"));
        assertTrue(before.publicSymbols.containsKey("METHOD example.api.PublicApi#change(I)I"));
        assertFalse(after.publicSymbols.containsKey("METHOD example.api.PublicApi#change(I)I"));
        assertTrue(after.publicSymbols.containsKey("METHOD example.api.PublicApi#change(J)J"));
        assertEquals("[]", after.allDeclared.get("TYPE example.api.VisibleType"));
    }

    @Test void legalBodyChangePreservesObservedSurface() throws Exception {
        Capture before = CAPTURES.get("before"), legal = CAPTURES.get("legal");
        assertNotEquals(before.sourceHashes, legal.sourceHashes);
        assertNotEquals(before.classHashes, legal.classHashes);
        assertEquals(observe(before), observe(legal));
    }

    @Test void missingClassAndOmittedImportFailClosed(@TempDir Path temp) throws Exception {
        Capture before = CAPTURES.get("before");
        Path missing = temp.resolve("classes");
        copyTree(before.classes, missing);
        Files.delete(missing.resolve("example/api/VisibleType.class"));
        assertThrows(IllegalStateException.class, () -> observe(new Capture("before", before.sources,
            missing, before.sourceHashes, before.classHashes)));
        assertThrows(IllegalStateException.class, () -> importExact(List.of(
            before.classes.resolve("example/api/PublicApi.class"))));
    }

    @Test void staleAndSwappedAssociationsFailClosed(@TempDir Path temp) throws Exception {
        Capture before = CAPTURES.get("before"), after = CAPTURES.get("after");
        assertThrows(IllegalStateException.class, () -> observe(new Capture("before", after.sources,
            before.classes, before.sourceHashes, before.classHashes)));
        assertThrows(IllegalStateException.class, () -> observe(new Capture("before", before.sources,
            after.classes, before.sourceHashes, before.classHashes)));
        // Even swapping both maps with both paths cannot relabel the frozen side.
        assertThrows(IllegalStateException.class, () -> observe(new Capture("before", after.sources,
            after.classes, after.sourceHashes, after.classHashes)));
        Path stale = temp.resolve("sources"); copyTree(before.sources, stale);
        Files.writeString(stale.resolve("PublicApi.java"), "\n// changed after capture\n", StandardOpenOption.APPEND);
        assertThrows(IllegalStateException.class, () -> observe(new Capture("before", stale,
            before.classes, before.sourceHashes, before.classHashes)));
    }

    private static Surface observe(Capture capture) throws Exception {
        require(profileHash.equals(hash(INPUT.resolve("profile.txt"))), "frozen profile changed");
        require(ruleHash.equals(hash(RULE)), "frozen observation test changed");
        Map<String,String> sources = hashes(capture.sources, ".java");
        verifySources(capture.side, sources);
        require(sources.equals(capture.sourceHashes), "stale source association: " + capture.side);
        Map<String,String> classes = hashes(capture.classes, ".class");
        require(classes.keySet().equals(FILES), "missing or extra compiled fixture class");
        require(classes.equals(capture.classHashes), "stale/swapped bytecode association: " + capture.side);
        JavaClasses imported = importExact(classes.keySet().stream().map(capture.classes::resolve).toList());
        Map<String,String> surface = new TreeMap<>(), declared = new TreeMap<>();
        for (JavaClass type : imported) {
            String key = "TYPE " + type.getName();
            declared.put(key, modifiers(type.getModifiers()));
            boolean publicType = type.getModifiers().contains(JavaModifier.PUBLIC);
            if (publicType) surface.put(key, declared.get(key));
            for (JavaField member : type.getFields()) add("FIELD", member, publicType, surface, declared);
            for (JavaMethod member : type.getMethods()) add("METHOD", member, publicType, surface, declared);
            for (JavaConstructor member : type.getConstructors()) add("CONSTRUCTOR", member, publicType, surface, declared);
        }
        return new Surface(surface, declared);
    }

    private static JavaClasses importExact(List<Path> paths) {
        JavaClasses result = ArchConfiguration.withThreadLocalScope(configuration -> {
            configuration.setResolveMissingDependenciesFromClassPath(false);
            return new ClassFileImporter().importPaths(paths);
        });
        require(result.stream().map(JavaClass::getName).collect(Collectors.toSet()).equals(TYPES),
            "exact native import coverage required");
        return result;
    }
    private static void add(String kind, JavaMember member, boolean publicType,
                            Map<String,String> surface, Map<String,String> declared) {
        String key = kind + " " + member.getOwner().getName() + "#" + member.getName() + member.getDescriptor();
        declared.put(key, modifiers(member.getModifiers()));
        if (publicType && member.getModifiers().contains(JavaModifier.PUBLIC)) surface.put(key, declared.get(key));
    }
    private static String modifiers(Set<JavaModifier> values) {
        return values.stream().map(Enum::name).sorted().collect(Collectors.toList()).toString();
    }
    private static void verifySources(String side, Map<String,String> hashes) {
        require(hashes.keySet().equals(Set.of("PublicApi.java", "VisibleType.java")), "exact source inventory required");
        hashes.forEach((name, hash) -> require(hash.equals(PROFILE.getProperty(side + "/" + name)),
            "frozen source association mismatch: " + side + "/" + name));
    }
    private static Map<String,String> hashes(Path root, String suffix) throws Exception {
        Map<String,String> result = new TreeMap<>();
        try (var paths = Files.walk(root)) {
            for (Path path : paths.filter(Files::isRegularFile).toList()) {
                require(path.toString().endsWith(suffix), "unexpected fixture input/output: " + path);
                result.put(root.relativize(path).toString().replace('\\', '/'), hash(path));
            }
        }
        return result;
    }
    private static String hash(Path file) throws Exception {
        return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(Files.readAllBytes(file)));
    }
    private static void require(boolean condition, String message) {
        if (!condition) {
            System.out.println("REJECTED " + message);
            throw new IllegalStateException(message);
        }
    }
    private static String lines(Map<String,String> facts) {
        return facts.entrySet().stream().map(e -> e.getKey() + " " + e.getValue() + "\n").collect(Collectors.joining());
    }
    private static void copyTree(Path source, Path target) throws Exception {
        try (var paths = Files.walk(source)) {
            for (Path p : paths.toList()) {
                Path destination = target.resolve(source.relativize(p));
                if (Files.isDirectory(p)) Files.createDirectories(destination); else Files.copy(p, destination);
            }
        }
    }
}
