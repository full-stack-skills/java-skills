# Starter 各版本线发布步骤

## 4. Starter 发布流程（xxx-spring-boot-starter，10 分支正式版）

适用于 `xxx-spring-boot-starter` 仓库（如 openclaw-spring-boot-starter）。**必须在对应 SDK 正式版发布完成之后执行**。

### 4.1 前置条件：依赖 SDK / extension 先转正式版

starter 各分支 pom 中依赖的 `xxx-java-sdk` / `xxx-extension` 版本属性，发布前从 SNAPSHOT 更新为正式版（Maven Central 拒绝 SNAPSHOT 传递依赖，此步不可跳过）：

- `1.0.x.{日期}-SNAPSHOT` → `1.0.x.{日期}`（供 2.3.x / 2.7.x，JDK 8）
- `2.0.x.{日期}-SNAPSHOT` → `2.0.x.{日期}`（供 3.x 线，JDK 17）
- `3.0.x.{日期}-SNAPSHOT` → `3.0.x.{日期}`（供 4.0.x / 4.1.x）

依赖线与 starter 分支的实际对应以 pom 中 `<xxx-java-sdk.version>` 当前值为准（由 JDK 天花板决定）。发布后 bump 自身 SNAPSHOT 时，**依赖保持正式版**，下个集成周期再按需切回 SNAPSHOT。

### 4.2 发布规则（必守原文）

1. **创建 10 个 tag**：`/tags/2.3.x.{日期}`、`/tags/2.7.x.{日期}`、`/tags/3.0.x.{日期}`、`/tags/3.1.x.{日期}`、`/tags/3.2.x.{日期}`、`/tags/3.3.x.{日期}`、`/tags/3.4.x.{日期}`、`/tags/3.5.x.{日期}`、`/tags/4.0.x.{日期}`、`/tags/4.1.x.{日期}`
   - 各分支快照 `X.Y.x.{日期}-SNAPSHOT` → 发布正式版本号 `X.Y.x.{日期}`
2. **基于 10 个 tag 发布 Maven 中心仓库**
3. **更新 10 个分支的版本号**：`X.Y.x.{本月日期}-SNAPSHOT` → `X.Y.x.{下月日期}-SNAPSHOT`（如 `2.7.x.20260630-SNAPSHOT` → `2.7.x.20260730-SNAPSHOT`）

### 4.3 Starter 分支 × JDK × Spring Boot 矩阵

| 分支 | Spring Boot | 自身 java.version | 构建 JDK | 依赖 SDK 线（典型） |
|------|-------------|------------------|---------|------------------|
| 2.3.x | 2.3.12.RELEASE | 1.8 | 8 | 1.0.x |
| 2.7.x | 2.7.18 | 1.8 | 8 | 1.0.x |
| 3.0.x | 3.0.13 | 17 | 17 | 2.0.x |
| 3.1.x | 3.1.12 | 17 | 17 | 2.0.x |
| 3.2.x | 3.2.12 | 17 | 17 | 2.0.x |
| 3.3.x | 3.3.13 | 17 | 17 | 2.0.x |
| 3.4.x | 3.4.13 | 17 | 17 | 2.0.x |
| 3.5.x | 3.5.9 | 17 | 17 | 2.0.x |
| 4.0.x | 4.0.x | 17 | **21**（见下） | 3.0.x |
| 4.1.x | 4.1.x | 17 | **21**（见下） | 3.0.x |

⚠️ **关键坑**：starter 自身 `java.version=17` 但依赖 SDK 3.0.x（Java 21 字节码）时，**构建必须用 JDK 21**，否则编译报「无法访问 io.github.easy4j.xxx」。构建 JDK 取 `max(自身 java.version, SDK 依赖线字节码版本)`。

### 4.4 编排：10 个子智能体并行 + 发布前漏洞检查

同 3.2 模式，但发布前需逐分支做 **CVE 扫描，在对应 JDK 允许的情况下修复漏洞**（starter 的传递依赖多来自 Spring Boot parent，重点扫自身 properties 声明的依赖与 SDK 线版本）。之后派 10 个子智能体并行，每分支执行序列：

```
依赖转正式版（pom 属性去 -SNAPSHOT）→ commit
→ 去 SNAPSHOT（自身版本 X.Y.x.{日期}）
→ mvn clean deploy -P release -DskipTests   （JDK 按 4.3 矩阵）
→ 推 tag：git tag -a X.Y.x.{日期} && git push origin X.Y.x.{日期}
→ bump 自身 SNAPSHOT：X.Y.x.{下月日期}-SNAPSHOT（依赖保持正式版）
→ 推分支
```

一键脚本：`scripts/release-starter.sh 2.7.x 20260630 20260730 <starter仓库路径>`（自动处理依赖转正式版；JDK 取 max(自身 java.version, 全部依赖线)；内置分支白名单与仓库类型守卫）。
