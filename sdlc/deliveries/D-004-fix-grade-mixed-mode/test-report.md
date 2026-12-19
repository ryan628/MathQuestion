---
generated_by: aggregate-test-report.js
generated_at: 2026-12-19T07:02:37.862Z
delivery: D-004-fix-grade-mixed-mode
active_stage: DF
stage_evidence: {"TEST-com.mathquestion.generator.AllFeaturesVerificationTest.xml:3b93cb767042ede5b9f5a546e128e810544e7385c33541a26a39b404514755a5":"DF","TEST-com.mathquestion.generator.ExporterTest.xml:fd416a8716f27ab033e7bc68723103ce3a5379056b30faa67f1be53358d797ae":"DF","TEST-com.mathquestion.generator.GradeMixedQuizTest.xml:4222902292c527302c03ce12889167604a1dee2bd4363a73216a919cc67223ff":"DF","TEST-com.mathquestion.generator.QuestionGeneratorTest.xml:2ed4af7908e3617ccfd1c3cc7f535b98422321be99986933802c9f819a7a04db":"DF","TEST-com.mathquestion.model.GradeTest.xml:e52d70007683329cd0d05d6b69e9e2e0cd01a73adadb87b5b023c5edcf1e851b":"DF","TEST-com.mathquestion.ui.MainViewMixedModeUiTest.xml:a0297ed49e4dc31bab0c730fd78280e58fbd5ee8a071ca90f24598bbada3e054":"DF"}
unassigned_evidence: []
denominator_blob_hash: 79f72d4bf2b61278017cfd8a99bdc88661d239f3
denominator_drift: none
evidence_fingerprint: 13ba541808b3efa5eaa144d6ea6a1dd8ce1c3f7d9f17a480e50827701e820391
exemption_list_hash: (empty)
---

# test-report（五态对账，脚本机械聚合 — 禁手写）

> 数据源仅为归档 junit + test-run-log.jsonl（不采信 AI 手填数字）；数字修正正道 = 改输入重跑聚合。

<!-- stage:DF:begin -->
## 阶段1·DF

> verify 期间本报告是 AI 的工作清单（失败默认走 bug 分类 → 回环修绿）；
> 待豁免清单的出示时机 = G4 送审时刻且仅此一处。

### 五态对账表

