# Gradle order architecture example

Run with JDK21 and the checked-in Gradle8.14.3 wrapper:

```sh
./gradlew clean test --tests 'example.order.ArchitectureRulesTest' --rerun-tasks --no-build-cache
./gradlew clean test --rerun-tasks --no-build-cache
```

The three Jupiter tests assert exact production imports (all four classes, no test classes), ARCH-JAVA-001 web→infrastructure prohibition, and ARCH-JAVA-002 domain purity. See [contract](architecture-contract.md), [pins and verification matrix](../../references/compatibility.md) and [actual evidence](../verification/gradle/README.md). Rules are scoped to this example, not automatically imposed on other projects.

`build.gradle` configures `useJUnitPlatform()`, BOM-managed launcher/engine, `ignoreFailures=false`, unmatched-filter failure and zero-execution failure. A separate prerequisite rejects absent test sources even when the test task would otherwise be `NO-SOURCE`. Evidence still requires fresh XML and coverage; cached/up-to-date/skipped work is insufficient.

Add one real field plus constructor call using `JdbcOrderRepository` to OrderController. `./gradlew clean compileJava` must succeed, then the original targeted test must fail ARCH-JAVA-001. Remove just that field and rerun. Clear `build/test-results/test` before each evidence run and preserve results by phase.

The saved Linux run reuses Debian OpenJDK21.0.12.1 and `GRADLE_USER_HOME=/workspace/guard-toolchain/gradle/fixture-home`. Its `GRADLE_OPTS` select a single worker, disable persistent daemon use and supply this environment's HTTP/HTTPS proxy; no proxy or local absolute path is embedded in the build. The official Gradle8.14.3 distribution was already installed, checksum verified, and linked into the wrapper's expected cache directory to avoid a duplicate download. The shipped wrapper retains its official HTTPS distribution URL and SHA-256. Initial wrapper-generation URL validation failed in this environment; generation retried against the official downloads endpoint without that generation-time request. The committed properties restore `validateDistributionUrl=true`; original logs are retained. Windows bootstrap and clean-network wrapper download are unverified.

## Separate structural scope

The [aggregate structural contract](structural-contract.md) adds cycle, naming and explicit static state-access examples under `example.contract`, with a contract→rule→obligation table. Run `./gradlew test --tests 'example.contract.StructuralContractTest' --rerun-tasks` and require 4 tests including import coverage. The original selected 3-test suite does not check this scope. An unfiltered build executes both suites (7 tests). [Fresh native evidence](../verification/structural/README.md) distinguishes structural execution from behavioral obligations that remain NotRun.

## Separate native public API observation

See [declared public API scope and residuals](../../references/public-api-observation.md). Select `example.apiobservation.PublicApiObservationTest` explicitly (five tests); expected visibility changes are observations, not compatibility approval. Frozen before/after/implementation-only resources live in `src/test/resources/api`. Original rule scopes and pins are unchanged.
