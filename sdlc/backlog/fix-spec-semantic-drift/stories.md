# Stories: 追平 resync 未覆盖的规格语义漂移

---

## User Path（AI 推断 — 未验证）

> 说明：本条目是规格文档追平（非终端用户旅程），不落在 `specs/storylines/` 的端到端业务主线上；变更影响面涉及已部署 storyline `paper-generation-flow` 与 `desktop-paper-flow` 的规格文字（复用其上下文核对受影响段落）。

Backbone（用户活动序列）：

1. ⭐ 读 specs / 对照代码发现语义漂移 → US-01
2. ⭐ 修正题型数量与目录（130→133 含 3 个综合练习题型）→ US-01
3. ⭐ 修正默认导出目录按 OS 解析 → US-02
4. ⭐ 修正 macOS 打开文件行为与打包说明 → US-03
5. 复核 specs 各层计数自洽、无旧值残留 → US-01 / US-02 / US-03

⭐ = Walking Skeleton（端到端最小可用路径 / MVP 必经）

---

## Stories

### US-01 修正题型计数与目录 [P1]

**作为** 读取 `sdlc/specs` 的维护者 / AI 协作者
**我想** 让 specs 各层的题型数量、学期计数与题型目录反映 133 个题型（含 G7T2_7 / G8T1_6 / G8T2_6 三个综合练习题型）
**以便** 基于 specs 做增量交付或验收时不被 130 的旧数字误导

#### AC

- AC-1: `sdlc/specs` 中不再残留「130 题型 / 130 个常量 / 共 130」等旧计数，统一为 133 —— 涉及 `brief.md`、`specs/_index.md`、`architecture/system.md`、`architecture/_index.md`（ADR-002）、`concepts/_index.md`、`concepts/question-type.md`、`storylines/paper-generation-flow.md`、`features/question-generation/{_index.md, contracts.md, algorithms.md, behaviors/_index.md, behaviors/grade-term-catalog.gherkin, behaviors/generate-question-by-type.gherkin}`、`features/desktop-ui/storylines/desktop-paper-flow.md`
- AC-2: 学期计数更新为 G7T2 6→7、G8T1 5→6、G8T2 5→6；总计 133（= 17+15+12+7+7+6+6+6+7+6+6+5+6+7+6+6+4+4）
- AC-3: `question-generation/behaviors/junior-high-random-variants.gherkin` 为 3 个综合练习题型补充行为场景（综合练习随机抽子题型）；`behaviors/_index.md` 计数同步（junior-high 5→8，总 59→62 Scenarios）；`contracts.md` `QuestionType` enum 常量数 130→133；feature 级索引 `features/question-generation/_index.md` 同步「8 Rules, 59 Scenarios」→ 62、「BH-50 ~ BH-54 初中代数运算随机变式（5）」→ 含新增场景的连续编号区间（8）
- AC-4: 中文数字旧值同步：`behaviors/grade-term-catalog.gherkin`（BH-03「一百三十种」）、`behaviors/generate-question-by-type.gherkin`（BH-10「全部一百三十种」）、`algorithms.md`（covers 中 BH-10 标题）改为「一百三十三」；在 `sdlc/specs` 全文检索 `130` 与 `一百三十`（排除「一百三十三」）无旧值残留

---

### US-02 修正默认导出目录规则 [P1]

**作为** 读取 `sdlc/specs` 的维护者 / AI 协作者
**我想** 让 specs 把默认导出目录描述为按 OS 解析（Windows → `C:\口算题`；其他系统 → `${user.home}/口算题`）
**以便** 规格与 `Exporter.DEFAULT_EXPORT_DIR` 实现一致

#### AC

- AC-1: `paper-export/contracts.md` 中 `Exporter.DEFAULT_EXPORT_DIR` 契约改为按 OS 解析规则（Windows：`C:\口算题`；其他：`${user.home}/口算题`）
- AC-2: `paper-export/behaviors/export-paper-docx.gherkin`（BH-06）、`paper-export/_index.md`、`desktop-ui/_index.md`（INV-002）、`desktop-ui/contracts.md`、`desktop-ui/behaviors/output-directory-preference.gherkin`（BH-39）、`desktop-ui/storylines/desktop-paper-flow.md`、`concepts/paper.md`、`nfr-baseline.md`、`architecture/system.md`、`architecture/_index.md`（ADR-005）同步该规则
- AC-3: specs 不再把 `C:\口算题` 描述为所有平台唯一默认值

