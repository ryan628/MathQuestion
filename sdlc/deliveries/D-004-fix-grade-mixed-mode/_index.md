---
schema_version: 1
delivery_id: D-004-fix-grade-mixed-mode
backlog_slug: fix-grade-mixed-mode
features: [question-generation, paper-export, desktop-ui]
features_affected: [question-generation, paper-export, desktop-ui]
feature_type: cross-feature
lifecycle: in_progress
ledger_generation: 2
feature_branch: D-004-fix-grade-mixed-mode
release_branch: main
created_at: 2026-12-17
updated_at: 2026-12-17
phases:
  define: in_progress
  design: pending
  implement: pending
  verify: pending
  deliver: pending
gates:
  g1:
    status: passed
    decided_at: 2026-12-17
  g2:
    status: pending
    review_doc: gate/gate-review-g2.md
  g3:
    status: pending
  g4:
    status: pending
  g5:
    status: pending
blockers: []
artifacts:
  scope:
    path: scope.md
    role: 交付范围定义
  design_digest:
    path: design-digest.md
    role: 交付级设计摘要（define 段已填）
  gate_review_g2:
    path: gate/gate-review-g2.md
    role: G2 审核正文
  gate_questions_g2:
    path: gate/questions-g2.json
    role: G2 题集
  ui_proposal:
    path: ui/pc-count-input.proposal.html
    role: 综合模式界面改后示意图（改动点红框）
  ops_checklist:
    path: ops-checklist.md
    role: 运维侧待办清单骨架
---

# D-004-fix-grade-mixed-mode

**Backlog**: `fix-grade-mixed-mode`（综合模式文档命名误导 + 缺关闭开关）
**Features**: `question-generation`, `paper-export`, `desktop-ui`
**分支**: `D-004-fix-grade-mixed-mode`
**产线基线**: main（单 mainline 仓，零打扰路径确认）

---

## Summary

修复「年级综合」模式的两个遗留缺陷：综合模式导出的文件名/文档标题/副标题与界面标签套用单学期值（名实不符），以及综合模式缺关闭开关（行为规格已写、实现缺失）。修复后综合模式元信息如实标注「X年级综合」，且可在综合与单学期模式间切换。
