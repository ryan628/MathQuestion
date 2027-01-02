---
schema_version: 1
extensions: []
---

# Delivery 生命周期账本

<!-- 主分支共享账本：G1 追加 in_progress、G5 merge → done、abandon → abandoned -->
<!-- session-start hook 依赖表头格式：| Delivery | Feature | 类型 | lifecycle | feature_branch | updated | -->

| Delivery | Feature | 类型 | lifecycle | feature_branch | updated |
|----------|---------|------|-----------|----------------|---------|
| D-001-fix-spec-semantic-drift | question-generation, paper-export, desktop-ui | fix | done | D-001-fix-spec-semantic-drift | 2026-12-17 |
| D-002-feat-answer-docx | paper-export, desktop-ui | functional | done | D-002-feat-answer-docx | 2026-12-17 |
| D-003-feat-grade-mixed-quiz | question-generation, desktop-ui | functional | done | D-003-feat-grade-mixed-quiz | 2026-12-17 |
| D-004-fix-grade-mixed-mode | question-generation, paper-export, desktop-ui | cross-feature | done | D-004-fix-grade-mixed-mode | 2026-12-21 |
| D-005-feat-answer-explanation | question-generation, paper-export, desktop-ui | cross-feature | done | D-005-feat-answer-explanation | 2027-01-02 |

## 知识回馈

- D-004-fix-grade-mixed-mode：本次无新增回馈（需求、技术债、验收差距均已在交付内处理；验收报告写完整用例编号等经验已记入复盘）。本项目无 ontology，无需跑 ontology 审计。
- D-005-feat-answer-explanation：新增 2 条待办——test-legacy-scenario-mapping（早期场景与测试逐条对应、消除重复编号）、spec-explanation-error-contract（接口说明补上详解出错时的处理）。本项目无 ontology，无需跑 ontology 审计。
