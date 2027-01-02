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
flow_diagrams_produced: flow-diagrams.md
created: "2026-12-26"
updated: "2027-01-02"
review_format: 2
ledger_generation: 2
features: [question-generation, paper-export, desktop-ui]
features_affected: [question-generation, paper-export, desktop-ui]
feature_type: cross-feature
lifecycle: done
phases:
  define: done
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
  design: done
  implement: done
  verify: done
  deliver: done
gates:
  g1: { type: "hard", status: "passed", decided_at: "2026-12-29" }
  g2: { type: "hard", status: "passed", decided_at: "2026-12-29T10:12:24.384Z", review_doc: "gate/gate-review-g2.md", pinned_commit: "aceb5f7122bc9c0e0028dc37b6fb9883f4f2d315", commit: "aceb5f7122bc9c0e0028dc37b6fb9883f4f2d315", subject_fingerprint: "sha256:4fac6596f30a" }
  g3:
    type: "hard"
    status: "passed"
    decided_at: "2026-12-30T07:10:37.474Z"
    pinned_commit: "203a0eda1b7d93bfa6fbb642e999df46aada0ac0"
    commit: "203a0eda1b7d93bfa6fbb642e999df46aada0ac0"
    review_doc: "gate/gate-review-g3.md"
    storylines_touched: [sdlc/specs/storylines/test/paper-generation-flow.md, sdlc/specs/features/desktop-ui/storylines/test/desktop-paper-flow.md]
  g4: { type: "hard", status: "passed", decided_at: "2027-01-02T04:21:07.601Z", pinned_commit: "2e6fc5535bc687dd2200f641e013c11fb2c66270", review_doc: "gate/gate-review-g4.md", subject_fingerprint: "sha256:56f44322647f" }
  g5: { type: "hard", status: "passed", decided_at: "2027-01-02T05:27:18.771Z", pinned_commit: "5e77aaec6477de0b3ba756c89bf4baf902983895", review_doc: "gate/gate-review-g5.md" }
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
  decisions:
    path: decisions.md
    role: 技术决策
  tasks:
    path: tasks.md
    role: 任务计划
  flow_diagrams:
    path: flow-diagrams.md
    role: 从勾选到生成文件的流程图
  sample_results:
    path: attachments/wps-sample-results.md
    role: 临时样张在 WPS 里的实测输出
  data_testid_audit:
    path: data-testid-audit.md
    role: 界面元素测试标识审计
  sources_audit:
    path: sources-audit.md
    role: 信源抽查记录
  code_review_report:
    path: code-review-report.md
    role: 代码审查报告
  ops_checklist:
    path: ops-checklist.md
    role: 运维侧待办清单
  release_plan:
    path: release-plan.md
    role: 发布计划
  validation_report:
    path: validation-report-local-20261231-2315.md
    role: 验收报告
  spec_sync_audit:
    path: attachments/spec-sync-audit.json
    role: 产品源码与规格的逐条核对明细
  test_plan:
    path: test-plan.md
    role: 应跑的用例清单（163 条）
  test_report:
    path: test-report.md
    role: 用例逐条对账（脚本生成）
  test_run_log:
    path: test-run-log.jsonl
    role: 测试运行记账
  prototype_fidelity:
    path: fidelity-pc-count-input.md
    role: 界面和文档与原型的人工对照
  ui_compare_images:
    path: attachments/ui-compare/
    role: 原型对照用的截图
  test_reports_archive:
    path: attachments/test-reports/
    role: 本轮测试报告归档
  gate_questions:
    path: gate/
    role: 各 Gate 题集
  gate_receipts:
    path: gate/receipts/
deploy_commit: 85e7181c814c7af43142d1972d5ba96e32ea060e
reverted: false
knowledge_capture_seeded: true
verify_code_changes: []
checkpoint:
  current_task: "verify-preview"
  current_phase: "done"  # 14 个任务都已完成，用例全部有通过记录
  completed_tasks: [capture-baseline, simplify-answers, add-explanation-model, explain-grade5-6, explain-grade7, explain-grade8, explain-grade9, number-paper-tables, write-explanation-section, export-with-explanation, verify-same-questions, export-max-size, add-explanation-checkbox, verify-preview]
  blocked_tasks: []
  file_targets:
    - { file: "src/test/java/com/mathquestion/generator/MaxSizeExportTest.java", symbol: "MaxSizeExportTest", lines: null, action: "new file" }
    - { file: "tests/api/paper-export/measure-docx-wps.ps1", symbol: "measure-docx-wps", lines: null, action: "new file" }
    - { file: "src/main/java/com/mathquestion/ui/MainView.java", symbol: "showCountInputPage / executeGenerate", lines: "44, 405-414, 525", action: "modify" }
    - { file: "src/test/java/com/mathquestion/ui/MainViewExplanationUiTest.java", symbol: "MainViewExplanationUiTest", lines: null, action: "new file" }
  test_command: "mvn -o test"
  env_info: "Java 17, Maven 3.9.6（离线）, JUnit 5.10, TestFX, WPS Office 12.1.0.30321"
  qa_fan_out: "接口线、界面线各派一个子代理，没有按规格分片逐个派；脚本只把用例编号对应到已有 Java 测试"
  last_updated: "2026-12-31 22:10"
implementation:
  unit_tests: { total: 188, passed: 188, failed: 0 }  # 逻辑 103、WPS 与最大题量 7、真实鼠标界面 78；分几次运行，界面用例首次并行运行曾失败 10 条，单独重跑通过
  coverage: "未测量"  # 项目没有接覆盖率工具
  files_changed: 42  # src/ 与 tests/ 下的文件数
  behaviors_covered: ["question-generation SC-65 ~ SC-88", "paper-export SC-17 ~ SC-21", "paper-export SC-29 ~ SC-37", "desktop-ui SC-58 ~ SC-67"]
  code_review: { antipatterns: "10/10", dimensions: "8/8", traps: "5/5", critical: 0, report_path: code-review-report.md }
