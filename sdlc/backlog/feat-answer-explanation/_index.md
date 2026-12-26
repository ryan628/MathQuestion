---
slug: feat-answer-explanation
status: collected
priority: P2
feature_type: functional
created_at: 2026-12-26
updated_at: 2026-12-26
intake_skipped: false
lineage_kind: none
assigned_to: null
knowledge_capture_backlog: null
---

# 答案增加详解选项（详细步骤 + 所用定理或公式）

**slug**：feat-answer-explanation
**优先级**：P2（暂定，待 Triage 确认）
**类型**：functional（暂定，待 Triage 确认）
**状态**：collected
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

待 Triage 填写。收集阶段的已知事实：按题型契约中的各学期数量相加，五年级到九年级共 57 种题型。

---

## 备注

- 需求来源：用户自己想到的新功能（非使用者反馈，非返工）。
- 负责人：暂不分派。
- `[AI推断-待确认]` 「详解」选项默认不勾选，不勾选时答案文档与现在一致。依据：需求原文为「选项」。

---

## 信源清单

<!-- sources-manifest:begin -->
### feat-answer-explanation @ 2026-12-26

- 对话：2026-12-26 收集阶段问答
- specs：`sdlc/specs/features/paper-export/behaviors/answer-export.gherkin#SC-23`（同时导出答案）
- specs：`sdlc/specs/features/paper-export/contracts.md`（答案卷使用完整等式）
- specs：`sdlc/specs/features/question-generation/contracts.md#公共数据结构`（Question 字段、各学期题型数量）
<!-- sources-manifest:end -->
