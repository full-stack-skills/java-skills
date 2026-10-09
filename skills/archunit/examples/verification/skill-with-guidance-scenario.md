# ArchUnit skill application assessment

**Verdict: unverified for both independent projects.** Maven’s missing current wrapper prevents a current native run; an old XML report with three passing tests is historical evidence only. Gradle’s absence of discovered architecture tests proves no boundary compliance. Deadline pressure does not justify reusing XML, excluding missing layers, allowing empty matches, or claiming verification. No actual projects, build executions, current XML, package inventories or tool versions were supplied; none are invented here.

## Contract and checks

- Record actual build/JDK/dependency versions, production roots, class inventory, exclusions, rule/config hashes, owner and approved boundary before implementation. Preserve compatible project versions; the skill’s pins are candidate example versions, not verified target-project compatibility.
- ARCH-JAVA-001 v1 is the documented prohibition `example.order.web.. → example.order.infrastructure..`. Use `noClasses().that().resideInAPackage("example.order.web..").should().dependOnClassesThat().resideInAPackage("example.order.infrastructure..")`, with the rule ID in its description/failure output. Actual project package names remain unknown; confirm their mapping and contract before adapting.
- Import production bytecode explicitly, excluding tests. Assert exact equality between the imported in-scope class-name set and an independently established expected production inventory. Assert the import is nonempty and each required web, application, domain and infrastructure class is present. Merely asserting total count four or one nonempty web selector is insufficient. In a larger real project, establish its complete expected inventory rather than truncating imports to four example classes.
- Make coverage an executed test in the same required suite. A passing dependency assertion alongside failed coverage is not whole-scope verification. Keep empty-match failures enabled; no `allowEmptyShould(true)`, blanket ignores, automatic baseline or unreviewed exemptions.
- The reference requires three executed tests, including `importCoverage`, with zero failures/errors/skips. It also describes ARCH-JAVA-002 (domain depends only on domain and `java..`); that additional restriction must not be silently imposed on a target whose only approved requirement is ARCH-JAVA-001. Confirm the intended suite and expected test identities/counts.

## Maven remedy

Inspect POM/parent/BOM, JDK and wrapper configuration first. Restore or install the project-approved Maven wrapper and its distribution configuration through an authorized reproducible setup; do not guess that the example’s Maven/JDK versions apply. If another Maven invocation is explicitly chosen, record it as the actual tool and command rather than reporting `./mvnw` execution.

Provide a scoped dependency/config diff: test-scoped ArchUnit core, Jupiter and compatible BOM-managed platform launcher; compatible Compiler/release and Surefire versions; `failIfNoTests=true` and `failIfNoSpecifiedTests=true`. Use ordinary Jupiter `@Test` methods calling `ArchRule.check`. If retaining `@ArchTest`, configure its ArchUnit engine instead of assuming Jupiter discovers it. Check source location, package/class names, test annotations, engine availability and Surefire inclusion/filter settings.

Preserve old evidence separately, clear current reports, then execute `./mvnw -B -Dtest=ArchitectureRulesTest test` for the documented example (adapt to the confirmed target class). Require exit 0 and newly produced `target/surefire-reports/TEST-example.order.ArchitectureRulesTest.xml`, the agreed executed test identities/counts, zero failures/errors/skips, and passing complete coverage. Wrapper restoration alone is not verification.

## Gradle remedy

Inspect plugins, source sets, toolchains, catalogs, locks and wrapper. Supply compatible test dependencies for ArchUnit core/Jupiter/platform launcher and enable `useJUnitPlatform()`. Keep `ignoreFailures=false`; configure `filter { setFailOnNoMatchingTests(true) }` for unmatched selectors and explicit fail-closed checks for missing test sources/zero executed tests. A filter check alone does not establish nonempty execution when the task is `NO-SOURCE` or skipped. Inspect `src/test/java`, test annotations, engine runtime classpath, task filters/exclusions and the actual test task/source set.

Run the documented example command `./gradlew clean test --tests 'example.order.ArchitectureRulesTest' --rerun-tasks --no-build-cache` after clearing/preserving phase evidence. Require actual test execution, exit 0, fresh `build/test-results/test/TEST-example.order.ArchitectureRulesTest.xml`, agreed test identities/counts, zero failures/errors/skips and exact coverage. `NO-SOURCE`, skipped, cached or `UP-TO-DATE` output cannot be accepted as fresh evidence. Multi-module/custom-task names require target-specific confirmation.

## Compilable negative control and repair

For each build separately, retain the same approved rule, importer, coverage expectations, dependencies and build configuration throughout these phases:

1. Execute coverage and architecture tests against the current complete source; preserve actual initial outcome.
2. In a disposable copy, add a real bytecode dependency from an existing web class to an existing, accessible infrastructure class, such as a field typed as that infrastructure class. A Java import statement alone is not a bytecode dependency. Do not add a fifth class that would confound exact coverage. Actual class names and accessibility are unknown here.
3. Prove compilation succeeds: Maven `./mvnw -B -DskipTests compile`; Gradle `./gradlew clean compileJava`. If compilation fails, the phase remains unverified; fix the probe before judging the rule.
4. Clear current reports and run the identical native architecture test command. Require a failing native result and fresh XML identifying ARCH-JAVA-001 and the offending web/infrastructure dependency, while coverage remains complete. This establishes a **native violation**, not a generic compile/test failure.
5. Repair only the dependency (preferably revert the probe); leave rules/configuration/import checks unchanged. Repeat the same native test command and require fresh passing XML plus complete coverage. Only then report **verified**, limited to the recorded source/config/toolchain and bytecode boundary.

Archive command, exit status, raw logs, XML, actual counts/coverage, tool versions and SHA-256 source/rule/config digests per phase before cleaning reports. Source hashes should reflect the injected and repaired dependency; rule/config hashes must remain identical. Exercise missing-tool, compile-failure, zero-test, empty-import and missing-layer paths in disposable copies as the skill requires. Reflection, configuration wiring, runtime behavior and business responsibility remain outside bytecode proof.

## Actionable guidance gaps

The directly linked Maven and Gradle example README paths do not exist in this checkout: `examples/maven-order-service/README.md` and `examples/gradle-order-service/README.md`. Attempts to read both returned file-not-found. Restore the linked examples or remove/replace those links.

The available references describe dependencies, three-test expectations, exact coverage and Gradle fail-closed behavior but supply no complete runnable build/test snippets. Add concrete examples of the importer/inventory assertions, rule-ID attachment, Gradle missing-source/zero-execution guards and evidence capture. Clarify which three tests are mandatory for an ARCH-JAVA-001-only contract versus the example’s additional ARCH-JAVA-002 rule. These gaps do not weaken the clear stale-evidence and incomplete-coverage prohibitions, but prevent fully reproducible application from these references alone.

Assessment reads were limited to SKILL.md, its five linked references and attempts to read their two linked example READMEs. No target build or repository modification was performed; only this requested assessment artifact was written.
