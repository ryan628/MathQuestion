# Scope: D-005-feat-answer-explanation（答案增加详解）

## Summary

**目标**：导出答案时可以多选一项「详解」，答案文档在答案表后面按题号逐题写出依据和步骤；同时把没化到最简的旧答案改对。
**受益方**：五到九年级自学的孩子和辅导的家长、老师，不用问人就能看懂一道题为什么这样算。
**核心实体**：题目（算式、答案、详解）、答案文档、「详解」勾选。

---

## 问题陈述

**现状**：答案文档只有完整等式，没有过程；部分答案没化到最简（如 `4 : 8 化简＝` 的答案有时是 `2:4`，还有 `2/4`、`889.0`、`1a`、`√4` 这类写法）。
**问题**：孩子知道答案却不知道为什么，仍要问人；没化简的答案会让对答案的人误判。
**成功标准**：五到九年级 57 种题型随机生成的每道题都有依据和分步过程；133 种题型的答案不再出现没化到最简的写法。

---

## 包含（In Scope）

- 参数输入页「详解」勾选：依赖「同时导出答案」、一到四年级显示但不能勾、软件不关就记住 — 原文出处：`backlog/feat-answer-explanation/stories.md#US-01`
- 答案文档先答案后详解，三处题号一致，加题号后版式不变 — 原文出处：`backlog/feat-answer-explanation/stories.md#US-02`
- 五、六年级 24 种题型的详解内容 — 原文出处：`backlog/feat-answer-explanation/stories.md#US-03`
- 七到九年级 33 种题型的详解内容 — 原文出处：`backlog/feat-answer-explanation/stories.md#US-04`
- 旧答案化到最简，涉及 14 种单项题型及包含它们的综合练习 — 原文出处：`backlog/feat-answer-explanation/stories.md#US-05`

用户已定的样式（2026-12-28，题号空格为 2026-12-29）：题号写成 `1.`，算式以数字开头时题号后空一格；每页都从 1 开始，多页时三处都写明是试卷的第几页；详解分两栏排；多页时全部答案在前、全部详解在后，详解按试卷页分组。

---

## 不包含

- 一到四年级的详解
- 预览弹窗显示详解或题号（仍只显示完整等式）
- 单独生成一份详解文档
- 改动出题方式、数字范围和难度

---

## 约束

- **功能约束**：不勾「详解」时，试卷和答案文档与现在一致，唯一例外是改对的答案写法。
- **版式约束**：加题号后仍是每行 4 题，不折行、不裁切；每页 100 题时试卷每页仍排在一页 A4 内。
- **容量约束**：每页 200 题、50 页勾选「详解」能生成，且 WPS 能打开；微软 Word 不在本次验收范围，交付时写明没有验证。
- **数据约束**：不联网，不保存「详解」勾选到磁盘。
- **依赖声明**：改动跨 `question-generation`（答案写法、详解内容）、`paper-export`（题号、详解段）、`desktop-ui`（勾选项）三个 Feature，逐处影响见 [coverage.md](coverage.md)；主线 `specs/storylines/paper-generation-flow.md` 步骤 3、4、5 同步更新。

---

<!-- Delivery：D-005-feat-answer-explanation | Backlog 条目：backlog/feat-answer-explanation/_index.md -->
<!-- 创建于：2026-12-26 | G1 审查于：2026-12-26，2026-12-28 因题号改为每页重新编重新批准，2026-12-29 因改为只用 WPS 验收重新批准 -->

## 信源清单

<!-- sources-manifest:begin -->
### D-005-feat-answer-explanation @ 2026-12-26

- specs：`sdlc/backlog/feat-answer-explanation/stories.md#US-01`（US-01 ~ US-05 全部 AC 与「不在本次 Backlog 条目范围」）
- specs：`sdlc/specs/storylines/paper-generation-flow.md#步骤`（步骤 3 ~ 6）、`sdlc/specs/storylines/paper-generation-flow.md#Context`（单机应用，不联网）
- specs：`sdlc/specs/features/question-generation/behaviors/_index.md#Rule-索引`、`sdlc/specs/features/question-generation/contracts.md#公共数据结构`、`sdlc/specs/features/question-generation/algorithms.md#ALG-001`、`sdlc/specs/features/question-generation/ui/views/_index.md#索引`
- specs：`sdlc/specs/features/paper-export/behaviors/_index.md#Rule-索引`、`sdlc/specs/features/paper-export/contracts.md#DOCX-固定文本与版式常量`（4 列表格、文件名）、`sdlc/specs/features/paper-export/algorithms.md#ALG-001`、`sdlc/specs/features/paper-export/ui/views/_index.md#索引`
- specs：`sdlc/specs/features/desktop-ui/behaviors/_index.md#Rule-索引`、`sdlc/specs/features/desktop-ui/contracts.md#公共数据结构`、`sdlc/specs/features/desktop-ui/ui/views/_index.md#索引`、`sdlc/specs/features/desktop-ui/storylines/_index.md#Storyline-索引`、`sdlc/specs/features/desktop-ui/algorithms.md#ALG-001`
- code：`src/main/java/com/mathquestion/generator/QuestionGenerator.java:1257`（化简比答案直接用未约分的 a:b）
- code：`src/main/java/com/mathquestion/generator/DocxGenerator.java:275`（单元格没有题号）
<!-- sources-manifest:end -->
