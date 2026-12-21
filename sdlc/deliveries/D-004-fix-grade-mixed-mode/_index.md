---
schema_version: 1
delivery_id: D-004-fix-grade-mixed-mode
backlog_slug: fix-grade-mixed-mode
features: [question-generation, paper-export, desktop-ui]
features_affected: [question-generation, paper-export, desktop-ui]
feature_type: cross-feature
flow_diagrams_waived: true
flow_diagrams_waive_reason: "单进程桌面应用，无跨服务调用；改动只是综合与单学期两处文案和一个开关的分支，没有多步骤编排或失败分叉，不产流程图"
lifecycle: done
deploy_commit: e69d5a009c862305f15ed984ec6976d8473b6886
ledger_generation: 2
feature_branch: D-004-fix-grade-mixed-mode
release_branch: main
created_at: 2026-12-17
updated_at: 2026-12-21
phases:
  define: done
  define_summary:
    behaviors_generated:
      - sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin#SC-50
      - sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin#SC-51
      - sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin#SC-52
      - sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin#SC-53
      - sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin#SC-54
      - sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin#SC-55
      - sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin#SC-56
      - sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin#SC-57
      - sdlc/specs/features/paper-export/behaviors/answer-export.gherkin#SC-23
      - sdlc/specs/features/paper-export/behaviors/answer-export.gherkin#SC-24
      - sdlc/specs/features/paper-export/behaviors/answer-export.gherkin#SC-25
      - sdlc/specs/features/paper-export/behaviors/answer-export.gherkin#SC-26
      - sdlc/specs/features/paper-export/behaviors/answer-export.gherkin#SC-27
      - sdlc/specs/features/paper-export/behaviors/answer-export.gherkin#SC-28
      - sdlc/specs/features/question-generation/behaviors/grade-mixed-quiz.gherkin#SC-63
      - sdlc/specs/features/question-generation/behaviors/grade-mixed-quiz.gherkin#SC-64
    behaviors_count: 16
    has_ui: true
  design: done
  implement: done
  verify: done
  deliver: done
implementation:
  unit_tests: { total: 54, passed: 54, failed: 0 }  # verify 回环后全量：Implement 基线 19 + verify 补充 35
  coverage: "未配置覆盖率工具"
  files_changed: 14
  # SC-63、SC-64 按 decisions.md「覆盖豁免」不在本交付代码覆盖范围（SC-64 由 Verify 人工抽查生成的题目）
  behaviors_covered:
    - "SC-23"
    - "SC-24"
    - "SC-25"
    - "SC-26"
    - "SC-27"
    - "SC-28"
    - "SC-50"
    - "SC-51"
    - "SC-52"
    - "SC-53"
    - "SC-54"
    - "SC-55"
    - "SC-56"
    - "SC-57"
  code_review:
    antipatterns: "10/10"
    dimensions: "8/8"
    traps: "5/5"
    critical: 0
    report_path: code-review-report.md
  # 本项目是 JavaFX 桌面应用，没有 HTTP 接口也没有网页界面：apitest（tests/api）与 playwright（tests/browser）两条 QA 脚本线不适用，
  # 界面验收改由 TestFX 自动化承担（G3 已确认），故 test_lines 为空、不做 per-gherkin / per-storyline fan-out
  qa_fanout: not_applicable
checkpoint:
  current_task: "mainview-preview-title"
  current_phase: "done"
  completed_tasks:
    - "add-grade-mixed-name"
    - "docx-mixed-titles"
    - "export-mixed-file-name"
    - "ui-test-infra"
    - "mainview-mixed-labels"
    - "mainview-close-switch"
    - "wire-mixed-export"
    - "mainview-preview-title"
  blocked_tasks: []
  test_command: "mvn -q -o test"
  env_info: "java 17, maven, javafx 17.0.2, testfx-junit5 4.0.18（界面用例需要交互式桌面会话）"
  test_lines: []
  last_ontology_sync: "n/a（项目无 sdlc/ontology）"
  last_updated: "2026-12-19 00:00"
gates:
  g1:
    status: passed
    decided_at: 2026-12-17
  g2:
    status: passed
    decided_at: "2026-12-18T09:10:03.620Z"
    pinned_commit: "12d9583f4ae28de9f4a1c463645fd1c3bfc641b0"
    commit: "12d9583f4ae28de9f4a1c463645fd1c3bfc641b0"
    subject_fingerprint: "sha256:4e1b90737cff"
    review_doc: gate/gate-review-g2.md
  g3:
    status: passed
    decided_at: "2026-12-18T14:36:38.598Z"
    pinned_commit: "ec3e779090cf104c1339c84cc3e7275141afebd8"
    commit: "ec3e779090cf104c1339c84cc3e7275141afebd8"
    subject_fingerprint: "sha256:826897ff970e"
    review_doc: gate/gate-review-g3.md
    storylines_touched: [sdlc/specs/storylines/test/paper-generation-flow.md]
  g4:
    status: passed
    decided_at: "2026-12-21T09:04:37.809Z"
    pinned_commit: "698e14e9d03cb8422f247e455dba891a27d96721"
    review_doc: gate/gate-review-g4.md
    subject_fingerprint: "sha256:71b495fdac62"
  g5:
    status: passed
    decided_at: "2026-12-21T10:52:28.658Z"
    pinned_commit: "a1b87c771541176046a801e8d3aa8c3c85a53647"
