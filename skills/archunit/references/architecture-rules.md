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
