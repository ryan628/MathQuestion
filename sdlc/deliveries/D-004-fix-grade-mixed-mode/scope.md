# Scope: D-004-fix-grade-mixed-mode（综合模式文档命名误导 + 缺关闭开关）

## Summary

**目标**：修复「年级综合」模式的遗留缺陷——综合模式导出的文件名/主标题/副标题与界面标签名实不符（套用上册学期名与上册第一个题型名），且缺关闭开关。
**受益方**：使用出题工具的教师/家长；打印的卷子名称与内容一致，综合与单学期模式可自由切换。
**核心实体**：年级综合模式（gradeMixedMode）、导出文档命名、界面标签。

---

## 问题陈述

**现状**：综合模式入口将所选学期与题型置为「该年级上册 + 上册第一个题型」，导出文件名前缀与文档主标题/副标题、输入页/结果页的摘要标签均套用该单学期值。
**问题**：选「七年级综合」导出的文件名是 `七年级上册_口算题.docx`、主标题「七年级第一学期口算题」、副标题「有理数加法（含负数）」，内容实为上下册混合题——名实不符误导使用者；且进入综合模式后无关闭开关，只能返回重选学期退出。
**成功标准**：综合模式导出的文件名/主标题/副标题与界面摘要如实标注「X年级综合」；综合模式界面提供关闭开关，关闭后恢复单学期单题型选择与出题。

---

## 包含（In Scope）

- 综合模式文档元信息如实命名（文件前缀「X年级综合」、主标题「X年级综合口算题」、副标题「全册综合」；stories 把标题/副标题措辞留给 Define 定稿，「全册综合」为本交付提出的文案，待 G2 确认）— 原文出处：`backlog/fix-grade-mixed-mode/stories.md#US-01`
- 综合模式界面标签如实（输入页/结果页显示「X年级综合」，不显示单题型名；结果页打开的预览弹窗标题同样显示「题目与答案实时预览 - X年级综合」，该项由 Human 在 Design 阶段对话确认纳入，归入 US-02 AC-2「结果页不显示误导性题型名」）— 原文出处：`backlog/fix-grade-mixed-mode/stories.md#US-02`
- 综合模式可关闭（关闭开关 + 恢复单学期单题型选择与出题；「返 回」/ESC 同样退出综合模式并回首页，G2 已确认）— 原文出处：`backlog/fix-grade-mixed-mode/stories.md#US-03`

---

## 不包含

- 混合抽题逻辑本身（已验证正确，不改）
- 单学期模式的命名、界面与出题行为（回归不变）
- 综合题池空池防御（低概率防御项，不在本交付范围）

---

## 约束

- **功能约束**：单学期模式的命名与行为保持不变（回归约束）；行为契约补齐已有综合出题场景的 SC 编号，行为语义不变。
- **依赖声明**：依赖已合并的综合出题入口（`MainView.gradeMixedMode`）、答案导出文件命名机制（`Exporter` 前缀拼装）、文档标题生成（`DocxGenerator`）；跨 Feature：`question-generation` / `paper-export` / `desktop-ui`。**需同步更新的规格**：`paper-export/contracts.md`（文件名前缀与标题常量）、`desktop-ui` 的 `pc-home` / `pc-count-input` / `pc-result` 页面规格、主线 storyline `paper-generation-flow`。约束提示：行为要求显示「七年级综合」中文年级名，现有 `MainView` 用 `getYear()` 拼得「7年级综合」且 `Grade` 无现成「七年级」访问器，需在 Design 明确中文年级名取值来源。

---

<!-- Delivery：D-004-fix-grade-mixed-mode | Backlog 条目：backlog/fix-grade-mixed-mode/_index.md -->
<!-- 创建于：2026-12-17 | G1 审查于：2026-12-17 -->


## 信源清单

<!-- sources-manifest:begin -->
### D-004-fix-grade-mixed-mode @ 2026-12-17

- specs：`sdlc/specs/features/question-generation/behaviors/grade-mixed-quiz.gherkin#SC-64`（关闭综合模式恢复单学期单题型出题）
- specs：`sdlc/specs/features/paper-export/behaviors/answer-export.gherkin#SC-28`（单学期命名规则）
- specs：`sdlc/specs/storylines/paper-generation-flow.md#步骤`（步骤 1/3/5/6）
- specs：`sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin#SC-50`（首页「年级综合」入口；stories 的 AC 未逐条写出，由 Human 在 G2 前对话确认纳入）
- specs：`sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin#SC-56`（综合模式返回/ESC 退出并回首页；同上由 Human 确认纳入）
- backlog：`sdlc/backlog/fix-grade-mixed-mode/stories.md#信源清单`（US-01/02/03 的 AC；「实证：桌面 docx 解包（2026-12-17）」是该实证的标签）
- backlog：`sdlc/backlog/fix-grade-mixed-mode/_index.md#缺陷实锤`（「现状」段文件名 `七年级上册_口算题.docx`、主标题「七年级第一学期口算题」、副标题「有理数加法（含负数）」的具体取值出处，第 117 行）
- code：`src/main/java/com/mathquestion/ui/MainView.java:204`（综合模式入口 selectedGrade/selectedType 赋值）
- code：`src/main/java/com/mathquestion/generator/Exporter.java:79-83`（文件名前缀拼装）
- code：`src/main/java/com/mathquestion/generator/DocxGenerator.java:61-62`（主标题拼装）
- code：`src/main/java/com/mathquestion/generator/DocxGenerator.java:79-80`（副标题拼装）
- code：`src/main/java/com/mathquestion/ui/MainView.java:622`（预览弹窗标题拼装，使用 `selectedType.getName()`）
- specs：`sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin#SC-57`（预览弹窗标题；Human 于 Design 阶段对话确认纳入）
<!-- sources-manifest:end -->
