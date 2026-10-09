# Gradle native integration

Inspect plugins, toolchains, catalogs, dependency locking and wrapper before proposing a scoped diff. The [Gradle example](../examples/gradle-order-service/README.md) uses the same contract independently of Maven.

Pin the JUnit BOM, ArchUnit core, Jupiter and platform launcher; enable `useJUnitPlatform()`. Keep `ignoreFailures = false`, fail on empty source/test execution, and reject unmatched filters. `NO-SOURCE`, `UP-TO-DATE`, skipped or cached work is not fresh evidence.

Run `./gradlew clean test --tests 'example.order.ArchitectureRulesTest' --rerun-tasks --no-build-cache`; inspect fresh `build/test-results/test/TEST-example.order.ArchitectureRulesTest.xml`. Require the same three tests and exact coverage as Maven. Prove an injected web→infrastructure dependency compiles with `./gradlew clean compileJava` and then fails ARCH-JAVA-001. Repair just that dependency and rerun the original command. Preserve raw output and XML for each phase. Missing tool, compilation failure, zero tests and incomplete imports are unverified outcomes, not architectural compliance.

The three-test count applies to these examples (coverage, ARCH-JAVA-001, ARCH-JAVA-002). For a target project, confirm rule scope and record its agreed test identities/counts; do not impose ARCH-JAVA-002 when only ARCH-JAVA-001 is authorized.
