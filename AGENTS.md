# java-skills 技能维护指南

## 1. 职责与边界

本库维护 Java 开发、组件集成、设计规范和 Maven 交付。编码规范用 `coding-conventions`，组件和 Starter 封装用 `development`，设计模式用 `design-patterns`，可靠性用 `reliability`，具体操作用 `read`、`write`、`fill` 等。区分 Java 集成和独立 Spring、DDD4J 技能。依赖、API、JDK 与示例按目标模块核实。

## 2. 技能命名

- 统一采用小写 ASCII 字母、数字和单个短横线，长度为 1–64 个字符。首尾用字母或数字，禁止连续短横线、宿主前缀和重复的技术前缀。
- 按语言、框架、产品或领域确定一个范围，再写技术或任务。仅在版本影响选用时单独分词，产品固有数字保留。组件用法省略 `-use`，能力用具体动作或职责表达，`patterns` 只用于模式。
- 全部使用 `java-<技术或任务>[-<主版本>][-<职责>]`。通用组件用 `java-apache-commons`，专项用 `java-redis-consistency`，版本用 `java-okhttp-5`、`java-unirest-4`。Easy4j、MyBatis-Plus、OAuth2 等保留产品或协议固有分词。
- 本库示例为 `java-coding-conventions`、`java-component-development`、`java-mq-reliability`。

## 3. 目录与事实来源

以 `skills/<name>/SKILL.md` 为入口，目录名与 YAML 的 `name` 完全一致。根目录 `README.md` 与 `README.zh-CN.md` 描述对外用法。公开入口变更沿用 `openspec/`，先查现有规格和在途变更。

## 4. 内容与引用

- `description` 用一行说明适用任务和触发条件。通常 50–150 字，说明任务和技术边界，尤其要区分业务设计与客户端操作。入口少于 500 行，更严格的库内要求优先。长资料、示例和脚本分别放在本技能的 `references/`、`examples/`、`scripts/`。保留来源和许可。
- 技能应能单独安装。内部资源可用相对路径，跨技能禁止引用兄弟目录。挂载脚本按 `/mnt/skills/user/<name>/scripts/` 引用。需要交给本库其他技能时，写出真实标识和对应安装命令，例如 `npx skills add full-stack-skills/java-skills --skill java-coding-conventions`。

## 5. 新增、改名与兼容

- 先对照本库及同一集合的技能名和触发场景，避免同名或重复职责。改名记录旧名到新名的映射，移动原目录并修改声明。
- 同步 `.claude-plugin/plugin.json` 中的技能路径，并更新现有索引、`agents/openai.yaml` 的显式调用、示例、脚本路径、测试及跨库引用。保留真实依赖名、命令、配置键、上游链接和历史归档。

## 6. 验证与交付

在库根目录运行 `python3 scripts/lint_skills.py` 与 `python3 scripts/check_discovery.py`。核对名称唯一性、目录与声明、登记范围和引用，再验证受影响的示例。交付时列出名称变化、已做的验证和需下游迁移的调用。安装、提交与发布按授权执行。
