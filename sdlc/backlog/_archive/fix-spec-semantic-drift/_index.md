---
schema_version: 1
slug: fix-spec-semantic-drift
status: done
priority: P1
feature_type: cross-feature
release_branch: main
fusion_inquiry:
  who: "Human（verify Step 1.6 初期问询）"
  at: "2026-12-17"
  conclusion: "非 fusion 下发"
  source: "verify Step 1.6 问询回答"
related_features:
  - question-generation
  - paper-export
  - desktop-ui
created_at: 2026-12-15
updated_at: 2026-12-17
assigned_to: null
notified_at: null
delivery_ref: "D-001-fix-spec-semantic-drift"
parent: null
intake_skipped: false
knowledge_capture_backlog: null
origin_delivery: unknown
defect_phase: pre-release
artifacts: {}
---

# 追平 resync 未覆盖的规格语义漂移（题型 130→133 / 默认导出目录按 OS / macOS 打开分支 / 打包脚本）

**slug**：fix-spec-semantic-drift
**优先级**：P1
**类型**：fix（cross-feature）
**状态**：done
**创建于**：2026-12-15
**更新于**：2026-12-17

---

## Intake 覆盖账本（五问留痕）

| 五问 | 状态 | 覆盖来源 |
|------|------|---------|
| 用户 | covered | 初始输入：resync 后由用户确认采纳语义漂移追平（后续读 specs 的维护者/AI 协作者为受益方） |
| 场景 | covered | 初始输入：/sdlc:resync 自动层只落模板注记、未更新真实语义漂移，specs 与合并后代码不一致 |
| 任务 | covered | 初始输入：把 3 项语义漂移（题型 130→133、默认导出目录按 OS 解析、macOS 打开分支）及 macOS 打包脚本同步进 specs |
| 成功判据 | covered | 初始输入 + Spec 对照：specs 中题型计数/类型清单、默认目录规则、打开文件行为与代码一致（含不变量/概念/架构/行为场景） |
| 边界 | covered | 初始输入：不改产品代码；不做 resync 自动语义层修复；不动其他未发现的漂移 |

---

## 产品意图（Product Intent）

**目标用户**：后续维护者与 AI 协作者（读取 sdlc/specs 做增量交付、评审与验收的开发者）；每次基于 specs 工作即受影响（高频）

**当前情境与痛点**：
> 当 开发者或 AI 协作者依据 sdlc/specs 梳理现有行为、做增量交付或对照验收时，
> 面临 specs 中题型数量仍为 130（缺 3 个综合练习题型）、默认导出目录固定写为 `C:\口算题`、打开文件仅描述 Desktop API（缺 macOS `open` 分支）、macOS 打包脚本/app.icns 未入规格，
> 导致 spec 作为产品真相失真，按 spec 实现或验收会与合并后的代码产生偏差。

**用户真正想完成的任务**：让规格基线与当前已合并代码重新一致，获得可信的交付起点。

**产品承诺**：specs 各层（brief / concepts / architecture / nfr / 3 个 Feature 的 behaviors·contracts·storylines / ui views）中受上述 4 项漂移影响的内容全部对齐代码现状，且各类计数自洽（题型合计 133）。

**本次不解决**：不改产品代码；不修复 resync 自动语义分类的输出（resync 自动层缺陷另行记录）；不重扫/重写未受影响的规格内容。

---

## 存量 Backlog 关联扫描

| 候选条目 | 关系 | 证据 | 处置 |
|----------|------|------|------|
| 无候选 | none | 扫描 `sdlc/backlog/_index.md` Active 表：当前无活跃条目（backlog_active: 0），`sdlc/backlog/` 下无其他条目目录 | 新建独立 |

**结论**：无候选新建独立

---

## 影响分析

