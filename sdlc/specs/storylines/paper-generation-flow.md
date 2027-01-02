---
slug: paper-generation-flow
status: approved
involved_features:
  - question-generation
  - paper-export
  - desktop-ui
actors:
  - user
  - system
created_at: 2026-12-15
updated_at: 2026-12-26
---

# Storyline · 中小学口算试卷出卷与导出主线

## 概述

教师/家长在 MathQuestion 桌面应用中，从 1-9 年级 18 个学期中选择一个学期与 133 种题型之一，设置每页题量、页数与保存目录，由出题引擎随机生成题目、导出为规范排版的 `{前缀}_口算题.docx`，并在界面预览题目与参考答案后打开 Word 文档。

## Context（可选）

- 用户已启动 MathQuestion 桌面应用（JavaFX 单机应用，无网络与账号）
- 系统内置苏教版 18 学期 / 133 题型字典

## Trigger（可选）

用户在首页点击某年级的「上册」/「下册」按钮。

## 步骤

### 1. 选择年级学期
- actor: user
- behavior: question-generation/grade-term-catalog#BH-01, desktop-ui/select-grade-term#BH-01, desktop-ui/select-grade-term#BH-03
- 描述：首页按学段展示 9 张年级卡片（小学 6 + 初中 3，卡片显示该年级题型总数）；用户点击某年级上册/下册，系统记录学期并进入题型选择页。

### 2. 选择题型
- actor: user
- behavior: question-generation/grade-term-catalog#BH-04, desktop-ui/select-question-type#BH-05, desktop-ui/select-question-type#BH-06
- 描述：题型选择页按三列列出该学期的全部题型（133 题型按学期分组）；用户点击某个题型进入参数输入页。

### 3. 设置题量、页数与保存目录
- actor: user
- behavior: desktop-ui/input-count-pages-and-dir#BH-09, desktop-ui/input-count-pages-and-dir#BH-12, desktop-ui/output-directory-preference#BH-42, desktop-ui/choose-answer-explanation#SC-58, desktop-ui/choose-answer-explanation#SC-59
- 描述：输入页显示所选学期/题型，用户输入每页题量（默认 100，预设 20/50/80/100）与页数（默认 1，预设 1/2/3/5/10），汇总提示动态显示总题数；可按需更改保存目录（写入用户偏好跨会话保留）；可勾选「同时导出答案」，五到九年级勾选后还可勾选「详解」。校验规则：题量 1~200、页数 1~50。

### 4. 按题型随机生成题目
- actor: system
- behavior: question-generation/generate-question-by-type#BH-08, question-generation/generate-question-by-type#BH-10, question-generation/question-type-random-variants#BH-17, question-generation/simplest-form-answers#SC-81, question-generation/explain-answers-grade5-6#SC-65, question-generation/explain-answers-grade7-9#SC-71
- 描述：用户确认后，系统按页循环调用出题引擎，按题型分发生成该题型的随机题目（算式 + 答案，规范 Unicode 数学符号）；每个学期全部题型均可生成；答案化到最简，五到九年级的题目另有依据和分步过程。

### 5. 排版并导出试卷文档
- actor: system
- behavior: paper-export/export-paper-docx#BH-01, paper-export/docx-layout-and-pagination#BH-07, paper-export/docx-layout-and-pagination#BH-12, paper-export/docx-math-rendering#SC-18, paper-export/answer-explanation-export#SC-29, paper-export/answer-explanation-export#SC-30
- 描述：系统把分页题目导出为 `{前缀}_口算题.docx`（前缀：单学期为学期名，综合模式为「X年级综合」）：主标题 `{学期 titleName}口算题`、副标题题型名（年级综合模式：主标题「X年级综合口算题」、副标题「全册综合」；多页附页码）、学生信息栏、A4 四列无边框表格；含分数的算式渲染为 OMML 上下真分式。勾选「同时导出答案」时另生成 `{前缀}_答案.docx`；同时勾选「详解」时，试卷和答案表带题号，答案表后另起一页按题号写逐题详解。目标目录不存在时自动创建。

