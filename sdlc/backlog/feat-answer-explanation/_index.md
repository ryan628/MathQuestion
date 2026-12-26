---
slug: feat-answer-explanation
status: triaged
priority: P1
feature_type: cross-feature
related_features: [question-generation, paper-export, desktop-ui]
created_at: 2026-12-26
updated_at: 2026-12-26
intake_skipped: false
lineage_kind: none
assigned_to: null
knowledge_capture_backlog: null
impact_analysis:
  features: [question-generation, paper-export, desktop-ui]
  complexity: Feature
---

# 答案增加详解选项（详细步骤 + 所用定理或公式）

**slug**：feat-answer-explanation
**优先级**：P1（2026-12-26 确认）
**类型**：新功能，跨三个 Feature（cross-feature）
**状态**：triaged
**创建于**：2026-12-26
**更新于**：2026-12-26

---

## Intake 覆盖账本（五问留痕）

| 五问 | 状态 | 覆盖来源 |
|------|------|---------|
| 用户 | covered | 第 1 轮回答：不会做题的小朋友 |
| 场景 | covered | 第 1 轮回答：自学时使用 |
| 任务 | covered | 初始输入：答案增加详细步骤和使用定理或公式选项 |
| 成功判据 | covered | 第 2 轮回答：先写用到的公式或定理，再逐步写算式，每步注明依据 |
| 边界 | covered | 第 1 轮回答：从小学五年级开始有详解；补充确认：只放答案文档 |

---

## 产品意图（Product Intent）

**目标用户**：五年级及以上、遇到不会做的题需要自学的孩子。

**当前情境与痛点**：
> 当 孩子 处于 自学、对照答案 的情境时，
> 面临 答案文档只有完整等式，没有过程和依据 的障碍，
> 导致 只知道结果，不知道这一步为什么这样算。

**用户真正想完成的任务**：对着答案自己看懂每道题怎么做、用了什么公式或定理。

**产品承诺**：选择详解后，五年级到九年级的每道题在答案文档中先列出所用公式或定理，再逐步写出算式，每步注明依据。

示例（`3x＋5＝20`）：
- 所用依据：等式的性质
- 两边同时减 5，得 `3x＝15`
- 两边同时除以 3，得 `x＝5`

**本次不解决**：
- 一年级到四年级的详解
- 软件内预览弹窗显示详解（仍只显示完整等式）

---

## 存量 Backlog 关联扫描

| 候选条目 | 关系 | 证据 | 处置 |
|----------|------|------|------|
| feat-answer-docx | related | 已完成的「同时导出答案」功能，本条目在其产出的答案文档里增加详解；原条目不含步骤和公式 | 新建独立，不归并进已完成条目 |
| feat-grade-mixed-quiz | reference | 年级综合模式也会导出答案文档，五年级及以上的综合卷同样涉及详解 | 仅参考，不建立依赖 |

**结论**：新建独立条目，与 feat-answer-docx 为 related 关系。

---

## 影响分析

**业务影响**：高 — 自学的孩子目前只能看到完整等式，看不到过程；本条目覆盖五到九年级全部 57 种题型（五年级 13、六年级 11、七年级 13、八年级 12、九年级 8）。
**技术风险**：中 — 57 种题型都要各自产出步骤和依据，内容量大，且步骤结果必须与随机生成的答案一致；现在题目只有算式和答案两个字段，没有步骤信息。
**影响范围**：
- 题目生成（question-generation）：为五到九年级题型产出所用依据和逐步算式；修正 14 种题型的答案写法（含三年级 4 种）
- 试卷导出（paper-export）：答案文档在答案表后增加详解部分；勾选详解时试卷和答案增加题号
- 桌面界面（desktop-ui）：参数输入页增加「详解」勾选项

**依赖关系**：无未完成的前置条目，无外部服务依赖；基于已上线的「同时导出答案」和「年级综合」功能。当前没有进行中的交付，无范围冲突。
**粗粒度估算**：Feature（多条故事、跨三个 Feature）

---

## Spec 交叉验证（Triage）

**相关 Feature**：question-generation、paper-export、desktop-ui

**关键 Spec 证据**：
- `answer-export.gherkin` SC-23、SC-24：勾选「同时导出答案」才生成答案文档，规格中没有详解
- `paper-export/contracts.md`：答案卷使用完整等式，4 列表格、单元格不换行，放不下多行步骤
- `question-generation/contracts.md`：题目只有算式和答案两个字段

- `question-generation/algorithms.md`：分数除法应约成最简、能整除时写整数；源码 `QuestionGenerator.java:1227` 会输出 `1/1`，与规格不符

**判定**：以功能增强为主（详解是规格未覆盖的新能力），附带修正 14 种题型的旧答案写法（US-05）

**需要同步修改的现有规格**：`question-generation/algorithms.md` 第 42 行写明同分母分数加法的答案为「和/分母」，不约分；按 US-05 改为约成最简分数，在 Define 阶段更新

**发现的规格缺口（既有）**：`pc-count-input.md` 没有记录已上线的「同时导出答案」勾选框（源码 `MainView.java:405` 有）。本条目会改同一处界面，Define 阶段一并补上。

---

## Triage 确认记录（2026-12-26）

| 问题 | 用户选择 |
|------|---------|
| 详解怎么排 | 先答案后详解：保留 4 列答案表，后面另起一页按题号逐题写详解 |
| 与「同时导出答案」的关系 | 勾了答案才能勾详解，默认不勾；不勾时答案文档和现在一样 |
| 一到四年级怎么显示 | 显示但不能勾，写明「五年级起支持」 |
| 优先级和范围 | P1，57 种题型一条整体做 |
| 写法不规范的旧答案 | 共 14 种题型，并入本条目一起修：未约分或未化简 8 种（三年级同分母分数加、减，五年级分数加减混合，六年级分数除法、求倒数、化简比，七年级合并同类项，八年级二次根式乘除），小数末尾多 0 的 6 种 |
| 题号 | 勾选「详解」时试卷和答案表都加题号，每行 4 题、100 题一页的版式不变 |
| 是否记住「详解」勾选 | 软件不关闭就记住，与「同时导出答案」一致 |

---

## 备注

- 需求来源：用户自己想到的新功能（非使用者反馈，非返工）。
- 负责人：暂不分派。
- 「详解」默认不勾选，不勾选时答案文档与现在一致（2026-12-26 用户确认）。
- 产品意图中的 `3x＋5＝20` 只示范详解写法；现有题型不会出这道题，实际的两步方程形如 `3x－5＝10`（七年级下册）。

---

## 信源清单

<!-- sources-manifest:begin -->
### feat-answer-explanation @ 2026-12-26

- 对话：2026-12-26 收集阶段问答
- specs：`sdlc/specs/features/paper-export/behaviors/answer-export.gherkin#SC-23`（同时导出答案）
- specs：`sdlc/specs/features/paper-export/contracts.md`（答案卷使用完整等式）
- specs：`sdlc/specs/features/question-generation/contracts.md#公共数据结构`（Question 字段、各学期题型数量）
- specs：`sdlc/specs/features/desktop-ui/ui/views/pc-count-input.md`（参数输入页现有控件）
- specs：`sdlc/specs/storylines/paper-generation-flow.md`（出卷主线）
- code：`src/main/java/com/mathquestion/generator/DocxGenerator.java:275`（文档中没有题号）
- code：`src/main/java/com/mathquestion/ui/MainView.java:405`（「同时导出答案」勾选框）
<!-- sources-manifest:end -->
