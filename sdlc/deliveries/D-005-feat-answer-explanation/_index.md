---
schema_version: 1
delivery: D-005-feat-answer-explanation
delivery_id: D-005-feat-answer-explanation
backlog_ref: backlog/feat-answer-explanation/_index.md
backlog_slug: feat-answer-explanation
branch: D-005-feat-answer-explanation
feature_branch: D-005-feat-answer-explanation
release_branch: main
workspace_mode: full
created: "2026-12-26"
updated: "2026-12-29"
review_format: 2
ledger_generation: 2
features: [question-generation, paper-export, desktop-ui]
features_affected: [question-generation, paper-export, desktop-ui]
feature_type: cross-feature
lifecycle: in_progress
phases:
  define: in_progress
  define_summary:
    behaviors_generated:
      - sdlc/specs/features/question-generation/behaviors/explain-answers-grade5-6.gherkin#SC-65
      - sdlc/specs/features/question-generation/behaviors/explain-answers-grade5-6.gherkin#SC-66
      - sdlc/specs/features/question-generation/behaviors/explain-answers-grade5-6.gherkin#SC-67
      - sdlc/specs/features/question-generation/behaviors/explain-answers-grade5-6.gherkin#SC-68
      - sdlc/specs/features/question-generation/behaviors/explain-answers-grade5-6.gherkin#SC-69
      - sdlc/specs/features/question-generation/behaviors/explain-answers-grade5-6.gherkin#SC-70
      - sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin#SC-71
      - sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin#SC-72
      - sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin#SC-73
      - sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin#SC-74
      - sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin#SC-75
      - sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin#SC-76
      - sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin#SC-77
      - sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin#SC-78
      - sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin#SC-79
      - sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin#SC-80
      - sdlc/specs/features/question-generation/behaviors/simplest-form-answers.gherkin#SC-81
      - sdlc/specs/features/question-generation/behaviors/simplest-form-answers.gherkin#SC-82
      - sdlc/specs/features/question-generation/behaviors/simplest-form-answers.gherkin#SC-83
      - sdlc/specs/features/question-generation/behaviors/simplest-form-answers.gherkin#SC-84
      - sdlc/specs/features/question-generation/behaviors/simplest-form-answers.gherkin#SC-85
      - sdlc/specs/features/question-generation/behaviors/simplest-form-answers.gherkin#SC-86
      - sdlc/specs/features/question-generation/behaviors/simplest-form-answers.gherkin#SC-87
      - sdlc/specs/features/question-generation/behaviors/simplest-form-answers.gherkin#SC-88
      - sdlc/specs/features/paper-export/behaviors/answer-explanation-export.gherkin#SC-29
      - sdlc/specs/features/paper-export/behaviors/answer-explanation-export.gherkin#SC-30
      - sdlc/specs/features/paper-export/behaviors/answer-explanation-export.gherkin#SC-31
      - sdlc/specs/features/paper-export/behaviors/answer-explanation-export.gherkin#SC-32
      - sdlc/specs/features/paper-export/behaviors/answer-explanation-export.gherkin#SC-33
      - sdlc/specs/features/paper-export/behaviors/answer-explanation-export.gherkin#SC-34
      - sdlc/specs/features/paper-export/behaviors/answer-explanation-export.gherkin#SC-35
      - sdlc/specs/features/paper-export/behaviors/answer-explanation-export.gherkin#SC-36
      - sdlc/specs/features/paper-export/behaviors/answer-explanation-export.gherkin#SC-37
      - sdlc/specs/features/desktop-ui/behaviors/choose-answer-explanation.gherkin#SC-58
      - sdlc/specs/features/desktop-ui/behaviors/choose-answer-explanation.gherkin#SC-59
      - sdlc/specs/features/desktop-ui/behaviors/choose-answer-explanation.gherkin#SC-60
      - sdlc/specs/features/desktop-ui/behaviors/choose-answer-explanation.gherkin#SC-61
      - sdlc/specs/features/desktop-ui/behaviors/choose-answer-explanation.gherkin#SC-62
      - sdlc/specs/features/desktop-ui/behaviors/choose-answer-explanation.gherkin#SC-63
      - sdlc/specs/features/desktop-ui/behaviors/choose-answer-explanation.gherkin#SC-64
      - sdlc/specs/features/desktop-ui/behaviors/choose-answer-explanation.gherkin#SC-65
      - sdlc/specs/features/desktop-ui/behaviors/choose-answer-explanation.gherkin#SC-66
      - sdlc/specs/features/desktop-ui/behaviors/choose-answer-explanation.gherkin#SC-67
    behaviors_count: 43
    # SC-20、SC-21 限定深红色的范围；SC-17 ~ SC-19 只把编号前缀由 BH 换成 SC
    behaviors_modified:
      - sdlc/specs/features/paper-export/behaviors/docx-math-rendering.gherkin#SC-17
      - sdlc/specs/features/paper-export/behaviors/docx-math-rendering.gherkin#SC-18
      - sdlc/specs/features/paper-export/behaviors/docx-math-rendering.gherkin#SC-19
      - sdlc/specs/features/paper-export/behaviors/docx-math-rendering.gherkin#SC-20
      - sdlc/specs/features/paper-export/behaviors/docx-math-rendering.gherkin#SC-21
    has_ui: true
  design: pending
  implement: pending
  verify: pending
  deliver: pending