### 6. 展示结果与预览题目答案
- actor: system → user
- behavior: desktop-ui/generate-result-page#BH-22, desktop-ui/preview-questions#BH-30, desktop-ui/preview-questions#BH-32, desktop-ui/preview-questions#BH-35
- 描述：结果页显示选择摘要、出题规格、总题数与导出文件路径；用户点击「实时预览题目」在弹窗中查看「试卷题目」「参考答案」两页签（多页可切换；分数以分子在上分母在下的结构渲染，答案深红）。

### 7. 打开试卷文档
- actor: user → system
- behavior: desktop-ui/generate-result-page#BH-25
- 描述：用户点击「在 Word 中打开试卷」或「打开文件所在文件夹」，系统通过默认程序打开 `{前缀}_口算题.docx` 或其所在目录。

## Alternative / Exception Flow

- **校验失败**：题量超出 1~200 / 页数超出 1~50 / 非数字 → 弹窗提示并停留在输入页，不生成（desktop-ui/input-count-pages-and-dir#BH-14, #BH-15, #BH-16）。
- **导出失败**：目录无法创建或 IO 异常 → 弹窗「导出文件失败: {原因}」（paper-export/export-paper-docx#BH-04；desktop-ui/generate-result-page#BH-24）。
- **反悔/重来**：结果页点击「再出一组题」重新生成；点击「返回主菜单」回首页；各页可返回/ESC 上一级（年级综合模式下输入页的返回/ESC 例外，见下方变体）。
- **不带详解的情况**：未勾选「同时导出答案」时「详解」不能勾选（desktop-ui/choose-answer-explanation#SC-60）；一到四年级始终不能勾选并写明「五年级起支持」（desktop-ui/choose-answer-explanation#SC-62）；不带详解时文档没有题号（paper-export/answer-explanation-export#SC-33）。
- **年级综合模式变体**：首页点击某年级「年级综合」按钮（desktop-ui/grade-mixed-mode#SC-50）跳过步骤 2 题型选择直接进入参数输入页；输入页与结果页摘要显示「X年级综合」且不显示单题型名（desktop-ui/grade-mixed-mode#SC-51, #SC-52）；导出文档元信息按综合命名（paper-export/answer-export#SC-25 ~ SC-27）；点击「关闭年级综合」开关退出综合模式并恢复单学期单题型选择（desktop-ui/grade-mixed-mode#SC-53, #SC-54；question-generation/grade-mixed-quiz#SC-64）；综合模式输入页点击「返 回」或按 ESC 返回首页并关闭综合模式（desktop-ui/grade-mixed-mode#SC-56）；单学期模式的标签与命名保持不变（desktop-ui/grade-mixed-mode#SC-55；paper-export/answer-export#SC-28）。

## Business Rules

- **跨 Feature 约束**：题面与答案使用规范 Unicode 数学符号，不含 `^`（CI-002）；试卷主标题取学期 `titleName`、副标题取题型名（CI-003；年级综合模式：主标题「{X}年级综合口算题」、副标题「全册综合」）；一、二年级答案非负整数（CI-004）；含分数的算式在试卷与预览中均以上下真分式呈现（CI-005）。
- **导出产物**：始终生成 `{前缀}_口算题.docx`；仅在勾选「同时导出答案」时另生成 `{前缀}_答案.docx`（paper-export/answer-export#SC-23, #SC-24, #SC-27）；详解写在答案文档内，不另生成文件（paper-export/answer-explanation-export#SC-29）；预览弹窗中的参考答案不受此影响，也不显示题号和详解（desktop-ui/choose-answer-explanation#SC-67）。

---

## 信源清单

<!-- sources-manifest:begin -->
### adopt @ 2026-12-15

- code: `src/main/java/com/mathquestion/model/Grade.java`, `model/QuestionType.java`, `model/Question.java`, `generator/QuestionGenerator.java`, `generator/Exporter.java`, `generator/DocxGenerator.java`, `ui/MainView.java`, `App.java`
- specs: `specs/features/question-generation/behaviors/*.gherkin`, `specs/features/paper-export/behaviors/*.gherkin`, `specs/features/desktop-ui/behaviors/*.gherkin`
- graph: `.sdlc/graph/graph.json`（adopt Phase 2 末段 assemble-graph.js 产物）

### feat-answer-explanation @ 2026-12-26

- backlog：`sdlc/backlog/feat-answer-explanation/stories.md#US-01`（User Path 与 US-01 ~ US-05）
<!-- sources-manifest:end -->
