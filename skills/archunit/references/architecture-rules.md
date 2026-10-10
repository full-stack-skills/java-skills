# Rule contract and scope

Record rule ID/version, exact tool versions, production import roots, expected classes/layers, excluded tests/generated code, allowed/forbidden edges, rationale, owner and reviewed exceptions. The shipped contract has no exemptions and imports all four production classes while excluding tests.

`ARCH-JAVA-001` version 1 means **no dependencies from `example.order.web..` to `example.order.infrastructure..`**. Do not reuse the ID for a different rule. `ARCH-JAVA-002` permits domain dependencies only on domain and `java..`, rejecting both application layers and external framework types.

| Requirement | ArchUnit API / review |
|---|---|
| Package boundary | `noClasses().that().resideInAPackage(...).should().dependOnClassesThat().resideInAPackage(...)` |
| Layered dependency map | `layeredArchitecture().consideringAllDependencies()` with explicit layers and access restrictions; account for external dependencies |
| Cycles | `slices().matching("example.order.(*)..").should().beFreeOfCycles()`; match actual package hierarchy |
| Naming | `classes().that().resideInAPackage("..web..").should().haveSimpleNameEndingWith("Controller")`; review nested/generated types |
| Custom condition | `ArchCondition<JavaClass>` implementing `check` and adding `SimpleConditionEvent.violated` with concrete offending type/member; test both compliant and violating bytecode |
| Responsibility/business meaning | Human review required; dependency graphs do not prove business correctness |

Do not enable `allowEmptyShould(true)`, broad ignores, automatic baselines or new exemptions to turn a failure green. Exceptions require authorized owner, reason, exact rule/config digest, scope and expiry. Expiry or rule/config changes put an exception back into pending review; new violations still fail. Prefer repairing dependencies. Bytecode imports do not capture dynamic reflection, configuration wiring or runtime behavior; report these limits.

## Executable cycle, naming and aggregate-state example

The separate [structural contract](../examples/maven-order-service/structural-contract.md) maps contract clauses to native rules and pending behavior obligations. Both existing builds carry identical `example.contract` sources and `StructuralContractTest`: ARCH-JAVA-003 (package cycles), ARCH-JAVA-004 (app type naming), and ARCH-JAVA-005 (custom condition restricting direct dependencies on the declared State type). The custom condition reports ArchUnit's concrete dependency description. Legal AppService→Aggregate coordination passes; direct AppService→State fails while still compiling.

Select `StructuralContractTest` explicitly: Maven `./mvnw -B -Dtest=StructuralContractTest test`; Gradle `./gradlew test --tests 'example.contract.StructuralContractTest' --rerun-tasks`. Require 4 tests and complete import inventory. The original 3-test `ArchitectureRulesTest` result covers only order-service; running both classes gives 7 tests. See [native structural evidence](../examples/verification/structural/README.md).

For a real project, write its approved contract→rule→test-obligation table before adapting the fixture. Record structural executions separately from invariant/transition behavior tests that remain **NotRun**. Example obligation labels do not replace the engine's digest-derived IDs. Standard-library allowlisting in ARCH-JAVA-002 permits Java IO and does not establish purity. These tests establish neither API compatibility nor authenticated cross-guard evidence.
