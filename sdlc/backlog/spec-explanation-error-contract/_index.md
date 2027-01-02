---
slug: spec-explanation-error-contract
status: collected
priority: P3
feature_type: fix
related_features: [question-generation]
created_at: 2027-01-02
updated_at: 2027-01-02
intake_skipped: false
lineage_kind: followup
delivery_ref: D-005-feat-answer-explanation
assigned_to: null
knowledge_capture_backlog: null
origin_delivery: D-005-feat-answer-explanation
defect_phase: pre-release
---

# 接口说明补上「详解拼不出来时怎么办」

**slug**：spec-explanation-error-contract
**优先级**：P3（AI 暂定，排期时由用户确认）
**类型**：fix
**状态**：collected
**创建于**：2027-01-02
**更新于**：2027-01-02

---

## Intake 覆盖账本（五问留痕）

| 五问 | 状态 | 覆盖来源 |
|------|------|---------|
| 用户 | covered | 验收审核：以后改详解代码、只看规格的开发者 |
| 场景 | covered | 验收审核：代码里有出错兜底，接口说明没有写 |
| 任务 | covered | 验收审核：把已有的兜底行为写进接口说明 |
| 成功判据 | covered | 接口说明与代码一致：记日志、题目照常返回、详解为空 |
| 边界 | covered | 验收审核中用户的选择：保持现状，记入待办，下次改到这里时补上 |

---

## 产品意图（Product Intent）

**当前情境与痛点**：拼详解出错时，代码会记日志，题目照常返回，详解为空。接口说明的「详解」段只写了「没有详解时返回 null」，没有写出错的情况。只看规格的人可能会去掉这层保护，导致一道题的详解出错就出不了整张卷子。

**产品承诺**：规格写清这条行为，以后重写代码时不会丢。

**本次不解决**：不改代码行为，不改详解内容。

---

## 存量 Backlog 关联扫描

| 候选条目 | 关系 | 证据 | 处置 |
|----------|------|------|------|
| feat-answer-explanation | related | 详解功能由它引入 | 新建独立条目 |

**结论**：新建独立条目。

---

## 影响分析

**业务影响**：低。用户现在看到的行为不变。
**技术风险**：低。只补一段规格。
**依赖关系**：无。建议下次改到「详解」相关代码时一起做。
**粗粒度估算**：微改动

---

## 信源清单

<!-- sources-manifest:begin -->
### spec-explanation-error-contract @ 2027-01-02

- specs：`sdlc/specs/features/question-generation/contracts.md#详解`
- code：`src/main/java/com/mathquestion/generator/ExplanationBuilder.java:103`、`src/main/java/com/mathquestion/generator/ExplanationBuilder.java:111`
<!-- sources-manifest:end -->
