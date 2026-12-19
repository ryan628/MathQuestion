---
generated_by: generate-test-plan.js
generated_at: 2026-12-18T16:38:50.597Z
delivery: D-004-fix-grade-mixed-mode
denominator_blob_hash: 79f72d4bf2b61278017cfd8a99bdc88661d239f3
denominator_sources:
  - path: sdlc/specs/features/question-generation/test/grade-mixed-quiz/test-cases.md
    blob_hash: 1a79435d357ed40898165ec55c624e8690967965
  - path: sdlc/specs/features/paper-export/test/answer-export/test-cases.md
    blob_hash: 86bdd0bf60c2c292583e449c3d8b5ba3be52a43c
  - path: sdlc/specs/features/desktop-ui/test/grade-mixed-mode/test-cases.md
    blob_hash: 154b7abb3917c5e6176ba2b7591237b4d9f03923
---

# test-plan（应跑分母，脚本机械生成 — 禁手写）

> 分母 = test-cases.md 主表 + Extension TC 全量（api/ui 两 layer；unit 线不进）。
> 单文件全量分母，不随切片执行缩减；数字修正正道 = 改 test-cases.md 后重跑本脚本。

## TC 分母表

| TC-ID | layer | covers (SC) | source shard |
|-------|-------|-------------|--------------|
| TC-API-FUNCTIONAL-001 | api | SC-63 | question-generation/grade-mixed-quiz |
| TC-API-BOUNDARY-001 | api | SC-63 | question-generation/grade-mixed-quiz |
| TC-API-FUNCTIONAL-002 | api | SC-64 | question-generation/grade-mixed-quiz |
| TC-UI-FUNCTIONAL-001 | ui | SC-63 | question-generation/grade-mixed-quiz |
| TC-UI-FUNCTIONAL-002 | ui | SC-64 | question-generation/grade-mixed-quiz |
| TC-UI-FUNCTIONAL-003 | ui | SC-64 | question-generation/grade-mixed-quiz |
| TC-UI-FUNCTIONAL-004 | ui | SC-64 | question-generation/grade-mixed-quiz |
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

合计：42 TC（api 17 / ui 25）
