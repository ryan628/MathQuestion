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
quality_checkpoint:
  schema_version: 2
  by_gate:
    g2:
      contract_ref: "define-g2-spec"
      units:
        -
          unit_id: "bh:sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin"
          subject_fingerprint: "sha256:af387c4460d4"
          state: "satisfied"
          source_ref:
            path: "sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin"
            selector: ""
          operation: "added"
          fingerprint_version: 2
          dependencies:
            -
              path: "sdlc/deliveries/D-004-fix-grade-mixed-mode/_index.md"
              selector: "features_affected"
            -
              path: "sdlc/specs/features/desktop-ui/_index.md"
              selector: ""
          trigger_trace:
            signals:
              - 1
            decision: "evaluate"
            signal_trace:
              -
                signal: 1
                hit: true
                reason: "对象完成态跃迁：该文件落盘即触发（机械下限）"
              -
                signal: 2
                hit: false
                reason: "未变更其他对象的上游锚"
              -
                signal: 3
                hit: false
                reason: "无跨文件契约冲突线索"
              -
                signal: 4
                hit: false
                reason: "无新增外部依赖断言"
              -
                signal: 5
                hit: false
                reason: "无算法或数值口径变更"
              -
                signal: 6
                hit: false
                reason: "无上游 backlog 意图变动"
          loop_control:
            round: 2
            prev_digest:
              count: 0
              max_severity: "advisory"
            consecutive_no_progress: 0
            root_cause_studied: false
          evaluation_provenance:
            reviewer_mode: "fresh-subagent"
            fallback: "none"
            runtime: "claude-code"
        -
          unit_id: "bh:sdlc/specs/features/paper-export/behaviors/answer-export.gherkin"
          subject_fingerprint: "sha256:546902fa49b0"
          state: "satisfied"
          source_ref:
            path: "sdlc/specs/features/paper-export/behaviors/answer-export.gherkin"
            selector: ""
          operation: "modified"
          fingerprint_version: 2
          dependencies:
            -
              path: "sdlc/deliveries/D-004-fix-grade-mixed-mode/_index.md"
              selector: "features_affected"
            -
              path: "sdlc/specs/features/paper-export/_index.md"
              selector: ""
          trigger_trace:
            signals:
              - 1
            decision: "evaluate"
            signal_trace:
              -
                signal: 1
                hit: true
                reason: "对象完成态跃迁：该文件落盘即触发（机械下限）"
              -
                signal: 2
                hit: false
                reason: "未变更其他对象的上游锚"
              -
                signal: 3
                hit: false
                reason: "无跨文件契约冲突线索"
              -
                signal: 4
                hit: false
                reason: "无新增外部依赖断言"
              -
                signal: 5
                hit: false
                reason: "无算法或数值口径变更"
              -
                signal: 6
                hit: false
                reason: "无上游 backlog 意图变动"
          loop_control:
            round: 1
            prev_digest:
              count: 0
              max_severity: "advisory"
            consecutive_no_progress: 0
            root_cause_studied: false
          evaluation_provenance:
            reviewer_mode: "fresh-subagent"
            fallback: "none"
            runtime: "claude-code"
        -
          unit_id: "bh:sdlc/specs/features/question-generation/behaviors/grade-mixed-quiz.gherkin"
          subject_fingerprint: "sha256:db354272fa3a"
          state: "satisfied"
          source_ref:
            path: "sdlc/specs/features/question-generation/behaviors/grade-mixed-quiz.gherkin"
            selector: ""
          operation: "modified"
          fingerprint_version: 2
          dependencies:
            -
              path: "sdlc/deliveries/D-004-fix-grade-mixed-mode/_index.md"
              selector: "features_affected"
            -
              path: "sdlc/specs/features/question-generation/_index.md"
              selector: ""
          trigger_trace:
            signals:
              - 1
            decision: "evaluate"
            signal_trace:
              -
                signal: 1
                hit: true
                reason: "对象完成态跃迁：该文件落盘即触发（机械下限）"
              -
                signal: 2
                hit: false
                reason: "未变更其他对象的上游锚"
              -
                signal: 3
                hit: false
                reason: "无跨文件契约冲突线索"
              -
                signal: 4
                hit: false
                reason: "无新增外部依赖断言"
              -
                signal: 5
                hit: false
                reason: "无算法或数值口径变更"
              -
                signal: 6
                hit: false
                reason: "无上游 backlog 意图变动"
          loop_control:
            round: 2
            prev_digest:
              count: 0
              max_severity: "advisory"
            consecutive_no_progress: 0
            root_cause_studied: false
          evaluation_provenance:
            reviewer_mode: "fresh-subagent"
            fallback: "none"
            runtime: "claude-code"
        -
          unit_id: "ui:sdlc/specs/features/desktop-ui/ui/views/pc-count-input.md"
          subject_fingerprint: "sha256:769d9476c81d"
          state: "satisfied"
          source_ref:
            path: "sdlc/specs/features/desktop-ui/ui/views/pc-count-input.md"
            selector: ""
          operation: "modified"
          fingerprint_version: 2
          dependencies:
            -
              path: "sdlc/deliveries/D-004-fix-grade-mixed-mode/_index.md"
              selector: "features_affected"
            -
              path: "sdlc/specs/features/desktop-ui/_index.md"
              selector: ""
            -
              path: "sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin"
              selector: "SC-51"
            -
              path: "sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin"
              selector: "SC-53"
            -
              path: "sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin"
              selector: "SC-54"
            -
              path: "sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin"
              selector: "SC-55"
            -
              path: "sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin"
              selector: "SC-56"
          trigger_trace:
            signals:
              - 1
            decision: "evaluate"
            signal_trace:
              -
                signal: 1
                hit: true
                reason: "对象完成态跃迁：该文件落盘即触发（机械下限）"
              -
                signal: 2
                hit: false
                reason: "未变更其他对象的上游锚"
              -
                signal: 3
                hit: false
                reason: "无跨文件契约冲突线索"
              -
                signal: 4
                hit: false
                reason: "无新增外部依赖断言"
              -
                signal: 5
                hit: false
                reason: "无算法或数值口径变更"
              -
                signal: 6
                hit: false
                reason: "无上游 backlog 意图变动"
          loop_control:
            round: 2
            prev_digest:
              count: 0
              max_severity: "advisory"
            consecutive_no_progress: 0
            root_cause_studied: false
          evaluation_provenance:
            reviewer_mode: "fresh-subagent"
            fallback: "none"
            runtime: "claude-code"
        -
          unit_id: "ui:sdlc/specs/features/desktop-ui/ui/views/pc-home.md"
          subject_fingerprint: "sha256:46b8b3d2f7f0"
          state: "satisfied"
          source_ref:
            path: "sdlc/specs/features/desktop-ui/ui/views/pc-home.md"
            selector: ""
          operation: "modified"
          fingerprint_version: 2
          dependencies:
            -
              path: "sdlc/deliveries/D-004-fix-grade-mixed-mode/_index.md"
              selector: "features_affected"
            -
              path: "sdlc/specs/features/desktop-ui/_index.md"
              selector: ""
            -
              path: "sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin"
              selector: "SC-50"
            -
              path: "sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin"
              selector: "SC-56"
          trigger_trace:
            signals:
              - 1
            decision: "evaluate"
            signal_trace:
              -
                signal: 1
                hit: true
                reason: "对象完成态跃迁：该文件落盘即触发（机械下限）"
              -
                signal: 2
                hit: false
                reason: "未变更其他对象的上游锚"
              -
                signal: 3
                hit: false
                reason: "无跨文件契约冲突线索"
              -
                signal: 4
                hit: false
                reason: "无新增外部依赖断言"
              -
                signal: 5
                hit: false
                reason: "无算法或数值口径变更"
              -
                signal: 6
                hit: false
                reason: "无上游 backlog 意图变动"
          loop_control:
            round: 2
            prev_digest:
              count: 0
              max_severity: "advisory"
            consecutive_no_progress: 0
            root_cause_studied: false
          evaluation_provenance:
            reviewer_mode: "fresh-subagent"
            fallback: "none"
            runtime: "claude-code"
        -
          unit_id: "ui:sdlc/specs/features/desktop-ui/ui/views/pc-result.md"
          subject_fingerprint: "sha256:245058f4153d"
          state: "satisfied"
          source_ref:
            path: "sdlc/specs/features/desktop-ui/ui/views/pc-result.md"
            selector: ""
          operation: "modified"
          fingerprint_version: 2
          dependencies:
            -
              path: "sdlc/deliveries/D-004-fix-grade-mixed-mode/_index.md"
              selector: "features_affected"
            -
              path: "sdlc/specs/features/desktop-ui/_index.md"
              selector: ""
            -
              path: "sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin"
              selector: "SC-52"
            -
              path: "sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin"
              selector: "SC-55"
            -
              path: "sdlc/specs/features/paper-export/behaviors/answer-export.gherkin"
              selector: "SC-25"
            -
              path: "sdlc/specs/features/paper-export/behaviors/answer-export.gherkin"
              selector: "SC-28"
          trigger_trace:
            signals:
              - 1
            decision: "evaluate"
            signal_trace:
              -
                signal: 1
                hit: true
                reason: "对象完成态跃迁：该文件落盘即触发（机械下限）"
              -
                signal: 2
                hit: false
                reason: "未变更其他对象的上游锚"
              -
                signal: 3
                hit: false
                reason: "无跨文件契约冲突线索"
              -
                signal: 4
                hit: false
                reason: "无新增外部依赖断言"
              -
                signal: 5
                hit: false
                reason: "无算法或数值口径变更"
              -
                signal: 6
                hit: false
                reason: "无上游 backlog 意图变动"
          loop_control:
            round: 2
            prev_digest:
              count: 0
              max_severity: "advisory"
            consecutive_no_progress: 0
            root_cause_studied: false
          evaluation_provenance:
            reviewer_mode: "fresh-subagent"
            fallback: "none"
            runtime: "claude-code"
      node_closure:
        state: "satisfied"
        round: 3
        subject_fingerprint: "sha256:1bcc72c1ea1d"
        evidence:
          mechanical: "define-checks 单元级六个单元通过；节点级无零覆盖 US、无缺页 view"
          semantic: "fresh reviewer 第 3 轮节点复核：无 blocking/material，仅 advisory"
          behavioral: "n/a"
        evaluation_provenance:
          reviewer_mode: "fresh-subagent"
          fallback: "none"
          runtime: "claude-code"
  pending:
    -
      id: "p-result-answer-doc"
      raised_at_gate: "g2"
      owner: "design"
      pointer: "sdlc/specs/features/desktop-ui/ui/views/pc-result.md"
      action: "ask_human"
      blocking: false
      settlements: {}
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
  sources_audit:
    path: sources-audit.md
    role: 信源校验审计（G2 抽查证据）