gates:
  g1: { type: "hard", status: "passed", decided_at: "2026-12-28" }
  g2: { type: "hard", status: "pending", decided_at: null, review_doc: "gate/gate-review-g2.md" }
  g3: { type: "hard", status: "pending", decided_at: null }
  g4: { type: "hard", status: "pending", decided_at: null }
  g5: { type: "hard", status: "pending", decided_at: null }
artifacts:
  gate_events:
    path: gate-events.md
    role: 统一 gate 事件账本（正向行机械追加 + 回退向先记账；纯 append-only，行序即时间序）
  scope:
    path: scope.md
    role: 交付范围
  coverage:
    path: coverage.md
    role: 影响面核验
  test_coverage_map:
    path: test-coverage-map.md
    role: 影响面到测试用例的覆盖账本（Design 回填）
  design_digest:
    path: design-digest.md
    role: 交付级设计摘要
  data_testid_audit:
    path: data-testid-audit.md
    role: 界面元素测试标识审计
  sources_audit:
    path: sources-audit.md
    role: 信源抽查记录
  ops_checklist:
    path: ops-checklist.md
    role: 运维侧待办清单
  gate_questions:
    path: gate/
    role: 各 Gate 题集
  gate_receipts:
    path: gate/receipts/
deploy_commit: null
reverted: false
knowledge_capture_seeded: true
verify_code_changes: []
blockers: []
quality_checkpoint:
  schema_version: 2
  by_gate:
    g2:
      contract_ref: "define-g2-spec"
      units:
        -
          unit_id: "bh:sdlc/specs/features/question-generation/behaviors/explain-answers-grade5-6.gherkin"
          subject_fingerprint: "sha256:f89d48787d30"
          state: "satisfied"
          source_ref:
            path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade5-6.gherkin"
            selector: ""
          operation: "added"
          fingerprint_version: 2
          dependencies:
            -
              path: "sdlc/deliveries/D-005-feat-answer-explanation/_index.md"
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
                reason: "题型范围与故事逐条对应，没有另外的开放问题"
              -
                signal: 3
                hit: false
                reason: "需求批准后上游故事没有改动"
              -
                signal: 4
                hit: false
                reason: "例题数值可逐条验算，已随对象评价一并核对"
              -
                signal: 5
                hit: false
                reason: "没有同一问题反复出现"
              -
                signal: 6
                hit: false
                reason: "五六年级 24 种题型已全部列入，没有覆盖缺口"
          loop_control:
            round: 3
            prev_digest:
              count: 1
              max_severity: "advisory"
            consecutive_no_progress: 0
            root_cause_studied: false
          evaluation_provenance:
            reviewer_mode: "fresh-subagent"
            fallback: "none"
            runtime: "claude-code"
        -
          unit_id: "bh:sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin"
          subject_fingerprint: "sha256:6f440fd5cb9d"
          state: "satisfied"
          source_ref:
            path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin"
            selector: ""
          operation: "added"
          fingerprint_version: 2
          dependencies:
            -
              path: "sdlc/deliveries/D-005-feat-answer-explanation/_index.md"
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
                reason: "题型范围与故事逐条对应，没有另外的开放问题"
              -
                signal: 3
                hit: false
                reason: "需求批准后上游故事没有改动"
              -
                signal: 4
                hit: false
                reason: "公式和例题可逐条验算，已随对象评价一并核对"
              -
                signal: 5
                hit: false
                reason: "没有同一问题反复出现"
              -
                signal: 6
                hit: false
                reason: "七到九年级 33 种题型已全部列入，没有覆盖缺口"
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
          unit_id: "bh:sdlc/specs/features/question-generation/behaviors/simplest-form-answers.gherkin"
          subject_fingerprint: "sha256:a64f00624536"
          state: "satisfied"
          source_ref:
            path: "sdlc/specs/features/question-generation/behaviors/simplest-form-answers.gherkin"
            selector: ""
          operation: "added"
          fingerprint_version: 2
          dependencies:
            -
              path: "sdlc/deliveries/D-005-feat-answer-explanation/_index.md"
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
                reason: "最简写法的标准已由故事逐条给出"
              -
                signal: 3
                hit: false
                reason: "需求批准后上游故事没有改动"
              -
                signal: 4
                hit: false
                reason: "示例答案可逐条验算，已随对象评价一并核对"
              -
                signal: 5
                hit: false
                reason: "没有同一问题反复出现"
              -
                signal: 6
                hit: false
                reason: "14 种要修正的单项题型已全部列入"
          loop_control:
            round: 3
            prev_digest:
              count: 2
              max_severity: "advisory"
            consecutive_no_progress: 0
            root_cause_studied: false
          evaluation_provenance:
            reviewer_mode: "fresh-subagent"
            fallback: "none"
            runtime: "claude-code"
        -
          unit_id: "bh:sdlc/specs/features/paper-export/behaviors/answer-explanation-export.gherkin"
          subject_fingerprint: "sha256:2182f0f447fa"
          state: "satisfied"
          source_ref:
            path: "sdlc/specs/features/paper-export/behaviors/answer-explanation-export.gherkin"
            selector: ""
          operation: "added"
          fingerprint_version: 2
          dependencies:
            -
              path: "sdlc/deliveries/D-005-feat-answer-explanation/_index.md"
              selector: "features_affected"
            -
              path: "sdlc/specs/features/paper-export/_index.md"
              selector: ""
          trigger_trace:
            signals:
              - 1
              - 3
            decision: "evaluate"
            signal_trace:
              -
                signal: 1
                hit: true
                reason: "对象完成态跃迁：该文件落盘即触发（机械下限）"
              -
                signal: 2
                hit: false
                reason: "着色范围已与旧场景对齐，没有遗留的跨文件冲突"
              -
                signal: 3
                hit: true
                reason: "US-02 AC-6 改为只用 WPS 验收并于 2026-12-29 重新批准，SC-34 随之修改；用户选定数字开头时题号后空一格，写入 SC-30"
              -
                signal: 4
                hit: false
                reason: "题数和版式结果都可在文档里直接核对"
              -
                signal: 5
                hit: false
                reason: "没有同一问题反复出现"
              -
                signal: 6
                hit: false
                reason: "故事的 7 条验收标准都有场景对应"
          loop_control:
            round: 5
            prev_digest:
              count: 1
              max_severity: "advisory"
            consecutive_no_progress: 0
            root_cause_studied: false
          evaluation_provenance:
            reviewer_mode: "fresh-subagent"
            fallback: "none"
            runtime: "claude-code"
        -
          unit_id: "bh:sdlc/specs/features/desktop-ui/behaviors/choose-answer-explanation.gherkin"
          subject_fingerprint: "sha256:a918c5305b60"
          state: "satisfied"
          source_ref:
            path: "sdlc/specs/features/desktop-ui/behaviors/choose-answer-explanation.gherkin"
            selector: ""
          operation: "added"
          fingerprint_version: 2
          dependencies:
            -
              path: "sdlc/deliveries/D-005-feat-answer-explanation/_index.md"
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
                reason: "勾选的依赖关系已由用户逐项确认"
              -
                signal: 3
                hit: false
                reason: "需求批准后上游故事没有改动"
              -
                signal: 4
                hit: false
                reason: "勾选状态和文件结果都可直接观察"
              -
                signal: 5
                hit: false
                reason: "没有同一问题反复出现"
              -
                signal: 6
                hit: false
                reason: "故事的 7 条验收标准都有场景对应"
          loop_control:
            round: 2
            prev_digest:
              count: 2
              max_severity: "advisory"
            consecutive_no_progress: 0
            root_cause_studied: false
          evaluation_provenance:
            reviewer_mode: "fresh-subagent"
            fallback: "none"
            runtime: "claude-code"
        -
          unit_id: "ui:sdlc/specs/features/desktop-ui/ui/views/pc-count-input.md"
          subject_fingerprint: "sha256:decfbc17f14d"
          state: "satisfied"
          source_ref:
            path: "sdlc/specs/features/desktop-ui/ui/views/pc-count-input.md"
            selector: ""
          operation: "modified"
          fingerprint_version: 2
          dependencies:
            -
              path: "sdlc/deliveries/D-005-feat-answer-explanation/_index.md"
              selector: "features_affected"
            -
              path: "sdlc/specs/features/desktop-ui/_index.md"
              selector: ""
            -
              path: "sdlc/specs/features/desktop-ui/behaviors/choose-answer-explanation.gherkin"
              selector: "SC-58"
            -
              path: "sdlc/specs/features/desktop-ui/behaviors/choose-answer-explanation.gherkin"
              selector: "SC-59"
            -
              path: "sdlc/specs/features/desktop-ui/behaviors/choose-answer-explanation.gherkin"
              selector: "SC-60"
            -
              path: "sdlc/specs/features/desktop-ui/behaviors/choose-answer-explanation.gherkin"
              selector: "SC-61"
            -
              path: "sdlc/specs/features/desktop-ui/behaviors/choose-answer-explanation.gherkin"
              selector: "SC-62"
            -
              path: "sdlc/specs/features/desktop-ui/behaviors/choose-answer-explanation.gherkin"
              selector: "SC-63"
            -
              path: "sdlc/specs/features/desktop-ui/behaviors/choose-answer-explanation.gherkin"
              selector: "SC-64"
            -
              path: "sdlc/specs/features/desktop-ui/behaviors/choose-answer-explanation.gherkin"
              selector: "SC-65"
            -
              path: "sdlc/specs/features/desktop-ui/behaviors/choose-answer-explanation.gherkin"
              selector: "SC-66"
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
                reason: "页面内容逐条来自勾选行为，没有另外的开放问题"
              -
                signal: 3
                hit: false
                reason: "需求批准后上游故事没有改动"
              -
                signal: 4
                hit: false
                reason: "页面状态都可在原型中直接操作核对"
              -
                signal: 5
                hit: false
                reason: "没有同一问题反复出现"
              -
                signal: 6
                hit: false
                reason: "新增勾选项的全部状态都已写入页面规格"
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
          unit_id: "ui:sdlc/specs/features/desktop-ui/ui/views/pc-preview-dialog.md"
          subject_fingerprint: "sha256:7b689b9058f6"
          state: "satisfied"
          source_ref:
            path: "sdlc/specs/features/desktop-ui/ui/views/pc-preview-dialog.md"
            selector: ""
          operation: "modified"
          fingerprint_version: 2
          dependencies:
            -
              path: "sdlc/deliveries/D-005-feat-answer-explanation/_index.md"
              selector: "features_affected"
            -
              path: "sdlc/specs/features/desktop-ui/_index.md"
              selector: ""
            -
              path: "sdlc/specs/features/desktop-ui/behaviors/choose-answer-explanation.gherkin"
              selector: "SC-67"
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
                reason: "只补充答案写法和不显示详解两点说明"
              -
                signal: 3
                hit: false
                reason: "需求批准后上游故事没有改动"
              -
                signal: 4
                hit: false
                reason: "弹窗内容可直接观察"
              -
                signal: 5
                hit: false
                reason: "没有同一问题反复出现"
              -
                signal: 6
                hit: false
                reason: "漏列的页签切换操作已补上"
          loop_control:
            round: 2
            prev_digest:
              count: 1
              max_severity: "advisory"
            consecutive_no_progress: 0
            root_cause_studied: false
          evaluation_provenance:
            reviewer_mode: "fresh-subagent"
            fallback: "none"
            runtime: "claude-code"
        -
          unit_id: "bh:sdlc/specs/features/paper-export/behaviors/docx-math-rendering.gherkin"
          subject_fingerprint: "sha256:740468eeccaa"
          state: "satisfied"
          source_ref:
            path: "sdlc/specs/features/paper-export/behaviors/docx-math-rendering.gherkin"
            selector: ""
          operation: "modified"
          fingerprint_version: 2
          dependencies:
            -
              path: "sdlc/deliveries/D-005-feat-answer-explanation/_index.md"
              selector: "features_affected"
            -
              path: "sdlc/specs/features/paper-export/_index.md"
              selector: ""
          trigger_trace:
            signals:
              - 1
              - 2
            decision: "evaluate"
            signal_trace:
              -
                signal: 1
                hit: true
                reason: "对象完成态跃迁：该文件落盘即触发（机械下限）"
              -
                signal: 2
                hit: true
                reason: "旧场景的深红色范围与新增详解的黑色步骤有冲突，需要核对限定后的写法"
              -
                signal: 3
                hit: false
                reason: "需求批准后上游故事没有改动"
              -
                signal: 4
                hit: false
                reason: "颜色可在导出文档里直接核对"
              -
                signal: 5
                hit: false
                reason: "没有同一问题反复出现"
              -
                signal: 6
                hit: false
                reason: "只限定着色范围，没有删减原有场景"
          loop_control:
            round: 1
            prev_digest:
              count: 2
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
        subject_fingerprint: "sha256:dc2df532594b"
        evidence:
          mechanical: "define-checks 单元级 8 个全过、节点级三个功能全过；信源机械校验 13/13 命中"
          semantic: "首轮格式审查 3 处必改（SC-87 前提、SC-20/21 着色范围、详解交接）均已改正，由 8 份独立复核逐一确认，无 blocking/material；复核后只改了信源段标题写法和导出算法的信源条目，未改行为。2026-12-28 题号改为每页重新编，只有带详解的答案文档这一份指纹变化，第 4 轮独立复核通过，2 条建议级；其余 7 份未变，沿用原结论。2026-12-29 改为只用 WPS 验收并加题号空格，仍只有这一份变化，第 5 轮独立复核通过，1 条建议级"
          behavioral: "n/a"
        evaluation_provenance:
          reviewer_mode: "fresh-subagent"
          fallback: "none"
          runtime: "claude-code"
  pending:
    -
      id: "p-83257878ac0d88a5e741"
      raised_at_gate: "g1"
      owner: "design"
      unit_id: "US-02"
      pointer: "sdlc/backlog/feat-answer-explanation/stories.md"
      action: "revise"
      blocking: false
      settlements: {}
      origin:
        index_path: "sdlc/backlog/feat-answer-explanation/_index.md"
        approved_commit: "1bfc80638ce79159920349567eb726e9b98d25ae"
        source_id: "us02-min-font-size"
