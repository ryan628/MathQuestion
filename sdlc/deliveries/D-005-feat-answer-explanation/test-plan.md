---
generated_by: generate-test-plan.js
generated_at: 2026-12-31T14:13:37.319Z
delivery: D-005-feat-answer-explanation
denominator_blob_hash: b19e5e8fc9a8fe933c5539cfe62d5c5571cbb94d
denominator_sources:
  - path: sdlc/specs/features/question-generation/test/explain-answers-grade5-6/test-cases.md
    blob_hash: c9185d5f66487973f825873c0bc219817b4eb207
  - path: sdlc/specs/features/question-generation/test/explain-answers-grade7-9/test-cases.md
    blob_hash: c281cacddd6ef0a83e5d5aef00918f2906e3e307
  - path: sdlc/specs/features/question-generation/test/grade-mixed-quiz/test-cases.md
    blob_hash: b941947cbd741b7858a70943e546ca4394661f5b
  - path: sdlc/specs/features/question-generation/test/simplest-form-answers/test-cases.md
    blob_hash: f01f7c175f189c2a9a7477d6b5743992e946ec55
  - path: sdlc/specs/features/paper-export/test/answer-explanation-export/test-cases.md
    blob_hash: bef612079999b9840134505d9c78f98bacd711b1
  - path: sdlc/specs/features/paper-export/test/answer-export/test-cases.md
    blob_hash: 609c202034dff7b1023c7a20795198616d265449
  - path: sdlc/specs/features/paper-export/test/docx-math-rendering/test-cases.md
    blob_hash: 8a1d4e82cfa186df6a513215a04d5d4f60d0bdb7
  - path: sdlc/specs/features/desktop-ui/test/choose-answer-explanation/test-cases.md
    blob_hash: 86f53f120235ba350213159568a73b854bcb0bb9
  - path: sdlc/specs/features/desktop-ui/test/grade-mixed-mode/test-cases.md
    blob_hash: ee5831630d85a6d5c59be85d0bc48afb4f77db0f
---

# test-plan（应跑分母，脚本机械生成 — 禁手写）

> 分母 = test-cases.md 主表 + Extension TC 全量（api/ui 两 layer；unit 线不进）。
> 单文件全量分母，不随切片执行缩减；数字修正正道 = 改 test-cases.md 后重跑本脚本。

## TC 分母表

