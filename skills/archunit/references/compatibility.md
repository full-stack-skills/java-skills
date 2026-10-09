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