**业务影响**：中 — 无运行时故障；但 specs 真相失真会误导后续 Delivery 的规格推导与验收（P1：Spec 与实现不一致）
**技术风险**：低 — 仅编辑规格文档，不改代码、不改测试
**依赖关系**：无（不依赖其他 Backlog 条目或外部服务）
**粗粒度估算**：Feature（影响 >5 文件：约 26 个 specs 文档；无代码/架构变更，待 define 阶段按粒度自适应裁剪评估）
**影响文件**（全部为 `sdlc/specs/**` 文档，无 `src/**` 改动）：
- 全局层：`specs/_index.md`、`specs/brief.md`、`specs/nfr-baseline.md`、`specs/architecture/{_index.md, system.md}`、`specs/concepts/{_index.md, question-type.md, paper.md}`、`specs/storylines/paper-generation-flow.md`
- `question-generation`：`_index.md`、`contracts.md`、`algorithms.md`、`behaviors/_index.md`、`behaviors/grade-term-catalog.gherkin`、`behaviors/generate-question-by-type.gherkin`、`behaviors/junior-high-random-variants.gherkin`
- `paper-export`：`_index.md`、`contracts.md`、`behaviors/export-paper-docx.gherkin`
- `desktop-ui`：`_index.md`、`contracts.md`、`behaviors/_index.md`、`behaviors/generate-result-page.gherkin`、`behaviors/output-directory-preference.gherkin`、`storylines/desktop-paper-flow.md`、`ui/views/pc-result.md`
- 新增场景的 BH 编号待 Define 阶段分配（question-generation 新增 3 个场景 + desktop-ui 新增 1 个场景）

---

## G1 DoD 检查清单

- [x] 有清晰目标（能写出验收的方向） — 见 stories.md US-01~US-03 的 AC（可 grep 核验的 specs 对齐结果）
- [x] 有业务价值（明确受益方和可观测改善） — 受益方：读取 specs 的维护者/AI 协作者；改善：spec 真相重新与代码一致
- [x] 有优先级（已与 Product 对齐） — P1（用户确认）
- [x] 有影响分析（依赖关系已识别） — 见「影响分析」段：无外部依赖，纯文档对齐
- [x] 无 Feature 冲突（与已有 Feature 不重叠） — 无在飞 Delivery，无其他活跃 Backlog 条目

---

## 备注

### 漂移证据（代码现状 vs specs 现状）

1. **题型 130 → 133（含 3 个综合练习题型）**
   - 代码：`src/main/java/com/mathquestion/model/QuestionType.java:179` `G7T2_7`（七年级下学期综合练习）、`:189` `G8T1_6`（八年级上学期综合练习）、`:199` `G8T2_6`（八年级下学期综合练习）
   - 计数：G7T2 6→7、G8T1 5→6、G8T2 5→6；总计 133（= 17+15+12+7+7+6+6+6+7+6+6+5+6+7+6+6+4+4）
   - specs 残留 130 / 一百三十（grep 实测）：`specs/_index.md:26,42`、`brief.md:5,19`、`architecture/_index.md:18`（ADR-002）、`architecture/system.md:19,36,45,67`、`concepts/_index.md:9,52`、`concepts/question-type.md:5,12,15,35,37`、`storylines/paper-generation-flow.md:19,24,40`、`features/desktop-ui/storylines/desktop-paper-flow.md:33`、`features/question-generation/_index.md:26,32,47,55,57,71`、`features/question-generation/contracts.md:10,26,66,71,76`、`features/question-generation/algorithms.md:8,14,23`、`features/question-generation/behaviors/_index.md:3`、`features/question-generation/behaviors/grade-term-catalog.gherkin:21,24`（一百三十）、`features/question-generation/behaviors/generate-question-by-type.gherkin:21,22`（一百三十）
   - 待补：`junior-high-random-variants.gherkin` 需为 3 个新题型补行为场景（综合练习随机抽子题型），并更新 question-generation 的 behaviors 索引与 feature 级索引计数（59→62；BH-50~BH-54 → 含 3 新场景的连续编号区间）