quality_checkpoint:
  schema_version: 2
  by_gate:
    g2:
      contract_ref: "define-g2-spec"
      units:
        -
          unit_id: "bh:sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin"
          subject_fingerprint: "sha256:060722e93f4c"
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
            round: 3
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
          subject_fingerprint: "sha256:45b955c7290b"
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
          subject_fingerprint: "sha256:8b1782ce4bf5"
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
          subject_fingerprint: "sha256:c767c9e8e08b"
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
          subject_fingerprint: "sha256:dc0520c3e8d8"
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
          subject_fingerprint: "sha256:a1abc20c601e"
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
        -
          unit_id: "ui:sdlc/specs/features/desktop-ui/ui/views/pc-preview-dialog.md"
          subject_fingerprint: "sha256:d8761c8c3c7d"
          state: "satisfied"
          source_ref:
            path: "sdlc/specs/features/desktop-ui/ui/views/pc-preview-dialog.md"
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
              selector: "SC-57"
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
      node_closure:
        state: "satisfied"
        round: 4
        subject_fingerprint: "sha256:b06068ea620e"
        evidence:
          mechanical: "define-checks 单元级七个单元通过；节点级无零覆盖 US、无缺页 view（含新增预览弹窗标题场景）"
          semantic: "fresh reviewer 对变更的两个单元窄复核：无 blocking/material"
          behavioral: "n/a"
        evaluation_provenance:
          reviewer_mode: "fresh-subagent"
          fallback: "none"
          runtime: "claude-code"
    g3:
      contract_ref: "design-g3-contract"
      units:
        -
          unit_id: "adr:sdlc/deliveries/D-004-fix-grade-mixed-mode/decisions.md#ADR-01"
          subject_fingerprint: "sha256:b4bda24e98ad"
          state: "satisfied"
          source_ref:
            path: "sdlc/deliveries/D-004-fix-grade-mixed-mode/decisions.md"
            selector: "ADR-01"
          operation: "added"
          fingerprint_version: 2
          dependencies:
            -
              path: "sdlc/deliveries/D-004-fix-grade-mixed-mode/_index.md"
              selector: "features_affected"
            -
              path: "sdlc/deliveries/D-004-fix-grade-mixed-mode/scope.md"
              selector: ""
          trigger_trace:
            signals:
              - 1
            decision: "evaluate"
            signal_trace:
              -
                signal: 1
                hit: true
                reason: "对象完成态跃迁：该小节落盘即触发（机械下限）"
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
          unit_id: "adr:sdlc/deliveries/D-004-fix-grade-mixed-mode/decisions.md#ADR-02"
          subject_fingerprint: "sha256:d9835d4686fc"
          state: "satisfied"
          source_ref:
            path: "sdlc/deliveries/D-004-fix-grade-mixed-mode/decisions.md"
            selector: "ADR-02"
          operation: "added"
          fingerprint_version: 2
          dependencies:
            -
              path: "sdlc/deliveries/D-004-fix-grade-mixed-mode/_index.md"
              selector: "features_affected"
            -
              path: "sdlc/deliveries/D-004-fix-grade-mixed-mode/scope.md"
              selector: ""
          trigger_trace:
            signals:
              - 1
            decision: "evaluate"
            signal_trace:
              -
                signal: 1
                hit: true
                reason: "对象完成态跃迁：该小节落盘即触发（机械下限）"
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
          unit_id: "adr:sdlc/deliveries/D-004-fix-grade-mixed-mode/decisions.md#ADR-03"
          subject_fingerprint: "sha256:54651c1a8217"
          state: "satisfied"
          source_ref:
            path: "sdlc/deliveries/D-004-fix-grade-mixed-mode/decisions.md"
            selector: "ADR-03"
          operation: "added"
          fingerprint_version: 2
          dependencies:
            -
              path: "sdlc/deliveries/D-004-fix-grade-mixed-mode/_index.md"
              selector: "features_affected"
            -
              path: "sdlc/deliveries/D-004-fix-grade-mixed-mode/scope.md"
              selector: ""
          trigger_trace:
            signals:
              - 1
            decision: "evaluate"
            signal_trace:
              -
                signal: 1
                hit: true
                reason: "对象完成态跃迁：该小节落盘即触发（机械下限）"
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
          unit_id: "adr:sdlc/deliveries/D-004-fix-grade-mixed-mode/decisions.md#ADR-04"
          subject_fingerprint: "sha256:6abf53622899"
          state: "satisfied"
          source_ref:
            path: "sdlc/deliveries/D-004-fix-grade-mixed-mode/decisions.md"
            selector: "ADR-04"
          operation: "added"
          fingerprint_version: 2
          dependencies:
            -
              path: "sdlc/deliveries/D-004-fix-grade-mixed-mode/_index.md"
              selector: "features_affected"
            -
              path: "sdlc/deliveries/D-004-fix-grade-mixed-mode/scope.md"
              selector: ""
          trigger_trace:
            signals:
              - 1
            decision: "evaluate"
            signal_trace:
              -
                signal: 1
                hit: true
                reason: "对象完成态跃迁：该小节落盘即触发（机械下限）"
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
            round: 3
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
          unit_id: "task:sdlc/deliveries/D-004-fix-grade-mixed-mode/tasks.md#ui-test-infra"
          subject_fingerprint: "sha256:9c6a1bfe6db5"
          state: "satisfied"
          source_ref:
            path: "sdlc/deliveries/D-004-fix-grade-mixed-mode/tasks.md"
            selector: "ui-test-infra"
          operation: "added"
          fingerprint_version: 2
          dependencies:
            -
              path: "sdlc/deliveries/D-004-fix-grade-mixed-mode/_index.md"
              selector: "features_affected"
            -
              path: "sdlc/deliveries/D-004-fix-grade-mixed-mode/scope.md"
              selector: ""
            -
              path: "sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin"
              selector: "SC-50"
          trigger_trace:
            signals:
              - 1
            decision: "evaluate"
            signal_trace:
              -
                signal: 1
                hit: true
                reason: "对象完成态跃迁：该小节落盘即触发（机械下限）"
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
          unit_id: "task:sdlc/deliveries/D-004-fix-grade-mixed-mode/tasks.md#add-grade-mixed-name"
          subject_fingerprint: "sha256:ffc129011087"
          state: "satisfied"
          source_ref:
            path: "sdlc/deliveries/D-004-fix-grade-mixed-mode/tasks.md"
            selector: "add-grade-mixed-name"
          operation: "added"
          fingerprint_version: 2
          dependencies:
            -
              path: "sdlc/deliveries/D-004-fix-grade-mixed-mode/_index.md"
              selector: "features_affected"
            -
              path: "sdlc/deliveries/D-004-fix-grade-mixed-mode/scope.md"
              selector: ""
            -
              path: "sdlc/specs/features/paper-export/behaviors/answer-export.gherkin"
              selector: "SC-23"
            -
              path: "sdlc/specs/features/paper-export/behaviors/answer-export.gherkin"
              selector: "SC-24"
            -
              path: "sdlc/specs/features/paper-export/behaviors/answer-export.gherkin"
              selector: "SC-25"
            -
              path: "sdlc/specs/features/paper-export/behaviors/answer-export.gherkin"
              selector: "SC-26"
            -
              path: "sdlc/specs/features/paper-export/behaviors/answer-export.gherkin"
              selector: "SC-27"
            -
              path: "sdlc/specs/features/paper-export/behaviors/answer-export.gherkin"
              selector: "SC-28"
            -
              path: "sdlc/specs/features/paper-export/contracts.md"
              selector: "DOCX"
          trigger_trace:
            signals:
              - 1
            decision: "evaluate"
            signal_trace:
              -
                signal: 1
                hit: true
                reason: "对象完成态跃迁：该小节落盘即触发（机械下限）"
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
          unit_id: "task:sdlc/deliveries/D-004-fix-grade-mixed-mode/tasks.md#docx-mixed-titles"
          subject_fingerprint: "sha256:809e97a62e02"
          state: "satisfied"
          source_ref:
            path: "sdlc/deliveries/D-004-fix-grade-mixed-mode/tasks.md"
            selector: "docx-mixed-titles"
          operation: "added"
          fingerprint_version: 2
          dependencies:
            -
              path: "sdlc/deliveries/D-004-fix-grade-mixed-mode/_index.md"
              selector: "features_affected"
            -
              path: "sdlc/deliveries/D-004-fix-grade-mixed-mode/scope.md"
              selector: ""
            -
              path: "sdlc/specs/features/paper-export/behaviors/answer-export.gherkin"
              selector: "SC-23"
            -
              path: "sdlc/specs/features/paper-export/behaviors/answer-export.gherkin"
              selector: "SC-24"
            -
              path: "sdlc/specs/features/paper-export/behaviors/answer-export.gherkin"
              selector: "SC-25"
            -
              path: "sdlc/specs/features/paper-export/behaviors/answer-export.gherkin"
              selector: "SC-26"
            -
              path: "sdlc/specs/features/paper-export/behaviors/answer-export.gherkin"
              selector: "SC-27"
            -
              path: "sdlc/specs/features/paper-export/behaviors/answer-export.gherkin"
              selector: "SC-28"
            -
              path: "sdlc/specs/features/paper-export/contracts.md"
              selector: "DOCX"
          trigger_trace:
            signals:
              - 1
            decision: "evaluate"
            signal_trace:
              -
                signal: 1
                hit: true
                reason: "对象完成态跃迁：该小节落盘即触发（机械下限）"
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
          unit_id: "task:sdlc/deliveries/D-004-fix-grade-mixed-mode/tasks.md#export-mixed-file-name"
          subject_fingerprint: "sha256:e27d56d36048"
          state: "satisfied"
          source_ref:
            path: "sdlc/deliveries/D-004-fix-grade-mixed-mode/tasks.md"
            selector: "export-mixed-file-name"
          operation: "added"
          fingerprint_version: 2
          dependencies:
            -
              path: "sdlc/deliveries/D-004-fix-grade-mixed-mode/_index.md"
              selector: "features_affected"
            -
              path: "sdlc/deliveries/D-004-fix-grade-mixed-mode/scope.md"
              selector: ""
            -
              path: "sdlc/specs/features/paper-export/behaviors/answer-export.gherkin"
              selector: "SC-23"
            -
              path: "sdlc/specs/features/paper-export/behaviors/answer-export.gherkin"
              selector: "SC-24"
            -
              path: "sdlc/specs/features/paper-export/behaviors/answer-export.gherkin"
              selector: "SC-25"
            -
              path: "sdlc/specs/features/paper-export/behaviors/answer-export.gherkin"
              selector: "SC-26"
            -
              path: "sdlc/specs/features/paper-export/behaviors/answer-export.gherkin"
              selector: "SC-27"
            -
              path: "sdlc/specs/features/paper-export/behaviors/answer-export.gherkin"
              selector: "SC-28"
            -
              path: "sdlc/specs/features/paper-export/contracts.md"
              selector: "DOCX"
          trigger_trace:
            signals:
              - 1
            decision: "evaluate"
            signal_trace:
              -
                signal: 1
                hit: true
                reason: "对象完成态跃迁：该小节落盘即触发（机械下限）"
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
          unit_id: "task:sdlc/deliveries/D-004-fix-grade-mixed-mode/tasks.md#mainview-mixed-labels"
          subject_fingerprint: "sha256:3a77a57b0acf"
          state: "satisfied"
          source_ref:
            path: "sdlc/deliveries/D-004-fix-grade-mixed-mode/tasks.md"
            selector: "mainview-mixed-labels"
          operation: "added"
          fingerprint_version: 2
          dependencies:
            -
              path: "sdlc/deliveries/D-004-fix-grade-mixed-mode/_index.md"
              selector: "features_affected"
            -
              path: "sdlc/deliveries/D-004-fix-grade-mixed-mode/scope.md"
              selector: ""
            -
              path: "sdlc/deliveries/D-004-fix-grade-mixed-mode/ui/pc-count-input.proposal.html"
              selector: ""
            -
              path: "sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin"
              selector: "SC-51"
            -
              path: "sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin"
              selector: "SC-52"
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
            -
              path: "sdlc/specs/features/desktop-ui/ui/views/pc-count-input.md"
              selector: ""
          trigger_trace:
            signals:
              - 1
            decision: "evaluate"
            signal_trace:
              -
                signal: 1
                hit: true
                reason: "对象完成态跃迁：该小节落盘即触发（机械下限）"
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
            round: 3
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
          unit_id: "task:sdlc/deliveries/D-004-fix-grade-mixed-mode/tasks.md#mainview-close-switch"
          subject_fingerprint: "sha256:d306b8f7e2e2"
          state: "satisfied"
          source_ref:
            path: "sdlc/deliveries/D-004-fix-grade-mixed-mode/tasks.md"
            selector: "mainview-close-switch"
          operation: "added"
          fingerprint_version: 2
          dependencies:
            -
              path: "sdlc/deliveries/D-004-fix-grade-mixed-mode/_index.md"
              selector: "features_affected"
            -
              path: "sdlc/deliveries/D-004-fix-grade-mixed-mode/scope.md"
              selector: ""
            -
              path: "sdlc/deliveries/D-004-fix-grade-mixed-mode/ui/pc-count-input.proposal.html"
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
            -
              path: "sdlc/specs/features/desktop-ui/ui/views/pc-count-input.md"
              selector: ""
            -
              path: "sdlc/specs/features/question-generation/behaviors/grade-mixed-quiz.gherkin"
              selector: "SC-64"
          trigger_trace:
            signals:
              - 1
            decision: "evaluate"
            signal_trace:
              -
                signal: 1
                hit: true
                reason: "对象完成态跃迁：该小节落盘即触发（机械下限）"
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
            round: 3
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
          unit_id: "task:sdlc/deliveries/D-004-fix-grade-mixed-mode/tasks.md#wire-mixed-export"
          subject_fingerprint: "sha256:e0442fd523b5"
          state: "satisfied"
          source_ref:
            path: "sdlc/deliveries/D-004-fix-grade-mixed-mode/tasks.md"
            selector: "wire-mixed-export"
          operation: "added"
          fingerprint_version: 2
          dependencies:
            -
              path: "sdlc/deliveries/D-004-fix-grade-mixed-mode/_index.md"
              selector: "features_affected"
            -
              path: "sdlc/deliveries/D-004-fix-grade-mixed-mode/decisions.md"
              selector: ""
            -
              path: "sdlc/deliveries/D-004-fix-grade-mixed-mode/scope.md"
              selector: ""
            -
              path: "sdlc/specs/features/paper-export/behaviors/answer-export.gherkin"
              selector: "SC-25"
            -
              path: "sdlc/specs/features/paper-export/behaviors/answer-export.gherkin"
              selector: "SC-27"
          trigger_trace:
            signals:
              - 1
            decision: "evaluate"
            signal_trace:
              -
                signal: 1
                hit: true
                reason: "对象完成态跃迁：该小节落盘即触发（机械下限）"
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
            round: 3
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
          unit_id: "task:sdlc/deliveries/D-004-fix-grade-mixed-mode/tasks.md#mainview-preview-title"
          subject_fingerprint: "sha256:544dab7862e7"
          state: "satisfied"
          source_ref:
            path: "sdlc/deliveries/D-004-fix-grade-mixed-mode/tasks.md"
            selector: "mainview-preview-title"
          operation: "added"
          fingerprint_version: 2
          dependencies:
            -
              path: "sdlc/deliveries/D-004-fix-grade-mixed-mode/_index.md"
              selector: "features_affected"
            -
              path: "sdlc/deliveries/D-004-fix-grade-mixed-mode/scope.md"
              selector: ""
            -
              path: "sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin"
              selector: "SC-55"
            -
              path: "sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin"
              selector: "SC-57"
            -
              path: "sdlc/specs/features/desktop-ui/ui/views/pc-preview-dialog.md"
              selector: ""
          trigger_trace:
            signals:
              - 1
            decision: "evaluate"
            signal_trace:
              -
                signal: 1
                hit: true
                reason: "对象完成态跃迁：该小节落盘即触发（机械下限）"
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
            round: 3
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
        round: 1
        subject_fingerprint: "sha256:826897ff970e"
        evidence:
          mechanical: "design-checks 单元级 11 个单元通过；节点级 DAG 无环无断裂、covers 闭合（含豁免）、测试设计四件套存在"
          semantic: "fresh reviewer 分两组评审 4 个 ADR 与 7 个任务：无 blocking，材料级问题已改"
          behavioral: "presence-only"
        evaluation_provenance:
          reviewer_mode: "fresh-subagent"
          fallback: "none"
          runtime: "claude-code"
    g4:
      contract_ref: "verify-g4-validation"
      units:
        -
          unit_id: "verification:validation-report-local-20261219-1503.md"
          subject_fingerprint: "sha256:71b495fdac62"
          state: "satisfied"
          source_ref:
            path: "sdlc/deliveries/D-004-fix-grade-mixed-mode/validation-report-local-20261219-1503.md"
            selector: ""
          operation: "added"
          fingerprint_version: 2
          dependencies:
            -
              path: "sdlc/deliveries/D-004-fix-grade-mixed-mode/_index.md"
              selector: "features_affected"
            -
              path: "sdlc/deliveries/D-004-fix-grade-mixed-mode/test-report.md"
              selector: ""
          trigger_trace:
            signals:
              - 1
            decision: "evaluate"
            signal_trace:
              -
                signal: 1
                hit: true
                reason: "对象完成态跃迁：验收报告落盘即触发（机械下限）"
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
            round: 4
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
        round: 4
        subject_fingerprint: "sha256:71b495fdac62"
        evidence:
          mechanical: "六份归档 junit 加总 54 条无失败；test-report 对账 42/42；检查指纹节点与逐件同值；第四轮：G5 前检查脚本能识别出 4 条合并行里的用例"
          semantic: "三轮 fresh reviewer：首轮提出 3 条材料级问题（首轮失败无日志、缺真实环境实测段、SC-63/64 豁免口径）；第二轮窄复核认定后两条已解决、首轮失败的限定仍有遗漏；第二轮意见已落实，落实后没有再单独复核。第四轮（受控重入）：fresh reviewer 复核验收报告 diff，确认只把 4 处简写补成完整编号，结果与归属未变，4 个编号在用例设计和 test-report 中均存在且为通过"
          behavioral: "presence-only"
        evaluation_provenance:
          reviewer_mode: "fresh-subagent"
          fallback: "none"
          runtime: "claude-code"
    g5:
      contract_ref: "deliver-g5-release"
      units:
        -
          unit_id: "release:release-plan.md"
          subject_fingerprint: "sha256:f7e7a4c78afb"
          state: "satisfied"
          source_ref:
            path: "sdlc/deliveries/D-004-fix-grade-mixed-mode/release-plan.md"
            selector: ""
          operation: "added"
          fingerprint_version: 2
          dependencies:
            -
              path: "sdlc/deliveries/D-004-fix-grade-mixed-mode/validation-report-local-20261219-1503.md"
              selector: ""
          trigger_trace:
            signals:
              - 1
            decision: "evaluate"
            signal_trace:
              -
                signal: 1
                hit: true
                reason: "对象完成态跃迁：发布计划落盘即触发（机械下限）"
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
              count: 5
              max_severity: "advisory"
            consecutive_no_progress: 0
            root_cause_studied: false
          evaluation_provenance:
            reviewer_mode: "fresh-subagent"
            fallback: "none"
            runtime: "claude-code"
      node_closure:
        state: "satisfied"
        round: 2
        subject_fingerprint: "sha256:f7e7a4c78afb"
        evidence:
          mechanical: "G4 当前指纹 sha256:71b495fdac62 与 gates.g4.subject_fingerprint 一致；信源清单机械检查无缺失；发布计划 76 行含 Summary；ops-checklist 已定为 has_ops_actions false"
          semantic: "第一轮 fresh reviewer 指出 5 处：副标题文案、包装脚本清单、node 脚本只跑一份、回滚缺决定人与执行人、旧 jar 备份步骤；已逐条订正。第二轮 fresh reviewer 复核：两条判据均满足，另提 2 处小建议（信源清单补脚本、去内部编号），已采纳，之后没有再单独复核。信源抽查 3 条全部一致"
          behavioral: "presence-only"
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
      settlements:
        g3:
          outcome: "done"
          evidence: "已核实：结果页勾选同时导出答案时，已有打开答案文档的按钮（MainView.java 570-577 行），综合与单学期共用这段代码，本次不需新增入口；pc-result.md 页面规格未提及该按钮属规格遗漏，不影响本次交付行为。"
          basis:
            version: 1
            assessed_commit: "277ee8b7d327859c7abc40f83e34ce7ca097f713"
            definition_fingerprint: "sha256:d282d5cab00aca15c658436fa5fd2ef3d49b6570adb4b244807e325b5d87f87e"
            subjects:
              -
                ref:
                  path: "sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin"
                  selector: "SC-52"
                operation: "unchanged"
                fingerprint: "sha256:ea95328c8912"
              -
                ref:
                  path: "sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin"
                  selector: "SC-55"
                operation: "unchanged"
                fingerprint: "sha256:4d5acf604dbd"
              -
                ref:
                  path: "sdlc/specs/features/desktop-ui/ui/views/pc-result.md"
                  selector: ""
                operation: "unchanged"
                fingerprint: "sha256:f970197be424"
              -
                ref:
                  path: "sdlc/specs/features/paper-export/behaviors/answer-export.gherkin"
                  selector: "SC-25"
                operation: "unchanged"
                fingerprint: "sha256:ba0ce200c10a"
              -
                ref:
                  path: "sdlc/specs/features/paper-export/behaviors/answer-export.gherkin"
                  selector: "SC-28"
                operation: "unchanged"
                fingerprint: "sha256:5b235c39e17d"
            evidence_refs:
              -
                ref:
                  path: "src/main/java/com/mathquestion/ui/MainView.java"
                  selector: "L570-L577"
                sha256: "460f2c2032ff06bb2681ff65bbbca5986adb68e1b7345dc18ae0f89f7646fdde"
        g4:
          outcome: "done"
          evidence: "已重新核实：结果页勾选同时导出答案时，已有「在 Word 中打开答案 (DOCX)」按钮（MainView.java 623-631 行），综合与单学期共用这段代码，本次没有新增或改动入口；pc-result.md 页面规格未提及该按钮属规格遗漏，不影响本次交付行为。G3 时的证据行号因实现阶段改代码已漂移，这里按当前代码重新绑定。"
          basis:
            version: 1
            assessed_commit: "e0d31dbd5a9a7313c7279d2967541a4c0b54a2b8"
            definition_fingerprint: "sha256:d282d5cab00aca15c658436fa5fd2ef3d49b6570adb4b244807e325b5d87f87e"
            subjects:
              -
                ref:
                  path: "sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin"
                  selector: "SC-52"
                operation: "unchanged"
                fingerprint: "sha256:ea95328c8912"
              -
                ref:
                  path: "sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin"
                  selector: "SC-55"
                operation: "unchanged"
                fingerprint: "sha256:4d5acf604dbd"
              -
                ref:
                  path: "sdlc/specs/features/desktop-ui/ui/views/pc-result.md"
                  selector: ""
                operation: "unchanged"
                fingerprint: "sha256:f970197be424"
              -
                ref:
                  path: "sdlc/specs/features/paper-export/behaviors/answer-export.gherkin"
                  selector: "SC-25"
                operation: "unchanged"
                fingerprint: "sha256:ba0ce200c10a"
              -
                ref:
                  path: "sdlc/specs/features/paper-export/behaviors/answer-export.gherkin"
                  selector: "SC-28"
                operation: "unchanged"
                fingerprint: "sha256:5b235c39e17d"
            evidence_refs:
              -
                ref:
                  path: "src/main/java/com/mathquestion/ui/MainView.java"
                  selector: "L623-L631"
                sha256: "711783fa5a6bbdb9ea240a5b0b87ce62e3869f328657c1277b75eff7e73680f8"
