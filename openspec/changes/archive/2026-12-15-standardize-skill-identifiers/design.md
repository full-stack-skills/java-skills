## Context

本包单独发布，技能也能独立安装。调用名称需在完整技能集合中唯一。

## Decisions

使用小写短横线分词。语言、框架或领域限定范围，按需加版本和具体职责。只改技能标识，保留命令、包名和配置键。

## Migration Plan

| 原标识 | 新标识 |
|---|---|
| `caffeine-use` | `java-caffeine` |
| `commons-use` | `java-apache-commons` |
| `easy4j-deploy` | `java-easy4j-deploy` |
| `easyexcel-fill-use` | `java-easyexcel-fill` |
| `easyexcel-read-use` | `java-easyexcel-read` |
| `easyexcel-write-use` | `java-easyexcel-write` |
| `guava-use` | `java-guava` |
| `hutool-use` | `java-hutool` |
| `jackson-use` | `java-jackson` |
| `java-component-patterns` | `java-component-development` |
| `java-conventions` | `java-coding-conventions` |
| `junit-mockito-use` | `java-junit-mockito` |
| `kafka-use` | `java-kafka` |
| `license-compliance-triage` | `java-license-compliance-triage` |
| `lombok-use` | `java-lombok` |
| `mapstruct-use` | `java-mapstruct` |
| `maven-multi-branch-license-gate-hardening` | `java-maven-multi-branch-license-gate-hardening` |
| `maven-release-validation` | `java-maven-release-validation` |
| `maven-search` | `java-maven-search` |
| `maven-snapshot-publication-recovery` | `java-maven-snapshot-publication-recovery` |
| `mybatis-plus-generator-use` | `java-mybatis-plus-generator` |
| `mybatis-plus-use` | `java-mybatis-plus` |
| `mybatis-use` | `java-mybatis` |
| `okhttp5-use` | `java-okhttp-5` |
| `redis-consistency-use` | `java-redis-consistency` |
| `redis-redisson-use` | `java-redis-redisson` |
| `sa-token-advanced-use` | `java-sa-token-advanced` |
| `sa-token-api-security-use` | `java-sa-token-api-security` |
| `sa-token-integration-use` | `java-sa-token-integration` |
| `sa-token-micro-use` | `java-sa-token-microservices` |
| `sa-token-oauth2-use` | `java-sa-token-oauth2` |
| `sa-token-sso-use` | `java-sa-token-sso` |
| `sa-token-use` | `java-sa-token` |
| `seata-use` | `java-seata` |
| `spring-boot-starter-patterns` | `java-spring-boot-starter-development` |
| `unirest-java-3-use` | `java-unirest-3` |
| `unirest-java-4-use` | `java-unirest-4` |
| `xxl-job-use` | `java-xxl-job` |

## Risks / Trade-offs

旧名称的显式调用需同步迁移。避免复制目录形成双重触发。若要回退，按上表逆向恢复目录、声明和各调用入口。
