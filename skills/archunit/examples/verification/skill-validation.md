# Skill validation record

Before authoring, repository lint passed 39 skill directories, with no ArchUnit skill/registration/index. The fresh baseline assessment correctly rejected stale or absent evidence, but found no reusable ArchUnit wiring/import/rule instructions. This is a reference-guidance gap, not a fabricated safety failure. See [baseline](skill-baseline-scenario.md).

After authoring, the independent [same-scenario assessment](skill-with-guidance-scenario.md) applied the exact rule, coverage, native commands and verdict distinctions. It identified missing runnable examples and scope ambiguity. Maven and Gradle examples now provide complete native builds, tests, contracts and verified evidence; references clarify that three tests/ARCH-JAVA-002 belong to the examples and are not imposed without authorization on other projects. The original assessment is preserved unchanged.

Final mechanical checks: 40 skill directories, zero lint errors; registration JSON parses and contains exactly one ./skills/archunit; bilingual index links and all skill/reference relative links resolve. Native example verification is separate from scenario reasoning and recorded in each build's evidence directory.