| TC-ID | layer | 状态 | 证据（junit 文件） | source shard |
|-------|-------|------|--------------------|--------------|
| TC-API-FUNCTIONAL-001 | api | 通过 | TEST-com.mathquestion.generator.GradeMixedQuizTest.xml | question-generation/grade-mixed-quiz |
| TC-API-BOUNDARY-001 | api | 通过 | TEST-com.mathquestion.generator.QuestionGeneratorTest.xml | question-generation/grade-mixed-quiz |
| TC-API-FUNCTIONAL-002 | api | 通过 | TEST-com.mathquestion.generator.GradeMixedQuizTest.xml | question-generation/grade-mixed-quiz |
| TC-UI-FUNCTIONAL-001 | ui | 通过 | TEST-com.mathquestion.ui.MainViewMixedModeUiTest.xml | question-generation/grade-mixed-quiz |
| TC-UI-FUNCTIONAL-002 | ui | 通过 | TEST-com.mathquestion.ui.MainViewMixedModeUiTest.xml | question-generation/grade-mixed-quiz |
| TC-UI-FUNCTIONAL-003 | ui | 通过 | TEST-com.mathquestion.ui.MainViewMixedModeUiTest.xml | question-generation/grade-mixed-quiz |
| TC-UI-FUNCTIONAL-004 | ui | 通过 | TEST-com.mathquestion.ui.MainViewMixedModeUiTest.xml | question-generation/grade-mixed-quiz |
| TC-API-FUNCTIONAL-001 | api | 通过 | TEST-com.mathquestion.generator.ExporterTest.xml | paper-export/answer-export |
| TC-API-FUNCTIONAL-002 | api | 通过 | TEST-com.mathquestion.generator.ExporterTest.xml | paper-export/answer-export |
| TC-UI-FUNCTIONAL-001 | ui | 通过 | TEST-com.mathquestion.ui.MainViewMixedModeUiTest.xml | paper-export/answer-export |
| TC-API-FUNCTIONAL-003 | api | 通过 | TEST-com.mathquestion.generator.ExporterTest.xml | paper-export/answer-export |
| TC-UI-FUNCTIONAL-002 | ui | 通过 | TEST-com.mathquestion.ui.MainViewMixedModeUiTest.xml | paper-export/answer-export |
| TC-API-FUNCTIONAL-004 | api | 通过 | TEST-com.mathquestion.generator.ExporterTest.xml | paper-export/answer-export |
| TC-API-BOUNDARY-001 | api | 通过 | TEST-com.mathquestion.model.GradeTest.xml | paper-export/answer-export |
| TC-API-BOUNDARY-005 | api | 通过 | TEST-com.mathquestion.generator.ExporterTest.xml | paper-export/answer-export |
| TC-UI-FUNCTIONAL-003 | ui | 通过 | TEST-com.mathquestion.ui.MainViewMixedModeUiTest.xml | paper-export/answer-export |
| TC-API-FUNCTIONAL-005 | api | 通过 | TEST-com.mathquestion.generator.ExporterTest.xml | paper-export/answer-export |
| TC-API-BOUNDARY-002 | api | 通过 | TEST-com.mathquestion.generator.ExporterTest.xml | paper-export/answer-export |
| TC-API-BOUNDARY-004 | api | 通过 | TEST-com.mathquestion.generator.ExporterTest.xml | paper-export/answer-export |
| TC-UI-FUNCTIONAL-004 | ui | 通过 | TEST-com.mathquestion.ui.MainViewMixedModeUiTest.xml | paper-export/answer-export |
| TC-API-FUNCTIONAL-006 | api | 通过 | TEST-com.mathquestion.generator.ExporterTest.xml | paper-export/answer-export |
| TC-API-FUNCTIONAL-007 | api | 通过 | TEST-com.mathquestion.generator.ExporterTest.xml | paper-export/answer-export |
| TC-UI-FUNCTIONAL-005 | ui | 通过 | TEST-com.mathquestion.ui.MainViewMixedModeUiTest.xml | paper-export/answer-export |
| TC-API-FUNCTIONAL-008 | api | 通过 | TEST-com.mathquestion.generator.ExporterTest.xml | paper-export/answer-export |
| TC-API-BOUNDARY-003 | api | 通过 | TEST-com.mathquestion.generator.ExporterTest.xml | paper-export/answer-export |
| TC-UI-FUNCTIONAL-006 | ui | 通过 | TEST-com.mathquestion.ui.MainViewMixedModeUiTest.xml | paper-export/answer-export |
| TC-API-EXCEPTION-001 | api | 通过 | TEST-com.mathquestion.generator.ExporterTest.xml | paper-export/answer-export |
| TC-UI-FUNCTIONAL-001 | ui | 通过 | TEST-com.mathquestion.ui.MainViewMixedModeUiTest.xml | desktop-ui/grade-mixed-mode |
| TC-UI-FUNCTIONAL-002 | ui | 通过 | TEST-com.mathquestion.ui.MainViewMixedModeUiTest.xml | desktop-ui/grade-mixed-mode |
| TC-UI-FUNCTIONAL-003 | ui | 通过 | TEST-com.mathquestion.ui.MainViewMixedModeUiTest.xml | desktop-ui/grade-mixed-mode |
| TC-UI-FUNCTIONAL-004 | ui | 通过 | TEST-com.mathquestion.ui.MainViewMixedModeUiTest.xml | desktop-ui/grade-mixed-mode |
| TC-UI-FUNCTIONAL-005 | ui | 通过 | TEST-com.mathquestion.ui.MainViewMixedModeUiTest.xml | desktop-ui/grade-mixed-mode |
| TC-UI-FUNCTIONAL-006 | ui | 通过 | TEST-com.mathquestion.ui.MainViewMixedModeUiTest.xml | desktop-ui/grade-mixed-mode |
| TC-UI-FUNCTIONAL-007 | ui | 通过 | TEST-com.mathquestion.ui.MainViewMixedModeUiTest.xml | desktop-ui/grade-mixed-mode |
| TC-UI-FUNCTIONAL-008 | ui | 通过 | TEST-com.mathquestion.ui.MainViewMixedModeUiTest.xml | desktop-ui/grade-mixed-mode |
| TC-UI-FUNCTIONAL-012 | ui | 通过 | TEST-com.mathquestion.ui.MainViewMixedModeUiTest.xml | desktop-ui/grade-mixed-mode |
| TC-UI-BOUNDARY-001 | ui | 通过 | TEST-com.mathquestion.ui.MainViewMixedModeUiTest.xml | desktop-ui/grade-mixed-mode |
| TC-UI-IDEMPOTENT-001 | ui | 通过 | TEST-com.mathquestion.ui.MainViewMixedModeUiTest.xml | desktop-ui/grade-mixed-mode |
| TC-UI-FUNCTIONAL-009 | ui | 通过 | TEST-com.mathquestion.ui.MainViewMixedModeUiTest.xml | desktop-ui/grade-mixed-mode |
| TC-UI-FUNCTIONAL-010 | ui | 通过 | TEST-com.mathquestion.ui.MainViewMixedModeUiTest.xml | desktop-ui/grade-mixed-mode |
| TC-UI-FUNCTIONAL-011 | ui | 通过 | TEST-com.mathquestion.ui.MainViewMixedModeUiTest.xml | desktop-ui/grade-mixed-mode |
| TC-UI-EXCEPTION-001 | ui | 通过 | TEST-com.mathquestion.ui.MainViewMixedModeUiTest.xml | desktop-ui/grade-mixed-mode |

