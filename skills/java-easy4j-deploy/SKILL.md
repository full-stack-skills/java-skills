---
name: java-easy4j-deploy
license: Apache-2.0
description: 在 io.github.easy4j 组织的 SDK 或 Spring Boot Starter 跨维护线发布时核对分支、版本矩阵、依赖和 Maven 门禁。推送与发布分别按授权执行。
---

# java-easy4j-deploy

easy4j 组织的「单源码、三 JDK 线、月度日期版本」发布体系。

## 1. 分支模型（铁律）

### 1.1 SDK 仓库（feature/X.0.x，3 分支）

| 分支 | JDK | 定位 |
|------|-----|------|
| `feature/1.0.x` | 8 | 老项目兼容线 |
| `feature/2.0.x` | 17 | 主线 |
| `feature/3.0.x` | 21 | 新特性线 |

**源码一致性铁律**：三分支的源码、测试、README 逐字节一致；唯一允许的差异是 `pom.xml`（JDK 版本 + 依赖版本）。`.gitignore`、`maven-wrapper.properties` 等工具文件允许漂移。

**同步方法**：在源分支 commit 后，用 `git checkout <source> -- src/ README.md`（不含 pom.xml）到目标分支，再手工校正 pom 中分支特有版本（java.version、okhttp3/jackson 等依赖版本、artifact 自身版本号）。

### 1.2 Starter 仓库（xxx-spring-boot-starter，10 分支）

分支对应 Spring Boot 版本线：`2.3.x、2.7.x、3.0.x、3.1.x、3.2.x、3.3.x、3.4.x、3.5.x、4.0.x、4.1.x`（分支名以仓库实际为准——openclaw-spring-boot-starter 为裸版本号分支；若仓库带 `feature/` 前缀则相应调整。执行前先 `git branch --list` 枚举确认）。Starter 源码在各分支间保持一致，pom 差异 = Spring Boot parent 版本 + JDK + 依赖的 SDK 线版本。

## 2. 版本号规范

- 格式：`{major}.0.x.{yyyyMMdd}`（正式版），加 `-SNAPSHOT` 后缀为开发版
- 日期后缀按月推进：发布 `20260630` → 分支立即升 `20260730-SNAPSHOT`（+1 个月，取月末）
- Tag 名 = 正式版本号（如 `2.0.x.20260630`），打在 release commit 上

- [SDK 三条版本线发布步骤](references/usage-sdk.md)

- [Starter 各版本线发布步骤](references/usage-starter.md)

## 5. 依赖管理规范

### 5.1 Jackson BOM 规则（发布规则第 4 条）

三分支的 Jackson 版本控制方式（**依赖 Jackson 的仓库必守**）：

1. properties 中定义 `jackson-bom.version`
2. dependencyManagement 中依赖（import）对应 BOM
3. dependencies 中直接使用对应组件（**不带 version**）

| 分支 | properties | dependencyManagement import |
|------|-----------|---------------------------|
| 1.0.x | `jackson-bom.version=2.18.9` | `com.fasterxml.jackson:jackson-bom:${jackson-bom.version}` |
| 2.0.x | `jackson-bom.version=2.22.1` | `com.fasterxml.jackson:jackson-bom:${jackson-bom.version}` |
| 3.0.x | `jackson-bom.version=3.2.1` | `tools.jackson:jackson-bom:${jackson-bom.version}`（groupId 已换！） |

### 5.2 JDK 依赖天花板

| 组件 | JDK 8 上限 | 原因 |
|------|-----------|------|
| jackson | 2.18.9 | 2.19+ 要求 JDK 11+ |
| okhttp | 4.12.0 | 5.x 要求 JDK 11+ |
| junit-jupiter | 5.11.4 | 6.x 要求 JDK 17+ |
| commons-exec / slf4j / lombok | 1.6.0 / 2.0.18 / 1.18.46 | 全线通用 |

