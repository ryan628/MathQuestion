---
schema_version: 1
delivery: "D-001-fix-spec-semantic-drift"
backlog_ref: "backlog/fix-spec-semantic-drift/_index.md"
branch: "D-001-fix-spec-semantic-drift"
release_branch: main
created: "2026-12-16"
review_format: 2
ledger_generation: 2
features_affected:
  - "question-generation"
  - "paper-export"
  - "desktop-ui"
lifecycle: "in_progress"
gates:
  g1: { type: "hard", status: "passed", decided_at: "2026-12-16" }
  g2: { type: "hard", status: "pending", decided_at: null }
  g3: { type: "hard", status: "pending", decided_at: null }
  g4: { type: "hard", status: "pending", decided_at: null }
  g5: { type: "soft", status: "pending", decided_at: null }
test_surface: none
test_surface_reason: "纯规格文档追平交付（仅编辑 sdlc/specs/** 文档），无产品源码/API/UI 运行时实现变更"
artifacts:
  scope:
    path: scope.md
    role: 交付范围（G1 审查）
  design_digest:
    path: design-digest.md
    role: 交付级设计摘要（各阶段填 owner 段，随正文与题集嵌入同一固定提交审核页）
  gate_questions:
    path: gate/
    role: 各 Gate 已构造的完整题集（questions-{gate}.json，与正文同一提交冻结）
  decisions:
    path: decisions.md
    role: 技术决策（Design 阶段，G3 前固化）
  tasks:
    path: tasks.md
    role: 任务计划（Design 阶段尾声）
  validation_report:
    path: validation-report.md
    role: 验收报告（Verify 阶段，G4 前固化）
  release_plan:
    path: release-plan.md
    role: 发布计划（Deliver 阶段，G5 前固化）
deploy_commit: null
reverted: false
knowledge_capture_seeded: true
verify_code_changes: []
blockers: []
---

# Delivery: D-001-fix-spec-semantic-drift

## Summary

追平 `/sdlc:resync` 未覆盖的规格语义漂移：把三个 Feature 及全局层 specs 中的题型计数（130→133，含 3 个综合练习题型）、`Exporter` 默认导出目录（按 OS 解析）、desktop-ui macOS 打开分支与 macOS 打包说明对齐到已合并代码现状；纯规格文档交付，不改产品代码。

---

## 文件导航

- [scope.md](scope.md) — 交付范围（G1 审查）
- [decisions.md](decisions.md) — 技术决策（G3 审查）
- [tasks.md](tasks.md) — 任务计划
- [validation-report.md](validation-report.md) — 验收报告（G4 审查）
- [release-plan.md](release-plan.md) — 发布计划（G5 审查）

---

<!-- change-ledger:begin -->
## 本交付变更清单

> （待 G2 首次刷新——本段由机械派生维护，手工编辑会被覆盖）

<!-- change-ledger:end -->

---

<!-- Delivery：D-001-fix-spec-semantic-drift | 创建于：2026-12-16 -->