---

# D-004-fix-grade-mixed-mode

**Backlog**: `fix-grade-mixed-mode`（综合模式文档命名误导 + 缺关闭开关）
**Features**: `question-generation`, `paper-export`, `desktop-ui`
**分支**: `D-004-fix-grade-mixed-mode`
**产线基线**: main（单 mainline 仓，零打扰路径确认）

---

## Summary

修复「年级综合」模式的两个遗留缺陷：综合模式导出的文件名/文档标题/副标题与界面标签套用单学期值（名实不符），以及综合模式缺关闭开关（行为规格已写、实现缺失）。修复后综合模式元信息如实标注「X年级综合」，且可在综合与单学期模式间切换。

<!-- change-ledger:begin -->
## 本交付变更清单

> `020c682...cd0093f` @ 2026-12-18 · 机械派生，手工编辑会被覆盖

**specs 变更**：

| 变更 | 文件 |
|------|------|
| 修改 | [business.md](../../specs/architecture/business.md) <!-- sdlc/specs/architecture/business.md --> |
| 修改 | [_index.md](../../specs/concepts/_index.md) <!-- sdlc/specs/concepts/_index.md --> |
| 修改 | [paper.md](../../specs/concepts/paper.md) <!-- sdlc/specs/concepts/paper.md --> |
| 修改 | [_index.md](../../specs/features/desktop-ui/_index.md) <!-- sdlc/specs/features/desktop-ui/_index.md --> |
| 修改 | [_index.md](../../specs/features/desktop-ui/behaviors/_index.md) <!-- sdlc/specs/features/desktop-ui/behaviors/_index.md --> |
| 新增 | [grade-mixed-mode.gherkin](../../specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin)（未提交） <!-- sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin --> |
| 新增 | [scene-registry.md](../../specs/features/desktop-ui/ui/scene-registry.md) <!-- sdlc/specs/features/desktop-ui/ui/scene-registry.md --> |
| 修改 | [_index.md](../../specs/features/desktop-ui/ui/views/_index.md) <!-- sdlc/specs/features/desktop-ui/ui/views/_index.md --> |
| 修改 | [pc-count-input.md](../../specs/features/desktop-ui/ui/views/pc-count-input.md)（未提交） <!-- sdlc/specs/features/desktop-ui/ui/views/pc-count-input.md --> |
| 新增 | [pc-count-input.prototype.html](../../specs/features/desktop-ui/ui/views/pc-count-input.prototype.html) <!-- sdlc/specs/features/desktop-ui/ui/views/pc-count-input.prototype.html --> |
| 修改 | [pc-home.md](../../specs/features/desktop-ui/ui/views/pc-home.md)（未提交） <!-- sdlc/specs/features/desktop-ui/ui/views/pc-home.md --> |
| 修改 | [pc-result.md](../../specs/features/desktop-ui/ui/views/pc-result.md)（未提交） <!-- sdlc/specs/features/desktop-ui/ui/views/pc-result.md --> |
| 修改 | [_index.md](../../specs/features/paper-export/_index.md) <!-- sdlc/specs/features/paper-export/_index.md --> |
| 修改 | [_index.md](../../specs/features/paper-export/behaviors/_index.md) <!-- sdlc/specs/features/paper-export/behaviors/_index.md --> |
| 修改 | [answer-export.gherkin](../../specs/features/paper-export/behaviors/answer-export.gherkin)（未提交） <!-- sdlc/specs/features/paper-export/behaviors/answer-export.gherkin --> |
| 修改 | [contracts.md](../../specs/features/paper-export/contracts.md)（未提交） <!-- sdlc/specs/features/paper-export/contracts.md --> |
| 修改 | [_index.md](../../specs/features/question-generation/_index.md) <!-- sdlc/specs/features/question-generation/_index.md --> |
| 修改 | [_index.md](../../specs/features/question-generation/behaviors/_index.md) <!-- sdlc/specs/features/question-generation/behaviors/_index.md --> |
| 修改 | [grade-mixed-quiz.gherkin](../../specs/features/question-generation/behaviors/grade-mixed-quiz.gherkin)（未提交） <!-- sdlc/specs/features/question-generation/behaviors/grade-mixed-quiz.gherkin --> |
| 修改 | [paper-generation-flow.md](../../specs/storylines/paper-generation-flow.md)（未提交） <!-- sdlc/specs/storylines/paper-generation-flow.md --> |