升级原则：**在对应 JDK 允许的范围内升到最高无 CVE 版本**。完整矩阵、Jackson 3.x 迁移 API 对照表见 [references/dependency-matrix.md](references/dependency-matrix.md)。

### 5.3 自家组件对齐

组织内组件（如 okhttp3-extension）按同样规则发三线版本 `1.0.x / 2.0.x / 3.0.x.{日期}`，与 SDK 分支一一对应。被依赖方必须**先发正式版**——Maven Central 拒绝任何 SNAPSHOT 传递依赖。

## 6. 发布前门禁

1. **CVE 扫描**：`scripts/cve-scan.sh <分支> <仓库路径>`（OSV API，扫 pom 全部依赖；SDK × 3 分支，starter × 10 分支）。发现 CVE 在 JDK 天花板内升级修复后重扫
2. **测试**：三分支测试全绿。surefire 被 jacoco 的 `${argLine}` 卡死时加 `-DargLine=""`；pom 硬编码 `skipTests=false` 时用 `-Dmaven.test.skip=true`（`-DskipTests` 无效）
3. **分支一致性**：`git diff feature/2.0.x feature/{1,3}.0.x --stat` 应只剩 pom.xml

## 7. 坐标规范

| 项目 | 值 |
|------|-----|
| groupId | `io.github.easy4j` |
| Java 包 | `io.github.easy4j.*`（与 groupId 对齐） |
| 仓库 URL | `github.com/easy-4-java/{artifactId}` |
| developer | 保留 `hiwepy / hiwepy@gmail.com`（个人身份不随组织迁移） |

## 8. 排障速查

| 症状 | 处理 |
|------|------|
| 阿里云 deploy 409 | release 仓库有残留版本，需控制台手动删该版本目录（API 不支持 DELETE） |
| Central 报 "Dependencies to SNAPSHOT versions not allowed" | 传递依赖含 SNAPSHOT，先发依赖正式版或解耦该依赖 |
| nexus-staging 连 oss.sonatype.org 404 | 已废弃，release profile 换 `central-publishing-maven-plugin` |
| BOM import 后报 `version is missing` | dm 中残留无版本 jackson 条目会**遮蔽** BOM——把 dm 中纯版本管理的 jackson 条目**整体删除**（不能只删 version 行），dependencies 无版本引用由 BOM 供版 |
| fork VM `${argLine}` 崩溃 | 加 `-DargLine=""` |
| JDK 编译报 "不支持发行版本" | pom 被其他分支污染，`git checkout origin/<branch> -- pom.xml` 恢复后重改版本 |
| JDK 8 找不到 `Map.of` | JDK 9+ API，改 `HashMap` 手工 put |
| 阿里云镜像缺新版 jackson 模块 | 3 个模块（databind/core/annotations）都要验证存在；annotations 版本号常无 patch（如 `2.22` 非 `2.22.1`），用 BOM 可免手工对齐 |

完整案例见 [references/troubleshooting.md](references/troubleshooting.md)。

## 9. 附带脚本

| 脚本 | 适用仓库 | 用途 |
|------|---------|------|
| `scripts/cve-scan.sh <分支> [仓库路径]` | 通用 | 扫 pom 全依赖的 OSV CVE（含 jackson 双坐标防漏报） |
| `scripts/release-sdk.sh <feature/X.0.x> <发布日期> <下月日期> [仓库路径]` | SDK（3 分支） | 去 SNAPSHOT → deploy → tag → bump → push；JDK 按分支白名单固定 |
| `scripts/release-starter.sh <X.Y.x> <发布日期> <下月日期> [仓库路径]` | Starter（10 分支） | 多一步依赖转正式版；JDK 自动推断 max(自身版本, 依赖线) |

两个 release 脚本均带：分支白名单（拒绝未知分支）、仓库类型守卫（SDK/starter 互斥，防混跑）、`DRY_RUN=1` 演练模式、`EASY4J_JDK_HOME` 覆盖。

发布是不可逆对外操作：执行 `release.sh` 或 Central deploy 前**必须获得用户明确确认**。
