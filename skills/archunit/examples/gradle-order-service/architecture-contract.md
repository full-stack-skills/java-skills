# Order service architecture contract v1

Owner: example maintainers; scope: four production classes under `example.order`, tests excluded with `DO_NOT_INCLUDE_TESTS`. No generated sources or exemptions. Java release21; exact versions: [compatibility](../../references/compatibility.md).

- `ARCH-JAVA-001` v1: prohibit `example.order.web..` → `example.order.infrastructure..` dependencies.
- `ARCH-JAVA-002` v1: domain dependencies restricted to `example.order.domain..` and `java..`; other application layers and external frameworks are forbidden.
- Intended production edges: web → application, application → domain, infrastructure → domain; Java standard library allowed. The web controller's method chain also references the domain return type in bytecode; no all-layer adjacency restriction is claimed.
- Expected exact inventory: `web.OrderController`, `application.OrderService`, `domain.Order`, `infrastructure.JdbcOrderRepository`, each prefixed `example.order.`. Coverage fails for missing, extra or test classes.
- Responsibilities/business correctness, reflection and runtime configuration require review. This is a dependency-boundary example; `JdbcOrderRepository` does not open a database.

Any exception requires authorized owner, scope, rationale, expiry and current rule/config digest. Expiry or changed rule/config requires re-review. New violations still fail. No current exception exists.
