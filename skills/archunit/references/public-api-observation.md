# Native declared public API observation

The separate `example.apiobservation.PublicApiObservationTest` worked example reads the pinned ArchUnit1.4.1 model of freshly compiled fixture bytecode. It provides explanatory structural observations. A passing test means the expected change or rejection was observed, **not** API compatibility or architecture-policy PASS. Breaking-change decisions need an explicit approved project policy and human review. ARCH-JAVA-001–005 remain unchanged.

Scope is exactly two top-level binary types, `example.api.PublicApi` and `example.api.VisibleType`, in each frozen before/after fixture. The public surface contains declared public types and their declared public methods, constructors and fields. Identities use native owner/name/JVM descriptors (erased binary types), with ArchUnit modifier sets. All declared facts are also retained so public→private with unchanged name/descriptor is visible directly. This is a small test-local projection of native APIs, not a parser, reusable indexer or central evidence protocol.

The fixtures demonstrate `hide()V` public→private removal, public constructor removal, a type becoming package-private, `change(I)I` removal plus `change(J)J` addition, a new `convert(J)J` overload alongside retained `convert(I)I`, type/field `final` and method `static` changes. A separately named legal fixture changes only a method body: hashes change but this declared surface remains identical. “Legal” describes this example's allowed observation case, not behavior equivalence or project approval.

Each capture starts in a cleared output directory. The JDK compiler receives only the two listed fixture files, empty class/source paths, `--release 21 -g:none -proc:none`; processors cannot run. Fixtures are never classloaded, reflected upon or executed. ArchUnit imports exact classfile paths with missing-dependency classpath resolution disabled. Exact source inventory, frozen per-side source hashes, exact classfile inventory, recorded class hashes and exact native imported type names are checked before observation. The binding also records the profile/test SHA-256 and fixed runtime/tool version. Missing classes/imports, stale sources, swapped class roots, swapped source roots, and relabeling both sides reject with diagnostic output.

This establishes a reproducible local source-to-bytecode association through fresh compilation and checked bytes. It is not signed producer evidence, Git approval, authenticated GE evidence or protection from a malicious test author. The committed profile, test, source and tool hashes are the reviewable local scope.

Run explicitly from each example directory with the existing pinned toolchain:

- Maven: `./mvnw -Dmaven.compiler.proc=none -Dtest=PublicApiObservationTest test`
- Gradle: `./gradlew test --tests example.apiobservation.PublicApiObservationTest`

The API fixture compiler uses `-proc:none` independently of build compiler settings. Existing build pins/configuration are unchanged. Both commands must execute **five tests**, zero failures/errors/skips; inspect fresh XML, all three native captures and rejection messages. Original three-test and structural seven-test evidence does not qualify this additional scope. [Actual direct-distribution commands, logs, XML and captures](../examples/verification/api/README.md) use cached tools without downloads.

Residuals: inherited APIs, nested types, generic signatures, annotations, exception contracts, bridge/synthetic policy, modules/exports, binary/source compatibility, runtime behavior, purity, ownership and exhaustive consumers/dynamic targets are outside this fixture profile. Do not generalize the exact two-class inventory to real projects without defining their full import scope and policy. No ArchGuard code or SourceIndex visibility field was changed; no original AG task is closed by this worked example.