---

# Delivery: D-005-feat-answer-explanation

## Summary

答案文档增加「详解」选项（五到九年级，先答案后详解、按题号对应），并把没化到最简的旧答案一起改对。

启动检查：发布分支为 main（仓库只有一条主线）；没有其他在飞交付，未发现改动范围重叠。登记账本不覆盖没走流程的直接推送。

---

## 文件导航

- [scope.md](scope.md) — 交付范围
- [coverage.md](coverage.md) — 影响面核验
- [test-coverage-map.md](test-coverage-map.md) — 覆盖账本
- [design-digest.md](design-digest.md) — 设计摘要
- [data-testid-audit.md](data-testid-audit.md) — 界面测试标识审计
- [ops-checklist.md](ops-checklist.md) — 运维侧待办清单

---

<!-- change-ledger:begin -->
## 本交付变更清单

> `fe99a49...152156a` @ 2026-12-29 · 机械派生，手工编辑会被覆盖

**specs 变更**：

| 变更 | 文件 |
|------|------|
| 修改 | [system.md](../../specs/architecture/system.md)（未提交） <!-- sdlc/specs/architecture/system.md --> |
| 修改 | [_index.md](../../specs/features/desktop-ui/_index.md) <!-- sdlc/specs/features/desktop-ui/_index.md --> |
| 修改 | [_index.md](../../specs/features/desktop-ui/behaviors/_index.md) <!-- sdlc/specs/features/desktop-ui/behaviors/_index.md --> |
| 新增 | [choose-answer-explanation.gherkin](../../specs/features/desktop-ui/behaviors/choose-answer-explanation.gherkin) <!-- sdlc/specs/features/desktop-ui/behaviors/choose-answer-explanation.gherkin --> |
| 修改 | [contracts.md](../../specs/features/desktop-ui/contracts.md)（未提交） <!-- sdlc/specs/features/desktop-ui/contracts.md --> |
| 修改 | [desktop-paper-flow.md](../../specs/features/desktop-ui/storylines/desktop-paper-flow.md) <!-- sdlc/specs/features/desktop-ui/storylines/desktop-paper-flow.md --> |
| 新增 | [](../../specs/features/desktop-ui/storylines/test)（未提交） <!-- sdlc/specs/features/desktop-ui/storylines/test/ --> |
| 新增 | [](../../specs/features/desktop-ui/test/choose-answer-explanation)（未提交） <!-- sdlc/specs/features/desktop-ui/test/choose-answer-explanation/ --> |
| 修改 | [scene-registry.md](../../specs/features/desktop-ui/ui/scene-registry.md) <!-- sdlc/specs/features/desktop-ui/ui/scene-registry.md --> |
| 修改 | [_index.md](../../specs/features/desktop-ui/ui/views/_index.md) <!-- sdlc/specs/features/desktop-ui/ui/views/_index.md --> |
| 修改 | [pc-count-input.md](../../specs/features/desktop-ui/ui/views/pc-count-input.md) <!-- sdlc/specs/features/desktop-ui/ui/views/pc-count-input.md --> |
| 修改 | [pc-count-input.prototype.html](../../specs/features/desktop-ui/ui/views/pc-count-input.prototype.html) <!-- sdlc/specs/features/desktop-ui/ui/views/pc-count-input.prototype.html --> |
| 修改 | [pc-preview-dialog.md](../../specs/features/desktop-ui/ui/views/pc-preview-dialog.md) <!-- sdlc/specs/features/desktop-ui/ui/views/pc-preview-dialog.md --> |
| 修改 | [_index.md](../../specs/features/paper-export/_index.md) <!-- sdlc/specs/features/paper-export/_index.md --> |
| 修改 | [algorithms.md](../../specs/features/paper-export/algorithms.md)（未提交） <!-- sdlc/specs/features/paper-export/algorithms.md --> |
| 修改 | [_index.md](../../specs/features/paper-export/behaviors/_index.md) <!-- sdlc/specs/features/paper-export/behaviors/_index.md --> |
| 新增 | [answer-explanation-export.gherkin](../../specs/features/paper-export/behaviors/answer-explanation-export.gherkin)（未提交） <!-- sdlc/specs/features/paper-export/behaviors/answer-explanation-export.gherkin --> |
| 修改 | [docx-math-rendering.gherkin](../../specs/features/paper-export/behaviors/docx-math-rendering.gherkin) <!-- sdlc/specs/features/paper-export/behaviors/docx-math-rendering.gherkin --> |
| 修改 | [contracts.md](../../specs/features/paper-export/contracts.md)（未提交） <!-- sdlc/specs/features/paper-export/contracts.md --> |
| 新增 | [](../../specs/features/paper-export/test/answer-explanation-export)（未提交） <!-- sdlc/specs/features/paper-export/test/answer-explanation-export/ --> |
| 新增 | [](../../specs/features/paper-export/test/docx-math-rendering)（未提交） <!-- sdlc/specs/features/paper-export/test/docx-math-rendering/ --> |
| 修改 | [_index.md](../../specs/features/question-generation/_index.md) <!-- sdlc/specs/features/question-generation/_index.md --> |
| 修改 | [algorithms.md](../../specs/features/question-generation/algorithms.md)（未提交） <!-- sdlc/specs/features/question-generation/algorithms.md --> |
| 修改 | [_index.md](../../specs/features/question-generation/behaviors/_index.md) <!-- sdlc/specs/features/question-generation/behaviors/_index.md --> |
| 新增 | [explain-answers-grade5-6.gherkin](../../specs/features/question-generation/behaviors/explain-answers-grade5-6.gherkin) <!-- sdlc/specs/features/question-generation/behaviors/explain-answers-grade5-6.gherkin --> |
| 新增 | [explain-answers-grade7-9.gherkin](../../specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin) <!-- sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin --> |
| 新增 | [simplest-form-answers.gherkin](../../specs/features/question-generation/behaviors/simplest-form-answers.gherkin) <!-- sdlc/specs/features/question-generation/behaviors/simplest-form-answers.gherkin --> |
| 修改 | [contracts.md](../../specs/features/question-generation/contracts.md)（未提交） <!-- sdlc/specs/features/question-generation/contracts.md --> |
| 新增 | [](../../specs/features/question-generation/test/explain-answers-grade5-6)（未提交） <!-- sdlc/specs/features/question-generation/test/explain-answers-grade5-6/ --> |
| 新增 | [](../../specs/features/question-generation/test/explain-answers-grade7-9)（未提交） <!-- sdlc/specs/features/question-generation/test/explain-answers-grade7-9/ --> |
| 新增 | [](../../specs/features/question-generation/test/simplest-form-answers)（未提交） <!-- sdlc/specs/features/question-generation/test/simplest-form-answers/ --> |
| 修改 | [paper-generation-flow.md](../../specs/storylines/paper-generation-flow.md) <!-- sdlc/specs/storylines/paper-generation-flow.md --> |
| 修改 | [paper-generation-flow.md](../../specs/storylines/test/paper-generation-flow.md)（未提交） <!-- sdlc/specs/storylines/test/paper-generation-flow.md --> |

