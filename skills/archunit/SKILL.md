---
name: archunit
description: Use when Java projects need ArchUnit architecture tests for package boundaries, layers, cycles, naming, or custom dependency rules with Maven or Gradle, or when architecture results have missing tests or incomplete imports.
---

# ArchUnit architecture tests

Enforce confirmed bytecode dependency boundaries in the project's native build. Architecture compliance requires fresh executed tests and complete production imports; business responsibilities still need review. No central service is required.

## Inputs and contract

Read build files, wrapper, JDK/framework versions, package structure and user-confirmed boundaries. Record exact versions, scope, exclusions, allowed/forbidden edges and rule IDs. Preserve compatible project versions. Show dependency/configuration diffs and run within user authorization; do not silently upgrade, alter rules or add exemptions.

The examples fix `ARCH-JAVA-001` to prohibit `example.order.web.. → example.order.infrastructure..`. Output the target-project dependency diff, `example.order.ArchitectureRulesTest`, architecture contract and source-bound evidence. Adapt package names only after confirming the target boundary and assigning its own contract.

## Native workflow

1. Check [compatibility and version pins](references/compatibility.md); choose [Maven](references/maven.md) or [Gradle](references/gradle.md). These are independent builds.
2. Write coverage and architecture tests first. Record the incomplete setup's actual failure. Import all expected production classes and exclude test classes. Check exact coverage before drawing a scope-wide conclusion.
3. Implement the agreed boundary; run the native test command. Require fresh XML with executed tests, zero failures/errors/skips and passing coverage.
4. Inject a real compilable violating dependency. Prove compilation succeeds, then prove the same tests fail with the rule ID. Repair only the dependency and rerun without weakening rules/configuration.
5. Exercise missing tool, compile failure, zero tests, empty import and missing-layer cases in disposable copies. Preserve logs, exit statuses, fresh XML and source/rule/config digests for each phase.

## Verdict format

Report **verified**, **native violation**, or **unverified**, then command/exit, actual test counts and coverage, source/config/tool versions, XML location and limitations. Missing tools, stale XML, zero tests and incomplete imports cannot support verified status. See [troubleshooting](references/troubleshooting.md).

## Rule choices and exceptions

Use [rule guidance](references/architecture-rules.md) for packages, layers, cycles, naming and custom conditions. Business semantics require human review. Document reflection/generated-code limits.

Exceptions need authorized owner, exact scope, rationale, expiry and rule/config digest. Expiry or rule/config changes require renewed review; new violations still fail. Do not add blanket ignores, automatic baselines or empty-match allowances to obtain green results.

## Bounded public API observations

For before/after visibility and declared member changes, use the separately selected [native public API worked example](references/public-api-observation.md). Freeze both source inventories, compile fixture-only inputs with processors disabled, bind class hashes, and require exact native import coverage. Report observed surface changes separately from any approved project enforcement policy; a passing observation test is not compatibility approval.