| TC-ID | layer | covers (SC) | source shard |
|-------|-------|-------------|--------------|
| TC-API-FUNCTIONAL-001 | api | SC-65 | question-generation/explain-answers-grade5-6 |
| TC-API-IDEMPOTENT-001 | api | SC-65 | question-generation/explain-answers-grade5-6 |
| TC-API-FUNCTIONAL-002 | api | SC-66 | question-generation/explain-answers-grade5-6 |
| TC-API-FUNCTIONAL-003 | api | SC-66 | question-generation/explain-answers-grade5-6 |
| TC-API-FUNCTIONAL-004 | api | SC-67 | question-generation/explain-answers-grade5-6 |
| TC-API-FUNCTIONAL-005 | api | SC-67 | question-generation/explain-answers-grade5-6 |
| TC-API-FUNCTIONAL-006 | api | SC-68 | question-generation/explain-answers-grade5-6 |
| TC-API-FUNCTIONAL-007 | api | SC-68 | question-generation/explain-answers-grade5-6 |
| TC-API-FUNCTIONAL-008 | api | SC-69 | question-generation/explain-answers-grade5-6 |
| TC-API-FUNCTIONAL-009 | api | SC-69 | question-generation/explain-answers-grade5-6 |
| TC-API-BOUNDARY-001 | api | SC-70 | question-generation/explain-answers-grade5-6 |
| TC-API-BOUNDARY-002 | api | SC-70 | question-generation/explain-answers-grade5-6 |
| TC-API-BOUNDARY-003 | api | SC-70 | question-generation/explain-answers-grade5-6 |
| TC-API-BOUNDARY-004 | api | (EXT) | question-generation/explain-answers-grade5-6 |
| TC-API-FUNCTIONAL-010 | api | (EXT) | question-generation/explain-answers-grade5-6 |
| TC-API-FUNCTIONAL-001 | api | SC-71 | question-generation/explain-answers-grade7-9 |
| TC-API-IDEMPOTENT-001 | api | SC-71 | question-generation/explain-answers-grade7-9 |
| TC-API-FUNCTIONAL-002 | api | SC-72 | question-generation/explain-answers-grade7-9 |
| TC-API-FUNCTIONAL-003 | api | SC-72 | question-generation/explain-answers-grade7-9 |
| TC-API-FUNCTIONAL-004 | api | SC-73 | question-generation/explain-answers-grade7-9 |
| TC-API-FUNCTIONAL-005 | api | SC-73 | question-generation/explain-answers-grade7-9 |
| TC-API-FUNCTIONAL-006 | api | SC-74 | question-generation/explain-answers-grade7-9 |
| TC-API-FUNCTIONAL-007 | api | SC-74 | question-generation/explain-answers-grade7-9 |
| TC-API-FUNCTIONAL-008 | api | SC-75 | question-generation/explain-answers-grade7-9 |
| TC-API-FUNCTIONAL-009 | api | SC-76 | question-generation/explain-answers-grade7-9 |
| TC-API-FUNCTIONAL-010 | api | SC-76 | question-generation/explain-answers-grade7-9 |
| TC-API-FUNCTIONAL-011 | api | SC-77 | question-generation/explain-answers-grade7-9 |
| TC-API-BOUNDARY-001 | api | SC-78 | question-generation/explain-answers-grade7-9 |
| TC-API-BOUNDARY-002 | api | SC-78 | question-generation/explain-answers-grade7-9 |
| TC-API-BOUNDARY-003 | api | SC-78 | question-generation/explain-answers-grade7-9 |
| TC-API-FUNCTIONAL-012 | api | SC-79 | question-generation/explain-answers-grade7-9 |
| TC-API-FUNCTIONAL-013 | api | SC-80 | question-generation/explain-answers-grade7-9 |
| TC-API-FUNCTIONAL-014 | api | SC-80 | question-generation/explain-answers-grade7-9 |
| TC-API-FUNCTIONAL-001 | api | SC-63 | question-generation/grade-mixed-quiz |
| TC-API-BOUNDARY-001 | api | SC-63 | question-generation/grade-mixed-quiz |
| TC-API-FUNCTIONAL-002 | api | SC-64 | question-generation/grade-mixed-quiz |
| TC-UI-FUNCTIONAL-001 | ui | SC-63 | question-generation/grade-mixed-quiz |
| TC-UI-FUNCTIONAL-002 | ui | SC-64 | question-generation/grade-mixed-quiz |
| TC-UI-FUNCTIONAL-003 | ui | SC-64 | question-generation/grade-mixed-quiz |
| TC-UI-FUNCTIONAL-004 | ui | SC-64 | question-generation/grade-mixed-quiz |
| TC-API-FUNCTIONAL-001 | api | SC-81 | question-generation/simplest-form-answers |
| TC-API-FUNCTIONAL-002 | api | SC-82 | question-generation/simplest-form-answers |
| TC-API-FUNCTIONAL-003 | api | SC-83 | question-generation/simplest-form-answers |
| TC-API-FUNCTIONAL-004 | api | SC-84 | question-generation/simplest-form-answers |
| TC-API-FUNCTIONAL-005 | api | SC-85 | question-generation/simplest-form-answers |
| TC-API-FUNCTIONAL-006 | api | SC-81, SC-82, SC-83, SC-84, SC-85 | question-generation/simplest-form-answers |
| TC-API-FUNCTIONAL-007 | api | SC-86 | question-generation/simplest-form-answers |
| TC-API-FUNCTIONAL-008 | api | SC-86 | question-generation/simplest-form-answers |
| TC-API-FUNCTIONAL-009 | api | SC-87 | question-generation/simplest-form-answers |
| TC-API-FUNCTIONAL-010 | api | SC-87 | question-generation/simplest-form-answers |
| TC-API-BOUNDARY-001 | api | SC-88 | question-generation/simplest-form-answers |
| TC-API-BOUNDARY-002 | api | SC-82, SC-83, SC-84, SC-85 | question-generation/simplest-form-answers |
| TC-UI-FUNCTIONAL-001 | ui | SC-81, SC-82, SC-83, SC-84, SC-85 | question-generation/simplest-form-answers |
| TC-UI-FUNCTIONAL-002 | ui | SC-86 | question-generation/simplest-form-answers |
| TC-API-FUNCTIONAL-001 | api | SC-29 | paper-export/answer-explanation-export |
| TC-API-FUNCTIONAL-002 | api | SC-29 | paper-export/answer-explanation-export |
| TC-API-FUNCTIONAL-003 | api | SC-29 | paper-export/answer-explanation-export |
| TC-UI-FUNCTIONAL-001 | ui | SC-29 | paper-export/answer-explanation-export |
| TC-API-FUNCTIONAL-004 | api | SC-30 | paper-export/answer-explanation-export |
| TC-API-FUNCTIONAL-005 | api | SC-30 | paper-export/answer-explanation-export |
| TC-API-FUNCTIONAL-006 | api | SC-30 | paper-export/answer-explanation-export |
| TC-API-BOUNDARY-001 | api | SC-30 | paper-export/answer-explanation-export |
| TC-UI-FUNCTIONAL-002 | ui | SC-30 | paper-export/answer-explanation-export |
| TC-API-FUNCTIONAL-007 | api | SC-31 | paper-export/answer-explanation-export |
| TC-API-BOUNDARY-002 | api | SC-31 | paper-export/answer-explanation-export |
| TC-UI-FUNCTIONAL-003 | ui | SC-31 | paper-export/answer-explanation-export |
| TC-API-FUNCTIONAL-008 | api | SC-32 | paper-export/answer-explanation-export |
| TC-API-FUNCTIONAL-009 | api | SC-32 | paper-export/answer-explanation-export |
| TC-UI-FUNCTIONAL-004 | ui | SC-32 | paper-export/answer-explanation-export |
| TC-API-FUNCTIONAL-010 | api | SC-33 | paper-export/answer-explanation-export |
| TC-API-FUNCTIONAL-011 | api | SC-33 | paper-export/answer-explanation-export |
| TC-API-BOUNDARY-003 | api | SC-33 | paper-export/answer-explanation-export |
| TC-API-BOUNDARY-004 | api | SC-33 | paper-export/answer-explanation-export |
| TC-UI-FUNCTIONAL-005 | ui | SC-33 | paper-export/answer-explanation-export |
| TC-API-FUNCTIONAL-012 | api | SC-34 | paper-export/answer-explanation-export |
| TC-API-FUNCTIONAL-013 | api | SC-34 | paper-export/answer-explanation-export |
| TC-UI-BOUNDARY-001 | ui | SC-34 | paper-export/answer-explanation-export |
| TC-API-BOUNDARY-005 | api | SC-35 | paper-export/answer-explanation-export |
| TC-API-BOUNDARY-006 | api | SC-35 | paper-export/answer-explanation-export |
| TC-API-BOUNDARY-007 | api | SC-35 | paper-export/answer-explanation-export |
| TC-API-BOUNDARY-008 | api | SC-35 | paper-export/answer-explanation-export |
| TC-API-BOUNDARY-009 | api | SC-35 | paper-export/answer-explanation-export |
| TC-API-BOUNDARY-011 | api | SC-35 | paper-export/answer-explanation-export |
| TC-UI-BOUNDARY-002 | ui | SC-35 | paper-export/answer-explanation-export |
| TC-API-FUNCTIONAL-014 | api | SC-36 | paper-export/answer-explanation-export |
| TC-API-BOUNDARY-010 | api | SC-36 | paper-export/answer-explanation-export |
| TC-UI-BOUNDARY-003 | ui | SC-36 | paper-export/answer-explanation-export |
| TC-API-FUNCTIONAL-015 | api | SC-37 | paper-export/answer-explanation-export |
| TC-API-FUNCTIONAL-016 | api | SC-37 | paper-export/answer-explanation-export |
| TC-API-FUNCTIONAL-017 | api | SC-37 | paper-export/answer-explanation-export |
| TC-API-FUNCTIONAL-018 | api | SC-37 | paper-export/answer-explanation-export |
| TC-UI-FUNCTIONAL-006 | ui | SC-37 | paper-export/answer-explanation-export |
| TC-API-BOUNDARY-012 | api | (EXT) | paper-export/answer-explanation-export |
| TC-API-EXCEPTION-001 | api | (EXT) | paper-export/answer-explanation-export |
| TC-API-EXCEPTION-002 | api | (EXT) | paper-export/answer-explanation-export |
| TC-API-FUNCTIONAL-001 | api | SC-23 | paper-export/answer-export |
| TC-API-FUNCTIONAL-002 | api | SC-23 | paper-export/answer-export |
| TC-UI-FUNCTIONAL-001 | ui | SC-23 | paper-export/answer-export |
| TC-API-FUNCTIONAL-003 | api | SC-24 | paper-export/answer-export |
| TC-UI-FUNCTIONAL-002 | ui | SC-24 | paper-export/answer-export |
| TC-API-FUNCTIONAL-004 | api | SC-25 | paper-export/answer-export |
| TC-API-BOUNDARY-001 | api | SC-25 | paper-export/answer-export |
| TC-API-BOUNDARY-005 | api | SC-25, SC-26, SC-27 | paper-export/answer-export |
| TC-UI-FUNCTIONAL-003 | ui | SC-25 | paper-export/answer-export |
| TC-API-FUNCTIONAL-005 | api | SC-26 | paper-export/answer-export |
| TC-API-BOUNDARY-002 | api | SC-26, SC-27 | paper-export/answer-export |
| TC-API-BOUNDARY-004 | api | SC-26 | paper-export/answer-export |
| TC-UI-FUNCTIONAL-004 | ui | SC-26 | paper-export/answer-export |
| TC-API-FUNCTIONAL-006 | api | SC-27 | paper-export/answer-export |
| TC-API-FUNCTIONAL-007 | api | SC-27 | paper-export/answer-export |
| TC-UI-FUNCTIONAL-005 | ui | SC-27 | paper-export/answer-export |
| TC-API-FUNCTIONAL-008 | api | SC-28 | paper-export/answer-export |
| TC-API-BOUNDARY-003 | api | SC-28 | paper-export/answer-export |
| TC-UI-FUNCTIONAL-006 | ui | SC-28 | paper-export/answer-export |
| TC-API-EXCEPTION-001 | api | (EXT) | paper-export/answer-export |
| TC-API-FUNCTIONAL-001 | api | SC-17 | paper-export/docx-math-rendering |
| TC-UI-FUNCTIONAL-001 | ui | SC-17 | paper-export/docx-math-rendering |
| TC-API-FUNCTIONAL-002 | api | SC-18 | paper-export/docx-math-rendering |
| TC-API-BOUNDARY-001 | api | SC-18 | paper-export/docx-math-rendering |
| TC-UI-FUNCTIONAL-002 | ui | SC-18 | paper-export/docx-math-rendering |
| TC-API-FUNCTIONAL-003 | api | SC-19 | paper-export/docx-math-rendering |
| TC-UI-FUNCTIONAL-003 | ui | SC-19 | paper-export/docx-math-rendering |
| TC-API-FUNCTIONAL-004 | api | SC-20 | paper-export/docx-math-rendering |
| TC-API-FUNCTIONAL-005 | api | SC-20 | paper-export/docx-math-rendering |
| TC-UI-FUNCTIONAL-004 | ui | SC-20 | paper-export/docx-math-rendering |
| TC-API-FUNCTIONAL-006 | api | SC-21 | paper-export/docx-math-rendering |
| TC-API-FUNCTIONAL-007 | api | SC-21 | paper-export/docx-math-rendering |
| TC-API-BOUNDARY-002 | api | SC-20, SC-21 | paper-export/docx-math-rendering |
| TC-UI-FUNCTIONAL-005 | ui | SC-21 | paper-export/docx-math-rendering |
| TC-UI-FUNCTIONAL-001 | ui | SC-58 | desktop-ui/choose-answer-explanation |
| TC-UI-FUNCTIONAL-002 | ui | SC-59 | desktop-ui/choose-answer-explanation |
| TC-UI-FUNCTIONAL-003 | ui | SC-59 | desktop-ui/choose-answer-explanation |
| TC-UI-FUNCTIONAL-004 | ui | SC-61 | desktop-ui/choose-answer-explanation |
| TC-UI-FUNCTIONAL-005 | ui | SC-61 | desktop-ui/choose-answer-explanation |
| TC-UI-FUNCTIONAL-006 | ui | SC-63 | desktop-ui/choose-answer-explanation |
| TC-UI-FUNCTIONAL-007 | ui | SC-63 | desktop-ui/choose-answer-explanation |
| TC-UI-FUNCTIONAL-008 | ui | SC-64 | desktop-ui/choose-answer-explanation |
| TC-UI-FUNCTIONAL-009 | ui | SC-65 | desktop-ui/choose-answer-explanation |
| TC-UI-FUNCTIONAL-010 | ui | SC-65 | desktop-ui/choose-answer-explanation |
| TC-UI-FUNCTIONAL-011 | ui | SC-67 | desktop-ui/choose-answer-explanation |
| TC-UI-BOUNDARY-001 | ui | SC-60 | desktop-ui/choose-answer-explanation |
| TC-UI-BOUNDARY-002 | ui | SC-62 | desktop-ui/choose-answer-explanation |
| TC-UI-BOUNDARY-003 | ui | SC-59, SC-62 | desktop-ui/choose-answer-explanation |
| TC-UI-BOUNDARY-004 | ui | SC-66 | desktop-ui/choose-answer-explanation |
| TC-UI-IDEMPOTENT-001 | ui | SC-61 | desktop-ui/choose-answer-explanation |
| TC-UI-FUNCTIONAL-012 | ui | (EXT) | desktop-ui/choose-answer-explanation |
| TC-UI-FUNCTIONAL-013 | ui | (EXT) | desktop-ui/choose-answer-explanation |
| TC-UI-EXCEPTION-001 | ui | (EXT) | desktop-ui/choose-answer-explanation |
| TC-UI-FUNCTIONAL-001 | ui | SC-50 | desktop-ui/grade-mixed-mode |
| TC-UI-FUNCTIONAL-002 | ui | SC-51 | desktop-ui/grade-mixed-mode |
| TC-UI-FUNCTIONAL-003 | ui | SC-52 | desktop-ui/grade-mixed-mode |
| TC-UI-FUNCTIONAL-004 | ui | SC-53 | desktop-ui/grade-mixed-mode |
| TC-UI-FUNCTIONAL-005 | ui | SC-54 | desktop-ui/grade-mixed-mode |
| TC-UI-FUNCTIONAL-006 | ui | SC-55 | desktop-ui/grade-mixed-mode |
| TC-UI-FUNCTIONAL-007 | ui | SC-56 | desktop-ui/grade-mixed-mode |
| TC-UI-FUNCTIONAL-008 | ui | SC-56 | desktop-ui/grade-mixed-mode |
| TC-UI-FUNCTIONAL-012 | ui | SC-57 | desktop-ui/grade-mixed-mode |
| TC-UI-BOUNDARY-001 | ui | SC-51, SC-52 | desktop-ui/grade-mixed-mode |
| TC-UI-IDEMPOTENT-001 | ui | SC-50, SC-53 | desktop-ui/grade-mixed-mode |
| TC-UI-FUNCTIONAL-009 | ui | (EXT) | desktop-ui/grade-mixed-mode |
| TC-UI-FUNCTIONAL-010 | ui | (EXT) | desktop-ui/grade-mixed-mode |
| TC-UI-FUNCTIONAL-011 | ui | (EXT) | desktop-ui/grade-mixed-mode |
| TC-UI-EXCEPTION-001 | ui | (EXT) | desktop-ui/grade-mixed-mode |

合计：163 TC（api 103 / ui 60）