---

### US-03 修正 macOS 打开行为与打包说明 [P1]

**作为** 读取 `sdlc/specs` 的维护者 / AI 协作者
**我想** 让 desktop-ui 行为规格记录 `openFileInDesktop` 的 macOS `open` 分支（及 Desktop API / 提示回退），架构规格记录 macOS 打包脚本 `package-mac.sh` 与 `app.icns`
**以便** specs 覆盖当前跨平台实现现状

#### AC

- AC-1: `desktop-ui/behaviors/generate-result-page.gherkin` 打开文件场景补充 macOS 分支（`os.name` 含 mac → `ProcessBuilder("open", path)`），原 Desktop API 分支限定非 macOS（BH-26「系统不支持桌面打开能力」仅非 macOS 分支可触发）；`desktop-ui/behaviors/_index.md` 计数同步（47→48，generate-result-page 9→10）；feature 级索引 `features/desktop-ui/_index.md` 同步「7 Rules, 47 Scenarios」→ 48 与 coverage 行「BH-21 ~ BH-29 生成并展示结果页（9）」
- AC-2: `desktop-ui/ui/views/pc-result.md` 中打开行为描述（含「Desktop.isDesktopSupported() 为真」条件表）同步为 macOS `open` 优先、非 macOS 走 Desktop API
- AC-3: `architecture/system.md` 打包/发布说明记录 `package-mac.sh`（jpackage 构建 `.app`/`.dmg`；`sips`/`iconutil` 由 `src/main/resources/icons/app.png` 生成仓库根 `app.icns`）与仓库根 `app.icns` 资源
- AC-4: `architecture/system.md` 外部依赖/桌面能力行（仅写 `java.awt.Desktop.open`）补充 macOS `ProcessBuilder("open", path)` 分支与统一异常提示；`desktop-ui/contracts.md`「打开失败提示」与 `desktop-ui/_index.md` 中涉及 `openFileInDesktop` 的描述按实现现状核对同步（异常统一 catch → 「打开失败: {原因}\n请手动访问: {路径}」）

---

## 不在本次 Backlog 条目范围

- 不改产品代码（`src/**`）与测试
- 不修复 `/sdlc:resync` 自动语义分类的缺陷
- 不重写未受上述 3 项漂移影响的规格内容
- 不处理其他未识别漂移（如发现则另立 backlog）
- 实施细节（具体编辑顺序、措辞）留待 Define / Design 阶段决定

---

## 信源清单

<!-- sources-manifest:begin -->
### refine @ 2026-12-15

- specs：`sdlc/specs/brief.md`、`sdlc/specs/_index.md`、`sdlc/specs/architecture/system.md`、`sdlc/specs/architecture/_index.md`、`sdlc/specs/concepts/question-type.md`、`sdlc/specs/concepts/paper.md`、`sdlc/specs/features/question-generation/_index.md`、`sdlc/specs/features/question-generation/contracts.md`、`sdlc/specs/features/paper-export/contracts.md`、`sdlc/specs/features/paper-export/_index.md`、`sdlc/specs/features/desktop-ui/_index.md`、`sdlc/specs/features/desktop-ui/contracts.md`、`sdlc/specs/features/desktop-ui/behaviors/generate-result-page.gherkin`、`sdlc/specs/storylines/paper-generation-flow.md`
- code：`src/main/java/com/mathquestion/model/QuestionType.java:179`、`:189`、`:199`；`src/main/java/com/mathquestion/generator/Exporter.java:17-25`；`src/main/java/com/mathquestion/ui/MainView.java:724-737`；`package-mac.sh`；`app.icns`（仓库根，由 `package-mac.sh` 从 `src/main/resources/icons/app.png` 生成）
- 对话：用户确认（2026-12-15，P1 / fix / cross-feature / 暂不分派）
<!-- sources-manifest:end -->
