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
| D-004-fix-grade-mixed-mode | question-generation, paper-export, desktop-ui | cross-feature | in_progress | D-004-fix-grade-mixed-mode | 2026-12-17 |
