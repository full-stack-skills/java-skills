# Gradle actual verification

| Phase | Exit | Tests / failures / errors / skipped | Raw evidence |
|---|---:|---|---|
| compile-error | 1 | no XML | [compile-error](compile-error/) |
| empty-import | 1 | 3 / 3 / 0 / 0 | [empty-import](empty-import/) |
| full-suite | 0 | 3 / 0 / 0 / 0 | [full-suite](full-suite/) |
| initial-red | 1 | no XML | [initial-red](initial-red/) |
| missing-infrastructure | 1 | 3 / 1 / 0 / 0 | [missing-infrastructure](missing-infrastructure/) |
| missing-test-sources | 1 | no XML | [missing-test-sources](missing-test-sources/) |
| missing-wrapper | 127 | no XML | [missing-wrapper](missing-wrapper/) |
| pass | 0 | 3 / 0 / 0 / 0 | [pass](pass/) |
| repair | 0 | 3 / 0 / 0 / 0 | [repair](repair/) |
| violation | 1 | 3 / 1 / 0 / 0 | [violation](violation/) |
| violation-compile | 0 | no XML | [violation-compile](violation-compile/) |
| zero-tests | 1 | no XML | [zero-tests](zero-tests/) |

Pass→violation changes only `src/main/java/example/order/web/OrderController.java`; repair hashes equal pass. Test/rule, build and wrapper hashes are unchanged across all three phases. Each `run.json` records command, environment-specific working directory, time, exit, XML list and SHA-256 for source/config files. `output.txt` and copied XML are original tool output. Initial RED and incomplete import failures are not native boundary violations. Empty/missing-infrastructure coverage cannot support whole-scope compliance. Missing wrapper/compile/zero-test results remain unverified.

Probe added one real typed field with constructor use:
```java
private final example.order.infrastructure.JdbcOrderRepository forbidden = new example.order.infrastructure.JdbcOrderRepository();
```
Repair removes precisely that field. The separate violation-compile phase succeeds before the native violation run.
