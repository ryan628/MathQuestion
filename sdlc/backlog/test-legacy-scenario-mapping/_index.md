---
slug: test-legacy-scenario-mapping
status: collected
priority: P2
feature_type: nfr
related_features: [question-generation, paper-export, desktop-ui]
created_at: 2027-01-02
updated_at: 2027-01-02
intake_skipped: false
lineage_kind: followup
delivery_ref: D-005-feat-answer-explanation
assigned_to: null
knowledge_capture_backlog: null
---

# 梳理早期场景与测试的对应关系，并消除重复编号

**slug**：test-legacy-scenario-mapping
**优先级**：P2（AI 暂定，排期时由用户确认）
**类型**：nfr
**状态**：collected
**创建于**：2027-01-02
**更新于**：2027-01-02

---

## Intake 覆盖账本（五问留痕）

| 五问 | 状态 | 覆盖来源 |
|------|------|---------|
| 用户 | covered | 验收审核：看验收报告做决定的人、维护测试的开发者 |
| 场景 | covered | 验收审核：想知道原有功能哪些没测时，报告答不上来 |
| 任务 | covered | 验收审核：逐条对应场景和测试，并让编号不重复 |
| 成功判据 | covered | 每条早期场景都标明对应的测试或「没有测」；同一编号只指一条场景 |
| 边界 | covered | 验收审核中用户的选择：记入待办，以后单独梳理测试和编号 |

---

## 产品意图（Product Intent）

**当前情境与痛点**：

- 最早整理规格时留下的 122 条 `BH-` 场景没有和测试逐条对应。一部分已被现有测试覆盖，但不知道具体有多少条没测。
- SC-60 ~ SC-67 在「界面」和「出题」两个功能里各有一条，指的是不同场景。对账脚本只看编号，会漏报没测的场景。

**产品承诺**：验收报告能直接列出哪些原有功能没有测试，不再需要人工按「功能 + 编号」重新核对。

**本次不解决**：不改软件功能。梳理后发现没测的场景，补不补测试另行决定。

---

## 存量 Backlog 关联扫描

| 候选条目 | 关系 | 证据 | 处置 |
|----------|------|------|------|
| spec-explanation-error-contract | related | 都来自同一次验收，一个补规格，一个梳理测试 | 各自独立 |

**结论**：新建独立条目。

---

## 影响分析

**业务影响**：中。不影响现在使用，但以后改动时不容易发现原有功能被改坏。
**技术风险**：中。改编号要同步改规格、用例和测试里的引用，漏改会让对应关系出错。
**依赖关系**：无。
**粗粒度估算**：小 Feature

---

## 备注

重复编号所在位置：

- 界面：`choose-answer-explanation.gherkin`（SC-60 ~ SC-67）
- 出题：`junior-high-random-variants.gherkin`（SC-60 ~ SC-62）、`grade-mixed-quiz.gherkin`（SC-63、SC-64）、`explain-answers-grade5-6.gherkin`（SC-65 ~ SC-67）

---

## 信源清单

<!-- sources-manifest:begin -->
### test-legacy-scenario-mapping @ 2027-01-02

- specs：`sdlc/specs/features/desktop-ui/behaviors/choose-answer-explanation.gherkin#SC-60`
- specs：`sdlc/specs/features/question-generation/behaviors/junior-high-random-variants.gherkin#SC-60`
- specs：`sdlc/specs/features/question-generation/behaviors/grade-mixed-quiz.gherkin#SC-63`
- specs：`sdlc/specs/features/question-generation/behaviors/explain-answers-grade5-6.gherkin#SC-65`
- 验收报告：答案详解交付的本机验收报告（2026-12-31），122 条的数字取自其中
<!-- sources-manifest:end -->
