# Design

## Context

现有 43 个目录中，使用类技能混用了模式后缀、组件名和操作名。部分技能名与 Maven artifactId 同名。

## Goals / Non-Goals

统一技能标识与当前发现入口，不修改已安装副本、历史评测或依赖名称，不增加重复的旧名入口。

## Decisions

按具体组件的使用职责分类。Redis 一致性与 Redisson 用法各自保留独立入口，跨产品 MQ 可靠性和微服务韧性仍按设计问题查找。Maven 坐标检索、组件封装和 Starter 开发保留任务名。检查以下迁移表，未列入的名称不变。

| 原技能名 | 新技能名 |
|---|---|
| `caffeine-patterns` | `caffeine-use` |
| `commons-patterns` | `commons-use` |
| `easyexcel-fill` | `easyexcel-fill-use` |
| `easyexcel-read` | `easyexcel-read-use` |
| `easyexcel-write` | `easyexcel-write-use` |
| `guava-patterns` | `guava-use` |
| `hutool-patterns` | `hutool-use` |
| `jackson-patterns` | `jackson-use` |
| `java-redis-consistency` | `redis-consistency-use` |
| `junit-mockito-patterns` | `junit-mockito-use` |
| `kafka-patterns` | `kafka-use` |
| `lombok-patterns` | `lombok-use` |
| `mapstruct-patterns` | `mapstruct-use` |
| `mybatis-patterns` | `mybatis-use` |
| `mybatis-plus-generator` | `mybatis-plus-generator-use` |
| `mybatis-plus-patterns` | `mybatis-plus-use` |
| `okhttp5` | `okhttp5-use` |
| `redis-redisson-patterns` | `redis-redisson-use` |
| `sa-token` | `sa-token-use` |
| `sa-token-advanced` | `sa-token-advanced-use` |
| `sa-token-api-security` | `sa-token-api-security-use` |
| `sa-token-integration` | `sa-token-integration-use` |
| `sa-token-micro` | `sa-token-micro-use` |
| `sa-token-oauth2` | `sa-token-oauth2-use` |
| `sa-token-sso` | `sa-token-sso-use` |
| `seata-patterns` | `seata-use` |
| `unirest-java-3` | `unirest-java-3-use` |
| `unirest-java-4` | `unirest-java-4-use` |
| `xxl-job-patterns` | `xxl-job-use` |

## Risks / Trade-offs

旧名称显式调用需要迁移。按技能引用上下文更新文档，逐文件比对未涉及命名的内容，避免替换真实组件和链接。
