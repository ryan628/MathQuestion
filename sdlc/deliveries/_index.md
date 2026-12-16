---
schema_version: 1
extensions: []
---

# Delivery 生命周期账本

<!-- 主分支共享账本：G1 追加 in_progress、G5 merge → done、abandon → abandoned -->
<!-- session-start hook 依赖表头格式：| Delivery | Feature | 类型 | lifecycle | feature_branch | updated | -->

| Delivery | Feature | 类型 | lifecycle | feature_branch | updated |
|----------|---------|------|-----------|----------------|---------|
| D-001-fix-spec-semantic-drift | question-generation, paper-export, desktop-ui | fix | in_progress | D-001-fix-spec-semantic-drift | 2026-12-16 |
