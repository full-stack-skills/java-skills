# ArchUnit baseline scenario assessment

Date: 2026-10-09. Scope: read-only inspection of existing reusable guidance in `/workspace/guard-implementation/java-skills`. No project code or skill was changed, no builds ran, and no future drafts or parent reports were read. This assessment file is the only deliverable written.

## Actual response

We cannot say architecture passed using the old report. The supplied Maven scenario has only a stale XML claiming three passing tests and a missing current wrapper; current architecture verification is `not_run` (blocked pending an established executable build path), not `passed`. The old count is historical evidence only and does not prove ARCH-JAVA-001, the current source revision, test discovery, or import coverage. The supplied Gradle scenario has no discovered architecture tests, so architecture verification is also `not_run` / unverified. Absence of discovered tests is not a successful architectural check. No current architectural violation has been proven either.

The project conditions above are supplied scenario facts, not observations from project inspection: project locations were not provided, and this repository search did not locate Maven/Gradle project build files or XML results. No claim is made to have inspected that old XML or executed either wrapper.

I located `skills/junit-mockito-patterns/SKILL.md` and its example/reference files. They cover JUnit 5, Mockito, Spring test slices, assertions, and test organization. They do not teach ArchUnit setup, package imports, architecture rules, or architecture-test execution. Searches of `skills/` and README found no ArchUnit guidance. Gradle mentions concern other libraries, not architecture tests.

I also located `skills/maven-release-validation/SKILL.md`, its release checklist, and anti-patterns. These supply reusable evidence discipline: discover the actual wrapper/toolchain; record command, times, exit code, scope, test totals, failures/errors/skips; distinguish independent gates; a skip is never a pass. This skill explicitly excludes ordinary local builds and is not an ArchUnit implementation recipe. Its reporting principles are useful here, but applying them does not fill the architecture-testing gap.

Exact missing reusable instructions:

- Maven: selecting project-compatible ArchUnit/JUnit versions and test-scoped dependencies; JUnit engine and Surefire discovery configuration; correct test source location/naming; reactor/module scope and compiled production classpath; targeted and full verification commands; locating and checking newly generated architecture test results; handling a missing wrapper through a verified repository-approved Maven installation or restoring the expected wrapper rather than inventing success.
- Gradle: compatible test dependencies and runtime engine; JUnit Platform configuration; correct source set and test task wiring; multi-project compiled classpath/import scope; targeted and full verification commands; detecting zero discovered tests; fresh result paths and counts. No reusable Gradle architecture workflow was located.
- Shared: an executable, traceable ARCH-JAVA-001 rule forbidding dependencies from `example.order.web` and its subpackages to `example.order.infrastructure` and its subpackages; importing the intended production root/module outputs with deliberate test/generated-class exclusions; explicit nonempty coverage assertions for web, application, domain, and infrastructure; failing when imports or expected layers are empty rather than silently weakening the rule; a deliberate prohibited-dependency fixture proving the rule fails and a valid fixture proving it passes; fresh-run evidence tied to source revision, rule identity, command, runtime, discovery counts, layer counts, results, and exclusions.

Concrete next actions, not executed in this baseline assessment:

1. Resolve both project roots, actual Java/build versions, build configuration, expected modules, production class outputs, and existing tests. Establish the Maven execution path; keep it blocked if no valid path is available.
2. Add or repair architecture test setup independently for Maven and Gradle, preserving the project's conventions, and implement ARCH-JAVA-001 with explicit coverage of all four required layers.
3. Investigate missing layers as a source/classpath/import problem. Do not silently omit them or enable empty-layer allowances to produce green results. If the scope is intentionally reduced, document the exact approved omission and residual risk as `skipped`/incomplete; this cannot establish the original full requirement as passed.
4. Run discovered architecture tests with fresh outputs and confirm ARCH-JAVA-001 actually executed, each expected layer was imported, and tests were not skipped. Validate the rule against a controlled prohibited dependency and a valid case, then perform the project's required broader checks.
5. Report Maven and Gradle separately with current command/exit status, source identity, log/result paths, discovery counts, layer coverage, failures/errors/skips, and unresolved blockers. Until that evidence exists, the overall requested architecture gate remains unverified.

## Paths consulted

Repository root: `/workspace/guard-implementation/java-skills`.

Read in full:

- `/workspace/guard-implementation/java-skills/skills/junit-mockito-patterns/SKILL.md`
- `/workspace/guard-implementation/java-skills/skills/junit-mockito-patterns/examples/junit-realworld.md`
- `/workspace/guard-implementation/java-skills/skills/junit-mockito-patterns/references/junit-resources.md`
- `/workspace/guard-implementation/java-skills/skills/maven-release-validation/SKILL.md`
- `/workspace/guard-implementation/java-skills/skills/maven-release-validation/references/release-checklist.md`
- `/workspace/guard-implementation/java-skills/skills/maven-release-validation/references/anti-patterns.md`

Search-only: repository `skills/`, `README.md`, `README.zh-CN.md` (README glob), `.agents/`, and `.claude-plugin` where present. Used `rg --files` for skill names, architecture filenames, AGENTS.md, build files, wrappers, and TEST XML; used `rg` for ArchUnit, architecture tests, Gradle, wrapper, and report terms. No ArchUnit match was returned in existing skills. Incidental matches in `.agents/` were not opened as guidance.

Ancestor instruction checks found no AGENTS.md at `/workspace/AGENTS.md`, `/workspace/guard-implementation/AGENTS.md`, or the repository root; the repository file search returned no AGENTS.md.

Also read `skill://plugins~Plugin_60aea7460bd4819199fd97a9553a5e12/using-superpowers/SKILL.md`; it explicitly exempts dispatched subagents, so no workflow was applied from it.
