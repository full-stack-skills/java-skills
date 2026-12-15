## Why

Java 项目已有单个客户端的用法说明。面对复杂分支、跨实例并发、消息重投和下游超时，开发者还需要判断何时引入机制、业务结果如何确认，以及故障后怎样恢复。

## What Changes

- 增加四个可独立加载的中文技能，分别指导 GoF 模式选型、Redis 一致性、MQ 可靠投递和微服务韧性设计。
- 提供业务反例、故障时序与验收方法，在本包插件清单和中英文目录中登记。

## Capabilities

### New Capabilities

- `java-design-guidance` 提供从业务约束推导 Java 实现方案及故障验收方法的技能。

### Modified Capabilities

无。

## Impact

限本包新增技能与目录。沿用现有 Redis、Kafka 技能，不引入运行时组件，不涉及服务配置、数据库或发布。