verification:
  cross_feature_regression:
    features_checked: 3
    cases_run: 54
    failed: 0
  traceability:
    behaviors_total: 16
    behaviors_covered: 16
    extension_tc_total: 4
    extension_tc_run: 4
    excess_code: false
    spec_sync:
      status: ok
      base_suspect: []
      unit_total: 8
      counts: { synced: 7, drift: 1, no_sync: 0, spec_absent: 0 }
      closed: true
      coverage_closed: true
      uncovered_paths: []
      note: "1 项漂移（题量页数回填）已在本交付内补并回验通过，详见 validation-report 轴二"
  loop_count: 1
  loop_history:
    - round: 1
      failed: [TC-UI-IDEMPOTENT-001]
      classified_as: 代码缺陷
      routed_to: implement
      note: "会话记录中首轮全量 33 条有 1 条失败（无归档日志，归档日志最早一次为 33 条全绿）；关闭综合/返回/ESC 退出时没保存题量页数。回 Implement 修 MainView.rememberCountAndPages 后重跑 54/54"
  flaky: []
  archived_reports:
    - attachments/test-reports/TEST-com.mathquestion.generator.AllFeaturesVerificationTest.xml
    - attachments/test-reports/TEST-com.mathquestion.generator.ExporterTest.xml
    - attachments/test-reports/TEST-com.mathquestion.generator.GradeMixedQuizTest.xml
    - attachments/test-reports/TEST-com.mathquestion.generator.QuestionGeneratorTest.xml
    - attachments/test-reports/TEST-com.mathquestion.model.GradeTest.xml
    - attachments/test-reports/TEST-com.mathquestion.ui.MainViewMixedModeUiTest.xml
    - attachments/test-reports/test-run-log.jsonl
  stages:
    - stage: 1
      env: local
      api_pass_rate: "29/29"
      ui_pass_rate: "25/25"
      released: true
      release_reason: null
      cross_feature_pass: "54/54"
      na_reasons: { api: null, ui: null, cross_feature: null }
      report_paths:
        api: "attachments/test-reports/TEST-com.mathquestion.generator.*.xml"
        ui: "attachments/test-reports/TEST-com.mathquestion.ui.MainViewMixedModeUiTest.xml"
        cross_feature: "target/surefire-reports/"
    - stage: 2
      env: tf
      api_pass_rate: "N/A"
      ui_pass_rate: "N/A"
      released: true
      release_reason: "本项目是 JavaFX 桌面应用，没有 TF 近真实环境；验收报告记录 Human 已确认「记为本机环境单阶段」，系统验收即 Human 对 G4 验收报告的审查。G4 题集已把这条放行豁免单独列出请 Human 再确认"
      cross_feature_pass: "N/A"
      na_reasons:
        api: "无 TF 环境，桌面应用无部署环境"
        ui: "无 TF 环境，桌面应用无部署环境"
        cross_feature: "无 TF 环境；跨 Feature 回归已在阶段 1 本机完成 54/54"
      report_paths:
        api: null
        ui: null
        cross_feature: null
