## Why

同类组件技能使用不同后缀，目录、安装命令和插件清单难以对应。

## What Changes

- **BREAKING** 将组件使用类技能统一命名为 `<组件>[-<版本或用途>]-use`。保留规范、设计和工程任务类技能的名称。
- 同步技能声明、调用入口、交叉引用、插件登记与双语目录。保留真实组件坐标和示例语义。

## Capabilities

### New Capabilities

- `java-skill-naming` 规定 Java 技能的名称和发现入口。

### Modified Capabilities

无。

## Impact

显式调用和按名称安装的消费者需切换到新名称。仓库外已安装副本和发布版本不在本次迁移范围内。
