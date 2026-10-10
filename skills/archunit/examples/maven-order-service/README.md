# Maven order architecture example

Run on JDK21 with the checked-in Maven3.9.9 wrapper:

```sh
./mvnw -B -Dtest=ArchitectureRulesTest test
./mvnw -B test
```

The three Jupiter tests check exact imports of four production classes, ARCH-JAVA-001 web→infrastructure prohibition, and ARCH-JAVA-002 domain purity. See [contract](architecture-contract.md), [pinned versions](../../references/compatibility.md) and [actual results](../verification/maven/README.md). These are example rules, not automatic authorization to impose them on another project.

For a negative control, add a `JdbcOrderRepository` typed field and constructor use to OrderController. `./mvnw -B -DskipTests compile` must succeed; the original targeted test must fail with ARCH-JAVA-001. Remove that field and rerun. Keep configuration/rules fixed. Clear `target/surefire-reports` before each phase; archive new XML separately. Compilation success, stale XML or zero tests is not verification.

The saved Linux run uses Debian OpenJDK21.0.12.1, the same checked-in wrapper, `MAVEN_USER_HOME=/workspace/guard-toolchain/maven`, and `MAVEN_ARGS='-s /workspace/guard-toolchain/maven/settings.xml -Dmaven.repo.local=/workspace/guard-toolchain/maven/repository'` solely for this environment's network proxy/shared dependency cache. No machine-specific paths are in the POM or wrapper. Wrapper3.3.2 only-script downloads Maven from the pinned HTTPS URL and verifies its SHA-256; curl/wget and a SHA-256 utility are prerequisites for initial bootstrap. The distribution SHA-256 was computed after verifying the download against Maven Central's published SHA-512. Windows wrapper is supplied but unverified.

## Separate structural scope

The [aggregate structural contract](structural-contract.md) adds cycle, naming and explicit static state-access examples under `example.contract`, with a contract→rule→obligation table. Run `./mvnw -B -Dtest=StructuralContractTest test` and require 4 tests including import coverage. The original selected 3-test suite does not check this scope. An unfiltered build executes both suites (7 tests). [Fresh native evidence](../verification/structural/README.md) distinguishes structural execution from behavioral obligations that remain NotRun.

## Separate native public API observation

See [declared public API scope and residuals](../../references/public-api-observation.md). Select `example.apiobservation.PublicApiObservationTest` explicitly (five tests); expected visibility changes are observations, not compatibility approval. Frozen before/after/implementation-only resources live in `src/test/resources/api`. Original rule scopes and pins are unchanged.