blockers: []
artifacts:
  validation_report:
    path: validation-report-local-20261219-1503.md
    role: 验收报告（G4 审查文件）
  test_plan:
    path: test-plan.md
    role: 应跑分母（42 条 TC）
  test_report:
    path: test-report.md
    role: 五态对账（机械聚合）
  gate_events:
    path: gate-events.md
    role: 统一 gate 事件账本（正向行机械追加 + 回退向先记账；纯 append-only，行序即时间序）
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
  gate_review_g4:
    path: gate/gate-review-g4.md
    role: G4 审核正文
  gate_questions_g4:
    path: gate/questions-g4.json
    role: G4 题集
  release_plan:
    path: release-plan.md
    role: 发布计划（G5 审查产物）
  gate_review_g5:
    path: gate/gate-review-g5.md
    role: G5 审核正文
  gate_questions_g5:
    path: gate/questions-g5.json
    role: G5 题集
  gate_receipts:
    path: gate/receipts/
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

> `203202c...a2011fa` @ 2026-12-19 · 机械派生，手工编辑会被覆盖

**specs 变更**：

| 变更 | 文件 |
|------|------|
| 修改 | [business.md](../../specs/architecture/business.md) <!-- sdlc/specs/architecture/business.md --> |
| 修改 | [_index.md](../../specs/concepts/_index.md) <!-- sdlc/specs/concepts/_index.md --> |
| 修改 | [paper.md](../../specs/concepts/paper.md) <!-- sdlc/specs/concepts/paper.md --> |
| 修改 | [_index.md](../../specs/features/desktop-ui/_index.md) <!-- sdlc/specs/features/desktop-ui/_index.md --> |
| 修改 | [_index.md](../../specs/features/desktop-ui/behaviors/_index.md) <!-- sdlc/specs/features/desktop-ui/behaviors/_index.md --> |
| 新增 | [grade-mixed-mode.gherkin](../../specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin) <!-- sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin --> |
| 修改 | [contracts.md](../../specs/features/desktop-ui/contracts.md) <!-- sdlc/specs/features/desktop-ui/contracts.md --> |
| 新增 | [manual-cases.md](../../specs/features/desktop-ui/test/grade-mixed-mode/manual-cases.md) <!-- sdlc/specs/features/desktop-ui/test/grade-mixed-mode/manual-cases.md --> |
| 新增 | [review-report.md](../../specs/features/desktop-ui/test/grade-mixed-mode/review-report.md) <!-- sdlc/specs/features/desktop-ui/test/grade-mixed-mode/review-report.md --> |
| 新增 | [test-cases.md](../../specs/features/desktop-ui/test/grade-mixed-mode/test-cases.md) <!-- sdlc/specs/features/desktop-ui/test/grade-mixed-mode/test-cases.md --> |
| 新增 | [test-points.md](../../specs/features/desktop-ui/test/grade-mixed-mode/test-points.md) <!-- sdlc/specs/features/desktop-ui/test/grade-mixed-mode/test-points.md --> |
| 新增 | [scene-registry.md](../../specs/features/desktop-ui/ui/scene-registry.md) <!-- sdlc/specs/features/desktop-ui/ui/scene-registry.md --> |
| 修改 | [_index.md](../../specs/features/desktop-ui/ui/views/_index.md) <!-- sdlc/specs/features/desktop-ui/ui/views/_index.md --> |
| 修改 | [pc-count-input.md](../../specs/features/desktop-ui/ui/views/pc-count-input.md) <!-- sdlc/specs/features/desktop-ui/ui/views/pc-count-input.md --> |
| 新增 | [pc-count-input.prototype.html](../../specs/features/desktop-ui/ui/views/pc-count-input.prototype.html) <!-- sdlc/specs/features/desktop-ui/ui/views/pc-count-input.prototype.html --> |
| 修改 | [pc-home.md](../../specs/features/desktop-ui/ui/views/pc-home.md) <!-- sdlc/specs/features/desktop-ui/ui/views/pc-home.md --> |
| 修改 | [pc-preview-dialog.md](../../specs/features/desktop-ui/ui/views/pc-preview-dialog.md) <!-- sdlc/specs/features/desktop-ui/ui/views/pc-preview-dialog.md --> |
| 修改 | [pc-result.md](../../specs/features/desktop-ui/ui/views/pc-result.md) <!-- sdlc/specs/features/desktop-ui/ui/views/pc-result.md --> |
| 修改 | [_index.md](../../specs/features/paper-export/_index.md) <!-- sdlc/specs/features/paper-export/_index.md --> |
| 修改 | [_index.md](../../specs/features/paper-export/behaviors/_index.md) <!-- sdlc/specs/features/paper-export/behaviors/_index.md --> |
| 修改 | [answer-export.gherkin](../../specs/features/paper-export/behaviors/answer-export.gherkin) <!-- sdlc/specs/features/paper-export/behaviors/answer-export.gherkin --> |
| 修改 | [contracts.md](../../specs/features/paper-export/contracts.md) <!-- sdlc/specs/features/paper-export/contracts.md --> |
| 新增 | [api-test-procedure.md](../../specs/features/paper-export/test/answer-export/api-test-procedure.md) <!-- sdlc/specs/features/paper-export/test/answer-export/api-test-procedure.md --> |
| 新增 | [manual-cases.md](../../specs/features/paper-export/test/answer-export/manual-cases.md) <!-- sdlc/specs/features/paper-export/test/answer-export/manual-cases.md --> |
| 新增 | [review-report.md](../../specs/features/paper-export/test/answer-export/review-report.md) <!-- sdlc/specs/features/paper-export/test/answer-export/review-report.md --> |
| 新增 | [test-cases.md](../../specs/features/paper-export/test/answer-export/test-cases.md) <!-- sdlc/specs/features/paper-export/test/answer-export/test-cases.md --> |
| 新增 | [test-points.md](../../specs/features/paper-export/test/answer-export/test-points.md) <!-- sdlc/specs/features/paper-export/test/answer-export/test-points.md --> |
| 修改 | [_index.md](../../specs/features/question-generation/_index.md) <!-- sdlc/specs/features/question-generation/_index.md --> |
| 修改 | [_index.md](../../specs/features/question-generation/behaviors/_index.md) <!-- sdlc/specs/features/question-generation/behaviors/_index.md --> |
| 修改 | [grade-mixed-quiz.gherkin](../../specs/features/question-generation/behaviors/grade-mixed-quiz.gherkin) <!-- sdlc/specs/features/question-generation/behaviors/grade-mixed-quiz.gherkin --> |
| 新增 | [api-test-procedure.md](../../specs/features/question-generation/test/grade-mixed-quiz/api-test-procedure.md) <!-- sdlc/specs/features/question-generation/test/grade-mixed-quiz/api-test-procedure.md --> |
| 新增 | [manual-cases.md](../../specs/features/question-generation/test/grade-mixed-quiz/manual-cases.md) <!-- sdlc/specs/features/question-generation/test/grade-mixed-quiz/manual-cases.md --> |
| 新增 | [review-report.md](../../specs/features/question-generation/test/grade-mixed-quiz/review-report.md) <!-- sdlc/specs/features/question-generation/test/grade-mixed-quiz/review-report.md --> |
| 新增 | [test-cases.md](../../specs/features/question-generation/test/grade-mixed-quiz/test-cases.md) <!-- sdlc/specs/features/question-generation/test/grade-mixed-quiz/test-cases.md --> |
| 新增 | [test-points.md](../../specs/features/question-generation/test/grade-mixed-quiz/test-points.md) <!-- sdlc/specs/features/question-generation/test/grade-mixed-quiz/test-points.md --> |
| 修改 | [paper-generation-flow.md](../../specs/storylines/paper-generation-flow.md) <!-- sdlc/specs/storylines/paper-generation-flow.md --> |
| 新增 | [paper-generation-flow.md](../../specs/storylines/test/paper-generation-flow.md) <!-- sdlc/specs/storylines/test/paper-generation-flow.md --> |