**本 delivery 产物**：

| 变更 | 文件 |
|------|------|
| 新增 | [attest-execution.jsonl](attest-execution.jsonl) <!-- sdlc/deliveries/D-004-fix-grade-mixed-mode/attest-execution.jsonl --> |
| 新增 | [audit-dossier.json](audit-dossier.json) <!-- sdlc/deliveries/D-004-fix-grade-mixed-mode/audit-dossier.json --> |
| 新增 | [design-digest.md](design-digest.md)（未提交） <!-- sdlc/deliveries/D-004-fix-grade-mixed-mode/design-digest.md --> |
| 新增 | [gate-review-g2.html](gate/gate-review-g2.html) <!-- sdlc/deliveries/D-004-fix-grade-mixed-mode/gate/gate-review-g2.html --> |
| 新增 | [gate-review-g2.md](gate/gate-review-g2.md)（未提交） <!-- sdlc/deliveries/D-004-fix-grade-mixed-mode/gate/gate-review-g2.md --> |
| 新增 | [index.html](gate/index.html) <!-- sdlc/deliveries/D-004-fix-grade-mixed-mode/gate/index.html --> |
| 新增 | [questions-g2.json](gate/questions-g2.json)（未提交） <!-- sdlc/deliveries/D-004-fix-grade-mixed-mode/gate/questions-g2.json --> |
| 新增 | [ops-checklist.md](ops-checklist.md) <!-- sdlc/deliveries/D-004-fix-grade-mixed-mode/ops-checklist.md --> |
| 新增 | [scope.md](scope.md)（未提交） <!-- sdlc/deliveries/D-004-fix-grade-mixed-mode/scope.md --> |
| 新增 | [sources-audit.md](sources-audit.md)（未提交） <!-- sdlc/deliveries/D-004-fix-grade-mixed-mode/sources-audit.md --> |
| 新增 | [pc-count-input.proposal.html](ui/pc-count-input.proposal.html) <!-- sdlc/deliveries/D-004-fix-grade-mixed-mode/ui/pc-count-input.proposal.html --> |

<!-- change-ledger:end -->