verification:
  cross_feature_regression:
    features_checked: 3
    cases_run: 188
    failed: 0
  traceability:
    behaviors_total: 192  # SC- 编号 70 条 + BH- 编号 122 条
    behaviors_covered: 64  # 有带编号用例的，都是 SC-；其余多为没挂编号，不等于没测，见验收报告
    extension_tc_total: 13
    extension_tc_run: 13
    excess_code: false
    spec_sync:
      status: partial
      base_suspect: []
      base_ref: "fe99a4929a6e50784b1e0fe3c88a650cc1cff5ec"
      unit_total: null
      counts: null
      closed: null
      coverage_closed: false
      detail_ref: attachments/spec-sync-audit.json  # 改动清单、逐条判定、未覆盖文件都在这里
      degrade_reason: "只逐条核对了产品源码；规格文档、测试和交付记录没有逐条核对"
      covered: ["src/main/java 下本次改动的全部 7 个文件"]
      uncovered_scope: "其余改动文件，完整路径见 detail_ref 的 uncovered_paths"
      note: "已核对部分 87 条：已同步 84、漂移 0、无需同步 2、规格缺失 1（未处置，待 G4 决定）"
  loop_count: 0
  loop_history: []
  flaky: []
  archived_reports_dir: attachments/test-reports/
  archived_reports:
    - attachments/test-reports/TEST-com.mathquestion.generator.AllFeaturesVerificationTest.xml
    - attachments/test-reports/TEST-com.mathquestion.generator.BaselineCompareTest.xml
    - attachments/test-reports/TEST-com.mathquestion.generator.ExplainGrade5To6Test.xml
    - attachments/test-reports/TEST-com.mathquestion.generator.ExplainGrade7Test.xml
    - attachments/test-reports/TEST-com.mathquestion.generator.ExplainGrade8Test.xml
    - attachments/test-reports/TEST-com.mathquestion.generator.ExplainGrade9Test.xml
    - attachments/test-reports/TEST-com.mathquestion.generator.ExplanationSectionTest.xml
    - attachments/test-reports/TEST-com.mathquestion.generator.ExportWithExplanationTest.xml
    - attachments/test-reports/TEST-com.mathquestion.generator.ExporterTest.xml
    - attachments/test-reports/TEST-com.mathquestion.generator.GradeMixedQuizTest.xml
    - attachments/test-reports/TEST-com.mathquestion.generator.MaxSizeExportTest.xml
    - attachments/test-reports/TEST-com.mathquestion.generator.NumberedTableTest.xml
    - attachments/test-reports/TEST-com.mathquestion.generator.QuestionGeneratorTest.xml
    - attachments/test-reports/TEST-com.mathquestion.generator.SimplestAnswerTest.xml
    - attachments/test-reports/TEST-com.mathquestion.model.ExplanationModelTest.xml
    - attachments/test-reports/TEST-com.mathquestion.model.GradeTest.xml
    - attachments/test-reports/TEST-com.mathquestion.ui.MainViewExplanationUiTest.xml
    - attachments/test-reports/TEST-com.mathquestion.ui.MainViewMixedModeUiTest.xml
    - attachments/test-reports/TEST-com.mathquestion.ui.StorylineUiTest-headless.xml
    - attachments/test-reports/TEST-com.mathquestion.ui.StorylineUiTest.xml
    - attachments/test-reports/TEST-split-com.mathquestion.generator.BaselineCompareTest.xml
    - attachments/test-reports/TEST-split-com.mathquestion.generator.ExplainGrade5To6Test.xml
    - attachments/test-reports/TEST-split-com.mathquestion.generator.ExplainGrade7Test.xml
    - attachments/test-reports/TEST-split-com.mathquestion.generator.ExplainGrade8Test.xml
    - attachments/test-reports/TEST-split-com.mathquestion.generator.ExplainGrade9Test.xml
    - attachments/test-reports/TEST-split-com.mathquestion.generator.ExplanationSectionTest.xml
    - attachments/test-reports/TEST-split-com.mathquestion.generator.ExportWithExplanationTest.xml
    - attachments/test-reports/TEST-split-com.mathquestion.generator.ExporterTest.xml
    - attachments/test-reports/TEST-split-com.mathquestion.generator.GradeMixedQuizTest.xml
    - attachments/test-reports/TEST-split-com.mathquestion.generator.MaxSizeExportTest.xml
    - attachments/test-reports/TEST-split-com.mathquestion.generator.NumberedTableTest.xml
    - attachments/test-reports/TEST-split-com.mathquestion.generator.QuestionGeneratorTest.xml
    - attachments/test-reports/TEST-split-com.mathquestion.generator.SimplestAnswerTest.xml
    - attachments/test-reports/TEST-split-com.mathquestion.model.ExplanationModelTest.xml
    - attachments/test-reports/TEST-split-com.mathquestion.model.GradeTest.xml
    - attachments/test-reports/TEST-split-com.mathquestion.ui.MainViewExplanationUiTest.xml
    - attachments/test-reports/TEST-split-com.mathquestion.ui.MainViewMixedModeUiTest.xml
    - attachments/test-reports/test-run-log.jsonl
  stages:
    - stage: 1
      env: local
      api_pass_rate: "103/103"
      ui_pass_rate: "60/60"
      released: true
      release_reason: null
      cross_feature_pass: "188/188"
      na_reasons: { api: null, ui: null, cross_feature: null }
      report_paths:
        api: "attachments/test-reports/TEST-com.mathquestion.generator.*.xml"
        ui: "attachments/test-reports/TEST-com.mathquestion.ui.*.xml"
        cross_feature: "attachments/test-reports/"
    - stage: 2
      env: tf
      api_pass_rate: "N/A"
      ui_pass_rate: "N/A"
      released: true
      release_reason: "没有实测：桌面软件，没有 TF 环境。用户 2027-01-02 在 G4 单独确认只凭本机结果放行，接受换电脑或换 WPS 版本未验证"
      cross_feature_pass: "N/A"
      na_reasons:
        api: "桌面软件，没有 TF 环境"
        ui: "桌面软件，没有 TF 环境"
        cross_feature: "没有 TF 环境；回归已在本机完成"
      report_paths: { api: null, ui: null, cross_feature: null }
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
        subject_fingerprint: "sha256:c6b3fbd4331d"
        evidence:
          mechanical: "define-checks 单元级 8 个全过、节点级三个功能全过；信源机械校验 13/13 命中"
          semantic: "首轮格式审查 3 处必改（SC-87 前提、SC-20/21 着色范围、详解交接）均已改正，由 8 份独立复核逐一确认，无 blocking/material；复核后只改了信源段标题写法和导出算法的信源条目，未改行为。2026-12-28 题号改为每页重新编，只有带详解的答案文档这一份指纹变化，第 4 轮独立复核通过，2 条建议级；其余 7 份未变，沿用原结论。2026-12-29 改为只用 WPS 验收并加题号空格，仍只有这一份变化，第 5 轮独立复核通过，1 条建议级"
          behavioral: "n/a"
        evaluation_provenance:
          reviewer_mode: "fresh-subagent"
          fallback: "none"
          runtime: "claude-code"
    g3:
      contract_ref: "design-g3-design"
      units:
        - unit_id: "adr:sdlc/deliveries/D-005-feat-answer-explanation/decisions.md#ADR-01"
          subject_fingerprint: "sha256:7dc99481c4c4"
          state: "satisfied"
          source_ref: { path: "sdlc/deliveries/D-005-feat-answer-explanation/decisions.md", selector: "ADR-01" }
          operation: "added"
          fingerprint_version: 2
          dependencies:
            - { path: "sdlc/deliveries/D-005-feat-answer-explanation/_index.md", selector: "features_affected" }
            - { path: "sdlc/deliveries/D-005-feat-answer-explanation/scope.md", selector: "" }
          trigger_trace:
            signals: [1]
            decision: "evaluate"
            signal_trace:
              - { signal: 1, hit: true, reason: "详解随题目生成写完即触发" }
              - { signal: 2, hit: false, reason: "没有遗留的跨文件冲突" }
              - { signal: 3, hit: false, reason: "所依据的内容没有影响它的改动" }
              - { signal: 4, hit: false, reason: "结论可逐条核对" }
              - { signal: 5, hit: false, reason: "详解随题目生成没有反复出现同类问题" }
              - { signal: 6, hit: false, reason: "详解随题目生成没有覆盖缺口" }
          loop_control:
            round: 2
            prev_digest: { count: 0, max_severity: "advisory" }
            consecutive_no_progress: 0
            root_cause_studied: false
          evaluation_provenance: { reviewer_mode: "fresh-subagent", fallback: "none", runtime: "claude-code" }
        - unit_id: "adr:sdlc/deliveries/D-005-feat-answer-explanation/decisions.md#ADR-02"
          subject_fingerprint: "sha256:788d83e406e3"
          state: "satisfied"
          source_ref: { path: "sdlc/deliveries/D-005-feat-answer-explanation/decisions.md", selector: "ADR-02" }
          operation: "added"
          fingerprint_version: 2
          dependencies:
            - { path: "sdlc/deliveries/D-005-feat-answer-explanation/_index.md", selector: "features_affected" }
            - { path: "sdlc/deliveries/D-005-feat-answer-explanation/scope.md", selector: "" }
          trigger_trace:
            signals: [1]
            decision: "evaluate"
            signal_trace:
              - { signal: 1, hit: true, reason: "两套排版写完即触发" }
              - { signal: 2, hit: false, reason: "没有遗留的跨文件冲突" }
              - { signal: 3, hit: false, reason: "所依据的内容没有影响它的改动" }
              - { signal: 4, hit: false, reason: "结论可逐条核对" }
              - { signal: 5, hit: false, reason: "两套排版没有反复出现同类问题" }
              - { signal: 6, hit: false, reason: "两套排版没有覆盖缺口" }
          loop_control:
            round: 2
            prev_digest: { count: 0, max_severity: "advisory" }
            consecutive_no_progress: 0
            root_cause_studied: false
          evaluation_provenance: { reviewer_mode: "fresh-subagent", fallback: "none", runtime: "claude-code" }
        - unit_id: "adr:sdlc/deliveries/D-005-feat-answer-explanation/decisions.md#ADR-03"
          subject_fingerprint: "sha256:3af8a1b7b22b"
          state: "satisfied"
          source_ref: { path: "sdlc/deliveries/D-005-feat-answer-explanation/decisions.md", selector: "ADR-03" }
          operation: "added"
          fingerprint_version: 2
          dependencies:
            - { path: "sdlc/deliveries/D-005-feat-answer-explanation/_index.md", selector: "features_affected" }
            - { path: "sdlc/deliveries/D-005-feat-answer-explanation/scope.md", selector: "" }
          trigger_trace:
            signals: [1, 3]
            decision: "evaluate"
            signal_trace:
              - { signal: 1, hit: true, reason: "估算宽度选字号写完即触发" }
              - { signal: 2, hit: false, reason: "没有遗留的跨文件冲突" }
              - { signal: 3, hit: true, reason: "正文或依据在审查后改过，已重审" }
              - { signal: 4, hit: false, reason: "结论可逐条核对" }
              - { signal: 5, hit: false, reason: "估算宽度选字号没有反复出现同类问题" }
              - { signal: 6, hit: false, reason: "估算宽度选字号没有覆盖缺口" }
          loop_control:
            round: 3
            prev_digest: { count: 0, max_severity: "advisory" }
            consecutive_no_progress: 0
            root_cause_studied: false
          evaluation_provenance: { reviewer_mode: "fresh-subagent", fallback: "none", runtime: "claude-code" }
        - unit_id: "adr:sdlc/deliveries/D-005-feat-answer-explanation/decisions.md#ADR-04"
          subject_fingerprint: "sha256:4d0191ac07b1"
          state: "satisfied"
          source_ref: { path: "sdlc/deliveries/D-005-feat-answer-explanation/decisions.md", selector: "ADR-04" }
          operation: "added"
          fingerprint_version: 2
          dependencies:
            - { path: "sdlc/deliveries/D-005-feat-answer-explanation/_index.md", selector: "features_affected" }
            - { path: "sdlc/deliveries/D-005-feat-answer-explanation/scope.md", selector: "" }
          trigger_trace:
            signals: [1, 3]
            decision: "evaluate"
            signal_trace:
              - { signal: 1, hit: true, reason: "分数单独做公式写完即触发" }
              - { signal: 2, hit: false, reason: "没有遗留的跨文件冲突" }
              - { signal: 3, hit: true, reason: "正文或依据在审查后改过，已重审" }
              - { signal: 4, hit: false, reason: "结论可逐条核对" }
              - { signal: 5, hit: false, reason: "分数单独做公式没有反复出现同类问题" }
              - { signal: 6, hit: false, reason: "分数单独做公式没有覆盖缺口" }
          loop_control:
            round: 4
            prev_digest: { count: 1, max_severity: "advisory" }
            consecutive_no_progress: 0
            root_cause_studied: false
          evaluation_provenance: { reviewer_mode: "fresh-subagent", fallback: "none", runtime: "claude-code" }
        - unit_id: "task:sdlc/deliveries/D-005-feat-answer-explanation/tasks.md#capture-baseline"
          subject_fingerprint: "sha256:a6957f67b4cb"
          state: "satisfied"
          source_ref: { path: "sdlc/deliveries/D-005-feat-answer-explanation/tasks.md", selector: "capture-baseline" }
          operation: "added"
          fingerprint_version: 2
          dependencies:
            - { path: "sdlc/deliveries/D-005-feat-answer-explanation/_index.md", selector: "features_affected" }
            - { path: "sdlc/deliveries/D-005-feat-answer-explanation/scope.md", selector: "" }
            - { path: "sdlc/specs/features/paper-export/behaviors/answer-explanation-export.gherkin", selector: "SC-33" }
            - { path: "sdlc/specs/features/question-generation/behaviors/simplest-form-answers.gherkin", selector: "SC-87" }
          trigger_trace:
            signals: [1]
            decision: "evaluate"
            signal_trace:
              - { signal: 1, hit: true, reason: "保存对照写完即触发" }
              - { signal: 2, hit: false, reason: "没有遗留的跨文件冲突" }
              - { signal: 3, hit: false, reason: "所依据的内容没有影响它的改动" }
              - { signal: 4, hit: false, reason: "结论可逐条核对" }
              - { signal: 5, hit: false, reason: "保存对照没有反复出现同类问题" }
              - { signal: 6, hit: false, reason: "保存对照没有覆盖缺口" }
          loop_control:
            round: 2
            prev_digest: { count: 0, max_severity: "advisory" }
            consecutive_no_progress: 0
            root_cause_studied: false
          evaluation_provenance: { reviewer_mode: "fresh-subagent", fallback: "none", runtime: "claude-code" }
        - unit_id: "task:sdlc/deliveries/D-005-feat-answer-explanation/tasks.md#simplify-answers"
          subject_fingerprint: "sha256:ee82feeb1629"
          state: "satisfied"
          source_ref: { path: "sdlc/deliveries/D-005-feat-answer-explanation/tasks.md", selector: "simplify-answers" }
          operation: "added"
          fingerprint_version: 2
          dependencies:
            - { path: "sdlc/deliveries/D-005-feat-answer-explanation/_index.md", selector: "features_affected" }
            - { path: "sdlc/deliveries/D-005-feat-answer-explanation/scope.md", selector: "" }
            - { path: "sdlc/specs/features/question-generation/algorithms.md", selector: "alg-003-答案化到最简" }
            - { path: "sdlc/specs/features/question-generation/behaviors/simplest-form-answers.gherkin", selector: "SC-81" }
            - { path: "sdlc/specs/features/question-generation/behaviors/simplest-form-answers.gherkin", selector: "SC-82" }
            - { path: "sdlc/specs/features/question-generation/behaviors/simplest-form-answers.gherkin", selector: "SC-83" }
            - { path: "sdlc/specs/features/question-generation/behaviors/simplest-form-answers.gherkin", selector: "SC-84" }
            - { path: "sdlc/specs/features/question-generation/behaviors/simplest-form-answers.gherkin", selector: "SC-85" }
            - { path: "sdlc/specs/features/question-generation/behaviors/simplest-form-answers.gherkin", selector: "SC-86" }
            - { path: "sdlc/specs/features/question-generation/behaviors/simplest-form-answers.gherkin", selector: "SC-87" }
            - { path: "sdlc/specs/features/question-generation/behaviors/simplest-form-answers.gherkin", selector: "SC-88" }
          trigger_trace:
            signals: [1]
            decision: "evaluate"
            signal_trace:
              - { signal: 1, hit: true, reason: "答案最简写完即触发" }
              - { signal: 2, hit: false, reason: "没有遗留的跨文件冲突" }
              - { signal: 3, hit: false, reason: "所依据的内容没有影响它的改动" }
              - { signal: 4, hit: false, reason: "结论可逐条核对" }
              - { signal: 5, hit: false, reason: "答案最简没有反复出现同类问题" }
              - { signal: 6, hit: false, reason: "答案最简没有覆盖缺口" }
          loop_control:
            round: 2
            prev_digest: { count: 0, max_severity: "advisory" }
            consecutive_no_progress: 0
            root_cause_studied: false
          evaluation_provenance: { reviewer_mode: "fresh-subagent", fallback: "none", runtime: "claude-code" }
        - unit_id: "task:sdlc/deliveries/D-005-feat-answer-explanation/tasks.md#add-explanation-model"
          subject_fingerprint: "sha256:78c436d94fd4"
          state: "satisfied"
          source_ref: { path: "sdlc/deliveries/D-005-feat-answer-explanation/tasks.md", selector: "add-explanation-model" }
          operation: "added"
          fingerprint_version: 2
          dependencies:
            - { path: "sdlc/deliveries/D-005-feat-answer-explanation/_index.md", selector: "features_affected" }
            - { path: "sdlc/deliveries/D-005-feat-answer-explanation/scope.md", selector: "" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade5-6.gherkin", selector: "SC-66" }
            - { path: "sdlc/specs/features/question-generation/contracts.md", selector: "详解" }
          trigger_trace:
            signals: [1]
            decision: "evaluate"
            signal_trace:
              - { signal: 1, hit: true, reason: "详解数据写完即触发" }
              - { signal: 2, hit: false, reason: "没有遗留的跨文件冲突" }
              - { signal: 3, hit: false, reason: "所依据的内容没有影响它的改动" }
              - { signal: 4, hit: false, reason: "结论可逐条核对" }
              - { signal: 5, hit: false, reason: "详解数据没有反复出现同类问题" }
              - { signal: 6, hit: false, reason: "详解数据没有覆盖缺口" }
          loop_control:
            round: 2
            prev_digest: { count: 0, max_severity: "advisory" }
            consecutive_no_progress: 0
            root_cause_studied: false
          evaluation_provenance: { reviewer_mode: "fresh-subagent", fallback: "none", runtime: "claude-code" }
        - unit_id: "task:sdlc/deliveries/D-005-feat-answer-explanation/tasks.md#explain-grade5-6"
          subject_fingerprint: "sha256:4fb56877ae4b"
          state: "satisfied"
          source_ref: { path: "sdlc/deliveries/D-005-feat-answer-explanation/tasks.md", selector: "explain-grade5-6" }
          operation: "added"
          fingerprint_version: 2
          dependencies:
            - { path: "sdlc/deliveries/D-005-feat-answer-explanation/_index.md", selector: "features_affected" }
            - { path: "sdlc/deliveries/D-005-feat-answer-explanation/scope.md", selector: "" }
            - { path: "sdlc/specs/features/question-generation/algorithms.md", selector: "alg-004-五到九年级题目的详解" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade5-6.gherkin", selector: "SC-65" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade5-6.gherkin", selector: "SC-66" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade5-6.gherkin", selector: "SC-67" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade5-6.gherkin", selector: "SC-68" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade5-6.gherkin", selector: "SC-69" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade5-6.gherkin", selector: "SC-70" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin", selector: "SC-71" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin", selector: "SC-72" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin", selector: "SC-73" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin", selector: "SC-74" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin", selector: "SC-75" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin", selector: "SC-76" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin", selector: "SC-77" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin", selector: "SC-78" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin", selector: "SC-79" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin", selector: "SC-80" }
            - { path: "sdlc/specs/features/question-generation/behaviors/simplest-form-answers.gherkin", selector: "SC-87" }
          trigger_trace:
            signals: [1, 3]
            decision: "evaluate"
            signal_trace:
              - { signal: 1, hit: true, reason: "五六年级详解写完即触发" }
              - { signal: 2, hit: false, reason: "没有遗留的跨文件冲突" }
              - { signal: 3, hit: true, reason: "正文或依据在审查后改过，已重审" }
              - { signal: 4, hit: false, reason: "结论可逐条核对" }
              - { signal: 5, hit: false, reason: "五六年级详解没有反复出现同类问题" }
              - { signal: 6, hit: false, reason: "五六年级详解没有覆盖缺口" }
          loop_control:
            round: 3
            prev_digest: { count: 1, max_severity: "advisory" }
            consecutive_no_progress: 0
            root_cause_studied: false
          evaluation_provenance: { reviewer_mode: "fresh-subagent", fallback: "none", runtime: "claude-code" }
        - unit_id: "task:sdlc/deliveries/D-005-feat-answer-explanation/tasks.md#explain-grade7"
          subject_fingerprint: "sha256:61a5dedaf2a2"
          state: "satisfied"
          source_ref: { path: "sdlc/deliveries/D-005-feat-answer-explanation/tasks.md", selector: "explain-grade7" }
          operation: "added"
          fingerprint_version: 2
          dependencies:
            - { path: "sdlc/deliveries/D-005-feat-answer-explanation/_index.md", selector: "features_affected" }
            - { path: "sdlc/deliveries/D-005-feat-answer-explanation/scope.md", selector: "" }
            - { path: "sdlc/specs/features/question-generation/algorithms.md", selector: "alg-004-五到九年级题目的详解" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade5-6.gherkin", selector: "SC-65" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade5-6.gherkin", selector: "SC-66" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade5-6.gherkin", selector: "SC-67" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade5-6.gherkin", selector: "SC-68" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade5-6.gherkin", selector: "SC-69" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade5-6.gherkin", selector: "SC-70" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin", selector: "SC-71" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin", selector: "SC-72" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin", selector: "SC-73" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin", selector: "SC-74" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin", selector: "SC-75" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin", selector: "SC-76" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin", selector: "SC-77" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin", selector: "SC-78" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin", selector: "SC-79" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin", selector: "SC-80" }
            - { path: "sdlc/specs/features/question-generation/behaviors/simplest-form-answers.gherkin", selector: "SC-87" }
          trigger_trace:
            signals: [1]
            decision: "evaluate"
            signal_trace:
              - { signal: 1, hit: true, reason: "七年级详解写完即触发" }
              - { signal: 2, hit: false, reason: "没有遗留的跨文件冲突" }
              - { signal: 3, hit: false, reason: "所依据的内容没有影响它的改动" }
              - { signal: 4, hit: false, reason: "结论可逐条核对" }
              - { signal: 5, hit: false, reason: "七年级详解没有反复出现同类问题" }
              - { signal: 6, hit: false, reason: "七年级详解没有覆盖缺口" }
          loop_control:
            round: 2
            prev_digest: { count: 0, max_severity: "advisory" }
            consecutive_no_progress: 0
            root_cause_studied: false
          evaluation_provenance: { reviewer_mode: "fresh-subagent", fallback: "none", runtime: "claude-code" }
        - unit_id: "task:sdlc/deliveries/D-005-feat-answer-explanation/tasks.md#explain-grade8"
          subject_fingerprint: "sha256:84d8c824c233"
          state: "satisfied"
          source_ref: { path: "sdlc/deliveries/D-005-feat-answer-explanation/tasks.md", selector: "explain-grade8" }
          operation: "added"
          fingerprint_version: 2
          dependencies:
            - { path: "sdlc/deliveries/D-005-feat-answer-explanation/_index.md", selector: "features_affected" }
            - { path: "sdlc/deliveries/D-005-feat-answer-explanation/scope.md", selector: "" }
            - { path: "sdlc/specs/features/question-generation/algorithms.md", selector: "alg-004-五到九年级题目的详解" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade5-6.gherkin", selector: "SC-65" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade5-6.gherkin", selector: "SC-66" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade5-6.gherkin", selector: "SC-67" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade5-6.gherkin", selector: "SC-68" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade5-6.gherkin", selector: "SC-69" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade5-6.gherkin", selector: "SC-70" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin", selector: "SC-71" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin", selector: "SC-72" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin", selector: "SC-73" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin", selector: "SC-74" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin", selector: "SC-75" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin", selector: "SC-76" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin", selector: "SC-77" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin", selector: "SC-78" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin", selector: "SC-79" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin", selector: "SC-80" }
            - { path: "sdlc/specs/features/question-generation/behaviors/simplest-form-answers.gherkin", selector: "SC-87" }
          trigger_trace:
            signals: [1, 3]
            decision: "evaluate"
            signal_trace:
              - { signal: 1, hit: true, reason: "八年级详解写完即触发" }
              - { signal: 2, hit: false, reason: "没有遗留的跨文件冲突" }
              - { signal: 3, hit: true, reason: "正文或依据在审查后改过，已重审" }
              - { signal: 4, hit: false, reason: "结论可逐条核对" }
              - { signal: 5, hit: false, reason: "八年级详解没有反复出现同类问题" }
              - { signal: 6, hit: false, reason: "八年级详解没有覆盖缺口" }
          loop_control:
            round: 3
            prev_digest: { count: 1, max_severity: "advisory" }
            consecutive_no_progress: 0
            root_cause_studied: false
          evaluation_provenance: { reviewer_mode: "fresh-subagent", fallback: "none", runtime: "claude-code" }
        - unit_id: "task:sdlc/deliveries/D-005-feat-answer-explanation/tasks.md#explain-grade9"
          subject_fingerprint: "sha256:c4e4545d031c"
          state: "satisfied"
          source_ref: { path: "sdlc/deliveries/D-005-feat-answer-explanation/tasks.md", selector: "explain-grade9" }
          operation: "added"
          fingerprint_version: 2
          dependencies:
            - { path: "sdlc/deliveries/D-005-feat-answer-explanation/_index.md", selector: "features_affected" }
            - { path: "sdlc/deliveries/D-005-feat-answer-explanation/scope.md", selector: "" }
            - { path: "sdlc/specs/features/question-generation/algorithms.md", selector: "alg-004-五到九年级题目的详解" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade5-6.gherkin", selector: "SC-65" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade5-6.gherkin", selector: "SC-66" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade5-6.gherkin", selector: "SC-67" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade5-6.gherkin", selector: "SC-68" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade5-6.gherkin", selector: "SC-69" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade5-6.gherkin", selector: "SC-70" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin", selector: "SC-71" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin", selector: "SC-72" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin", selector: "SC-73" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin", selector: "SC-74" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin", selector: "SC-75" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin", selector: "SC-76" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin", selector: "SC-77" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin", selector: "SC-78" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin", selector: "SC-79" }
            - { path: "sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin", selector: "SC-80" }
            - { path: "sdlc/specs/features/question-generation/behaviors/simplest-form-answers.gherkin", selector: "SC-87" }
          trigger_trace:
            signals: [1, 3]
            decision: "evaluate"
            signal_trace:
              - { signal: 1, hit: true, reason: "九年级详解写完即触发" }
              - { signal: 2, hit: false, reason: "没有遗留的跨文件冲突" }
              - { signal: 3, hit: true, reason: "正文或依据在审查后改过，已重审" }
              - { signal: 4, hit: false, reason: "结论可逐条核对" }
              - { signal: 5, hit: false, reason: "九年级详解没有反复出现同类问题" }
              - { signal: 6, hit: false, reason: "九年级详解没有覆盖缺口" }
          loop_control:
            round: 3
            prev_digest: { count: 1, max_severity: "advisory" }
            consecutive_no_progress: 0
            root_cause_studied: false
          evaluation_provenance: { reviewer_mode: "fresh-subagent", fallback: "none", runtime: "claude-code" }
        - unit_id: "task:sdlc/deliveries/D-005-feat-answer-explanation/tasks.md#verify-same-questions"
          subject_fingerprint: "sha256:74a24365c11d"
          state: "satisfied"
          source_ref: { path: "sdlc/deliveries/D-005-feat-answer-explanation/tasks.md", selector: "verify-same-questions" }
          operation: "added"
          fingerprint_version: 2
          dependencies:
            - { path: "sdlc/deliveries/D-005-feat-answer-explanation/_index.md", selector: "features_affected" }
            - { path: "sdlc/deliveries/D-005-feat-answer-explanation/scope.md", selector: "" }
            - { path: "sdlc/specs/features/question-generation/behaviors/simplest-form-answers.gherkin", selector: "SC-87" }
          trigger_trace:
            signals: [1, 3]
            decision: "evaluate"
            signal_trace:
              - { signal: 1, hit: true, reason: "核对题没变写完即触发" }
              - { signal: 2, hit: false, reason: "没有遗留的跨文件冲突" }
              - { signal: 3, hit: true, reason: "正文或依据在审查后改过，已重审" }
              - { signal: 4, hit: false, reason: "结论可逐条核对" }
              - { signal: 5, hit: false, reason: "核对题没变没有反复出现同类问题" }
              - { signal: 6, hit: false, reason: "核对题没变没有覆盖缺口" }
          loop_control:
            round: 3
            prev_digest: { count: 0, max_severity: "advisory" }
            consecutive_no_progress: 0
            root_cause_studied: false
          evaluation_provenance: { reviewer_mode: "fresh-subagent", fallback: "none", runtime: "claude-code" }
        - unit_id: "task:sdlc/deliveries/D-005-feat-answer-explanation/tasks.md#number-paper-tables"
          subject_fingerprint: "sha256:70f06318686f"
          state: "satisfied"
          source_ref: { path: "sdlc/deliveries/D-005-feat-answer-explanation/tasks.md", selector: "number-paper-tables" }
          operation: "added"
          fingerprint_version: 2
          dependencies:
            - { path: "sdlc/deliveries/D-005-feat-answer-explanation/_index.md", selector: "features_affected" }
            - { path: "sdlc/deliveries/D-005-feat-answer-explanation/scope.md", selector: "" }
            - { path: "sdlc/specs/features/paper-export/algorithms.md", selector: "alg-003-带题号表格的字号判断和单元格写法" }
            - { path: "sdlc/specs/features/paper-export/behaviors/answer-explanation-export.gherkin", selector: "SC-30" }
            - { path: "sdlc/specs/features/paper-export/behaviors/answer-explanation-export.gherkin", selector: "SC-33" }
            - { path: "sdlc/specs/features/paper-export/behaviors/answer-explanation-export.gherkin", selector: "SC-35" }
            - { path: "sdlc/specs/features/paper-export/behaviors/answer-explanation-export.gherkin", selector: "SC-36" }
          trigger_trace:
            signals: [1, 3]
            decision: "evaluate"
            signal_trace:
              - { signal: 1, hit: true, reason: "带题号表格写完即触发" }
              - { signal: 2, hit: false, reason: "没有遗留的跨文件冲突" }
              - { signal: 3, hit: true, reason: "正文或依据在审查后改过，已重审" }
              - { signal: 4, hit: false, reason: "结论可逐条核对" }
              - { signal: 5, hit: false, reason: "带题号表格没有反复出现同类问题" }
              - { signal: 6, hit: false, reason: "带题号表格没有覆盖缺口" }
          loop_control:
            round: 3
            prev_digest: { count: 0, max_severity: "advisory" }
            consecutive_no_progress: 0
            root_cause_studied: false
          evaluation_provenance: { reviewer_mode: "fresh-subagent", fallback: "none", runtime: "claude-code" }
        - unit_id: "task:sdlc/deliveries/D-005-feat-answer-explanation/tasks.md#write-explanation-section"
          subject_fingerprint: "sha256:03a2bebadb1a"
          state: "satisfied"
          source_ref: { path: "sdlc/deliveries/D-005-feat-answer-explanation/tasks.md", selector: "write-explanation-section" }
          operation: "added"
          fingerprint_version: 2
          dependencies:
            - { path: "sdlc/deliveries/D-005-feat-answer-explanation/_index.md", selector: "features_affected" }
            - { path: "sdlc/deliveries/D-005-feat-answer-explanation/scope.md", selector: "" }
            - { path: "sdlc/specs/features/paper-export/algorithms.md", selector: "alg-004-详解段" }
            - { path: "sdlc/specs/features/paper-export/behaviors/answer-explanation-export.gherkin", selector: "SC-29" }
            - { path: "sdlc/specs/features/paper-export/behaviors/answer-explanation-export.gherkin", selector: "SC-30" }
            - { path: "sdlc/specs/features/paper-export/behaviors/answer-explanation-export.gherkin", selector: "SC-31" }
            - { path: "sdlc/specs/features/paper-export/behaviors/answer-explanation-export.gherkin", selector: "SC-32" }
            - { path: "sdlc/specs/features/paper-export/behaviors/answer-explanation-export.gherkin", selector: "SC-34" }
            - { path: "sdlc/specs/features/paper-export/behaviors/answer-explanation-export.gherkin", selector: "SC-37" }
          trigger_trace:
            signals: [1, 3]
            decision: "evaluate"
            signal_trace:
              - { signal: 1, hit: true, reason: "详解段写完即触发" }
              - { signal: 2, hit: false, reason: "没有遗留的跨文件冲突" }
              - { signal: 3, hit: true, reason: "正文或依据在审查后改过，已重审" }
              - { signal: 4, hit: false, reason: "结论可逐条核对" }
              - { signal: 5, hit: false, reason: "详解段没有反复出现同类问题" }
              - { signal: 6, hit: false, reason: "详解段没有覆盖缺口" }
          loop_control:
            round: 3
            prev_digest: { count: 0, max_severity: "advisory" }
            consecutive_no_progress: 0
            root_cause_studied: false
          evaluation_provenance: { reviewer_mode: "fresh-subagent", fallback: "none", runtime: "claude-code" }
        - unit_id: "task:sdlc/deliveries/D-005-feat-answer-explanation/tasks.md#export-with-explanation"
          subject_fingerprint: "sha256:071565626a0e"
          state: "satisfied"
          source_ref: { path: "sdlc/deliveries/D-005-feat-answer-explanation/tasks.md", selector: "export-with-explanation" }
          operation: "added"
          fingerprint_version: 2
          dependencies:
            - { path: "sdlc/deliveries/D-005-feat-answer-explanation/_index.md", selector: "features_affected" }
            - { path: "sdlc/deliveries/D-005-feat-answer-explanation/scope.md", selector: "" }
            - { path: "sdlc/specs/features/paper-export/behaviors/answer-explanation-export.gherkin", selector: "SC-29" }
            - { path: "sdlc/specs/features/paper-export/behaviors/answer-export.gherkin", selector: "SC-23" }
            - { path: "sdlc/specs/features/paper-export/behaviors/answer-export.gherkin", selector: "SC-24" }
            - { path: "sdlc/specs/features/paper-export/behaviors/answer-export.gherkin", selector: "SC-25" }
            - { path: "sdlc/specs/features/paper-export/behaviors/answer-export.gherkin", selector: "SC-26" }
            - { path: "sdlc/specs/features/paper-export/behaviors/answer-export.gherkin", selector: "SC-27" }
            - { path: "sdlc/specs/features/paper-export/behaviors/answer-export.gherkin", selector: "SC-28" }
            - { path: "sdlc/specs/features/paper-export/contracts.md", selector: "题号与详解段" }
          trigger_trace:
            signals: [1]
            decision: "evaluate"
            signal_trace:
              - { signal: 1, hit: true, reason: "带详解导出写完即触发" }
              - { signal: 2, hit: false, reason: "没有遗留的跨文件冲突" }
              - { signal: 3, hit: false, reason: "所依据的内容没有影响它的改动" }
              - { signal: 4, hit: false, reason: "结论可逐条核对" }
              - { signal: 5, hit: false, reason: "带详解导出没有反复出现同类问题" }
              - { signal: 6, hit: false, reason: "带详解导出没有覆盖缺口" }
          loop_control:
            round: 2
            prev_digest: { count: 1, max_severity: "advisory" }
            consecutive_no_progress: 0
            root_cause_studied: false
          evaluation_provenance: { reviewer_mode: "fresh-subagent", fallback: "none", runtime: "claude-code" }
        - unit_id: "task:sdlc/deliveries/D-005-feat-answer-explanation/tasks.md#export-max-size"
          subject_fingerprint: "sha256:eb0a851ab1d9"
          state: "satisfied"
          source_ref: { path: "sdlc/deliveries/D-005-feat-answer-explanation/tasks.md", selector: "export-max-size" }
          operation: "added"
          fingerprint_version: 2
          dependencies:
            - { path: "sdlc/deliveries/D-005-feat-answer-explanation/_index.md", selector: "features_affected" }
            - { path: "sdlc/deliveries/D-005-feat-answer-explanation/scope.md", selector: "" }
            - { path: "sdlc/specs/features/paper-export/behaviors/answer-explanation-export.gherkin", selector: "SC-34" }
            - { path: "sdlc/specs/features/paper-export/behaviors/answer-export.gherkin", selector: "SC-23" }
            - { path: "sdlc/specs/features/paper-export/behaviors/answer-export.gherkin", selector: "SC-24" }
            - { path: "sdlc/specs/features/paper-export/behaviors/answer-export.gherkin", selector: "SC-25" }
            - { path: "sdlc/specs/features/paper-export/behaviors/answer-export.gherkin", selector: "SC-26" }
            - { path: "sdlc/specs/features/paper-export/behaviors/answer-export.gherkin", selector: "SC-27" }
            - { path: "sdlc/specs/features/paper-export/behaviors/answer-export.gherkin", selector: "SC-28" }
            - { path: "sdlc/specs/features/paper-export/contracts.md", selector: "题号与详解段" }
          trigger_trace:
            signals: [1, 3]
            decision: "evaluate"
            signal_trace:
              - { signal: 1, hit: true, reason: "最大题量写完即触发" }
              - { signal: 2, hit: false, reason: "没有遗留的跨文件冲突" }
              - { signal: 3, hit: true, reason: "正文或依据在审查后改过，已重审" }
              - { signal: 4, hit: false, reason: "结论可逐条核对" }
              - { signal: 5, hit: false, reason: "最大题量没有反复出现同类问题" }
              - { signal: 6, hit: false, reason: "最大题量没有覆盖缺口" }
          loop_control:
            round: 5
            prev_digest: { count: 1, max_severity: "advisory" }
            consecutive_no_progress: 0
            root_cause_studied: false
          evaluation_provenance: { reviewer_mode: "fresh-subagent", fallback: "none", runtime: "claude-code" }
        - unit_id: "task:sdlc/deliveries/D-005-feat-answer-explanation/tasks.md#add-explanation-checkbox"
          subject_fingerprint: "sha256:9daac7de04e3"
          state: "satisfied"
          source_ref: { path: "sdlc/deliveries/D-005-feat-answer-explanation/tasks.md", selector: "add-explanation-checkbox" }
          operation: "added"
          fingerprint_version: 2
          dependencies:
            - { path: "sdlc/deliveries/D-005-feat-answer-explanation/_index.md", selector: "features_affected" }
            - { path: "sdlc/deliveries/D-005-feat-answer-explanation/scope.md", selector: "" }
            - { path: "sdlc/deliveries/D-005-feat-answer-explanation/ui/pc-count-input.proposal.html", selector: "" }
            - { path: "sdlc/specs/features/desktop-ui/behaviors/choose-answer-explanation.gherkin", selector: "SC-58" }
            - { path: "sdlc/specs/features/desktop-ui/behaviors/choose-answer-explanation.gherkin", selector: "SC-59" }
            - { path: "sdlc/specs/features/desktop-ui/behaviors/choose-answer-explanation.gherkin", selector: "SC-60" }
            - { path: "sdlc/specs/features/desktop-ui/behaviors/choose-answer-explanation.gherkin", selector: "SC-61" }
            - { path: "sdlc/specs/features/desktop-ui/behaviors/choose-answer-explanation.gherkin", selector: "SC-62" }
            - { path: "sdlc/specs/features/desktop-ui/behaviors/choose-answer-explanation.gherkin", selector: "SC-63" }
            - { path: "sdlc/specs/features/desktop-ui/behaviors/choose-answer-explanation.gherkin", selector: "SC-64" }
            - { path: "sdlc/specs/features/desktop-ui/behaviors/choose-answer-explanation.gherkin", selector: "SC-65" }
            - { path: "sdlc/specs/features/desktop-ui/behaviors/choose-answer-explanation.gherkin", selector: "SC-66" }
            - { path: "sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin", selector: "SC-51" }
            - { path: "sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin", selector: "SC-53" }
            - { path: "sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin", selector: "SC-54" }
            - { path: "sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin", selector: "SC-55" }
            - { path: "sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin", selector: "SC-56" }
            - { path: "sdlc/specs/features/desktop-ui/ui/views/pc-count-input.md", selector: "" }
          trigger_trace:
            signals: [1]
            decision: "evaluate"
            signal_trace:
              - { signal: 1, hit: true, reason: "详解勾选写完即触发" }
              - { signal: 2, hit: false, reason: "没有遗留的跨文件冲突" }
              - { signal: 3, hit: false, reason: "所依据的内容没有影响它的改动" }
              - { signal: 4, hit: false, reason: "结论可逐条核对" }
              - { signal: 5, hit: false, reason: "详解勾选没有反复出现同类问题" }
              - { signal: 6, hit: false, reason: "详解勾选没有覆盖缺口" }
          loop_control:
            round: 2
            prev_digest: { count: 0, max_severity: "advisory" }
            consecutive_no_progress: 0
            root_cause_studied: false
          evaluation_provenance: { reviewer_mode: "fresh-subagent", fallback: "none", runtime: "claude-code" }
        - unit_id: "task:sdlc/deliveries/D-005-feat-answer-explanation/tasks.md#verify-preview"
          subject_fingerprint: "sha256:3589efb786a3"
          state: "satisfied"
          source_ref: { path: "sdlc/deliveries/D-005-feat-answer-explanation/tasks.md", selector: "verify-preview" }
          operation: "added"
          fingerprint_version: 2
          dependencies:
            - { path: "sdlc/deliveries/D-005-feat-answer-explanation/_index.md", selector: "features_affected" }
            - { path: "sdlc/deliveries/D-005-feat-answer-explanation/scope.md", selector: "" }
            - { path: "sdlc/specs/features/desktop-ui/behaviors/choose-answer-explanation.gherkin", selector: "SC-67" }
            - { path: "sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin", selector: "SC-57" }
            - { path: "sdlc/specs/features/desktop-ui/ui/views/pc-preview-dialog.md", selector: "" }
          trigger_trace:
            signals: [1]
            decision: "evaluate"
            signal_trace:
              - { signal: 1, hit: true, reason: "预览写完即触发" }
              - { signal: 2, hit: false, reason: "没有遗留的跨文件冲突" }
              - { signal: 3, hit: false, reason: "所依据的内容没有影响它的改动" }
              - { signal: 4, hit: false, reason: "结论可逐条核对" }
              - { signal: 5, hit: false, reason: "预览没有反复出现同类问题" }
              - { signal: 6, hit: false, reason: "预览没有覆盖缺口" }
          loop_control:
            round: 2
            prev_digest: { count: 0, max_severity: "advisory" }
            consecutive_no_progress: 0
            root_cause_studied: false
          evaluation_provenance: { reviewer_mode: "fresh-subagent", fallback: "none", runtime: "claude-code" }
      node_closure:
        state: "satisfied"
        round: 1
        subject_fingerprint: "sha256:c704814ffec8"
        evidence:
          mechanical: "design-checks 18 个单元全过（其中写详解段因检查期间登记产物被打断，单独补查通过），任务先后关系没有循环和断裂；信源机械校验 13/13 命中，26 条依据抽查全部一致"
          semantic: "18 个单元都由独立审查者看过，无 blocking/material；技术决策第 4 条和最大题量任务在最后一次改文字后又按最终版复核通过。保留 5 条建议级：3 条是详解写法可以更细，1 条是样张日期写法，1 条是勾选框任务没提测量脚本，都写在审核页。复核后只按审查意见改准了样张记录里的一句话（6 处折行只列出 4 条样例），并把依据抽查记录里 3 处引用改成能打开的位置；签收时发现两个功能的目录说明在规格批准后改过，按用户选择还原成批准版。18 个单元的内容都没变"
          behavioral: "presence-only"
        evaluation_provenance:
          reviewer_mode: "fresh-subagent"
          fallback: "none"
          runtime: "claude-code"
    g4:
      contract_ref: "verify-g4-validation"
      units:
        - unit_id: "verification:validation-report-local-20261231-2315.md"
          subject_fingerprint: "sha256:56f44322647f"
          state: "satisfied"
          source_ref: { path: "sdlc/deliveries/D-005-feat-answer-explanation/validation-report-local-20261231-2315.md", selector: "" }
          operation: "added"
          fingerprint_version: 2
          dependencies:
            - { path: "sdlc/deliveries/D-005-feat-answer-explanation/_index.md", selector: "features_affected" }
            - { path: "sdlc/deliveries/D-005-feat-answer-explanation/test-report.md", selector: "" }
          trigger_trace:
            signals: [1]
            decision: "evaluate"
            signal_trace:
              - { signal: 1, hit: true, reason: "验收报告写完即触发" }
              - { signal: 2, hit: false, reason: "没有遗留的跨文件冲突" }
              - { signal: 3, hit: false, reason: "所依据的测试结果没有变化" }
              - { signal: 4, hit: false, reason: "结论可逐条核对" }
              - { signal: 5, hit: false, reason: "同类问题没有反复出现" }
              - { signal: 6, hit: false, reason: "没测的范围已写明" }
          loop_control:
            round: 2
            prev_digest: { count: 4, max_severity: "blocking" }
            consecutive_no_progress: 0
            root_cause_studied: false
          evaluation_provenance: { reviewer_mode: "fresh-subagent", fallback: "none", runtime: "claude-code" }
      node_closure:
        state: "satisfied"
        round: 2
        subject_fingerprint: "sha256:56f44322647f"
        evidence:
          mechanical: "测试 188 条、用例 163 条与归档报告逐项一致；缺凭据固定段校验通过；依据抽查 8 条全部一致，摘录已复核"
          semantic: "独立审查者首轮提出 1 条必须改、3 条应改，第二轮确认全部改好，三条判据都满足。第二轮后按其建议改了报告里两处措辞（没有改「产品」代码；WPS 超时与重试的先后），这两处没有再送审。题集的 2 条应改意见也已改，改后没有再送审"
          behavioral: "2026-12-31 本机全部重跑，没有失败"
        evaluation_provenance:
          reviewer_mode: "fresh-subagent"
          fallback: "none"
          runtime: "claude-code"
    g5:
      contract_ref: "deliver-g5-release"
      units:
        - unit_id: "release:release-plan.md"
          subject_fingerprint: "sha256:eb29c9b0659b"
          state: "satisfied"
          source_ref: { path: "sdlc/deliveries/D-005-feat-answer-explanation/release-plan.md", selector: "" }
          operation: "added"
          fingerprint_version: 2
          dependencies:
            - { path: "sdlc/deliveries/D-005-feat-answer-explanation/validation-report-local-20261231-2315.md", selector: "" }
          trigger_trace:
            signals: [1]
            decision: "evaluate"
            signal_trace:
              - { signal: 1, hit: true, reason: "发布计划写完即触发" }
              - { signal: 2, hit: false, reason: "没有改动上游材料" }
              - { signal: 3, hit: false, reason: "几份材料的说法已一致" }
              - { signal: 4, hit: false, reason: "演练已实际执行" }
              - { signal: 5, hit: false, reason: "同类问题没有反复出现" }
              - { signal: 6, hit: false, reason: "没有验证的范围已写明" }
          loop_control:
            round: 2
            prev_digest: { count: 11, max_severity: "blocking" }
            consecutive_no_progress: 0
            root_cause_studied: false
          evaluation_provenance: { reviewer_mode: "fresh-subagent", fallback: "none", runtime: "claude-code" }
      node_closure:
        state: "satisfied"
        round: 2
        subject_fingerprint: "sha256:eb29c9b0659b"
        evidence:
          mechanical: "G4 当前指纹 sha256:56f44322647f 与批准时一致；发布计划 100 行；运维清单已定为没有上线动作；依据抽查 3 条全部一致，摘录已复核"
          semantic: "独立审查第一轮提出 2 条必须改、5 条应改、4 条建议，第二轮确认全部改好，两条判据都满足。之后采纳它最后 2 条建议，并合并几行以控制篇幅，这些改动没有再送审"
          behavioral: "在临时副本里演练了合并、打包、打开新版、换回旧版、撤销合并，以及登记完成之后再撤销；输出只在会话里"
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
      settlements:
        g3:
          outcome: "done"
          evidence: "用户 2026-12-29 选定最小字号 9 磅，放得下就不缩小。按这个规则做的 6 份样张在 WPS 里都是 1 页、没有折行，只有顶点坐标题的答案缩到 9 磅；规则已写入导出算法和 ADR-03，最终文件由 export-max-size 任务再查。"
          basis:
            version: 1
            assessed_commit: "0636bf284a027fde364edfc49d2596d6d29b8e91"
            definition_fingerprint: "sha256:e061a04424accb639f6cd61975b2ac9a2505610404f7e713ddb85bf55b8a5e3b"
            subjects:
              -
                ref:
                  path: "sdlc/backlog/feat-answer-explanation/stories.md"
                  selector: ""
                operation: "unchanged"
                fingerprint: "sha256:be3ba04e8ab5"
            evidence_refs:
              -
                ref:
                  path: "sdlc/deliveries/D-005-feat-answer-explanation/attachments/wps-sample-results.md"
                  selector: ""
                sha256: "b65a944daa7a36e7cdf27ba17c245e42e6aa9f05407464fb428c686169cd71ec"
              -
                ref:
                  path: "sdlc/deliveries/D-005-feat-answer-explanation/decisions.md"
                  selector: "ADR-03"
                sha256: "39fb235cd693145638caf810b9ce2f58e4797fc1edfc1129a3730d9f684cee8e"
      origin:
        index_path: "sdlc/backlog/feat-answer-explanation/_index.md"
        approved_commit: "923406e8d089aa610f4f5e754f0b933444d867f0"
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
- [decisions.md](decisions.md) — 技术决策
- [tasks.md](tasks.md) — 任务计划
- [flow-diagrams.md](flow-diagrams.md) — 流程图
- [attachments/wps-sample-results.md](attachments/wps-sample-results.md) — 样张实测输出
- [data-testid-audit.md](data-testid-audit.md) — 界面测试标识审计
- [ops-checklist.md](ops-checklist.md) — 运维侧待办清单

---

<!-- change-ledger:begin -->
## 本交付变更清单

> `76024c5...9965457` @ 2027-01-02 · 机械派生，手工编辑会被覆盖

**specs 变更**：

| 变更 | 文件 |
|------|------|
| 修改 | [system.md](../../specs/architecture/system.md) <!-- sdlc/specs/architecture/system.md --> |
| 修改 | [paper.md](../../specs/concepts/paper.md) <!-- sdlc/specs/concepts/paper.md --> |
| 修改 | [question.md](../../specs/concepts/question.md) <!-- sdlc/specs/concepts/question.md --> |
| 修改 | [_index.md](../../specs/features/desktop-ui/_index.md) <!-- sdlc/specs/features/desktop-ui/_index.md --> |
| 修改 | [_index.md](../../specs/features/desktop-ui/behaviors/_index.md) <!-- sdlc/specs/features/desktop-ui/behaviors/_index.md --> |
| 新增 | [choose-answer-explanation.gherkin](../../specs/features/desktop-ui/behaviors/choose-answer-explanation.gherkin) <!-- sdlc/specs/features/desktop-ui/behaviors/choose-answer-explanation.gherkin --> |
| 修改 | [contracts.md](../../specs/features/desktop-ui/contracts.md) <!-- sdlc/specs/features/desktop-ui/contracts.md --> |
| 修改 | [desktop-paper-flow.md](../../specs/features/desktop-ui/storylines/desktop-paper-flow.md) <!-- sdlc/specs/features/desktop-ui/storylines/desktop-paper-flow.md --> |
| 新增 | [desktop-paper-flow.md](../../specs/features/desktop-ui/storylines/test/desktop-paper-flow.md) <!-- sdlc/specs/features/desktop-ui/storylines/test/desktop-paper-flow.md --> |
| 新增 | [manual-cases.md](../../specs/features/desktop-ui/test/choose-answer-explanation/manual-cases.md) <!-- sdlc/specs/features/desktop-ui/test/choose-answer-explanation/manual-cases.md --> |
| 新增 | [review-report.md](../../specs/features/desktop-ui/test/choose-answer-explanation/review-report.md) <!-- sdlc/specs/features/desktop-ui/test/choose-answer-explanation/review-report.md --> |
| 新增 | [test-cases.md](../../specs/features/desktop-ui/test/choose-answer-explanation/test-cases.md) <!-- sdlc/specs/features/desktop-ui/test/choose-answer-explanation/test-cases.md --> |
| 新增 | [test-points.md](../../specs/features/desktop-ui/test/choose-answer-explanation/test-points.md) <!-- sdlc/specs/features/desktop-ui/test/choose-answer-explanation/test-points.md --> |
| 修改 | [scene-registry.md](../../specs/features/desktop-ui/ui/scene-registry.md) <!-- sdlc/specs/features/desktop-ui/ui/scene-registry.md --> |
| 修改 | [_index.md](../../specs/features/desktop-ui/ui/views/_index.md) <!-- sdlc/specs/features/desktop-ui/ui/views/_index.md --> |
| 修改 | [pc-count-input.md](../../specs/features/desktop-ui/ui/views/pc-count-input.md) <!-- sdlc/specs/features/desktop-ui/ui/views/pc-count-input.md --> |
| 修改 | [pc-count-input.prototype.html](../../specs/features/desktop-ui/ui/views/pc-count-input.prototype.html) <!-- sdlc/specs/features/desktop-ui/ui/views/pc-count-input.prototype.html --> |
| 修改 | [pc-preview-dialog.md](../../specs/features/desktop-ui/ui/views/pc-preview-dialog.md) <!-- sdlc/specs/features/desktop-ui/ui/views/pc-preview-dialog.md --> |
| 修改 | [_index.md](../../specs/features/paper-export/_index.md) <!-- sdlc/specs/features/paper-export/_index.md --> |
| 修改 | [algorithms.md](../../specs/features/paper-export/algorithms.md) <!-- sdlc/specs/features/paper-export/algorithms.md --> |
| 修改 | [_index.md](../../specs/features/paper-export/behaviors/_index.md) <!-- sdlc/specs/features/paper-export/behaviors/_index.md --> |
| 新增 | [answer-explanation-export.gherkin](../../specs/features/paper-export/behaviors/answer-explanation-export.gherkin) <!-- sdlc/specs/features/paper-export/behaviors/answer-explanation-export.gherkin --> |
| 修改 | [docx-math-rendering.gherkin](../../specs/features/paper-export/behaviors/docx-math-rendering.gherkin) <!-- sdlc/specs/features/paper-export/behaviors/docx-math-rendering.gherkin --> |
| 修改 | [contracts.md](../../specs/features/paper-export/contracts.md) <!-- sdlc/specs/features/paper-export/contracts.md --> |
| 新增 | [api-test-procedure.md](../../specs/features/paper-export/test/answer-explanation-export/api-test-procedure.md) <!-- sdlc/specs/features/paper-export/test/answer-explanation-export/api-test-procedure.md --> |
| 新增 | [manual-cases.md](../../specs/features/paper-export/test/answer-explanation-export/manual-cases.md) <!-- sdlc/specs/features/paper-export/test/answer-explanation-export/manual-cases.md --> |
| 新增 | [review-report.md](../../specs/features/paper-export/test/answer-explanation-export/review-report.md) <!-- sdlc/specs/features/paper-export/test/answer-explanation-export/review-report.md --> |
| 新增 | [test-cases.md](../../specs/features/paper-export/test/answer-explanation-export/test-cases.md) <!-- sdlc/specs/features/paper-export/test/answer-explanation-export/test-cases.md --> |
| 新增 | [test-points.md](../../specs/features/paper-export/test/answer-explanation-export/test-points.md) <!-- sdlc/specs/features/paper-export/test/answer-explanation-export/test-points.md --> |
| 新增 | [ui-test-procedure.md](../../specs/features/paper-export/test/answer-explanation-export/ui-test-procedure.md) <!-- sdlc/specs/features/paper-export/test/answer-explanation-export/ui-test-procedure.md --> |
| 新增 | [api-test-procedure.md](../../specs/features/paper-export/test/docx-math-rendering/api-test-procedure.md) <!-- sdlc/specs/features/paper-export/test/docx-math-rendering/api-test-procedure.md --> |
| 新增 | [manual-cases.md](../../specs/features/paper-export/test/docx-math-rendering/manual-cases.md) <!-- sdlc/specs/features/paper-export/test/docx-math-rendering/manual-cases.md --> |
| 新增 | [review-report.md](../../specs/features/paper-export/test/docx-math-rendering/review-report.md) <!-- sdlc/specs/features/paper-export/test/docx-math-rendering/review-report.md --> |
| 新增 | [test-cases.md](../../specs/features/paper-export/test/docx-math-rendering/test-cases.md) <!-- sdlc/specs/features/paper-export/test/docx-math-rendering/test-cases.md --> |
| 新增 | [test-points.md](../../specs/features/paper-export/test/docx-math-rendering/test-points.md) <!-- sdlc/specs/features/paper-export/test/docx-math-rendering/test-points.md --> |
| 修改 | [_index.md](../../specs/features/question-generation/_index.md) <!-- sdlc/specs/features/question-generation/_index.md --> |
| 修改 | [algorithms.md](../../specs/features/question-generation/algorithms.md) <!-- sdlc/specs/features/question-generation/algorithms.md --> |
| 修改 | [_index.md](../../specs/features/question-generation/behaviors/_index.md) <!-- sdlc/specs/features/question-generation/behaviors/_index.md --> |
| 新增 | [explain-answers-grade5-6.gherkin](../../specs/features/question-generation/behaviors/explain-answers-grade5-6.gherkin) <!-- sdlc/specs/features/question-generation/behaviors/explain-answers-grade5-6.gherkin --> |
| 新增 | [explain-answers-grade7-9.gherkin](../../specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin) <!-- sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin --> |
| 新增 | [simplest-form-answers.gherkin](../../specs/features/question-generation/behaviors/simplest-form-answers.gherkin) <!-- sdlc/specs/features/question-generation/behaviors/simplest-form-answers.gherkin --> |
| 修改 | [contracts.md](../../specs/features/question-generation/contracts.md) <!-- sdlc/specs/features/question-generation/contracts.md --> |
| 新增 | [api-test-procedure.md](../../specs/features/question-generation/test/explain-answers-grade5-6/api-test-procedure.md) <!-- sdlc/specs/features/question-generation/test/explain-answers-grade5-6/api-test-procedure.md --> |
| 新增 | [manual-cases.md](../../specs/features/question-generation/test/explain-answers-grade5-6/manual-cases.md) <!-- sdlc/specs/features/question-generation/test/explain-answers-grade5-6/manual-cases.md --> |
| 新增 | [review-report.md](../../specs/features/question-generation/test/explain-answers-grade5-6/review-report.md) <!-- sdlc/specs/features/question-generation/test/explain-answers-grade5-6/review-report.md --> |
| 新增 | [test-cases.md](../../specs/features/question-generation/test/explain-answers-grade5-6/test-cases.md) <!-- sdlc/specs/features/question-generation/test/explain-answers-grade5-6/test-cases.md --> |
| 新增 | [test-points.md](../../specs/features/question-generation/test/explain-answers-grade5-6/test-points.md) <!-- sdlc/specs/features/question-generation/test/explain-answers-grade5-6/test-points.md --> |
| 新增 | [api-test-procedure.md](../../specs/features/question-generation/test/explain-answers-grade7-9/api-test-procedure.md) <!-- sdlc/specs/features/question-generation/test/explain-answers-grade7-9/api-test-procedure.md --> |
| 新增 | [manual-cases.md](../../specs/features/question-generation/test/explain-answers-grade7-9/manual-cases.md) <!-- sdlc/specs/features/question-generation/test/explain-answers-grade7-9/manual-cases.md --> |
| 新增 | [review-report.md](../../specs/features/question-generation/test/explain-answers-grade7-9/review-report.md) <!-- sdlc/specs/features/question-generation/test/explain-answers-grade7-9/review-report.md --> |
| 新增 | [test-cases.md](../../specs/features/question-generation/test/explain-answers-grade7-9/test-cases.md) <!-- sdlc/specs/features/question-generation/test/explain-answers-grade7-9/test-cases.md --> |
| 新增 | [test-points.md](../../specs/features/question-generation/test/explain-answers-grade7-9/test-points.md) <!-- sdlc/specs/features/question-generation/test/explain-answers-grade7-9/test-points.md --> |
| 新增 | [api-test-procedure.md](../../specs/features/question-generation/test/simplest-form-answers/api-test-procedure.md) <!-- sdlc/specs/features/question-generation/test/simplest-form-answers/api-test-procedure.md --> |
| 新增 | [manual-cases.md](../../specs/features/question-generation/test/simplest-form-answers/manual-cases.md) <!-- sdlc/specs/features/question-generation/test/simplest-form-answers/manual-cases.md --> |
| 新增 | [review-report.md](../../specs/features/question-generation/test/simplest-form-answers/review-report.md) <!-- sdlc/specs/features/question-generation/test/simplest-form-answers/review-report.md --> |
| 新增 | [test-cases.md](../../specs/features/question-generation/test/simplest-form-answers/test-cases.md) <!-- sdlc/specs/features/question-generation/test/simplest-form-answers/test-cases.md --> |
| 新增 | [test-points.md](../../specs/features/question-generation/test/simplest-form-answers/test-points.md) <!-- sdlc/specs/features/question-generation/test/simplest-form-answers/test-points.md --> |
| 修改 | [paper-generation-flow.md](../../specs/storylines/paper-generation-flow.md) <!-- sdlc/specs/storylines/paper-generation-flow.md --> |
| 修改 | [paper-generation-flow.md](../../specs/storylines/test/paper-generation-flow.md) <!-- sdlc/specs/storylines/test/paper-generation-flow.md --> |

**本 delivery 产物**：

| 变更 | 文件 |
|------|------|
| 新增 | [spec-sync-audit.json](attachments/spec-sync-audit.json) <!-- sdlc/deliveries/D-005-feat-answer-explanation/attachments/spec-sync-audit.json --> |
| 新增 | [TEST-com.mathquestion.generator.AllFeaturesVerificationTest.xml](attachments/test-reports/TEST-com.mathquestion.generator.AllFeaturesVerificationTest.xml) <!-- sdlc/deliveries/D-005-feat-answer-explanation/attachments/test-reports/TEST-com.mathquestion.generator.AllFeaturesVerificationTest.xml --> |
| 新增 | [TEST-com.mathquestion.generator.BaselineCompareTest.xml](attachments/test-reports/TEST-com.mathquestion.generator.BaselineCompareTest.xml) <!-- sdlc/deliveries/D-005-feat-answer-explanation/attachments/test-reports/TEST-com.mathquestion.generator.BaselineCompareTest.xml --> |
| 新增 | [TEST-com.mathquestion.generator.ExplainGrade5To6Test.xml](attachments/test-reports/TEST-com.mathquestion.generator.ExplainGrade5To6Test.xml) <!-- sdlc/deliveries/D-005-feat-answer-explanation/attachments/test-reports/TEST-com.mathquestion.generator.ExplainGrade5To6Test.xml --> |
| 新增 | [TEST-com.mathquestion.generator.ExplainGrade7Test.xml](attachments/test-reports/TEST-com.mathquestion.generator.ExplainGrade7Test.xml) <!-- sdlc/deliveries/D-005-feat-answer-explanation/attachments/test-reports/TEST-com.mathquestion.generator.ExplainGrade7Test.xml --> |
| 新增 | [TEST-com.mathquestion.generator.ExplainGrade8Test.xml](attachments/test-reports/TEST-com.mathquestion.generator.ExplainGrade8Test.xml) <!-- sdlc/deliveries/D-005-feat-answer-explanation/attachments/test-reports/TEST-com.mathquestion.generator.ExplainGrade8Test.xml --> |
| 新增 | [TEST-com.mathquestion.generator.ExplainGrade9Test.xml](attachments/test-reports/TEST-com.mathquestion.generator.ExplainGrade9Test.xml) <!-- sdlc/deliveries/D-005-feat-answer-explanation/attachments/test-reports/TEST-com.mathquestion.generator.ExplainGrade9Test.xml --> |
| 新增 | [TEST-com.mathquestion.generator.ExplanationSectionTest.xml](attachments/test-reports/TEST-com.mathquestion.generator.ExplanationSectionTest.xml) <!-- sdlc/deliveries/D-005-feat-answer-explanation/attachments/test-reports/TEST-com.mathquestion.generator.ExplanationSectionTest.xml --> |
| 新增 | [TEST-com.mathquestion.generator.ExporterTest.xml](attachments/test-reports/TEST-com.mathquestion.generator.ExporterTest.xml) <!-- sdlc/deliveries/D-005-feat-answer-explanation/attachments/test-reports/TEST-com.mathquestion.generator.ExporterTest.xml --> |
| 新增 | [TEST-com.mathquestion.generator.ExportWithExplanationTest.xml](attachments/test-reports/TEST-com.mathquestion.generator.ExportWithExplanationTest.xml) <!-- sdlc/deliveries/D-005-feat-answer-explanation/attachments/test-reports/TEST-com.mathquestion.generator.ExportWithExplanationTest.xml --> |
| 新增 | [TEST-com.mathquestion.generator.GradeMixedQuizTest.xml](attachments/test-reports/TEST-com.mathquestion.generator.GradeMixedQuizTest.xml) <!-- sdlc/deliveries/D-005-feat-answer-explanation/attachments/test-reports/TEST-com.mathquestion.generator.GradeMixedQuizTest.xml --> |
| 新增 | [TEST-com.mathquestion.generator.MaxSizeExportTest.xml](attachments/test-reports/TEST-com.mathquestion.generator.MaxSizeExportTest.xml) <!-- sdlc/deliveries/D-005-feat-answer-explanation/attachments/test-reports/TEST-com.mathquestion.generator.MaxSizeExportTest.xml --> |
| 新增 | [TEST-com.mathquestion.generator.NumberedTableTest.xml](attachments/test-reports/TEST-com.mathquestion.generator.NumberedTableTest.xml) <!-- sdlc/deliveries/D-005-feat-answer-explanation/attachments/test-reports/TEST-com.mathquestion.generator.NumberedTableTest.xml --> |
| 新增 | [TEST-com.mathquestion.generator.QuestionGeneratorTest.xml](attachments/test-reports/TEST-com.mathquestion.generator.QuestionGeneratorTest.xml) <!-- sdlc/deliveries/D-005-feat-answer-explanation/attachments/test-reports/TEST-com.mathquestion.generator.QuestionGeneratorTest.xml --> |
| 新增 | [TEST-com.mathquestion.generator.SimplestAnswerTest.xml](attachments/test-reports/TEST-com.mathquestion.generator.SimplestAnswerTest.xml) <!-- sdlc/deliveries/D-005-feat-answer-explanation/attachments/test-reports/TEST-com.mathquestion.generator.SimplestAnswerTest.xml --> |
| 新增 | [TEST-com.mathquestion.model.ExplanationModelTest.xml](attachments/test-reports/TEST-com.mathquestion.model.ExplanationModelTest.xml) <!-- sdlc/deliveries/D-005-feat-answer-explanation/attachments/test-reports/TEST-com.mathquestion.model.ExplanationModelTest.xml --> |
| 新增 | [TEST-com.mathquestion.model.GradeTest.xml](attachments/test-reports/TEST-com.mathquestion.model.GradeTest.xml) <!-- sdlc/deliveries/D-005-feat-answer-explanation/attachments/test-reports/TEST-com.mathquestion.model.GradeTest.xml --> |
| 新增 | [TEST-com.mathquestion.ui.MainViewExplanationUiTest.xml](attachments/test-reports/TEST-com.mathquestion.ui.MainViewExplanationUiTest.xml) <!-- sdlc/deliveries/D-005-feat-answer-explanation/attachments/test-reports/TEST-com.mathquestion.ui.MainViewExplanationUiTest.xml --> |
| 新增 | [TEST-com.mathquestion.ui.MainViewMixedModeUiTest.xml](attachments/test-reports/TEST-com.mathquestion.ui.MainViewMixedModeUiTest.xml) <!-- sdlc/deliveries/D-005-feat-answer-explanation/attachments/test-reports/TEST-com.mathquestion.ui.MainViewMixedModeUiTest.xml --> |
| 新增 | [TEST-com.mathquestion.ui.StorylineUiTest-headless.xml](attachments/test-reports/TEST-com.mathquestion.ui.StorylineUiTest-headless.xml) <!-- sdlc/deliveries/D-005-feat-answer-explanation/attachments/test-reports/TEST-com.mathquestion.ui.StorylineUiTest-headless.xml --> |
| 新增 | [TEST-com.mathquestion.ui.StorylineUiTest.xml](attachments/test-reports/TEST-com.mathquestion.ui.StorylineUiTest.xml) <!-- sdlc/deliveries/D-005-feat-answer-explanation/attachments/test-reports/TEST-com.mathquestion.ui.StorylineUiTest.xml --> |
| 新增 | [test-run-log.jsonl](attachments/test-reports/test-run-log.jsonl) <!-- sdlc/deliveries/D-005-feat-answer-explanation/attachments/test-reports/test-run-log.jsonl --> |
| 新增 | [TEST-split-com.mathquestion.generator.BaselineCompareTest.xml](attachments/test-reports/TEST-split-com.mathquestion.generator.BaselineCompareTest.xml) <!-- sdlc/deliveries/D-005-feat-answer-explanation/attachments/test-reports/TEST-split-com.mathquestion.generator.BaselineCompareTest.xml --> |
| 新增 | [TEST-split-com.mathquestion.generator.ExplainGrade5To6Test.xml](attachments/test-reports/TEST-split-com.mathquestion.generator.ExplainGrade5To6Test.xml) <!-- sdlc/deliveries/D-005-feat-answer-explanation/attachments/test-reports/TEST-split-com.mathquestion.generator.ExplainGrade5To6Test.xml --> |
| 新增 | [TEST-split-com.mathquestion.generator.ExplainGrade7Test.xml](attachments/test-reports/TEST-split-com.mathquestion.generator.ExplainGrade7Test.xml) <!-- sdlc/deliveries/D-005-feat-answer-explanation/attachments/test-reports/TEST-split-com.mathquestion.generator.ExplainGrade7Test.xml --> |
| 新增 | [TEST-split-com.mathquestion.generator.ExplainGrade8Test.xml](attachments/test-reports/TEST-split-com.mathquestion.generator.ExplainGrade8Test.xml) <!-- sdlc/deliveries/D-005-feat-answer-explanation/attachments/test-reports/TEST-split-com.mathquestion.generator.ExplainGrade8Test.xml --> |
| 新增 | [TEST-split-com.mathquestion.generator.ExplainGrade9Test.xml](attachments/test-reports/TEST-split-com.mathquestion.generator.ExplainGrade9Test.xml) <!-- sdlc/deliveries/D-005-feat-answer-explanation/attachments/test-reports/TEST-split-com.mathquestion.generator.ExplainGrade9Test.xml --> |
| 新增 | [TEST-split-com.mathquestion.generator.ExplanationSectionTest.xml](attachments/test-reports/TEST-split-com.mathquestion.generator.ExplanationSectionTest.xml) <!-- sdlc/deliveries/D-005-feat-answer-explanation/attachments/test-reports/TEST-split-com.mathquestion.generator.ExplanationSectionTest.xml --> |
| 新增 | [TEST-split-com.mathquestion.generator.ExporterTest.xml](attachments/test-reports/TEST-split-com.mathquestion.generator.ExporterTest.xml) <!-- sdlc/deliveries/D-005-feat-answer-explanation/attachments/test-reports/TEST-split-com.mathquestion.generator.ExporterTest.xml --> |
| 新增 | [TEST-split-com.mathquestion.generator.ExportWithExplanationTest.xml](attachments/test-reports/TEST-split-com.mathquestion.generator.ExportWithExplanationTest.xml) <!-- sdlc/deliveries/D-005-feat-answer-explanation/attachments/test-reports/TEST-split-com.mathquestion.generator.ExportWithExplanationTest.xml --> |
| 新增 | [TEST-split-com.mathquestion.generator.GradeMixedQuizTest.xml](attachments/test-reports/TEST-split-com.mathquestion.generator.GradeMixedQuizTest.xml) <!-- sdlc/deliveries/D-005-feat-answer-explanation/attachments/test-reports/TEST-split-com.mathquestion.generator.GradeMixedQuizTest.xml --> |
| 新增 | [TEST-split-com.mathquestion.generator.MaxSizeExportTest.xml](attachments/test-reports/TEST-split-com.mathquestion.generator.MaxSizeExportTest.xml) <!-- sdlc/deliveries/D-005-feat-answer-explanation/attachments/test-reports/TEST-split-com.mathquestion.generator.MaxSizeExportTest.xml --> |
| 新增 | [TEST-split-com.mathquestion.generator.NumberedTableTest.xml](attachments/test-reports/TEST-split-com.mathquestion.generator.NumberedTableTest.xml) <!-- sdlc/deliveries/D-005-feat-answer-explanation/attachments/test-reports/TEST-split-com.mathquestion.generator.NumberedTableTest.xml --> |
| 新增 | [TEST-split-com.mathquestion.generator.QuestionGeneratorTest.xml](attachments/test-reports/TEST-split-com.mathquestion.generator.QuestionGeneratorTest.xml) <!-- sdlc/deliveries/D-005-feat-answer-explanation/attachments/test-reports/TEST-split-com.mathquestion.generator.QuestionGeneratorTest.xml --> |
| 新增 | [TEST-split-com.mathquestion.generator.SimplestAnswerTest.xml](attachments/test-reports/TEST-split-com.mathquestion.generator.SimplestAnswerTest.xml) <!-- sdlc/deliveries/D-005-feat-answer-explanation/attachments/test-reports/TEST-split-com.mathquestion.generator.SimplestAnswerTest.xml --> |
| 新增 | [TEST-split-com.mathquestion.model.ExplanationModelTest.xml](attachments/test-reports/TEST-split-com.mathquestion.model.ExplanationModelTest.xml) <!-- sdlc/deliveries/D-005-feat-answer-explanation/attachments/test-reports/TEST-split-com.mathquestion.model.ExplanationModelTest.xml --> |
| 新增 | [TEST-split-com.mathquestion.model.GradeTest.xml](attachments/test-reports/TEST-split-com.mathquestion.model.GradeTest.xml) <!-- sdlc/deliveries/D-005-feat-answer-explanation/attachments/test-reports/TEST-split-com.mathquestion.model.GradeTest.xml --> |
| 新增 | [TEST-split-com.mathquestion.ui.MainViewExplanationUiTest.xml](attachments/test-reports/TEST-split-com.mathquestion.ui.MainViewExplanationUiTest.xml) <!-- sdlc/deliveries/D-005-feat-answer-explanation/attachments/test-reports/TEST-split-com.mathquestion.ui.MainViewExplanationUiTest.xml --> |
| 新增 | [TEST-split-com.mathquestion.ui.MainViewMixedModeUiTest.xml](attachments/test-reports/TEST-split-com.mathquestion.ui.MainViewMixedModeUiTest.xml) <!-- sdlc/deliveries/D-005-feat-answer-explanation/attachments/test-reports/TEST-split-com.mathquestion.ui.MainViewMixedModeUiTest.xml --> |
| 新增 | [app-g3.png](attachments/ui-compare/app-g3.png) <!-- sdlc/deliveries/D-005-feat-answer-explanation/attachments/ui-compare/app-g3.png --> |
| 新增 | [app-g7-off.png](attachments/ui-compare/app-g7-off.png) <!-- sdlc/deliveries/D-005-feat-answer-explanation/attachments/ui-compare/app-g7-off.png --> |
| 新增 | [app-g7-on.png](attachments/ui-compare/app-g7-on.png) <!-- sdlc/deliveries/D-005-feat-answer-explanation/attachments/ui-compare/app-g7-on.png --> |
| 新增 | [proto-g3.png](attachments/ui-compare/proto-g3.png) <!-- sdlc/deliveries/D-005-feat-answer-explanation/attachments/ui-compare/proto-g3.png --> |
| 新增 | [proto-g7-off.png](attachments/ui-compare/proto-g7-off.png) <!-- sdlc/deliveries/D-005-feat-answer-explanation/attachments/ui-compare/proto-g7-off.png --> |
| 新增 | [proto-g7-on.png](attachments/ui-compare/proto-g7-on.png) <!-- sdlc/deliveries/D-005-feat-answer-explanation/attachments/ui-compare/proto-g7-on.png --> |
| 新增 | [wps-sample-results.md](attachments/wps-sample-results.md) <!-- sdlc/deliveries/D-005-feat-answer-explanation/attachments/wps-sample-results.md --> |
| 新增 | [branch-base.json](branch-base.json) <!-- sdlc/deliveries/D-005-feat-answer-explanation/branch-base.json --> |
| 新增 | [code-review-report.md](code-review-report.md) <!-- sdlc/deliveries/D-005-feat-answer-explanation/code-review-report.md --> |
| 新增 | [coverage.md](coverage.md) <!-- sdlc/deliveries/D-005-feat-answer-explanation/coverage.md --> |
| 新增 | [data-testid-audit.md](data-testid-audit.md) <!-- sdlc/deliveries/D-005-feat-answer-explanation/data-testid-audit.md --> |
| 新增 | [decisions.md](decisions.md) <!-- sdlc/deliveries/D-005-feat-answer-explanation/decisions.md --> |
| 新增 | [design-digest.md](design-digest.md) <!-- sdlc/deliveries/D-005-feat-answer-explanation/design-digest.md --> |
| 新增 | [fidelity-pc-count-input.md](fidelity-pc-count-input.md) <!-- sdlc/deliveries/D-005-feat-answer-explanation/fidelity-pc-count-input.md --> |
| 新增 | [flow-diagrams.md](flow-diagrams.md) <!-- sdlc/deliveries/D-005-feat-answer-explanation/flow-diagrams.md --> |
| 新增 | [gate-events.md](gate-events.md) <!-- sdlc/deliveries/D-005-feat-answer-explanation/gate-events.md --> |
| 新增 | [gate-review-g2.html](gate/gate-review-g2.html) <!-- sdlc/deliveries/D-005-feat-answer-explanation/gate/gate-review-g2.html --> |
| 新增 | [gate-review-g2.md](gate/gate-review-g2.md) <!-- sdlc/deliveries/D-005-feat-answer-explanation/gate/gate-review-g2.md --> |
| 新增 | [gate-review-g3.html](gate/gate-review-g3.html) <!-- sdlc/deliveries/D-005-feat-answer-explanation/gate/gate-review-g3.html --> |
| 新增 | [gate-review-g3.md](gate/gate-review-g3.md) <!-- sdlc/deliveries/D-005-feat-answer-explanation/gate/gate-review-g3.md --> |
| 新增 | [gate-review-g4.html](gate/gate-review-g4.html) <!-- sdlc/deliveries/D-005-feat-answer-explanation/gate/gate-review-g4.html --> |
| 新增 | [gate-review-g4.md](gate/gate-review-g4.md) <!-- sdlc/deliveries/D-005-feat-answer-explanation/gate/gate-review-g4.md --> |
| 新增 | [gate-review-g5.html](gate/gate-review-g5.html)（未提交） <!-- sdlc/deliveries/D-005-feat-answer-explanation/gate/gate-review-g5.html --> |
| 新增 | [gate-review-g5.md](gate/gate-review-g5.md)（未提交） <!-- sdlc/deliveries/D-005-feat-answer-explanation/gate/gate-review-g5.md --> |
| 新增 | [index.html](gate/index.html)（未提交） <!-- sdlc/deliveries/D-005-feat-answer-explanation/gate/index.html --> |
| 新增 | [questions-g2.json](gate/questions-g2.json) <!-- sdlc/deliveries/D-005-feat-answer-explanation/gate/questions-g2.json --> |
| 新增 | [questions-g3.json](gate/questions-g3.json) <!-- sdlc/deliveries/D-005-feat-answer-explanation/gate/questions-g3.json --> |
| 新增 | [questions-g4.json](gate/questions-g4.json) <!-- sdlc/deliveries/D-005-feat-answer-explanation/gate/questions-g4.json --> |
| 新增 | [questions-g5.json](gate/questions-g5.json) <!-- sdlc/deliveries/D-005-feat-answer-explanation/gate/questions-g5.json --> |
| 新增 | [D-005-feat-answer-explanation-g2-r2.json](gate/receipts/D-005-feat-answer-explanation-g2-r2.json) <!-- sdlc/deliveries/D-005-feat-answer-explanation/gate/receipts/D-005-feat-answer-explanation-g2-r2.json --> |
| 新增 | [D-005-feat-answer-explanation-g2-r4.json](gate/receipts/D-005-feat-answer-explanation-g2-r4.json) <!-- sdlc/deliveries/D-005-feat-answer-explanation/gate/receipts/D-005-feat-answer-explanation-g2-r4.json --> |
| 新增 | [D-005-feat-answer-explanation-g3-r2.json](gate/receipts/D-005-feat-answer-explanation-g3-r2.json) <!-- sdlc/deliveries/D-005-feat-answer-explanation/gate/receipts/D-005-feat-answer-explanation-g3-r2.json --> |
| 新增 | [D-005-feat-answer-explanation-g4-r2.json](gate/receipts/D-005-feat-answer-explanation-g4-r2.json) <!-- sdlc/deliveries/D-005-feat-answer-explanation/gate/receipts/D-005-feat-answer-explanation-g4-r2.json --> |
| 新增 | [ops-checklist.md](ops-checklist.md)（未提交） <!-- sdlc/deliveries/D-005-feat-answer-explanation/ops-checklist.md --> |
| 新增 | [release-plan.md](release-plan.md) <!-- sdlc/deliveries/D-005-feat-answer-explanation/release-plan.md --> |
| 新增 | [scope.md](scope.md) <!-- sdlc/deliveries/D-005-feat-answer-explanation/scope.md --> |
| 新增 | [sources-audit.md](sources-audit.md) <!-- sdlc/deliveries/D-005-feat-answer-explanation/sources-audit.md --> |
| 新增 | [tasks.md](tasks.md) <!-- sdlc/deliveries/D-005-feat-answer-explanation/tasks.md --> |
| 新增 | [test-coverage-map.md](test-coverage-map.md) <!-- sdlc/deliveries/D-005-feat-answer-explanation/test-coverage-map.md --> |
| 新增 | [test-plan.md](test-plan.md) <!-- sdlc/deliveries/D-005-feat-answer-explanation/test-plan.md --> |
| 新增 | [test-report.md](test-report.md) <!-- sdlc/deliveries/D-005-feat-answer-explanation/test-report.md --> |
| 新增 | [test-run-log.jsonl](test-run-log.jsonl) <!-- sdlc/deliveries/D-005-feat-answer-explanation/test-run-log.jsonl --> |
| 新增 | [pc-count-input.proposal.html](ui/pc-count-input.proposal.html) <!-- sdlc/deliveries/D-005-feat-answer-explanation/ui/pc-count-input.proposal.html --> |
| 新增 | [validation-report-local-20261231-2315.md](validation-report-local-20261231-2315.md) <!-- sdlc/deliveries/D-005-feat-answer-explanation/validation-report-local-20261231-2315.md --> |

<!-- change-ledger:end -->
<!-- sdlc:gate-receipt gate=g2 review_id=47b3b0600243adfbd4ec5f3d94038ff3abc135b7bbb9a1a3f8a8d9d7cedf3a91 -->
### G2 Review — 2026-12-28T05:06:45.241Z
**Q1**: "规格已按你上次的选择改好：题号写成「1.」，每页都从 1 开始；详解分左右两栏；多页时全部答案在前、全部详解在后。因为题号会重复，出多页时试卷、答案表、详解三处都写明是试卷的第几页。其余内容没有变：参数页多一个「详解」勾选项；五到九年级 57 种题型每题都有依据和步骤；14 种题型没化到最简的答案改对。这次影响出题、导出、桌面界面三个功能；不勾「详解」时，除了答案写法改对，文档和现在一样。通过后进入技术设计，仍然不写程序代码。"
**A**: "通过（推荐）"
**review_id**: 47b3b0600243adfbd4ec5f3d94038ff3abc135b7bbb9a1a3f8a8d9d7cedf3a91
**reviewed_commit**: 53bc1ef32ac441e861492df7f3ad64218d0ddf1e
**Decision**: passed — 2026-12-28T05:37:55.757Z
<!-- /sdlc:gate-receipt -->
<!-- sdlc:gate-receipt gate=g2 review_id=fd296e1e71440ea50938be871d56affbc5a87fa8f8a433847de7c4fe75aaa2df -->
### G2 Review — 2026-12-29T09:25:44.571Z
**Q1**: "和你 12 月 28 日通过的那一版相比，只改了两处：一是最大题量的文档改为只用 WPS 验收，微软 Word 不验收，交付时写明没有验证；二是题目以数字开头时题号后空一格，写成「79. 3.82－2.07＝」，避免和小数连在一起。其余内容没有变：题号每页从 1 开始，详解分左右两栏，全部答案在前、全部详解在后；参数页多一个「详解」勾选项；五到九年级 57 种题型每题都有依据和步骤；14 种题型没化到最简的答案改对。这次影响出题、导出、桌面界面三个功能；不勾「详解」时，除了答案写法改对，文档和现在一样。通过后继续技术设计，仍然不写程序代码。"
**A**: "通过（推荐）"
**review_id**: fd296e1e71440ea50938be871d56affbc5a87fa8f8a433847de7c4fe75aaa2df
**reviewed_commit**: aceb5f7122bc9c0e0028dc37b6fb9883f4f2d315
**Decision**: passed — 2026-12-29T10:12:24.384Z
<!-- /sdlc:gate-receipt -->
<!-- sdlc:gate-receipt gate=g3 review_id=99479537893a10a221270f6308ce0e361edcd237a1bfa218db6a5bef8683949e -->
### G3 Review — 2026-12-30T06:52:27.520Z
**Q1**: "和你上次答复的那一版相比，只把两个功能的目录说明还原成了你批准的规格版本，写程序时再补上；任务、做法和风险都没有变。规格你已经通过，这次确认的是怎么做。做法是：出题时用同一组数字把依据和步骤写好，跟着题目走；导出时勾了「详解」才写进文档，没勾就走原来的排版。勾了「详解」时，试卷和答案表带题号，表格左右各宽约 5 毫米；某一页有题放不下，这一页才缩到 9 磅。工作分成 14 个任务：先保存改动前的题目和文档作对照，再改答案、写详解、改排版和界面，最后用真实导出的文件在 WPS 里检查。通过后开始写程序代码。"
**A**: "通过（推荐）"
**review_id**: 99479537893a10a221270f6308ce0e361edcd237a1bfa218db6a5bef8683949e
**reviewed_commit**: 203a0eda1b7d93bfa6fbb642e999df46aada0ac0
**Decision**: passed — 2026-12-30T07:10:37.474Z
<!-- /sdlc:gate-receipt -->
<!-- sdlc:gate-receipt gate=g4 review_id=d99876226a4c0a70f7edfde8df7285fc3a282d3a350959362532b4dce15cc57b -->
### G4 Review — 2026-12-31T15:42:36.661Z
**Q1**: "框架默认要验证两遍：先在本机，再到一个接近真实使用的环境（框架里叫 TF）。这个项目是装在电脑上的软件，没有第二个环境，所以第二遍没有做，账本里写的是「未放行」。需要你确认：能不能只凭本机结果加上你的审核来放行。"
**A**: "认可，只凭本机结果放行（推荐）"
**Q2**: "自动测试只能证明依据和步骤算得对，不能判断孩子看不看得懂，这一点还没有人看过。五到九年级各准备了一份样卷，每份 20 题，从第二页开始是详解，位置是 D:\\projects\\MathQuestion\\.sdlc\\worktrees\\D-005-feat-answer-explanation\\sdlc\\deliveries\\D-005-feat-answer-explanation\\attachments\\samples 。样卷是随机抽题，不一定包含每一种题型。另外，详解和你早先看过的原型有几处不同：没有「口算题详解」大标题；等式没有加粗；步骤写成「① …」，不是「第 1 步：…」；步骤括号里多是法则名称，如「有理数减法法则」，原型里多是具体解释，如「-5 的相反数是 5」；分组标题没有横线，两栏中间多一条分隔线。这些符合你批准的规格，但当时没有逐项指出，请看样卷时一起确认。"
**A**: "看过样卷，认可现在的写法（推荐）"
**Q3**: "软件的实际做法是：万一某道题的详解构造出错，就记一条日志，题目照常给出，只是这题没有详解。这个做法已经写在你批准过的算法说明里，也有测试；但接口约定文件里只写了「没有详解时返回空」，没说出错时也会这样。软件不用改，差的是一句说明。"
**A**: "保持现状，记入待办，下次改到这里时补上（推荐）"
**Q4**: "这次要做的功能都有测试。但早期整理规格时留下的 122 条原有场景，一直没有和测试逐条对应：有些其实测到了，有些没有，现在说不出准确数字。已知没测的有：苹果电脑上打开文件、非 Windows 系统的默认目录、软件启动、按回车提交、选择目录的系统窗口、成功打开试卷和文件夹。没有发现它们坏了。另外，SC-60 到 SC-67 这 8 个场景编号在界面和出题两个功能里重复，导致对账脚本漏报。"
**A**: "记入待办，以后单独梳理测试和编号（推荐）"
**Q5**: "188 条自动测试在本机全部重跑，没有失败；163 条用例编号都有通过记录。最大题量的文档能在 WPS 里打开，版面逐项测量过。已知没有验证的：微软 Word、其他电脑、界面上几处操作（按回车、选择目录的系统窗口、成功打开文件等）、代码覆盖率，以及一部分原有功能。通过后我会写发布说明，合入主线之前还会再请你确认一次。"
**A**: "通过（推荐）"
**review_id**: d99876226a4c0a70f7edfde8df7285fc3a282d3a350959362532b4dce15cc57b
**reviewed_commit**: 2e6fc5535bc687dd2200f641e013c11fb2c66270
**Decision**: passed — 2027-01-02T04:21:07.601Z
<!-- /sdlc:gate-receipt -->
<!-- sdlc:gate-receipt gate=g5 review_id=eb06a1e426cc5dc397b5cfec3bfbe4590afd99b2454250088515ad1534f9d4da -->
### G5 Review — 2027-01-02T05:10:39.818Z
**Q1**: "你已验收通过，这次决定要不要上线。你同意后，我会把改动合入主线 main 并推送，登记你同意的两条待办，归档需求条目，标记交付完成，并删除这次用的临时工作目录。这些操作要在项目主目录里做。临时工作目录里的样卷不在代码库里，删除前我会先把它们复制到主目录的 release-backup 文件夹。把你正在用的软件换成新版不在其中，由你之后按发布计划做：先关软件，备份主目录 target 里的 jar 和免安装版 dist 文件夹，再打包。顺序不能反，因为桌面快捷方式打开的就是 target 里的 jar，打包命令会先清空整个 target。免安装版 exe、dmg 和 GitHub 发布页这次不更新。已在临时副本演练：合并没有冲突，新版能打包、能打开窗口，旧版能换回，撤销后代码与合并前完全相同。仍没有验证：微软 Word、其他电脑和 WPS 版本、非 Windows 系统。"
**A**: "决定上线，合入主线（推荐）"
**review_id**: eb06a1e426cc5dc397b5cfec3bfbe4590afd99b2454250088515ad1534f9d4da
**reviewed_commit**: 5e77aaec6477de0b3ba756c89bf4baf902983895
**Decision**: passed — 2027-01-02T05:27:18.771Z
<!-- /sdlc:gate-receipt -->