**本 delivery 产物**：

| 变更 | 文件 |
|------|------|
| 新增 | [.quality-lint-state.json](.quality-lint-state.json)（未提交） <!-- sdlc/deliveries/D-004-fix-grade-mixed-mode/.quality-lint-state.json --> |
| 新增 | [](attachments)（未提交） <!-- sdlc/deliveries/D-004-fix-grade-mixed-mode/attachments/ --> |
| 新增 | [attest-execution.jsonl](attest-execution.jsonl) <!-- sdlc/deliveries/D-004-fix-grade-mixed-mode/attest-execution.jsonl --> |
| 新增 | [audit-dossier.json](audit-dossier.json) <!-- sdlc/deliveries/D-004-fix-grade-mixed-mode/audit-dossier.json --> |
| 新增 | [code-review-report.md](code-review-report.md) <!-- sdlc/deliveries/D-004-fix-grade-mixed-mode/code-review-report.md --> |
| 新增 | [decisions.md](decisions.md) <!-- sdlc/deliveries/D-004-fix-grade-mixed-mode/decisions.md --> |
| 新增 | [design-digest.md](design-digest.md)（未提交） <!-- sdlc/deliveries/D-004-fix-grade-mixed-mode/design-digest.md --> |
| 新增 | [gate-events.md](gate-events.md) <!-- sdlc/deliveries/D-004-fix-grade-mixed-mode/gate-events.md --> |
| 新增 | [gate-review-g2.html](gate/gate-review-g2.html) <!-- sdlc/deliveries/D-004-fix-grade-mixed-mode/gate/gate-review-g2.html --> |
| 新增 | [gate-review-g2.md](gate/gate-review-g2.md) <!-- sdlc/deliveries/D-004-fix-grade-mixed-mode/gate/gate-review-g2.md --> |
| 新增 | [gate-review-g3.html](gate/gate-review-g3.html) <!-- sdlc/deliveries/D-004-fix-grade-mixed-mode/gate/gate-review-g3.html --> |
| 新增 | [gate-review-g3.md](gate/gate-review-g3.md) <!-- sdlc/deliveries/D-004-fix-grade-mixed-mode/gate/gate-review-g3.md --> |
| 新增 | [gate-review-g4.md](gate/gate-review-g4.md)（未提交） <!-- sdlc/deliveries/D-004-fix-grade-mixed-mode/gate/gate-review-g4.md --> |
| 新增 | [index.html](gate/index.html) <!-- sdlc/deliveries/D-004-fix-grade-mixed-mode/gate/index.html --> |
| 新增 | [questions-g2.json](gate/questions-g2.json) <!-- sdlc/deliveries/D-004-fix-grade-mixed-mode/gate/questions-g2.json --> |
| 新增 | [questions-g3.json](gate/questions-g3.json) <!-- sdlc/deliveries/D-004-fix-grade-mixed-mode/gate/questions-g3.json --> |
| 新增 | [questions-g4.json](gate/questions-g4.json)（未提交） <!-- sdlc/deliveries/D-004-fix-grade-mixed-mode/gate/questions-g4.json --> |
| 新增 | [D-004-fix-grade-mixed-mode-g2.json](gate/receipts/D-004-fix-grade-mixed-mode-g2.json) <!-- sdlc/deliveries/D-004-fix-grade-mixed-mode/gate/receipts/D-004-fix-grade-mixed-mode-g2.json --> |
| 新增 | [D-004-fix-grade-mixed-mode-g2b.json](gate/receipts/D-004-fix-grade-mixed-mode-g2b.json) <!-- sdlc/deliveries/D-004-fix-grade-mixed-mode/gate/receipts/D-004-fix-grade-mixed-mode-g2b.json --> |
| 新增 | [D-004-fix-grade-mixed-mode-g3c.json](gate/receipts/D-004-fix-grade-mixed-mode-g3c.json) <!-- sdlc/deliveries/D-004-fix-grade-mixed-mode/gate/receipts/D-004-fix-grade-mixed-mode-g3c.json --> |
| 新增 | [ops-checklist.md](ops-checklist.md) <!-- sdlc/deliveries/D-004-fix-grade-mixed-mode/ops-checklist.md --> |
| 新增 | [scope.md](scope.md) <!-- sdlc/deliveries/D-004-fix-grade-mixed-mode/scope.md --> |
| 新增 | [sources-audit.md](sources-audit.md)（未提交） <!-- sdlc/deliveries/D-004-fix-grade-mixed-mode/sources-audit.md --> |
| 新增 | [tasks.md](tasks.md) <!-- sdlc/deliveries/D-004-fix-grade-mixed-mode/tasks.md --> |
| 新增 | [test-plan.md](test-plan.md)（未提交） <!-- sdlc/deliveries/D-004-fix-grade-mixed-mode/test-plan.md --> |
| 新增 | [test-report.md](test-report.md)（未提交） <!-- sdlc/deliveries/D-004-fix-grade-mixed-mode/test-report.md --> |
| 新增 | [test-run-log.jsonl](test-run-log.jsonl)（未提交） <!-- sdlc/deliveries/D-004-fix-grade-mixed-mode/test-run-log.jsonl --> |
| 新增 | [pc-count-input.proposal.html](ui/pc-count-input.proposal.html) <!-- sdlc/deliveries/D-004-fix-grade-mixed-mode/ui/pc-count-input.proposal.html --> |
| 新增 | [validation-report-local-20261219-1503.md](validation-report-local-20261219-1503.md)（未提交） <!-- sdlc/deliveries/D-004-fix-grade-mixed-mode/validation-report-local-20261219-1503.md --> |

