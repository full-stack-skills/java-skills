# Exact candidate versions

Selected 2026-10-09; verification status is recorded below after native runs. These are deliberate reproducibility pins, not recommendations to upgrade existing projects.

| Component | Pin | Reason / official source |
|---|---|---|
| Runtime | Debian OpenJDK 21.0.12.1+1-1-deb13u1-Debian, Linux amd64 | Local `java -version` and Debian package metadata; [Debian openjdk-21](https://packages.debian.org/trixie/openjdk-21-jdk-headless) |
| Java release | 21 (class major 65) | Same release for production/tests in both examples |
| ArchUnit core | 1.4.1 | [Release supports through Java 25 / major 69](https://github.com/TNG/ArchUnit/releases/tag/v1.4.1); core used from ordinary Jupiter tests |
| JUnit BOM / Jupiter | 5.11.4 | [Pinned user guide](https://docs.junit.org/5.11.4/user-guide/), Java 8+ runtime; engine required for discovery |
| JUnit Platform launcher | 1.11.4 (BOM-managed) | Explicit runtime dependency; Jupiter engine via junit-jupiter |
| Maven | 3.9.9 | [Release](https://maven.apache.org/docs/3.9.9/release-notes.html); Maven 3.9 requires Java 8+ |
| Maven wrapper | 3.3.2, only-script | [Wrapper](https://maven.apache.org/wrapper/); distribution pinned to Maven 3.9.9 with SHA-256 |
| Compiler / Surefire | 3.13.0 / 3.5.2 | [release option](https://maven.apache.org/plugins/maven-compiler-plugin/examples/set-compiler-release.html), [JUnit Platform](https://maven.apache.org/surefire-archives/surefire-3.5.2/maven-surefire-plugin/examples/junit-platform.html); explicit zero-test failure |
| Gradle / wrapper | 8.14.3 / 8.14.3 | [Compatibility](https://docs.gradle.org/8.14.3/userguide/compatibility.html): Java 21 runs Gradle 8.5+; distribution SHA-256 pinned |

Runtime vendor/build was read from the reused installation and its Debian download provenance, not inferred from generic compatibility documentation. Java 17, other JDK vendors/OSes, Spring Boot, Kotlin, multi-module builds and newer releases are **unverified**. Documentation establishes candidate compatibility; only fresh native results establish verification. The live ArchUnit guide may describe newer APIs: use the pinned release and compile tests before claiming support.

## Evidence requirements

Both examples use ArchUnit core with Jupiter methods, not the ArchUnit-specific engine. For the original order-service scope, a passing phase requires three executed tests (coverage, ARCH-JAVA-001, ARCH-JAVA-002), zero failures/errors/skips and exact coverage of all four production classes excluding tests. The negative control changes only a controller field, successfully compiles, then fails ARCH-JAVA-001; repair restores the original source.

Evidence records actual wrapper commands and source/config SHA-256 in phase `run.json` files. Dependencies were fetched using environment proxy settings and shared caches. Reusing cached, checksum-verified distributions is recorded explicitly; a cold download on another network is not claimed.

## Actual native matrix (2026-10-09)

Only the exact Linux amd64 Debian JDK21 build above, Java release21, ArchUnit1.4.1 and JUnit5.11.4 combination is verified here.

| Build | Initial RED | Pass | Compilable violation | Repair | Full suite |
|---|---|---|---|---|---|
| Maven3.9.9 / wrapper3.3.2 / Compiler3.13.0 / Surefire3.5.2 | Missing production imports: 3 test failures | 3 tests, 0 failures/errors/skips | compile exit0; 3 tests, 1 ARCH-JAVA-001 failure | 3 tests, 0 failures/errors/skips | 3 tests, 0 failures/errors/skips |
| Gradle8.14.3 / wrapper8.14.3 | Missing test dependencies: compileTestJava fails | 3 tests, 0 failures/errors/skips | compile exit0; 3 tests, 1 ARCH-JAVA-001 failure | 3 tests, 0 failures/errors/skips | 3 tests, 0 failures/errors/skips |

| Anti-false-pass probe | Maven | Gradle | Architecture verdict |
|---|---|---|---|
| Missing wrapper | exit127, no XML | exit127, no XML | Unverified |
| Syntax compile error | exit1, no XML | exit1, no XML | Unverified |
| Zero tests (no @Test methods) | exit1, no XML | exit1, no XML | Unverified |
| Empty imports | exit1, 3 failures including coverage | exit1, 3 failures including coverage | Coverage incomplete, unverified |
| Omitted infrastructure imports | exit1, coverage fails (1/3) | exit1, coverage fails (1/3) | Coverage incomplete, unverified |

[Raw Maven evidence](../examples/verification/maven/README.md) and [raw Gradle evidence](../examples/verification/gradle/README.md) include commands, exits, XML and SHA-256. The only operational source change in pass→violation is the controller's real infrastructure dependency; repair restores it. Rule/test/build/wrapper hashes remain unchanged. These results do not establish compatibility of Java17, newer tools, frameworks or a target project's own architecture.

## Additional structural scope (2026-10-10)

The same pins qualify the separate `StructuralContractTest` scope (4 tests) for ARCH-JAVA-003/004/005. Its [fresh native evidence](../examples/verification/structural/README.md) records selected commands, compile-pass violations, repair and missing-State import coverage. This extension uses the already qualified local Maven/Gradle distributions directly; wrappers and dependency pins are unchanged. The historical 3-test matrix above does not cover this scope.

## Additional native API observation (2026-10-10)

The same pins execute the separate five-test [declared public API observation](public-api-observation.md) in both builds. It uses native modifiers/descriptors from fixture-only bytecode. Historical three/seven-test results do not qualify this scope, and observation success does not certify API compatibility. See its [raw native evidence](../examples/verification/api/README.md).