2. **默认导出目录按 OS 解析**
   - 代码：`src/main/java/com/mathquestion/generator/Exporter.java:17-25` `DEFAULT_EXPORT_DIR = resolveDefaultExportDir()`：`os.name` 含 windows → `C:\口算题`；其他系统 → `user.home/口算题`
   - specs 残留（写死 `C:\口算题` 为默认）：`features/paper-export/contracts.md:29`、`features/paper-export/behaviors/export-paper-docx.gherkin:40,43`（BH-06）、`features/paper-export/_index.md:67`、`features/desktop-ui/_index.md:58`（INV-002）、`features/desktop-ui/contracts.md:61`、`features/desktop-ui/behaviors/output-directory-preference.gherkin:19`（BH-39）、`features/desktop-ui/storylines/desktop-paper-flow.md:71`、`concepts/paper.md:16`、`nfr-baseline.md:52`、`architecture/system.md:118`、`architecture/_index.md:21`（ADR-005）
3. **MainView 打开文件 macOS 分支**
   - 代码：`src/main/java/com/mathquestion/ui/MainView.java:724-737` `openFileInDesktop`：`os.name` 含 `mac` → `ProcessBuilder("open", path)`；否则 `Desktop.isDesktopSupported()` → `Desktop.open`；否则 Alert「系统不支持自动打开，请手动访问: {路径}」；异常统一 catch → Alert「打开失败: {原因}\n请手动访问: {路径}」
   - specs 残留：`features/desktop-ui/behaviors/generate-result-page.gherkin`（BH-25/BH-26 只描述 Desktop API 分支，未限定非 macOS、缺 macOS 场景）、`features/desktop-ui/ui/views/pc-result.md:78-79`（条件表仅 Desktop API）、`architecture/system.md:126`（仅写 `java.awt.Desktop.open`）
4. **macOS 打包脚本与图标资源未入规格**
   - 代码/仓库：`package-mac.sh`（jpackage 构 `.app`/`.dmg`；若无 `app.icns` 则 `sips`/`iconutil` 由 `src/main/resources/icons/app.png` 生成仓库根 `app.icns`）、仓库根 `app.icns`（已生成并随仓）；`architecture/system.md` 打包/发布说明未涵盖

### resync 背景
- `/sdlc:resync --apply --target main` 已完成（报告见 `sdlc/resync/last-report.json`）：funnel 13 → affected 3 → refreshed 3 → landed 3；3 个 sdk trigger（Exporter/main、QuestionGenerator/generateBatch、QuestionGenerator/generateSingle）处置均为 spec_updated。
- 但自动语义层只落模板注记（drift 分类全为 structural-only），真实语义漂移未落入 specs/behaviors；落盘还夹带交付编号注记（违反产物隔离）已回退。本条目用于以 Delivery 方式补齐规格语义追平。

### Triage 评估（2026-12-15）

**Spec 交叉验证**

