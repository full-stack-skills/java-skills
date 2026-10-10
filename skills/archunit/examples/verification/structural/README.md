# Native structural example evidence — 2026-10-10

Scope: only `example.contract.StructuralContractTest`, with separate [contract](../../maven-order-service/structural-contract.md), repeated verbatim in the Gradle example. Parent provider revision before this extension: `64847f09215e05b4c92946ad365cfeca4d0c63e7`. Every phase directory contains original `output.txt`, `run-record.txt` (JSON content stored as text), and fresh native XML when tests executed. Records bind exact command, start time, exit and SHA-256 of source/test/contract/build/wrapper inputs. Output directories were cleared before refreshed runs; XML was copied only from that run. Initial RED predates the fixture and contract, as its manifest shows.

Pins unchanged: ArchUnit 1.4.1; JUnit BOM/Jupiter 5.11.4; launcher 1.11.4; Debian OpenJDK `21.0.12.1+1-1-deb13u1-Debian` amd64, release 21; Maven 3.9.9, compiler 3.13.0, Surefire 3.5.2, wrapper 3.3.2; Gradle/wrapper 8.14.3. Reused already qualified local distributions and dependency caches, offline. The extension invokes local distribution executables directly, not a new wrapper download or wrapper qualification. Wrapper files are unchanged and hashed. The prior false-pass suite was not repeated.

Native command prefixes (absolute paths and full arguments are in every run record):

- Maven: `/workspace/guard-toolchain/maven/apache-maven-3.9.9/bin/mvn -B -o -s /workspace/guard-toolchain/maven/settings.xml -Dmaven.repo.local=/workspace/guard-toolchain/maven/repository`; append `-Dtest=StructuralContractTest test`, or `-DskipTests test-compile` for compilation.
- Gradle: `/workspace/guard-toolchain/gradle/gradle-8.14.3/bin/gradle --offline --no-daemon --max-workers=1 --rerun-tasks`; append `test --tests example.contract.StructuralContractTest`, or `testClasses` for compilation.
- `JAVA_HOME=/workspace/guard-toolchain/jdk21/usr/lib/jvm/java-21-openjdk-amd64`; its bin directory leads PATH. `GRADLE_USER_HOME=/workspace/guard-toolchain/gradle/fixture-home`. Maven settings and local caches are environment facilities, not newly distributed tools.

| Phase | Maven exit / tests / failures | Gradle exit / tests / failures | Meaning |
|---|---|---|---|
| initial-red | 1 / 4 / 4 | not repeated | Tests first: fixture absent, coverage and all rules reject empty input |
| pass | 0 / 4 / 0 | 0 / 4 / 0 | Legal AppService→Aggregate→State |
| cycle-compile | 0 / no tests | 0 / no tests | Cycle mutation compiles |
| cycle | 1 / 4 / 1 | 1 / 4 / 1 | ARCH-JAVA-003 detects app↔domain cycle |
| naming-compile | 0 / no tests | 0 / no tests | Naming mutation compiles |
| naming | 1 / 4 / 2 | 1 / 4 / 2 | ARCH-JAVA-004 and exact import inventory both reject extra Coordinator |
| state-bypass-compile | 0 / no tests | 0 / no tests | Direct static State.reset call compiles |
| state-bypass | 1 / 4 / 1 | 1 / 4 / 1 | ARCH-JAVA-005 reports direct AppService→State dependency |
| repair | 0 / 4 / 0 | 0 / 4 / 0 | All production mutations removed; pass source/config hashes restored |
| missing-state-import | 1 / 4 / 1 | 1 / 4 / 1 | Coverage rejects omitted State even though rule tests pass; UNVERIFIED scope |
| final | 0 / 4 / 0 | 0 / 4 / 0 | Import option restored; pass source/test/build hashes restored |

The final documentation clarification says test output is excluded and generated production types are not exempted; final full-suite manifests capture that wording. Earlier manifests preserve the earlier contract bytes. No test/source/build rules changed in this clarification. Every executed phase has zero errors/skips. Each violation was applied independently to the legal fixture; tests/build pins were unchanged. Exact mutations:

1. Cycle: add `private example.contract.app.AppService coordinator;` to Aggregate. No call execution is needed; the field gives a static domain→app edge.
2. Naming: append package-private `class Coordinator {}` to AppService.java. The test reports its concrete name; the second failure is intentionally retained because the inventory also rejects additional types.
3. State bypass: replace `example.contract.domain.Aggregate.cancel()` with `example.contract.domain.State.reset()` in AppService.cancelTask.
4. Missing import: insert `.withImportOption(location -> !location.asURI().toString().endsWith("/State.class"))` before `.importPackages(ROOT)`. The coverage test must fail even if ArchUnit resolves State as a referenced dependency.

Reference guidance validation: before extension the rule reference listed APIs but had no runnable cycle/naming/custom-condition example or contract→obligation table. After extension, the new selected native commands compile and execute those APIs; actual rule failures identify the violating classes/dependencies; the table marks invariant/transition behavior **NotRun** and separates documentation anchors from engine-generated obligation IDs. No agent pressure scenario was run (delegation explicitly prohibited); this is native example/reference validation, not general skill behavior certification.

These native results do not execute business invariants or transitions, prove purity/API compatibility, authenticate candidate bytes, establish a new cross-guard evidence profile, or close the original ArchGuard task ledger. Old order-service ARCH-JAVA-001/002 and its no-all-layer-adjacency meaning are unchanged.