<!-- change-ledger:end -->
<!-- sdlc:gate-receipt gate=g2 review_id=9f2c8f9494e6c713e2030c7e4b5518e55e4be87a9cd277e54ae0edf177ffd2a4 -->
### G2 Review — 2026-12-18T07:54:02.261Z
**Q1**: "本项目是 JavaFX 桌面应用，框架自带的界面原型工具要求填写 Vue 页面文件、T 码等 Web 专属字段，这些没法如实填，校验钩子因此留有 1 条「原型元信息缺失」警告（不是错误）。我手画了一份 HTML 示意图（改前 / 改后，红框标出 4 处改动），用来给你看界面改成什么样。示意图要不要作为本次 G2 的界面依据？"
**A**: "接受手画示意图，保留元信息警告（推荐）"
**Q2**: "「关闭年级综合」开关放在哪里？示意图里放在左侧信息区、「七年级综合」标签的正下方，仅综合模式显示。"
**A**: "标签正下方（推荐）"
**Q3**: "综合模式下点「返 回」或按 ESC，现状是跳到上册的题型选择页，而且综合模式标志没有清除，之后随便选一个题型仍会按综合出题，界面标签也对不上。关闭开关做完后，这个按钮应该怎样？"
**A**: "返回首页并关闭综合模式（推荐）"
**Q4**: "综合模式的行为规格（桌面界面 SC-50 ~ SC-56、导出命名 SC-25 ~ SC-28、综合出题与关闭 SC-63 / SC-64）是否完整、准确，可作为 Design / Implement 与验收的依据？上面三个问题你已拍板，答案已补进规格；独立复核已完成，没有阻断项，只剩几条建议级问题（见审核页「尚未确认的问题」）。"
**A**: "通过（推荐）"
**review_id**: 9f2c8f9494e6c713e2030c7e4b5518e55e4be87a9cd277e54ae0edf177ffd2a4
**reviewed_commit**: f3e97ce12161e2f09969a604a19a888d9586dfb9
**Decision**: passed — 2026-12-18T07:57:04.670Z
<!-- /sdlc:gate-receipt -->
<!-- sdlc:gate-receipt gate=g2 review_id=57e69fe29417410293a6efea75b092b195fcb5b7ec42353a0ac2a9d6b2ae2720 -->
### G2 Review — 2026-12-18T09:09:12.538Z
**Q1**: "上次 G2 你已通过（桌面界面 SC-50 ~ SC-56、导出命名 SC-25 ~ SC-28、综合出题与关闭 SC-63 / SC-64）。之后在设计阶段你确认「预览弹窗标题也一并改」，所以 G2 受控回退并补了一项：综合模式下预览弹窗标题显示「题目与答案实时预览 - 七年级综合」，不显示题型名（新增场景 SC-57，单学期弹窗标题回归并入 SC-55，页面规格与界面契约表同步，交付范围说明加了一条）。其余规格没动。新增内容已由独立复核员窄复核，无阻断项。是否确认现在的完整规格可以作为设计与验收依据？"
**A**: "通过（推荐）"
**review_id**: 57e69fe29417410293a6efea75b092b195fcb5b7ec42353a0ac2a9d6b2ae2720
**reviewed_commit**: 12d9583f4ae28de9f4a1c463645fd1c3bfc641b0
**Decision**: passed — 2026-12-18T09:10:03.620Z
<!-- /sdlc:gate-receipt -->
<!-- sdlc:gate-receipt gate=g3 review_id=89528b4c80233fb844c028c8a6852343cc08c1540ef32740083d6c1a66c52288 -->
### G3 Review — 2026-12-18T14:35:28.562Z
**Q1**: "ADR-01：导出方法和文档生成方法各加一个带「是否综合」开关的新写法，旧写法转调新写法，已有调用不用改；综合时不再看题型。ADR-02：给年级加一个取「七年级综合」这类名字的方法，18 个学期各自对应，取不到时退回「7年级综合」并记日志。ADR-03：见下面「返回行为」一题。ADR-04：按你的要求，界面行为也用 TestFX 自动化，命名与标题仍用自动测试。请看一遍有没有你不认可的。"
**A**: "认可（推荐）"
**Q2**: "G2 通过的规格 SC-53 写的是关闭综合后「恢复原有选择状态」，SC-56 写的是返回首页。设计把它理解为：点「关闭年级综合」、综合模式下点「返 回」或按 ESC，都只是关掉综合标志并回到首页，由用户重新选学期和题型，不去记住进入综合前选的是什么。关闭按钮只出现在输入页；结果页继续用现有的「返回主菜单」。这是对已通过文字的一种解读，不是原文。"
**A**: "认可（推荐）"
**Q3**: "你在审查中选了「要补界面自动化」，设计据此改为引入 TestFX（只在测试范围，版本 4.0.18），并在本机用临时工程实测通过。范围按你选的「覆盖全部界面场景」：SC-50~57 的界面场景（标签、关闭开关、返回/ESC、预览标题、生成传参）各有自动用例，新增一个测试底座任务；Verify 阶段仍补一次实机截图核对观感。代价：新增测试依赖、任务从 7 个变成 8 个，界面测试按文字找控件，改文案要同步改用例。"
**A**: "TestFX 覆盖全部界面场景（推荐）"
**Q4**: "界面自动化测试走到结果页会真的把 docx 写进导出目录（Windows 默认 C:\\口算题），而这个目录只能通过原生文件选择框修改，测试点不了。需要选一个隔离办法。"
**A**: "测试前写偏好设置（推荐）"
**Q5**: "新增测试：年级名称测试类（GradeTest）和导出测试类里新增的几个用例。你的全局习惯是「单元测试验证通过后删除，不留在代码库」，但这个项目的基线是已有的 JUnit 测试保留在仓库，验收证据也要求可重复运行。两条规则在这里冲突。"
**A**: "保留（推荐）"
**Q6**: "本次共 4 条技术决策、8 个实现任务（测试底座 1、年级名称 1、文档标题 1、导出命名 1、界面 4）；规格 SC-50 ~ SC-57 与导出场景 SC-23 ~ SC-28 都有任务承接，SC-63 / SC-64 出题行为不改，已在决策里写明豁免，SC-64 在 Verify 人工抽查生成的题目。测试设计 4 份已由你确认（审查后按「界面自动化」同步了验证口径）；信源抽查 6 条全部与原文一致。「结果页没有打开答案文档按钮」的待办经核实结果页已有该按钮，已结算，无需代码改动。需要如实告知：界面自动化改动后的复核最后一轮提出的修订已落实，但落实后没有再单独复核一次。是否通过 G3？"
**A**: "通过（推荐）"
**review_id**: 89528b4c80233fb844c028c8a6852343cc08c1540ef32740083d6c1a66c52288
**reviewed_commit**: ec3e779090cf104c1339c84cc3e7275141afebd8
**Decision**: passed — 2026-12-18T14:36:38.598Z
<!-- /sdlc:gate-receipt -->
<!-- sdlc:gate-receipt gate=g4 review_id=9cb870b77d8e63b07dd7a3fbb3e6491eea7cad3e1e4b680bed12ca23d8c651ce -->
### G4 Review — 2026-12-20T08:37:01.084Z
**Q1**: "本仓的验证基线是「集成 + 系统」两个阶段都启用。本交付是 JavaFX 桌面应用，没有 TF 近真实环境，只能在本机跑。验收报告记录你之前已确认「记为本机环境单阶段」，账本里据此把阶段 2 写成「放行」，原因写明「无 TF 环境，系统验收即你对本次验收报告的审查」。这是手动放行豁免，不是 TF 实测通过，所以单独请你再确认一次。本仓之前的 D-001（纯规格交付）也用过同样的「手动放行并写明原因」写法，但那次没有产品代码，本次是第一次对有代码的桌面交付这样处理。"
**A**: "认可，按本机单阶段放行（推荐）"
**Q2**: "导出的试卷标题、文件名由 docx 内部 XML 断言和真实落盘文件断言验证，界面由 TestFX 真实点击验证，这些都是可重复的自动证据。但没有做真机逐页截图走查，也没有用真实 Word 打开导出文件目视检查，所以字体、排版、界面观感没被验证。另外综合出题「抽到的题都属于所选题型」（SC-64）只有一个抽 20 题的自动断言和一次不可重复的抽查，不是全量证明。这些是出题和排版的既有部分，本次没改。另外要如实说明：框架要求每条测试用例在 tests/api 和 tests/browser 下有对应脚本，本项目是 Java 桌面应用，我补了「薄包装」脚本把 42 条用例对应到实际的 Java 测试类并调 mvn 执行；其中 UI 侧已真实跑过一份（25 个界面用例全绿），API 侧是 Python 脚本，本机没有 Python，没有执行过，只能证明存在与对应关系。原型还原度没有跑框架的网页比对工具，是人工对照，没有截图，发现 1 处差异（关闭按钮少了「✕」，见下一题）。"
**A**: "接受剩余风险，进入发布准备（推荐）"
**Q3**: "手画示意图里按钮写的是「✕ 关闭年级综合」，你通过的行为规格、页面规格和测试都写「关闭年级综合」，没有 ✕。实现取了规格文字。因为本次没有做真机截图，没法在截图上让你直接看到按钮。"
**A**: "接受，按规格文字不带 ✕（推荐）"
**Q4**: "界面自动测试靠真实鼠标点击，本机能跑；没有桌面的构建机预计跑不了（未实测）。整套 `mvn test` 从十几秒变成约 270 秒。本项目暂时没有 CI，所以眼下不影响使用。这一条在选 TestFX 时没有写进代价清单，现在如实告知。"
**A**: "接受，以后接 CI 时再处理（推荐）"
**Q5**: "本机 54 个自动用例全过，42 条测试用例对账全过，待豁免清单为空，三个受影响功能回归都过；验证中发现的一个题量页数回填缺陷已修并复测通过。需要如实说明的有五点：没有 TF 环境，系统阶段按本机单阶段放行；没做真机截图和真实 Word 查看；SC-64 抽题证据偏弱；验证中那次失败没有归档日志；验收报告订正后的最后一轮没有再单独复核。信源抽查 3 条全部与原文一致。是否通过 G4？"
**A**: "通过（推荐）"
**review_id**: 9cb870b77d8e63b07dd7a3fbb3e6491eea7cad3e1e4b680bed12ca23d8c651ce
**reviewed_commit**: d36b5de2f3a844490c8efc2bca6656486c32b187
**Decision**: passed — 2026-12-21T04:05:38.720Z
<!-- /sdlc:gate-receipt -->
<!-- sdlc:gate-receipt gate=g4 review_id=311716d9cbba942b627b1aaf46268aa04d33bf80ee6e034ec0178adb62559696 -->
### G4 Review — 2026-12-21T09:02:26.538Z
**Q1**: "本仓的验证基线是「集成 + 系统」两个阶段都启用。本交付是 JavaFX 桌面应用，没有 TF 近真实环境，只能在本机跑。验收报告记录你之前已确认「记为本机环境单阶段」，账本里据此把阶段 2 写成「放行」，原因写明「无 TF 环境，系统验收即你对本次验收报告的审查」。这是手动放行豁免，不是 TF 实测通过，所以单独请你再确认一次。本仓之前的 D-001（纯规格交付）也用过同样的「手动放行并写明原因」写法，但那次没有产品代码，本次是第一次对有代码的桌面交付这样处理。"
**A**: "认可，按本机单阶段放行（推荐）"
**Q2**: "导出的试卷标题、文件名由 docx 内部 XML 断言和真实落盘文件断言验证，界面由 TestFX 真实点击验证，这些都是可重复的自动证据。但没有做真机逐页截图走查，也没有用真实 Word 打开导出文件目视检查，所以字体、排版、界面观感没被验证。另外综合出题「抽到的题都属于所选题型」（SC-64）只有一个抽 20 题的自动断言和一次不可重复的抽查，不是全量证明。这些是出题和排版的既有部分，本次没改。另外要如实说明：框架要求每条测试用例在 tests/api 和 tests/browser 下有对应脚本，本项目是 Java 桌面应用，我补了「薄包装」脚本把 42 条用例对应到实际的 Java 测试类并调 mvn 执行；其中 UI 侧已真实跑过一份（25 个界面用例全绿），API 侧是 Python 脚本，本机没有 Python，没有执行过，只能证明存在与对应关系。原型还原度没有跑框架的网页比对工具，是人工对照，没有截图，发现 1 处差异（关闭按钮少了「✕」，见下一题）。"
**A**: "接受剩余风险，进入发布准备（推荐）"
**Q3**: "手画示意图里按钮写的是「✕ 关闭年级综合」，你通过的行为规格、页面规格和测试都写「关闭年级综合」，没有 ✕。实现取了规格文字。因为本次没有做真机截图，没法在截图上让你直接看到按钮。"
**A**: "接受，按规格文字不带 ✕（推荐）"
**Q4**: "界面自动测试靠真实鼠标点击，本机能跑；没有桌面的构建机预计跑不了（未实测）。整套 `mvn test` 从十几秒变成约 270 秒。本项目暂时没有 CI，所以眼下不影响使用。这一条在选 TestFX 时没有写进代价清单，现在如实告知。"
**A**: "接受，以后接 CI 时再处理（推荐）"
**Q5**: "本机 54 个自动用例全过，42 条测试用例对账全过，待豁免清单为空，三个受影响功能回归都过；验证中发现的一个题量页数回填缺陷已修并复测通过。需要如实说明的有五点：没有 TF 环境，系统阶段按本机单阶段放行；没做真机截图和真实 Word 查看；SC-64 抽题证据偏弱；验证中那次失败没有归档日志；验收报告订正后的最后一轮没有再单独复核。信源抽查 3 条全部与原文一致。是否通过 G4？"
**A**: "通过（推荐）"
**review_id**: 311716d9cbba942b627b1aaf46268aa04d33bf80ee6e034ec0178adb62559696
**reviewed_commit**: 698e14e9d03cb8422f247e455dba891a27d96721
**Decision**: passed — 2026-12-21T09:04:37.809Z
<!-- /sdlc:gate-receipt -->
<!-- sdlc:gate-receipt gate=g5 review_id=1b8758b6bee5c66b407166d447aab5c1c32b25c3ba0586446da8b38093332382 -->
### G5 Review — 2026-12-21T09:36:13.667Z
**Q1**: "恢复办法是：在主线 `git revert -m 1` 本次合并提交，重新 `mvn clean package -DskipTests`，换回旧 jar，约 10 分钟。这是桌面单机程序，不保存业务数据，已导出的 docx 不受影响，所以恢复没有数据代价。但这套步骤没有真的演练过（没有在合并后的主线上实际执行一次回退再打包），只是按 git 的标准行为推演。恢复的触发条件是你或老师在使用中发现综合或单学期导出的文件名、标题错误，或界面异常。"
**A**: "接受，不额外演练（推荐）"
**Q2**: "G5（第五道关，发布关）是上线决定：你确认后，我会在本机把分支 `D-004-fix-grade-mixed-mode` 用 `--no-ff` 合并到 `main` 并推送到远端，同时把这个交付标记为完成、把对应的需求条目归档。合并之后还需要有人重新打包 jar 并替换旧版（`mvn clean package -DskipTests`），这一步不在本流程内，由你自行做。本次发布内容：「年级综合」导出的文件名、试卷标题、界面标签和预览弹窗标题改成「N年级综合」，综合模式新增「关闭年级综合」按钮，返回和 ESC 同样退出综合；没有数据库、接口和配置变化，没有运维侧上线动作。已满足：G4 已通过，本机 54 个用例全过。仍未满足、你已在 G4 接受的：没有真机截图和真实 Word 检查，Python 包装脚本没执行过，界面用例要有桌面的机器才能跑。主线 `main` 比分支分叉点多了 5 个提交，只动了需求条目、交付总览和复盘文档共 3 个文件，与本分支的改动没有重叠；我已用合并预演检查，没有冲突。合并会生成一个合并提交。"
**A**: "决定上线，合入 main（推荐）"
**review_id**: 1b8758b6bee5c66b407166d447aab5c1c32b25c3ba0586446da8b38093332382
**reviewed_commit**: a1b87c771541176046a801e8d3aa8c3c85a53647
**Decision**: passed — 2026-12-21T10:52:28.658Z
<!-- /sdlc:gate-receipt -->
