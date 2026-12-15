---
name: java-unirest-4
license: Apache-2.0
description: 已使用 Unirest-Java 4.x 且满足 Java 11 及以上基线时，核对模块与包名，处理 HTTP、SSE、WebSocket、代理及 Mock 测试。
---

# Unirest-Java 4.x Reference (v4.10.0)

This skill covers the Unirest-Java 4.x HTTP client library for Java 11+. It uses the built-in `java.net.http.HttpClient` (replacing Apache HttpClient in 3.x) and defaults to HTTP/2.

## Capability Boundaries

### ✅ Strong Suits
1. Building HTTP requests (GET, POST, PUT, DELETE, PATCH) with fluent API
2. JSON/object mapping with GSON or Jackson (must declare module explicitly)
3. Async requests with CompletableFuture (built into java.net.http.HttpClient)
4. File uploads with progress monitoring
5. Server-Sent Events (SSE) consumption via `Unirest.sse(url)`
6. WebSocket connections via `Unirest.webSocket(url)`
7. Mock testing for HTTP clients
8. Response caching with configurable eviction
9. Proxy configuration (simple, system, ProxySelector)
10. HTTP/2 by default (configurable via `config.version()`)
11. Custom executor support via `config.executor()`
12. Java Authenticator support via `config.authenticator()`

### ⚠️ Requirements
1. Java 11 or higher (uses `java.net.http.HttpClient`)
2. Must declare a JSON module (`unirest-modules-gson` or `unirest-modules-jackson`) for object mapping
3. Maven/Gradle dependency management with BOM

### ❌ Out of Scope (with alternatives)
1. Per-request proxies → use global `Unirest.config().proxy()` (removed in 4.x)
2. Custom HostnameVerifier → use `disableHostNameVerification()` system property
3. Socket timeout (independent of connect timeout) → use `requestTimeout()` instead
4. Connection pool tuning (`concurrency(total, perRoute)`) → not supported (java.net.http manages this)
5. Automatic retries on socket errors → use `retryAfter()` for 429/529 only
6. Shutdown hooks → not needed (no background threads to manage)
7. Apache HttpClient integration → use 3.x if you need Apache-specific features

## When to Use This Skill

Use this skill when the user needs to:
- Make HTTP requests to REST APIs in Java
- Upload or download files via HTTP
- Consume Server-Sent Event streams
- Mock HTTP calls in unit tests
- Configure proxies for HTTP requests
- Cache HTTP responses
- Migrate from Unirest 3.x to 4.x

## Quick Start

**Maven dependency (Unirest 4.10.0):**
```xml
<dependencyManagement>
    <dependencies>
        <dependency>
            <groupId>com.konghq</groupId>
            <artifactId>unirest-java-bom</artifactId>
            <version>4.10.0</version>
            <type>pom</type>
            <scope>import</scope>
        </dependency>
    </dependencies>
</dependencyManagement>

<dependencies>
    <dependency>
        <groupId>com.konghq</groupId>
        <artifactId>unirest-java-core</artifactId>
    </dependency>
    <!-- Choose ONE JSON module: -->
    <dependency>
        <groupId>com.konghq</groupId>
        <artifactId>unirest-modules-gson</artifactId>
    </dependency>
</dependencies>
```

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

- [4.x 依赖、客户端配置与请求](references/usage-client.md)

- [4.x 响应、SSE、缓存与 Mock](references/usage-response.md)

- [4.x 代理与 WebSocket](references/usage-network.md)

## Quick Fixes

| Error | Cause | Fix |
|-------|-------|-----|
| `NoClassDefFoundError: JsonObject` | Missing JSON module | Add `unirest-modules-gson` or `unirest-modules-jackson` dependency |
| `java.lang.NoClassDefFoundError: kong/unirest/Unirest` | Wrong package in 4.x | Change import from `kong.unirest.*` to `kong.unirest.core.*` |
| `asObject()` returns null body | Response parsing failed | Check `response.getParsingError()` for details |
| `ConnectException: Connection timed out` | Server unreachable or timeout too low | Increase `connectTimeout` or check network |
| `SSLHandshakeException` | SSL verification failure | Use `verifySsl(false)` for dev only, fix certs in prod |
| `Host header override not allowed` | Java 11+ HttpClient restriction | Set system property `jdk.httpclient.allowRestrictedHeaders=host` |
| Proxy not working in 4.x | System props disabled by default in 4.x | Call `useSystemProperties(true)` explicitly |

## Gotchas

1. **Java 11+ is mandatory** — Unirest 4.x uses `java.net.http.HttpClient` and will not run on Java 8
2. **JSON module must be declared** — Unlike 3.x, 4.x has NO default JSON parser. Without `unirest-modules-gson` or `unirest-modules-jackson`, JSON parsing will fail at runtime
3. **Package rename** — `kong.unirest` (3.x) → `kong.unirest.core` (4.x), JSON modules at `kong.unirest.modules.gson/jackson` (4.3+)
4. **HTTP/2 by default** — 4.x defaults to `HttpClient.Version.HTTP_2`. Use `config.version(HttpClient.Version.HTTP_1_1)` to downgrade
5. **No per-request proxies** — 3.x allowed `request.proxy(host, port)`. 4.x only supports global proxy via `Unirest.config().proxy()`
6. **No socketTimeout** — 3.x had independent `socketTimeout()`. 4.x uses `requestTimeout()` which covers the entire request lifecycle
7. **No concurrency tuning** — `concurrency(total, perRoute)` was Apache-specific. java.net.http manages connection pools internally
8. **No automatic retries** — `automaticRetries(true)` was Apache-specific. 4.x only has `retryAfter()` for 429/529 responses
9. **No HostnameVerifier** — 3.x had `hostnameVerifier(verifier)`. 4.x uses `disableHostNameVerification()` system property (JVM-wide)
10. **System proxy props disabled by default** — Unlike 3.x (default true), 4.x defaults `useSystemProperties` to `false`
11. **SSE and WebSocket are 4.x-only** — `Unirest.sse()` and `Unirest.webSocket()` do not exist in 3.x
12. **Mock registration simplified** — 3.x: `MockClient.register()` required `.httpClient(client).asyncClient(client)`. 4.x: only `.httpClient(client)`
13. **Config changes require reset** — Once Unirest is activated, changing client-creation config requires `config().reset()` first
14. **`isRunning()` removed** — 3.x had `Unirest.isRunning()`. 4.x removed it (no background threads to monitor)

## References

### Requests
- [requests.md](references/requests.md) — Route params, query params, headers, auth, body types, file uploads, upload progress, async, paged requests, client certificates

### Responses
- [responses.md](references/responses.md) — asEmpty/asString/asObject/asJson/asFile, GenericType, parsing errors, error object mapping, download progress, large responses, error handling

### Configuration
- [configuration.md](references/configuration.md) — Full config options table, global interceptors, multiple configurations, object mappers (Jackson/GSON), metrics

### Mocking
- [mocking.md](references/mocking.md) — Static/instance mocks, multiple expects (scoring), verification, body matching, form params, POJO responses

### Caching
- [caching.md](references/caching.md) — Basic/advanced caching, custom cache implementations

### Server-Sent Events
- [sse.md](references/sse.md) — Async/sync SSE consumption, object mapping requirements

### WebSocket
- [websocket.md](references/websocket.md) — WebSocket connections, message handling, POJO mapping

### Proxies
- [proxies.md](references/proxies.md) — Simple proxy, system properties, ProxySelector with Authenticator

### Upgrade Guide
- [upgrade-guide.md](references/upgrade-guide.md) — 3.x→4.x migration, package renames, Maven coordinate changes, behavior differences
