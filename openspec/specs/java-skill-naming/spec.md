# java-skill-naming Specification

## Purpose

开发者可按技术范围和任务名称定位 java-skills 中的技能，例如 `java-caffeine`。目录、安装参数、插件清单和调用示例使用同一标识，保留所用技术本身的依赖名与配置键。

## Requirements

### Requirement: 组件使用技能命名
本库技能 MUST 以 `java-` 起始，按技术或任务、必要版本和具体职责用小写短横线分词。组件使用省略通用 `-use`，保留库名内部数字，开发、规范、模式和可靠性分别说明职责。

#### Scenario: 专项用法和工程职责
- **WHEN** 查找组件、互不兼容的版本或专项能力
- **THEN** 可按 `java-apache-commons`、`java-unirest-4`、`java-redis-consistency` 或 `java-component-development` 等名称定位对应技能。

### Requirement: 名称一致性
目录、技能声明、已有展示配置的调用名、插件清单与双语目录 MUST 指向同一有效标识。

#### Scenario: 从目录或技能跳转
- **WHEN** 选择任一登记项或按技能名称跳转
- **THEN** 能找到唯一的技能入口，且文档中的依赖坐标、配置键和上游链接保持原义。
