package example.contract;

import com.tngtech.archunit.core.domain.JavaClass;
import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.lang.ArchCondition;
import com.tngtech.archunit.lang.ConditionEvents;
import com.tngtech.archunit.lang.SimpleConditionEvent;
import org.junit.jupiter.api.Test;
import java.util.Set;
import java.util.stream.Collectors;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;
import static com.tngtech.archunit.library.dependencies.SlicesRuleDefinition.slices;

class StructuralContractTest {
    private static final String ROOT = "example.contract";
    private static final String ENTRY = ROOT + ".domain.Aggregate";
    private static final String STATE = ROOT + ".domain.State";
    private static final JavaClasses PRODUCTION = new ClassFileImporter()
        .withImportOption(ImportOption.Predefined.DO_NOT_INCLUDE_TESTS)
        .importPackages(ROOT);

    @Test void importCoverage() {
        assertEquals(Set.of(ROOT + ".app.AppService", ENTRY, STATE),
            PRODUCTION.stream().map(JavaClass::getName).collect(Collectors.toSet()),
            "Structural contract requires every declared production type, including State");
    }

    @Test void packagesAreAcyclic() {
        slices().matching("example.contract.(*)..")
            .should().beFreeOfCycles()
            .as("ARCH-JAVA-003 app/domain package slices must be acyclic")
            .check(PRODUCTION);
    }

    @Test void appTypesUseServiceSuffix() {
        classes().that().resideInAPackage("example.contract.app..")
            .should().haveSimpleNameEndingWith("Service")
            .as("ARCH-JAVA-004 app types must end with Service")
            .check(PRODUCTION);
    }

    @Test void stateDependenciesEnterThroughAggregate() {
        classes().should(new ArchCondition<JavaClass>("access State only from its aggregate") {
            @Override public void check(JavaClass source, ConditionEvents events) {
                if (source.getName().equals(ENTRY) || source.getName().equals(STATE)) return;
                source.getDirectDependenciesFromSelf().stream()
                    .filter(dependency -> dependency.getTargetClass().getName().equals(STATE))
                    .forEach(dependency -> events.add(SimpleConditionEvent.violated(source,
                        dependency.getDescription())));
            }
        }).as("ARCH-JAVA-005 only Aggregate and State may depend directly on State")
            .check(PRODUCTION);
    }
}
