## MODIFIED Requirements

### Requirement: 组件使用技能命名
本库技能 MUST 以 `java-` 起始，按技术或任务、必要版本和具体职责用小写短横线分词。组件使用省略通用 `-use`，保留库名内部数字，开发、规范、模式和可靠性分别说明职责。

#### Scenario: 专项用法和工程职责
- **WHEN** 查找组件、互不兼容的版本或专项能力
- **THEN** 可按 `java-apache-commons`、`java-unirest-4`、`java-redis-consistency` 或 `java-component-development` 等名称定位对应技能。