计数：通过 42 · 失败 0 · skip 0 · flaky 0 · 未执行 0（分母 42，恒 = test-plan 全量）

### 待豁免聚合清单

待豁免聚合清单：空（全量分母下执行面全通过，且无修前红核验失败项）——G4 零新增打扰。
<!-- exemption-list:begin -->
<!-- exemption-list:end -->

### 零实证 SC 三态清单

> 呈现轴：分母 = behaviors SC 全集（非 covers 列）；不进清单 hash、不触发机械 BLOCK（防「为过闸补写恒真 TC」反向激励）。随 G4 评审页呈现供 Human 过目。

| SC | 三态 | 依据 |
|----|------|------|
| SC-22 | 零实证 | 无任何 TC 映射 |
| SC-23 | 有 TC 且全绿 | TC-API-FUNCTIONAL-001 TC-API-FUNCTIONAL-002 TC-UI-FUNCTIONAL-001 |
| SC-24 | 有 TC 且全绿 | TC-API-FUNCTIONAL-003 TC-UI-FUNCTIONAL-002 |
| SC-25 | 有 TC 且全绿 | TC-API-FUNCTIONAL-004 TC-API-BOUNDARY-001 TC-API-BOUNDARY-005 TC-UI-FUNCTIONAL-003 |
| SC-26 | 有 TC 且全绿 | TC-API-BOUNDARY-005 TC-API-FUNCTIONAL-005 TC-API-BOUNDARY-002 TC-API-BOUNDARY-004 TC-UI-FUNCTIONAL-004 |
| SC-27 | 有 TC 且全绿 | TC-API-BOUNDARY-005 TC-API-BOUNDARY-002 TC-API-FUNCTIONAL-006 TC-API-FUNCTIONAL-007 TC-UI-FUNCTIONAL-005 |
| SC-28 | 有 TC 且全绿 | TC-API-FUNCTIONAL-008 TC-API-BOUNDARY-003 TC-UI-FUNCTIONAL-006 |
| SC-48 | 零实证 | 无任何 TC 映射 |
| SC-49 | 零实证 | 无任何 TC 映射 |
| SC-50 | 有 TC 且全绿 | TC-UI-FUNCTIONAL-001 TC-UI-IDEMPOTENT-001 |
| SC-51 | 有 TC 且全绿 | TC-UI-FUNCTIONAL-002 TC-UI-BOUNDARY-001 |
| SC-52 | 有 TC 且全绿 | TC-UI-FUNCTIONAL-003 TC-UI-BOUNDARY-001 |
| SC-53 | 有 TC 且全绿 | TC-UI-FUNCTIONAL-004 TC-UI-IDEMPOTENT-001 |
| SC-54 | 有 TC 且全绿 | TC-UI-FUNCTIONAL-005 |
| SC-55 | 有 TC 且全绿 | TC-UI-FUNCTIONAL-006 |
| SC-56 | 有 TC 且全绿 | TC-UI-FUNCTIONAL-007 TC-UI-FUNCTIONAL-008 |
| SC-57 | 有 TC 且全绿 | TC-UI-FUNCTIONAL-012 |
| SC-60 | 零实证 | 无任何 TC 映射 |
| SC-61 | 零实证 | 无任何 TC 映射 |
| SC-62 | 零实证 | 无任何 TC 映射 |
| SC-63 | 有 TC 且全绿 | TC-API-FUNCTIONAL-001 TC-API-BOUNDARY-001 TC-UI-FUNCTIONAL-001 |
| SC-64 | 有 TC 且全绿 | TC-API-FUNCTIONAL-002 TC-UI-FUNCTIONAL-002 TC-UI-FUNCTIONAL-003 TC-UI-FUNCTIONAL-004 |

### 缺凭据归因固定段（机械产出——生成器 credential-fixed-section，勿手改）

- 数据源指纹：8b3dce724e340acb29f258fe0285f4c47e83d6fd104471b421e9c06f51943a0e

- 归因条目：无（本轮无缺凭据未执行项）

- declared-gap：无

<!-- stage:DF:end -->