- 相关 Feature：`question-generation` / `paper-export` / `desktop-ui`（跨 Feature → `feature_type: cross-feature`）
- 关键 Spec 证据：
  - `sdlc/specs/features/question-generation/_index.md#INV-002`「题型字典共 130 个常量」/ `#INV-004`「generateSingle switch 表达式覆盖全部 130 常量」 — 代码已为 133（新增 G7T2_7 / G8T1_6 / G8T2_6 三个综合练习题型，`QuestionType.java:179,189,199`）
  - `sdlc/specs/features/question-generation/contracts.md`「### QuestionType（enum，130 个常量）」「130 题型 = 17+15+12+7+7+6+6+6+7+6+6+5+6+6+5+5+4+4」 — 实际计数 G7T2=7 / G8T1=6 / G8T2=6，总计 133
  - `sdlc/specs/features/paper-export/contracts.md` `Exporter.DEFAULT_EXPORT_DIR`「常量值 `C:\口算题`」 — 代码 `Exporter.java:17-25` 按 OS 解析（Windows → `C:\口算题`，其他 → `user.home/口算题`）
  - `sdlc/specs/features/desktop-ui/_index.md#INV-002`「导出目录默认 `C:\口算题`」 — 同上漂移
  - `sdlc/specs/features/desktop-ui/behaviors/generate-result-page.gherkin` 打开文件仅描述 Desktop API 分支 — 代码 `MainView.java:724-737` 先判 macOS（`os.name` 含 mac）走 `open` 命令
  - `sdlc/specs/architecture/system.md` 打包/发布说明 — 未涵盖 `package-mac.sh` / `app.icns`
  - 其余 130 / 一百三十残留：`brief.md`、`specs/_index.md`、`architecture/_index.md`（ADR-002）、`architecture/system.md`、`concepts/_index.md`、`concepts/question-type.md`、`storylines/paper-generation-flow.md`、`features/question-generation/{_index.md, contracts.md, algorithms.md, behaviors/_index.md, behaviors/grade-term-catalog.gherkin, behaviors/generate-question-by-type.gherkin}`、`features/desktop-ui/storylines/desktop-paper-flow.md`（行号清单见上方「漂移证据」）
  - 默认导出目录固定 `C:\口算题` 残留：`features/paper-export/{contracts.md, _index.md, behaviors/export-paper-docx.gherkin}`、`features/desktop-ui/{_index.md, contracts.md, behaviors/output-directory-preference.gherkin, storylines/desktop-paper-flow.md}`、`concepts/paper.md`、`nfr-baseline.md`、`architecture/system.md`、`architecture/_index.md`（ADR-005）
  - macOS 打开分支缺失：`features/desktop-ui/{behaviors/generate-result-page.gherkin, ui/views/pc-result.md}`、`architecture/system.md`（仅写 `java.awt.Desktop.open`）
- 判定：**bug**（fix）— 已有 Spec 明确写了 130 题型 / 固定默认目录 / 仅 Desktop API，与合并后代码（133 题型 / 按 OS 解析 / macOS open 分支）不符
- 理由：Spec 与实现不一致（代码已合并、specs 滞后）

**存量 Backlog 关联复核**：仍无候选（Active 表无其他条目），维持「新建独立」。

**评估结论**（用户确认）：feature_type=fix / priority=P1 / related_features=[question-generation, paper-export, desktop-ui] + feature_type=cross-feature（单条跨 Feature，走 design）/ assigned_to=null（暂不分派）/ 谱系 origin_delivery=unknown（adopt 前的存量代码改动，无法归属具体交付）+ defect_phase=pre-release；粒度预判：Feature（>5 文件，纯规格文档）。

---

## 信源清单

<!-- sources-manifest:begin -->
### collect @ 2026-12-15

- specs：`sdlc/specs/brief.md`、`sdlc/specs/_index.md`、`sdlc/specs/architecture/system.md`、`sdlc/specs/concepts/question-type.md`、`sdlc/specs/features/question-generation/_index.md`、`sdlc/specs/features/paper-export/_index.md`、`sdlc/specs/features/desktop-ui/_index.md`
- code：`src/main/java/com/mathquestion/model/QuestionType.java:179`、`:189`、`:199`；`src/main/java/com/mathquestion/generator/Exporter.java:17-25`；`src/main/java/com/mathquestion/ui/MainView.java:724-737`；`package-mac.sh`；`app.icns`（仓库根，由 `package-mac.sh` 从 `src/main/resources/icons/app.png` 生成）
- 对话：用户确认（2026-12-15，resync 后同意建 fix 条目追平语义漂移）
<!-- sources-manifest:end -->

---

## Gate Reviews

### G1 Review — 2026-12-16 10:03

**Q1**: 条目 fix-spec-semantic-drift（「追平 resync 未覆盖的规格语义漂移」，P1，fix/cross-feature，3 个 Story / 11 条 AC）的 DoD 与 Inline Digest 是否通过，放行进入 ready？
**A**: 放行（推荐）—— DoD 5/5 通过、自审收敛无遗留。

**Decision**: passed — 2026-12-16 10:03
