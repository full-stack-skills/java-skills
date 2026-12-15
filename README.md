<div align="center">

# java-skills

**Java development best practices and coding conventions**

[![GitHub](https://img.shields.io/badge/github-full--stack--skills%2Fjava-skills-green.svg)](https://github.com/full-stack-skills/java-skills)
[![License](https://img.shields.io/badge/license-Apache%202.0-blue.svg)](LICENSE)
[![Agent Skills](https://img.shields.io/badge/Agent%20Skills-Compatible-purple.svg)](https://agentskills.io)

English | [简体中文](./README.zh-CN.md)

[Introduction](#-introduction) ·
[Install](#-install) ·
[Skills](#-skills) ·
[Supported Agents](#-supported-agents) ·
[Ecosystem](#-ecosystem)

</div>

---

## 📖 Introduction

**Java Skills** is a curated collection of Agent Skills for AI coding agents, part of the [Full Stack Skills](https://github.com/partme-ai/full-stack-skills) ecosystem maintained by [PartMe.AI](https://github.com/partme-ai).

The [skills directory](./skills/) contains **43 skills**. All are listed in the [plugin manifest](./.claude-plugin/plugin.json). Agents load each skill through its own `SKILL.md`.

## 📦 Install

```bash
npx skills add full-stack-skills/java-skills
```

Or install specific skills:

```bash
npx skills add full-stack-skills/java-skills --skill <skill-name>
```

## 🎯 Skills

Skill names start with `java-` and identify the technology or task. Separate version numbers as in `java-unirest-4`, and put specific operations last as in `java-easyexcel-read`. Update saved invocations and install commands accordingly.

| Skill | Description |
|-------|-------------|
| [`java-code-comments`](./skills/java-code-comments/SKILL.md) | Java code commenting conventions and best practices |
| [`java-coding-conventions`](./skills/java-coding-conventions/SKILL.md) | 统一 Java 项目编码规范与注释规范（SLF4J+Lombok 日志、Bean Lombok 注解选择、判空 Objects/Optional、工具类优先级 Spring→Apache Commons→Hutool→Guava、复杂... |
| [`java-component-development`](./skills/java-component-development/SKILL.md) | Develop standalone Java components and SDKs with Maven and multi-JDK release conventions. |
| [`java-spring-boot-starter-development`](./skills/java-spring-boot-starter-development/SKILL.md) | Develop Spring Boot starters with compatible version lines and Maven project conventions. |
| [`java-development-manual`](./skills/java-development-manual/SKILL.md) | Java development manual and guidelines |
| [`java-design-patterns`](./skills/java-design-patterns/SKILL.md) | Choose among 23 GoF patterns or keep a direct implementation, with Java examples and refactoring checks. |
| [`java-redis-consistency`](./skills/java-redis-consistency/SKILL.md) | Plan cache keys and invalidation, protect concurrent writes and handle stale fills or expired leases. |
| [`java-mq-reliability`](./skills/java-mq-reliability/SKILL.md) | Choose a broker and trace publish results, consumer acknowledgements, idempotency and recovery across four messaging systems. |
| [`java-microservice-resilience`](./skills/java-microservice-resilience/SKILL.md) | Size rate limits, timeouts, retries and bulkheads, then verify circuit breaking, fallback and recovery. |
| [`java-unirest-3`](./skills/java-unirest-3/SKILL.md) | Unirest 3.x HTTP client for Java 8+ with Apache HttpClient, built-in GSON, per-request proxy, mocking, caching, and connection pool tuning |
| [`java-unirest-4`](./skills/java-unirest-4/SKILL.md) | Unirest 4.x HTTP client for Java 11+ with java.net.http, SSE, WebSocket, HTTP/2, ProxySelector, mocking, caching, and modular JSON support |
| [`java-okhttp-5`](./skills/java-okhttp-5/SKILL.md) | OkHttp 5.x HTTP client for Java/JVM 8+ and Android 5+ with HTTP/2, transparent GZIP, Fast Fallback, MockWebServer, and GraalVM Native Image support |
| [`java-sa-token`](./skills/java-sa-token/SKILL.md) | Sa-Token core authentication framework — login, permission/role auth, annotation auth, route interceptor, session management, token configuration, front-back separation |
| [`java-sa-token-advanced`](./skills/java-sa-token-advanced/SKILL.md) | Sa-Token advanced security — secondary auth (2FA), account banning (full/category/tiered), identity switching, multi-account systems, global listener & filter, password encryption, HTTP Basic/Digest |
| [`java-sa-token-sso`](./skills/java-sa-token-sso/SKILL.md) | Sa-Token SSO single sign-on — 3 modes (same-domain cookie, cross-domain redirect, cross-domain HTTP ticket), SSO-Server setup, SSO-Client integration, single logout |
| [`java-sa-token-oauth2`](./skills/java-sa-token-oauth2/SKILL.md) | Sa-Token OAuth2.0 server — 4 grant types (authorization code, implicit, password, client credentials), Scope control, OIDC support, custom grant_type |
| [`java-sa-token-microservices`](./skills/java-sa-token-microservices/SKILL.md) | Sa-Token microservice auth — Same-Token inter-service isolation, SpringCloud Gateway unified auth, Feign/Dubbo/gRPC RPC auth, distributed session |
| [`java-sa-token-api-security`](./skills/java-sa-token-api-security/SKILL.md) | Sa-Token API security — API parameter signing (anti-tamper/anti-replay), API Key managed partial authorization, temporary token (short-lived links) |
| [`java-sa-token-integration`](./skills/java-sa-token-integration/SKILL.md) | Sa-Token integration extensions — JWT (Simple/Mixin/Stateless), Redis persistence, Alone-Redis isolation, AOP annotation auth, Quick-Login, template engine integration |
| [`java-guava`](./skills/java-guava/SKILL.md) | Use Guava collections, preconditions and caching APIs. |
| [`java-hutool`](./skills/java-hutool/SKILL.md) | Choose and use Hutool utilities for strings, dates, files and HTTP. |
| [`java-lombok`](./skills/java-lombok/SKILL.md) | Choose Lombok annotations for constructors, builders and value objects. |
| [`java-mapstruct`](./skills/java-mapstruct/SKILL.md) | Use MapStruct for typed, nested and custom mappings. |
| [`java-junit-mockito`](./skills/java-junit-mockito/SKILL.md) | Write isolated Java tests with JUnit 5 and Mockito. |
| [`java-jackson`](./skills/java-jackson/SKILL.md) | Configure Jackson JSON mapping, dates, generics and null handling. |
| [`java-mybatis`](./skills/java-mybatis/SKILL.md) | Use MyBatis XML, dynamic SQL and result mappings. |
| [`java-mybatis-plus`](./skills/java-mybatis-plus/SKILL.md) | Use MyBatis-Plus wrappers, pagination, optimistic locking and logical deletion. |
| [`java-mybatis-plus-generator`](./skills/java-mybatis-plus-generator/SKILL.md) | Generate Java or Kotlin code from database tables with MyBatis-Plus Generator. |
| [`java-redis-redisson`](./skills/java-redis-redisson/SKILL.md) | Use Redis and Redisson APIs for caching, serialization and locking. |
| [`java-kafka`](./skills/java-kafka/SKILL.md) | Use Kafka producers and consumers, partition offsets and dead-letter topics. |
| [`java-easyexcel-fill`](./skills/java-easyexcel-fill/SKILL.md) | Alibaba EasyExcel 4.x template filling — simple object / list / complex / horizontal multi-column composite filling, Spring Boot integration, template design specs, escape chars, 03/07 version differences |
| [`java-easyexcel-write`](./skills/java-easyexcel-write/SKILL.md) | Alibaba EasyExcel 4.x programmatic Excel generation — 3 minimal-write APIs, complex multi-row headers, `@ExcelProperty`/`@ExcelIgnore`/`@DateTimeFormat`/`@NumberFormat` annotations, include/exclude columns, `@ColumnWidth`/`@ContentRowHeight` style annotations, `@HeadStyle`/`@ContentStyle` custom styles, merged cells, image export, hyperlinks/comments/formulas/rich-text, dynamic headers, auto column width, custom `WriteHandler`s, paged batch write, Web `OutputStream` direct download, 03/07 version compatibility |
| [`java-easyexcel-read`](./skills/java-easyexcel-read/SKILL.md) | Alibaba EasyExcel 4.x Excel data reading — listener pattern (`ReadListener` / `AnalysisEventListener` / `PageReadListener`), synchronous `doReadSync`, multi-Sheet reading, `@ExcelProperty(index/name)` matching, multi-row headers (`headRowNumber`), date/number/custom converters, listener exception handling (`onException` + `ExcelDataConvertException`), extra info reading (comment/hyperlink/merge via `extraRead` + `CellExtra`), formula and cell type (`CellData<T>`), model-less reading (`ReadListener<Map<Integer,String>>`), Web upload reading (`MultipartFile`→`InputStream`) |
| [`java-xxl-job`](./skills/java-xxl-job/SKILL.md) | Configure XXL-JOB tasks, scheduling and programmatic management. |
| [`java-seata`](./skills/java-seata/SKILL.md) | Choose and use Seata distributed transaction modes. |
| [`java-caffeine`](./skills/java-caffeine/SKILL.md) | Use Caffeine for local caching, expiration, refresh and eviction. |
| [`java-apache-commons`](./skills/java-apache-commons/SKILL.md) | Use Apache Commons for strings, I/O and collections. |
| [`java-maven-search`](./skills/java-maven-search/SKILL.md) | Find Maven coordinates, versions, metadata and dependency trees. |
| [`java-easy4j-deploy`](./skills/java-easy4j-deploy/SKILL.md) | Publish Easy4j components across supported Maven release branches. |
| [`java-maven-release-validation`](./skills/java-maven-release-validation/SKILL.md) | End-to-end multi-branch Maven release validation covering branch-specific JDK/Maven contracts, Git remote synchronization, sequential private-repository publishing, and isolated clean-cache downstream consumption |
| [`java-maven-snapshot-publication-recovery`](./skills/java-maven-snapshot-publication-recovery/SKILL.md) | Evidence-driven recovery for incomplete Maven SNAPSHOT publication graphs, including isolated fresh-cache diagnosis, minimal missing-artifact backfill, staged Maven 3 fallback, and remote consumer closure |
| [`java-maven-multi-branch-license-gate-hardening`](./skills/java-maven-multi-branch-license-gate-hardening/SKILL.md) | Multi-branch Maven license-gate hardening and audit workflow for version-bound evidence, SBOM regeneration, full Reactor verification, Git SHA reconciliation, and final CI completion |
| [`java-license-compliance-triage`](./skills/java-license-compliance-triage/SKILL.md) | Evidence-backed dependency-license review that reduces scanner false positives, resolves multi-license expressions, binds decisions to exact versions, and separates conditional obligations from real blockers |

## 🤖 Supported Agents

Works with [Claude Code](https://code.claude.com), [Codex](https://developers.openai.com/codex), [Cursor](https://cursor.com), [OpenCode](https://opencode.ai), [Gemini CLI](https://geminicli.com), [GitHub Copilot](https://github.com/features/copilot), [Windsurf](https://codeium.com/windsurf), and [70+ others](https://agentskills.io/clients).

### Claude Code Installation

**Option 1: npx skills CLI (Recommended)**

```bash
npx skills add full-stack-skills/java-skills
```

**Option 2: Manual Installation**

```bash
git clone https://github.com/full-stack-skills/java-skills.git
cp -r java-skills/skills/* .claude/skills/
```

For more details, see the [Claude Code Skills Guide](https://code.claude.com/docs/en/skills) and [Agent Skills Spec](https://agentskills.io/).

## 🌐 Ecosystem

| Resource | Link |
|----------|------|
| **Full Stack Skills** | [github.com/partme-ai/full-stack-skills](https://github.com/partme-ai/full-stack-skills) |
| **All Skill Groups** | [github.com/full-stack-skills](https://github.com/full-stack-skills) |
| **Agent Skills Spec** | [agentskills.io](https://agentskills.io) |
| **Skills CLI** | [github.com/vercel-labs/skills](https://github.com/vercel-labs/skills) |

## 📄 License

Apache 2.0 — see [LICENSE](LICENSE).

Third-party attribution notices: see [THIRD-PARTY-NOTICES.md](THIRD-PARTY-NOTICES.md).