**本 delivery 产物**：

| 变更 | 文件 |
|------|------|
| 新增 | [branch-base.json](branch-base.json) <!-- sdlc/deliveries/D-005-feat-answer-explanation/branch-base.json --> |
| 新增 | [coverage.md](coverage.md) <!-- sdlc/deliveries/D-005-feat-answer-explanation/coverage.md --> |
| 新增 | [data-testid-audit.md](data-testid-audit.md) <!-- sdlc/deliveries/D-005-feat-answer-explanation/data-testid-audit.md --> |
| 新增 | [decisions.md](decisions.md)（未提交） <!-- sdlc/deliveries/D-005-feat-answer-explanation/decisions.md --> |
| 新增 | [design-digest.md](design-digest.md) <!-- sdlc/deliveries/D-005-feat-answer-explanation/design-digest.md --> |
| 新增 | [flow-diagrams.md](flow-diagrams.md)（未提交） <!-- sdlc/deliveries/D-005-feat-answer-explanation/flow-diagrams.md --> |
| 新增 | [gate-events.md](gate-events.md)（未提交） <!-- sdlc/deliveries/D-005-feat-answer-explanation/gate-events.md --> |
| 新增 | [gate-review-g2.html](gate/gate-review-g2.html) <!-- sdlc/deliveries/D-005-feat-answer-explanation/gate/gate-review-g2.html --> |
| 新增 | [gate-review-g2.md](gate/gate-review-g2.md)（未提交） <!-- sdlc/deliveries/D-005-feat-answer-explanation/gate/gate-review-g2.md --> |
| 新增 | [index.html](gate/index.html) <!-- sdlc/deliveries/D-005-feat-answer-explanation/gate/index.html --> |
| 新增 | [questions-g2.json](gate/questions-g2.json)（未提交） <!-- sdlc/deliveries/D-005-feat-answer-explanation/gate/questions-g2.json --> |
| 新增 | [D-005-feat-answer-explanation-g2-r2.json](gate/receipts/D-005-feat-answer-explanation-g2-r2.json) <!-- sdlc/deliveries/D-005-feat-answer-explanation/gate/receipts/D-005-feat-answer-explanation-g2-r2.json --> |
| 新增 | [ops-checklist.md](ops-checklist.md) <!-- sdlc/deliveries/D-005-feat-answer-explanation/ops-checklist.md --> |
| 新增 | [scope.md](scope.md)（未提交） <!-- sdlc/deliveries/D-005-feat-answer-explanation/scope.md --> |
| 新增 | [sources-audit.md](sources-audit.md)（未提交） <!-- sdlc/deliveries/D-005-feat-answer-explanation/sources-audit.md --> |
| 新增 | [tasks.md](tasks.md)（未提交） <!-- sdlc/deliveries/D-005-feat-answer-explanation/tasks.md --> |
| 新增 | [test-coverage-map.md](test-coverage-map.md) <!-- sdlc/deliveries/D-005-feat-answer-explanation/test-coverage-map.md --> |
| 新增 | [pc-count-input.proposal.html](ui/pc-count-input.proposal.html) <!-- sdlc/deliveries/D-005-feat-answer-explanation/ui/pc-count-input.proposal.html --> |

<!-- change-ledger:end -->
<!-- sdlc:gate-receipt gate=g2 review_id=47b3b0600243adfbd4ec5f3d94038ff3abc135b7bbb9a1a3f8a8d9d7cedf3a91 -->
### G2 Review — 2026-12-28T05:06:45.241Z
**Q1**: "规格已按你上次的选择改好：题号写成「1.」，每页都从 1 开始；详解分左右两栏；多页时全部答案在前、全部详解在后。因为题号会重复，出多页时试卷、答案表、详解三处都写明是试卷的第几页。其余内容没有变：参数页多一个「详解」勾选项；五到九年级 57 种题型每题都有依据和步骤；14 种题型没化到最简的答案改对。这次影响出题、导出、桌面界面三个功能；不勾「详解」时，除了答案写法改对，文档和现在一样。通过后进入技术设计，仍然不写程序代码。"
**A**: "通过（推荐）"
**review_id**: 47b3b0600243adfbd4ec5f3d94038ff3abc135b7bbb9a1a3f8a8d9d7cedf3a91
**reviewed_commit**: 53bc1ef32ac441e861492df7f3ad64218d0ddf1e
**Decision**: passed — 2026-12-28T05:37:55.757Z
<!-- /sdlc:gate-receipt -->
