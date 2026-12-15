# SDK 三条版本线发布步骤

## 3. SDK 发布流程（三分支正式版）

### 3.1 发布规则（必守原文）

1. **创建 3 个 tag**：`/tags/1.0.x.{日期}`、`/tags/2.0.x.{日期}`、`/tags/3.0.x.{日期}`
   - 分支快照 `1.0.x.{日期}-SNAPSHOT` → 发布正式版本号 `1.0.x.{日期}`（三分支同理）
2. **基于 3 个 tag 发布 Maven 中心仓库**
3. **更新 3 个分支（feature/1.0.x、feature/2.0.x、feature/3.0.x）的版本号**：
   - `X.0.x.{本月日期}-SNAPSHOT` → `X.0.x.{下月日期}-SNAPSHOT`（如 `20260630-SNAPSHOT` → `20260730-SNAPSHOT`）
4. **Jackson 依赖版本控制**：见 5.1 BOM 规则

日期参数由用户发布指令给出；未给出时从当前分支 SNAPSHOT 版本推导（本月日期即当前日期后缀，下月日期 = +1 个月取月末）。

### 3.2 编排：子智能体并行执行

用户要求"发布 3 个分支正式版"时：

1. **主线程先跑门禁**（第 6 节）：CVE 扫描 × 3 分支、测试 × 3 分支、一致性 diff——任一失败先修复
2. **获得用户明确授权**（发布不可逆）
3. **用 Agent 工具派 3 个子智能体并行**，每分支一个。Central 校验耗时 5~20 分钟/分支，并行可把总时长压缩到最慢一个分支
4. 子智能体提示词必须**自包含**：仓库绝对路径、分支名、发布日期、下月日期、JDK 路径、完整命令序列、失败时的中止条件（不得自行重试 deploy）。可直接让子智能体执行 [`scripts/release-sdk.sh`](../scripts/release-sdk.sh)（SDK）或 [`scripts/release-starter.sh`](../scripts/release-starter.sh)（starter）
5. 三个子智能体全部成功后，主线程汇总报告（版本/tag/URL 矩阵）

### 3.3 单分支执行序列（子智能体或脚本执行）

```
修改代码 → commit 到对应分支（如有待发布改动）
→ 在分支去 SNAPSHOT：X.0.x.{日期}-SNAPSHOT → X.0.x.{日期}
→ mvn clean deploy -P release -DskipTests        （发布 Maven Central，JDK 须匹配分支）
→ 推 tag：git tag -a X.0.x.{日期} && git push origin X.0.x.{日期}
→ bump SNAPSHOT：X.0.x.{下月日期}-SNAPSHOT
→ 推分支：git push origin feature/X.0.x
```

详细命令：

```bash
# 去 SNAPSHOT
mvn versions:set -DnewVersion={major}.0.x.{日期} -DgenerateBackupPoms=false
git add pom.xml && git commit -m "chore(release): bump version to {major}.0.x.{日期}"

# 发布 Maven Central（JDK 必须与分支匹配）
JAVA_HOME=<分支对应JDK> mvn clean deploy -P release -DskipTests

# 打 tag 并推送
git tag -a {major}.0.x.{日期} -m "Release {major}.0.x.{日期}"
git push origin {major}.0.x.{日期}

# bump 到下月 SNAPSHOT
mvn versions:set -DnewVersion={major}.0.x.{下月日期}-SNAPSHOT -DgenerateBackupPoms=false
git add pom.xml && git commit -m "chore: bump version to {major}.0.x.{下月日期}-SNAPSHOT"
git push origin feature/{major}.0.x
```

**JDK 解析**（发布脚本自动执行，无需配置绝对路径）：
- 优先级：`EASY4J_JDK_HOME` 环境变量 → macOS `/usr/libexec/java_home -v <8|17|21>` → 解析失败中止并提示
- 也可在外层直接 `export JAVA_HOME` 指定匹配版本

一键脚本：`scripts/release-sdk.sh feature/2.0.x 20260630 20260730`（即上述序列；内置分支白名单与 starter 仓库守卫，执行前须向用户确认）。

发布通道：
- **Maven Central**：release profile 用 `central-publishing-maven-plugin`（`publishingServerId=central`，settings.xml 已有凭证），GPG 签名自动执行。`nexus-staging` 已废弃（oss.sonatype.org 已死，报 404）
- **阿里云 SNAPSHOT**：`mvn clean deploy -Dmaven.test.skip=true` 直发 `2624322-snapshot-3eoov3`，无需 release profile

### 3.4 Jackson 依赖版本控制（发布规则第 4 条）

见 [5.1 Jackson BOM 规则](../SKILL.md#51-jackson-bom-规则发布规则第-4-条)。
