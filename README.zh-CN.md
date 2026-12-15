<div align="center">

# java-skills

**Java development best practices and coding conventions**

[![GitHub](https://img.shields.io/badge/github-full--stack--skills%2Fjava-skills-green.svg)](https://github.com/full-stack-skills/java-skills)
[![License](https://img.shields.io/badge/license-Apache%202.0-blue.svg)](LICENSE)
[![Agent Skills](https://img.shields.io/badge/Agent%20Skills-兼容-purple.svg)](https://agentskills.io)

[English](./README.md) | 简体中文

[简介](#-简介) ·
[安装](#-安装) ·
[技能列表](#-技能列表) ·
[支持的智能体](#-支持的智能体) ·
[生态](#-生态)

</div>

---

## 📖 简介

**Java 技能** 是一组 AI 编码智能体技能，属于 [Full Stack Skills](https://github.com/partme-ai/full-stack-skills) 生态，由 [PartMe.AI](https://github.com/partme-ai) 维护。

[技能目录](./skills/) 包含 **43 个技能**，均已登记到[插件清单](./.claude-plugin/plugin.json)。智能体通过各技能的 `SKILL.md` 按需加载。

## 📦 安装

```bash
npx skills add full-stack-skills/java-skills
```

或按需安装特定技能：

```bash
npx skills add full-stack-skills/java-skills --skill <skill-name>
```

## 🎯 技能列表

技能统一以 `java-` 开头，按技术或任务命名。版本单独分词，如 `java-unirest-4`。专项能力放在末尾，如 `java-easyexcel-read`。请同步更新按名称安装和调用的脚本。

| 技能 | 描述 |
|------|------|
| [`java-code-comments`](./skills/java-code-comments/SKILL.md) | Java 代码注释规范与最佳实践 |
| [`java-coding-conventions`](./skills/java-coding-conventions/SKILL.md) | 统一 Java 项目编码规范与注释规范（SLF4J+Lombok 日志、Bean Lombok 注解选择、判空 Objects/Optional、工具类优先级 Spring→Apache Commons→Hutool→Guava、复杂... |
| [`java-component-development`](./skills/java-component-development/SKILL.md) | 独立 Java 组件与 SDK 的 POM、分支和多 JDK 发布规范。 |
| [`java-spring-boot-starter-development`](./skills/java-spring-boot-starter-development/SKILL.md) | Spring Boot Starter 开发、POM 结构和版本兼容规范。 |
| [`java-development-manual`](./skills/java-development-manual/SKILL.md) | Java 开发手册与指南 |
| [`java-design-patterns`](./skills/java-design-patterns/SKILL.md) | 对照 23 种 GoF 模式的适用条件与反例，判断何时保留简单实现，如何验证重构。 |
| [`java-redis-consistency`](./skills/java-redis-consistency/SKILL.md) | 设计多租户 Key、缓存失效与分布式锁，处理旧值回填和租约过期后的并发写入。 |
| [`java-mq-reliability`](./skills/java-mq-reliability/SKILL.md) | 比较 Kafka、RabbitMQ、RocketMQ 和 Redis Streams，设计投递确认、消费幂等与失败恢复。 |
| [`java-microservice-resilience`](./skills/java-microservice-resilience/SKILL.md) | 按容量和时限设计限流、超时、隔离、重试、熔断、降级与恢复验证。 |
| [`java-unirest-3`](./skills/java-unirest-3/SKILL.md) | Unirest 3.x HTTP 客户端，基于 Apache HttpClient，支持 Java 8+，内置 GSON，支持每请求代理、Mock 测试、缓存和连接池调优 |
| [`java-unirest-4`](./skills/java-unirest-4/SKILL.md) | Unirest 4.x HTTP 客户端，基于 java.net.http，支持 Java 11+，SSE、WebSocket、HTTP/2、ProxySelector、Mock 测试、缓存和模块化 JSON 支持 |
| [`java-okhttp-5`](./skills/java-okhttp-5/SKILL.md) | OkHttp 5.x HTTP 客户端，支持 Java/JVM 8+ 和 Android 5+，HTTP/2、透明 GZIP、Fast Fallback、MockWebServer、GraalVM Native Image 支持 |
| [`java-sa-token`](./skills/java-sa-token/SKILL.md) | Sa-Token 核心权限认证框架 — 登录认证、权限/角色认证、注解鉴权、路由拦截鉴权、Session 会话管理、框架配置、前后端分离 |
| [`java-sa-token-advanced`](./skills/java-sa-token-advanced/SKILL.md) | Sa-Token 高级安全特性 — 二级认证、账号封禁(全/分类/阶梯)、身份切换、多账号体系(StpUserUtil/StpKit)、全局侦听器与过滤器、密码加密、Http Basic/Digest |
| [`java-sa-token-sso`](./skills/java-sa-token-sso/SKILL.md) | Sa-Token SSO 单点登录 — 三种模式(同域Cookie/跨域重定向/跨域Http ticket)、Server 搭建、Client 接入、单点注销、前后端分离 H5 方案 |
| [`java-sa-token-oauth2`](./skills/java-sa-token-oauth2/SKILL.md) | Sa-Token OAuth2.0 服务端 — 四种授权模式(授权码/隐式/密码/客户端凭证)、Scope 权限控制、OIDC、自定义 grant_type |
| [`java-sa-token-microservices`](./skills/java-sa-token-microservices/SKILL.md) | Sa-Token 微服务鉴权 — Same-Token 内部服务隔离、SpringCloud Gateway 统一鉴权、Feign/Dubbo/gRPC 鉴权、分布式 Session |
| [`java-sa-token-api-security`](./skills/java-sa-token-api-security/SKILL.md) | Sa-Token API 安全 — API 参数签名(防篡改防重放)、API Key 部分授权管理、临时 Token 短效链接 |
| [`java-sa-token-integration`](./skills/java-sa-token-integration/SKILL.md) | Sa-Token 集成扩展 — JWT 三种模式(Simple/Mixin/Stateless)、Redis 持久化、Alone-Redis 缓存隔离、AOP 注解鉴权、Quick-Login 快速登录、模板引擎集成 |
| [`java-guava`](./skills/java-guava/SKILL.md) | 使用 Guava 集合、前置条件检查与缓存 API。 |
| [`java-hutool`](./skills/java-hutool/SKILL.md) | 使用 Hutool 处理字符串、日期、文件和 HTTP 请求。 |
| [`java-lombok`](./skills/java-lombok/SKILL.md) | 选择 Lombok 构造器、建造者和值对象注解。 |
| [`java-mapstruct`](./skills/java-mapstruct/SKILL.md) | 使用 MapStruct 处理对象转换、嵌套映射和自定义映射。 |
| [`java-junit-mockito`](./skills/java-junit-mockito/SKILL.md) | 使用 JUnit 5 和 Mockito 编写隔离的单元测试。 |
| [`java-jackson`](./skills/java-jackson/SKILL.md) | 使用 Jackson 处理 JSON 映射、日期、泛型与空值。 |
| [`java-mybatis`](./skills/java-mybatis/SKILL.md) | 使用 MyBatis 编写 XML、动态 SQL 和结果映射。 |
| [`java-mybatis-plus`](./skills/java-mybatis-plus/SKILL.md) | 使用 MyBatis-Plus 条件构造器、分页、乐观锁与逻辑删除。 |
| [`java-mybatis-plus-generator`](./skills/java-mybatis-plus-generator/SKILL.md) | 使用 MyBatis-Plus Generator 按表结构生成 Java 或 Kotlin 代码。 |
| [`java-redis-redisson`](./skills/java-redis-redisson/SKILL.md) | 使用 Redis 与 Redisson 的缓存、序列化和锁 API。 |
| [`java-kafka`](./skills/java-kafka/SKILL.md) | 使用 Kafka 生产者、消费者、分区位点和死信主题。 |
| [`java-easyexcel-fill`](./skills/java-easyexcel-fill/SKILL.md) | Alibaba EasyExcel 4.x 模板填充 — 简单对象 / 列表 / 复杂 / 横向多列组合填充、Spring Boot 集成、模板设计规范、转义字符、03/07 版差异 |
| [`java-easyexcel-write`](./skills/java-easyexcel-write/SKILL.md) | Alibaba EasyExcel 4.x 程序化生成 Excel — 3 种最简写入 API、复杂多级表头、`@ExcelProperty` / `@ExcelIgnore` / `@DateTimeFormat` / `@NumberFormat` 注解、include/exclude 选择列、`@ColumnWidth` / `@ContentRowHeight` 样式注解、`@HeadStyle` / `@ContentStyle` 自定义样式、合并单元格、图片导出、超链接/批注/公式/富文本、动态表头、自动列宽、自定义 `WriteHandler`、分页分批写入、Web `OutputStream` 直接下载、03/07 版兼容 |
| [`java-easyexcel-read`](./skills/java-easyexcel-read/SKILL.md) | Alibaba EasyExcel 4.x Excel 数据读取 — 监听器模式(`ReadListener` / `AnalysisEventListener` / `PageReadListener`)、同步 `doReadSync`、多 Sheet 读取、`@ExcelProperty(index/name)` 匹配、多行表头(`headRowNumber`)、日期/数字/自定义转换器、监听器异常处理(`onException` + `ExcelDataConvertException`)、额外信息读取(批注/超链接/合并, `extraRead` + `CellExtra`)、公式和单元格类型(`CellData<T>`)、不创建对象的读(`ReadListener<Map<Integer,String>>`)、Web 上传读取(`MultipartFile`→`InputStream`) |
| [`java-xxl-job`](./skills/java-xxl-job/SKILL.md) | 使用 XXL-JOB 配置任务、调度和编程式管理。 |
| [`java-seata`](./skills/java-seata/SKILL.md) | 选择并使用 Seata 分布式事务模式。 |
| [`java-caffeine`](./skills/java-caffeine/SKILL.md) | 使用 Caffeine 实现本地缓存、过期、刷新和淘汰。 |
| [`java-apache-commons`](./skills/java-apache-commons/SKILL.md) | 使用 Apache Commons 处理字符串、文件和集合。 |
| [`java-maven-search`](./skills/java-maven-search/SKILL.md) | 查询 Maven 坐标、版本、元数据和依赖树。 |
| [`java-easy4j-deploy`](./skills/java-easy4j-deploy/SKILL.md) | Easy4j 组件的多分支 Maven 发布流程。 |
| [`java-maven-release-validation`](./skills/java-maven-release-validation/SKILL.md) | 多分支 Maven 发布全链路验证，覆盖分支级 JDK/Maven 契约、Git 多远端同步、私有仓库串行发布和隔离空缓存下游消费验证 |
| [`java-maven-snapshot-publication-recovery`](./skills/java-maven-snapshot-publication-recovery/SKILL.md) | Maven SNAPSHOT 发布图不完整时的证据驱动恢复，覆盖隔离空缓存诊断、最小缺失制品回填、Maven 3 分阶段兜底上传与远端消费闭合 |
| [`java-maven-multi-branch-license-gate-hardening`](./skills/java-maven-multi-branch-license-gate-hardening/SKILL.md) | Maven 多分支许可证门禁加固与审计，覆盖精确版本证据、SBOM 重新生成、完整 Reactor 验证、Git SHA 对账与 CI 最终闭合 |
| [`java-license-compliance-triage`](./skills/java-license-compliance-triage/SKILL.md) | 基于证据的依赖许可证分诊，压降扫描误报、解析多许可证表达式、将结论绑定精确版本，并区分附带义务与真实阻断 |

## 🤖 支持的智能体

适用于 [Claude Code](https://code.claude.com)、[Codex](https://developers.openai.com/codex)、[Cursor](https://cursor.com)、[OpenCode](https://opencode.ai)、[Gemini CLI](https://geminicli.com)、[GitHub Copilot](https://github.com/features/copilot)、[Windsurf](https://codeium.com/windsurf) 及 [70+ 其他平台](https://agentskills.io/clients)。

### Claude Code 安装

**方式一：npx skills CLI（推荐）**

```bash
npx skills add full-stack-skills/java-skills
```

**方式二：手动安装**

```bash
git clone https://github.com/full-stack-skills/java-skills.git
cp -r java-skills/skills/* .claude/skills/
```

更多详情请参阅 [Claude Code 技能指南](https://code.claude.com/docs/en/skills) 和 [Agent Skills 规范](https://agentskills.io/)。

## 🌐 生态

| 资源 | 链接 |
|------|------|
| **Full Stack Skills** | [github.com/partme-ai/full-stack-skills](https://github.com/partme-ai/full-stack-skills) |
| **全部技能组** | [github.com/full-stack-skills](https://github.com/full-stack-skills) |
| **Agent Skills 规范** | [agentskills.io](https://agentskills.io) |
| **Skills CLI** | [github.com/vercel-labs/skills](https://github.com/vercel-labs/skills) |

## 📄 许可证

Apache 2.0 — 详见 [LICENSE](LICENSE)。

第三方组件归属声明：详见 [THIRD-PARTY-NOTICES.md](THIRD-PARTY-NOTICES.md)。
