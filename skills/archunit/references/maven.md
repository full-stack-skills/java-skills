# Maven native integration

Inspect the existing POM, parent/BOM, wrapper and runtime first. Show a scoped diff within user authorization; keep existing compatible versions instead of silently upgrading. The standalone [Maven example](../examples/maven-order-service/README.md) is a candidate starting point, not a replacement for a real project's build.

Use test-scoped ArchUnit core and JUnit Jupiter plus the BOM-managed platform launcher. Plain `@Test` methods call `ArchRule.check`; do not mix them with `@ArchTest` without adding the ArchUnit engine. Pin Compiler/release and Surefire with `failIfNoTests` and `failIfNoSpecifiedTests` true. Import production classes explicitly and assert expected coverage.

Run `./mvnw -B -Dtest=ArchitectureRulesTest test`; inspect fresh `target/surefire-reports/TEST-example.order.ArchitectureRulesTest.xml`. A successful compile is not a successful architecture test. Require three executed tests, zero failures/errors/skips, and passing `importCoverage`. Before each evidence phase remove old reports. Save command, exit, source/config hashes and XML. Add a compilable web→infrastructure type dependency, prove `./mvnw -B -DskipTests compile` succeeds, then prove ARCH-JAVA-001 fails; repair only that dependency and rerun. Never substitute old XML after a failed invocation.

The three-test count applies to these examples (coverage, ARCH-JAVA-001, ARCH-JAVA-002). For a target project, confirm rule scope and record its agreed test identities/counts; do not impose ARCH-JAVA-002 when only ARCH-JAVA-001 is authorized.
