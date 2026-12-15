## Why

在多个开发库中按名字安装或调用技能时，需要从名称看出技术范围和任务，避免同名入口。

## What Changes

- **BREAKING** 按本库的命名规则迁移 38 个标识，在 AGENTS.md 说明适用范围和维护流程。
- 同步目录、声明、插件登记、双语索引和实际调用，保留组件名称、依赖、上游链接与许可。

## Capabilities

### Modified Capabilities

- `java-skill-naming` 约束技能标识与发现入口。

## Impact

显式调用、安装命令以及下游登记需要使用新标识。已发布版本和已安装副本保持原状。
