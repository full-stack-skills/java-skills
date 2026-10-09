# Evidence classification

| Observation | Verdict and next action |
|---|---|
| Missing wrapper/JDK, failed download/tool invocation | Unverified; repair authorized tool setup and rerun |
| Java syntax/type failure | Unverified; fix compilation before judging architecture |
| Zero tests, missing engine, unmatched filter, NO-SOURCE | Unverified; repair discovery, fail closed and require new XML |
| Empty import or missing infrastructure | Coverage incomplete; no whole-scope architecture verdict; fix importer and rerun |
| Fresh XML identifies ARCH-JAVA-001 after successful compile | Native architecture violation; repair dependency, keep rule/config unchanged |
| Fresh complete suite and coverage, exit 0, no failures/errors/skips | Verified only for recorded source/config/toolchain |

Old XML cannot establish the current state. Delete current report directories before each run, preserve each phase separately, and compare source plus rule/config SHA-256. A partial domain test can pass while coverage fails; the overall result remains unverified. Do not claim compatibility solely from dependency resolution or compile success.
