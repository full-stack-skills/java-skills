# Aggregate structural example contract v1

This separate example-maintainer contract owns `example.contract..` only. It does not amend order-service v1, ARCH-JAVA-001/002, or claim all-layer adjacency. Owner: this example's maintainers; no production project approval is implied. No exceptions. Test output is excluded; no generated production types are declared or exempted; all three declared production types must be imported. Import coverage expects exactly `example.contract.app.AppService`, `example.contract.domain.Aggregate`, and `example.contract.domain.State`.

The fixture mirrors `archguard/tests/domain_contracts.rs` at engine revision `ad30843eb1ed41bb884dd917900dbc01bad40c0a`: context `task-context`, aggregate `task`, entry `Aggregate.cancel()V`, state type `State`, invariant `state-access`, and transition `cancel` from `active` to `cancelled`. Java package names are prefixed with `example.contract` to isolate the fixture. The methods deliberately model only static dependencies; `State.reset()` is empty and does not implement a state machine.

| Contract clause | Rule / native test | Test obligation / execution meaning |
|---|---|---|
| All declared types imported; no extra production types | Exact inventory / `importCoverage` | `EXAMPLE-OBL-COVERAGE`: must pass with every structural run; missing import is UNVERIFIED coverage, not compliance |
| App/domain package slices form no cycle | ARCH-JAVA-003 v1 / `packagesAreAcyclic` | `EXAMPLE-OBL-CYCLE`: execute native structural test; a domain→app field closes the existing app→domain cycle |
| Every type under `example.contract.app..` ends in `Service` | ARCH-JAVA-004 v1 / `appTypesUseServiceSuffix` | `EXAMPLE-OBL-NAMING`: execute native structural test; a `Coordinator` type violates naming and the fixed inventory |
| Only Aggregate and State may directly depend on the exact State type | ARCH-JAVA-005 v1 / `stateDependenciesEnterThroughAggregate` | `EXAMPLE-OBL-STATE-ACCESS`: execute custom condition over direct bytecode dependencies; AppService→Aggregate is legal, AppService→State is forbidden |
| Business invariant survives cancellation | No implemented behavior test | `EXAMPLE-OBL-INVARIANT-BEHAVIOR`: **NotRun**; requires concrete approved invariant and assertions |
| `cancel` moves active→cancelled and rejects invalid transitions | No implemented behavior test | `EXAMPLE-OBL-TRANSITION-BEHAVIOR`: **NotRun**; requires actual state model and behavior tests |
| Responsibilities, method effects, consumer/API compatibility | Review / unsupported here | **NotRun**; no semantic equivalence, purity, IO/effect or API compatibility claim |

These `EXAMPLE-OBL-*` labels are documentation anchors, not emitted ArchGuard TestObligation IDs. The retained engine derives its own IDs from contract digest/kind/id; native tests do not change its `execution=NotRun` status or execute TestGuard obligations. Structural native execution is demonstrated only by fresh reports for the named test scope.

ARCH-JAVA-005 considers any direct bytecode dependency to State (including field/signature dependencies), not only method calls. It exempts precisely Aggregate and State. It does not prove all interactions go through a particular method, forbid reflection, detect transitive calls, or establish behavior. State remains public so a forbidden direct call still compiles and the architecture test must catch it.

Run `./mvnw -B -Dtest=StructuralContractTest test` in the Maven example, or `./gradlew test --tests 'example.contract.StructuralContractTest' --rerun-tasks` in the Gradle example. Expect **4 tests, zero failures/errors/skips**, including coverage. The old `ArchitectureRulesTest` selector executes only the original 3 tests and cannot support these new rules. An unfiltered build runs both classes (7 tests).

Use the unchanged pins documented in `../../references/compatibility.md`. Retain source, rule, contract, build and wrapper hashes; command, exact toolchain, native exit, fresh XML and counts. No new result protocol or authenticated GuardEngine/GitGuard/FlowGuard producer/candidate evidence is established. Source hashes are local byte identities, not authenticated candidate provenance. See `../verification/structural/README.md` for actual pass/violation/repair evidence and limitations.
