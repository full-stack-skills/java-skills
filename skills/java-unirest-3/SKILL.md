---
name: java-unirest-3
license: Apache-2.0
description: 已使用 Unirest-Java 3.x 或维护 Java 8 客户端时，按 3.x 依赖与包名处理 HTTP 请求、响应、代理、缓存和 Mock 测试。先核实主版本。
---

# Unirest-Java 3.x Reference (v3.14.5)

This skill covers the Unirest-Java 3.x HTTP client library for Java 8+. It uses Apache HttpClient 4 as the HTTP engine and includes GSON as the default JSON parser.

## Capability Boundaries

### ✅ Strong Suits
1. Building HTTP requests (GET, POST, PUT, DELETE, PATCH) with fluent API
2. JSON/object mapping with built-in GSON (no extra dependency needed)
3. Async requests with CompletableFuture (via Apache HttpAsyncClient)
4. File uploads with progress monitoring
5. Mock testing for HTTP clients
6. Response caching with configurable eviction
7. Proxy configuration (simple, system, per-request)
8. Request/response interceptors for logging and auth
9. Connection pool tuning (`concurrency(total, perRoute)`)
10. Socket timeout control (independent of connect timeout)
11. Automatic retries on socket errors (`automaticRetries()`)
12. Shutdown hooks for background thread management
13. Custom HostnameVerifier support

### ⚠️ Requirements
1. Java 8 or higher
2. Apache HttpClient 4 (transitive dependency)
3. Maven/Gradle dependency management

### ❌ Out of Scope (with alternatives)
1. HTTP/2 → use Unirest 4.x (defaults to HTTP/2)
2. WebSocket via Unirest → use Apache HttpClient WebSocket or dedicated library
3. Server-Sent Events (SSE) → use Unirest 4.x or custom implementation
4. Custom executor support → not available in 3.x
5. Java Authenticator integration → use Apache-specific auth mechanisms
6. ProxySelector support → use per-request proxies or system properties

## When to Use This Skill

Use this skill when the user needs to:
- Make HTTP requests to REST APIs in Java 8+ projects
- Use Apache HttpClient as the HTTP engine
- Have built-in GSON without extra dependencies
- Tune connection pools (`concurrency()`)
- Control socket timeout independently
- Use automatic retries on socket errors
- Configure per-request proxies
- Use custom HostnameVerifier

## Quick Start

**Maven dependency (Unirest 3.14.5):**
```xml
<dependency>
    <groupId>com.konghq</groupId>
    <artifactId>unirest-java</artifactId>
    <version>3.14.5</version>
</dependency>
```

> ✅ **No JSON module declaration needed** — GSON is included by default.

**Minimal GET request:**
```java
String body = Unirest.get("https://api.example.com/users")
    .asString()
    .getBody();
```

**Minimal POST with JSON:**
```java
HttpResponse<JsonNode> response = Unirest.post("https://api.example.com/users")
    .header("Content-Type", "application/json")
    .body(new User("Alice", "alice@example.com"))
    .asJson();
```

- [3.x 依赖、客户端配置与请求](references/usage-client.md)

- [3.x 响应处理、Mock、缓存与代理](references/usage-response.md)

## Quick Fixes

| Error | Cause | Fix |
|-------|-------|-----|
| `NoClassDefFoundError: kong/unirest/Unirest` | Wrong package | Use `import kong.unirest.*` (not `kong.unirest.core.*`) |
| `asObject()` returns null body | Response parsing failed | Check `response.getParsingError()` for details |
| `ConnectException: Connection timed out` | Server unreachable or timeout too low | Increase `connectTimeout` or check network |
| `SocketTimeoutException` | Read timeout exceeded | Increase `socketTimeout` (default 60000ms) |
| `SSLHandshakeException` | SSL verification failure | Use `verifySsl(false)` for dev only, fix certs in prod |
| Proxy not working | System props may be disabled | Check `useSystemProperties(true)` (default true in 3.x) |
| Too many connections | Connection pool exhausted | Increase `concurrency(total, perRoute)` |
| Automatic retries not working | Disabled or not applicable | Check `automaticRetries(true)` (default true) |

## Gotchas

1. **Java 8+ is sufficient** — 3.x runs on Java 8 (unlike 4.x which requires Java 11+)
2. **GSON included by default** — No need to declare a separate JSON module (unlike 4.x)
3. **Package is `kong.unirest`** — Not `kong.unirest.core` (that's 4.x)
4. **Single Maven dependency** — `unirest-java:3.14.5` (unlike 4.x which uses BOM + core + module)
5. **Apache HttpClient engine** — Uses Apache HttpClient 4 (not java.net.http.HttpClient)
6. **Socket timeout is independent** — `socketTimeout()` controls read timeout separately from `connectTimeout()`
7. **Connection pool tuning** — `concurrency(total, perRoute)` lets you tune Apache's connection pool
8. **Automatic retries enabled by default** — `automaticRetries(true)` retries socket errors up to 4 times
9. **Per-request proxies supported** — `request.proxy(host, port)` works (removed in 4.x)
10. **HostnameVerifier supported** — `hostnameVerifier(verifier)` for custom SSL hostname verification
11. **Shutdown hooks available** — `addShutdownHook(true)` registers JVM shutdown hooks
12. **System proxy props enabled by default** — `useSystemProperties` defaults to `true` (unlike 4.x)
13. **No WebSocket via Unirest** — Use Apache HttpClient WebSocket or a dedicated library
14. **No SSE support** — `Unirest.sse()` does not exist in 3.x
15. **Mock registration requires both clients** — MockClient implements both `Client` and `AsyncClient`

## References

### Requests
- [requests.md](references/requests.md) — Route params, query params, headers, auth, body types, file uploads, upload progress, async, paged requests, per-request proxy

### Responses
- [responses.md](references/responses.md) — asEmpty/asString/asObject/asJson/asFile, GenericType, parsing errors, error object mapping, download progress, large responses, error handling

### Configuration
- [configuration.md](references/configuration.md) — Full config options table, global interceptors, multiple configurations, object mappers, metrics, Apache-specific options

### Mocking
- [mocking.md](references/mocking.md) — Static/instance mocks, multiple expects (scoring), verification, body matching, form params, POJO responses

### Caching
- [caching.md](references/caching.md) — Basic/advanced caching, custom cache implementations

### Proxies
- [proxies.md](references/proxies.md) — Simple proxy, system properties, per-request proxy
