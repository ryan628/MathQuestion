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
lifecycle: "done"
phases:
  define: done
  design: done
  implement: done
  verify: done
  deliver: done
  define_summary:
    behaviors_generated: ["BH-08","BH-09","BH-10","BH-11","BH-12","BH-13","BH-14","BH-15","BH-16","BH-01","BH-02","BH-03","BH-04","BH-05","BH-06","BH-07","BH-25","BH-26","BH-27","BH-28","BH-29","BH-30","BH-31","BH-32","BH-33","BH-34","BH-35","BH-36","BH-37","BH-38","BH-39","BH-40","BH-41","BH-42","BH-43","BH-44","BH-45","BH-46","BH-47","BH-48","BH-49","BH-50","BH-51","BH-52","BH-53","BH-54","SC-60","SC-61","SC-62","BH-17","BH-18","BH-19","BH-20","BH-21","BH-22","BH-23","BH-24","BH-55","BH-56","BH-57","BH-58","BH-59","BH-07","BH-08","BH-09","BH-10","BH-11","BH-12","BH-13","BH-14","BH-15","BH-16","BH-17","BH-18","BH-19","BH-20","BH-21","BH-01","BH-02","BH-03","BH-04","BH-05","BH-06","SC-22","BH-43","BH-44","BH-45","BH-46","BH-47","BH-21","BH-22","BH-23","BH-24","BH-25","BH-26","SC-48","SC-49","BH-27","BH-28","BH-29","BH-09","BH-10","BH-11","BH-12","BH-13","BH-14","BH-15","BH-16","BH-17","BH-18","BH-19","BH-20","BH-38","BH-39","BH-40","BH-41","BH-42","BH-30","BH-31","BH-32","BH-33","BH-34","BH-35","BH-36","BH-37","BH-01","BH-02","BH-03","BH-04","BH-05","BH-06","BH-07","BH-08"]
    behaviors_count: 133
    has_ui: false
gates:
  g1: { type: "hard", status: "passed", decided_at: "2026-12-16" }
  g2: { type: "hard", status: "passed", decided_at: "2026-12-16", pinned_commit: "c0a90705b92d1191f7e5853b7a14787478e9ad7b" }
  g3: { type: "hard", status: "passed", decided_at: "2026-12-17", pinned_commit: "31f7180dea5398e0d08e827d411ca07f90b89b2e" }
  g4: { type: "hard", status: "passed", decided_at: "2026-12-17", pinned_commit: "5e29e1dd2a90f56839942c8cab2df37e6419d227", review_doc: validation-report-df-20261217-1013.md }
  g5: { type: "soft", status: "passed", decided_at: "2026-12-17", pinned_commit: "ee4732e42945ed610f30998aac9bfdbf5b4420fa", review_doc: release-plan.md }
  storylines_touched: [specs/features/desktop-ui/storylines/desktop-paper-flow.md, specs/storylines/paper-generation-flow.md]
test_surface: none
test_surface_reason: "纯规格文档追平交付（仅编辑 sdlc/specs/** 文档），无产品源码/API/UI 运行时实现变更"
flow_diagrams_waived: true
flow_diagrams_waive_reason: "纯规格文档追平交付，无流程分支/跨服务交互"
artifacts:
  gate_events:
    path: gate-events.md
    role: 统一 gate 事件账本（正向行机械追加 + 回退向先记账；纯 append-only，行序即时间序）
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
    path: validation-report-df-20261217-1013.md
    role: 验收报告（Verify 阶段，G4 前固化）
  release_plan:
    path: release-plan.md
    role: 发布计划（Deliver 阶段，G5 前固化）
deploy_commit: "ef01c2b53940df05d0ea64323462d12e4d95b1a3"
reverted: false
implementation:
  unit_tests: { total: 8, passed: 8, failed: 0 }
  coverage: "N/A（test_surface: none；回归基线 mvn test 8/8）"
  files_changed: 27
  behaviors_covered: ["SC-60", "SC-61", "SC-62", "SC-22", "SC-48", "SC-49", "BH-03", "BH-06", "BH-10", "BH-25", "BH-26", "BH-39"]
  code_review:
    antipatterns: "10/10"
    dimensions: "8/8"
    traps: "5/5"
    critical: 0
    report_path: code-review-report.md
verification:
  cross_feature_regression:
    features_checked: 3
    cases_run: 8
    failed: 0
  traceability:
    behaviors_total: 133
    behaviors_covered: 133
    extension_tc_total: 0
    extension_tc_run: 0
    excess_code: false
    spec_sync:
      status: ok
      base_suspect: []
      base_ref: "7b0fe6b"
      enumerated:
        paths: []
        total: 0
        method: "git diff --name-only 7b0fe6b..HEAD -- src src/test（输出为空，无产品源码改动判定单元）"
      unit_total: 0
      counts:
        synced: 0
        drift: 0
        no_sync: 0
        spec_absent: 0
      closed: true
      coverage_closed: true
      uncovered_paths: []
      units: []
      shared_anchors: []
      suspects: []
      degrade_reason: null
      covered: []
      uncovered_scope: null
      suspect_evidence: []
  loop_count: 0
  loop_history: []
  flaky: []
  stages:
    - stage: 1
      env: df
      api_pass_rate: "N/A"
      ui_pass_rate: "N/A"
      cross_feature_pass: "N/A"
      regression_pass_rate: "N/A"
      released: true
      release_reason: "test_surface: none 纯规格文档交付；T1 静态一致性核验 6/6 + T2 mvn test 8/8 承担验收"
      na_reasons:
        api: "test_surface: none（无产品源码/API 运行时实现变更，项目无 tests/api 层）"
        ui: "无 UI 运行时变更（仅规格文档），Step 3.7 本地 UI 由 Human 选择跳过"
        cross_feature: "无 tests/api 业务目录；以 T2 全量 mvn test 8/8 作回归基线"
      report_paths:
        api: null
        ui: null
        cross_feature: null
      report: validation-report-df-20261217-1013.md
    - stage: 2
      env: tf
      api_pass_rate: "N/A"
      ui_pass_rate: "N/A"
      cross_feature_pass: "N/A"
      regression_pass_rate: "N/A"
      released: true
      release_reason: "无部署环境的纯规格文档交付；系统验收即 Human G4 对 validation-report 与规格差异的审查"
      na_reasons:
        api: "纯规格文档交付无部署环境与 API 运行时验证面"
        ui: "纯规格文档交付无 UI 运行时验证面"
        cross_feature: "无 tests/api 业务目录；以 T2 全量 mvn test 8/8 作回归基线"
      report_paths:
        api: null
        ui: null
        cross_feature: null
      report: validation-report-df-20261217-1013.md
checkpoint:
  current_task: "done"
  current_phase: "done"
  completed_tasks: ["T1", "T2"]
  blocked_tasks: []
  file_targets: []
  test_command: "mvn test"
  env_info: "JDK 17 + Maven; mvn test 8/8 PASS"
  last_updated: "2026-12-17 09:35"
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
- [validation-report-df-20261217-1013.md](validation-report-df-20261217-1013.md) — 验收报告（G4 审查）
- [release-plan.md](release-plan.md) — 发布计划（G5 审查）

---

<!-- change-ledger:begin -->
## 本交付变更清单

> `046321d...ee4732e` @ 2026-12-17 · 机械派生，手工编辑会被覆盖

**specs 变更**：

| 变更 | 文件 |
|------|------|
| 修改 | [_index.md](../../specs/_index.md) <!-- sdlc/specs/_index.md --> |
| 修改 | [_index.md](../../specs/architecture/_index.md) <!-- sdlc/specs/architecture/_index.md --> |
| 修改 | [system.md](../../specs/architecture/system.md) <!-- sdlc/specs/architecture/system.md --> |
| 修改 | [brief.md](../../specs/brief.md) <!-- sdlc/specs/brief.md --> |
| 修改 | [_index.md](../../specs/concepts/_index.md) <!-- sdlc/specs/concepts/_index.md --> |
| 修改 | [paper.md](../../specs/concepts/paper.md) <!-- sdlc/specs/concepts/paper.md --> |
| 修改 | [question-type.md](../../specs/concepts/question-type.md) <!-- sdlc/specs/concepts/question-type.md --> |
| 修改 | [_index.md](../../specs/features/desktop-ui/_index.md) <!-- sdlc/specs/features/desktop-ui/_index.md --> |
| 修改 | [_index.md](../../specs/features/desktop-ui/behaviors/_index.md) <!-- sdlc/specs/features/desktop-ui/behaviors/_index.md --> |
| 修改 | [generate-result-page.gherkin](../../specs/features/desktop-ui/behaviors/generate-result-page.gherkin) <!-- sdlc/specs/features/desktop-ui/behaviors/generate-result-page.gherkin --> |
| 修改 | [output-directory-preference.gherkin](../../specs/features/desktop-ui/behaviors/output-directory-preference.gherkin) <!-- sdlc/specs/features/desktop-ui/behaviors/output-directory-preference.gherkin --> |
| 修改 | [contracts.md](../../specs/features/desktop-ui/contracts.md) <!-- sdlc/specs/features/desktop-ui/contracts.md --> |
| 修改 | [desktop-paper-flow.md](../../specs/features/desktop-ui/storylines/desktop-paper-flow.md) <!-- sdlc/specs/features/desktop-ui/storylines/desktop-paper-flow.md --> |
| 修改 | [pc-result.md](../../specs/features/desktop-ui/ui/views/pc-result.md) <!-- sdlc/specs/features/desktop-ui/ui/views/pc-result.md --> |
| 修改 | [_index.md](../../specs/features/paper-export/_index.md) <!-- sdlc/specs/features/paper-export/_index.md --> |
| 修改 | [_index.md](../../specs/features/paper-export/behaviors/_index.md) <!-- sdlc/specs/features/paper-export/behaviors/_index.md --> |
| 修改 | [export-paper-docx.gherkin](../../specs/features/paper-export/behaviors/export-paper-docx.gherkin) <!-- sdlc/specs/features/paper-export/behaviors/export-paper-docx.gherkin --> |
| 修改 | [contracts.md](../../specs/features/paper-export/contracts.md) <!-- sdlc/specs/features/paper-export/contracts.md --> |
| 修改 | [_index.md](../../specs/features/question-generation/_index.md) <!-- sdlc/specs/features/question-generation/_index.md --> |
| 修改 | [algorithms.md](../../specs/features/question-generation/algorithms.md) <!-- sdlc/specs/features/question-generation/algorithms.md --> |
| 修改 | [_index.md](../../specs/features/question-generation/behaviors/_index.md) <!-- sdlc/specs/features/question-generation/behaviors/_index.md --> |
| 修改 | [generate-question-by-type.gherkin](../../specs/features/question-generation/behaviors/generate-question-by-type.gherkin) <!-- sdlc/specs/features/question-generation/behaviors/generate-question-by-type.gherkin --> |
| 修改 | [grade-term-catalog.gherkin](../../specs/features/question-generation/behaviors/grade-term-catalog.gherkin) <!-- sdlc/specs/features/question-generation/behaviors/grade-term-catalog.gherkin --> |
| 修改 | [junior-high-random-variants.gherkin](../../specs/features/question-generation/behaviors/junior-high-random-variants.gherkin) <!-- sdlc/specs/features/question-generation/behaviors/junior-high-random-variants.gherkin --> |
| 修改 | [contracts.md](../../specs/features/question-generation/contracts.md) <!-- sdlc/specs/features/question-generation/contracts.md --> |
| 修改 | [nfr-baseline.md](../../specs/nfr-baseline.md) <!-- sdlc/specs/nfr-baseline.md --> |
| 修改 | [paper-generation-flow.md](../../specs/storylines/paper-generation-flow.md) <!-- sdlc/specs/storylines/paper-generation-flow.md --> |

**本 delivery 产物**：

| 变更 | 文件 |
|------|------|
| 新增 | [attest-execution.jsonl](attest-execution.jsonl) <!-- sdlc/deliveries/D-001-fix-spec-semantic-drift/attest-execution.jsonl --> |
| 新增 | [audit-dossier.json](audit-dossier.json) <!-- sdlc/deliveries/D-001-fix-spec-semantic-drift/audit-dossier.json --> |
| 新增 | [code-review-report.md](code-review-report.md) <!-- sdlc/deliveries/D-001-fix-spec-semantic-drift/code-review-report.md --> |
| 新增 | [contracts.md](contracts.md) <!-- sdlc/deliveries/D-001-fix-spec-semantic-drift/contracts.md --> |
| 新增 | [decisions.md](decisions.md) <!-- sdlc/deliveries/D-001-fix-spec-semantic-drift/decisions.md --> |
| 新增 | [design-digest.md](design-digest.md) <!-- sdlc/deliveries/D-001-fix-spec-semantic-drift/design-digest.md --> |
| 新增 | [gate-audit-record.json](gate-audit-record.json) <!-- sdlc/deliveries/D-001-fix-spec-semantic-drift/gate-audit-record.json --> |
| 新增 | [gate-events.md](gate-events.md)（未提交） <!-- sdlc/deliveries/D-001-fix-spec-semantic-drift/gate-events.md --> |
| 新增 | [gate-review-g2.html](gate/gate-review-g2.html) <!-- sdlc/deliveries/D-001-fix-spec-semantic-drift/gate/gate-review-g2.html --> |
| 新增 | [gate-review-g2.md](gate/gate-review-g2.md) <!-- sdlc/deliveries/D-001-fix-spec-semantic-drift/gate/gate-review-g2.md --> |
| 新增 | [gate-review-g3.html](gate/gate-review-g3.html) <!-- sdlc/deliveries/D-001-fix-spec-semantic-drift/gate/gate-review-g3.html --> |
| 新增 | [gate-review-g3.md](gate/gate-review-g3.md) <!-- sdlc/deliveries/D-001-fix-spec-semantic-drift/gate/gate-review-g3.md --> |
| 新增 | [gate-review-g4.html](gate/gate-review-g4.html) <!-- sdlc/deliveries/D-001-fix-spec-semantic-drift/gate/gate-review-g4.html --> |
| 新增 | [gate-review-g4.md](gate/gate-review-g4.md) <!-- sdlc/deliveries/D-001-fix-spec-semantic-drift/gate/gate-review-g4.md --> |
| 新增 | [gate-review-g5.html](gate/gate-review-g5.html)（未提交） <!-- sdlc/deliveries/D-001-fix-spec-semantic-drift/gate/gate-review-g5.html --> |
| 新增 | [gate-review-g5.md](gate/gate-review-g5.md) <!-- sdlc/deliveries/D-001-fix-spec-semantic-drift/gate/gate-review-g5.md --> |
| 新增 | [index.html](gate/index.html) <!-- sdlc/deliveries/D-001-fix-spec-semantic-drift/gate/index.html --> |
| 新增 | [questions-g2.json](gate/questions-g2.json) <!-- sdlc/deliveries/D-001-fix-spec-semantic-drift/gate/questions-g2.json --> |
| 新增 | [questions-g3.json](gate/questions-g3.json) <!-- sdlc/deliveries/D-001-fix-spec-semantic-drift/gate/questions-g3.json --> |
| 新增 | [questions-g4.json](gate/questions-g4.json) <!-- sdlc/deliveries/D-001-fix-spec-semantic-drift/gate/questions-g4.json --> |
| 新增 | [questions-g5.json](gate/questions-g5.json) <!-- sdlc/deliveries/D-001-fix-spec-semantic-drift/gate/questions-g5.json --> |
| 新增 | [ops-checklist.md](ops-checklist.md) <!-- sdlc/deliveries/D-001-fix-spec-semantic-drift/ops-checklist.md --> |
| 新增 | [release-plan.md](release-plan.md) <!-- sdlc/deliveries/D-001-fix-spec-semantic-drift/release-plan.md --> |
| 新增 | [scope.md](scope.md) <!-- sdlc/deliveries/D-001-fix-spec-semantic-drift/scope.md --> |
| 新增 | [sources-audit.md](sources-audit.md) <!-- sdlc/deliveries/D-001-fix-spec-semantic-drift/sources-audit.md --> |
| 新增 | [t1-static-verify.js](t1-static-verify.js) <!-- sdlc/deliveries/D-001-fix-spec-semantic-drift/t1-static-verify.js --> |
| 新增 | [tasks.md](tasks.md) <!-- sdlc/deliveries/D-001-fix-spec-semantic-drift/tasks.md --> |
| 新增 | [validation-report-df-20261217-1013.md](validation-report-df-20261217-1013.md) <!-- sdlc/deliveries/D-001-fix-spec-semantic-drift/validation-report-df-20261217-1013.md --> |

<!-- change-ledger:end -->

---

<!-- Delivery：D-001-fix-spec-semantic-drift | 创建于：2026-12-16 -->

---

## Gate Reviews

### G2 Review — 2026-12-16 15:40

**Q1**: 本次规格追平更新了三个 Feature 的行为契约（question-generation 新增 SC-60~SC-62 综合练习场景、paper-export 拆分 Windows/非 Windows 默认导出目录 BH-06+SC-22、desktop-ui 补充 macOS 打开分支 SC-48 与打开异常提示 SC-49）及对应契约/索引/全局说明。更新后的行为契约是否完整、准确，可作为后续 Design / Implement 与验收基准？
**A**: 通过（推荐）—— 行为契约与已合并代码一致、覆盖 stories AC，自审收敏。

**Q2**: 逐条人审（12 条新增/修改场景，相对基准 7b0fe6b）：确认已阅读整组且无疑义？
**A**: 确认阅读整组，无疑义（human_review: confirmed=true, objections=[]）。

**review_id**: 166d1aad36486e7dbf2fb8e6e5fffadc5757eac786a2502000cee0f6ee25c462
**reviewed_commit**: c0a90705b92d1191f7e5853b7a14787478e9ad7b

**Decision**: passed — 2026-12-16 15:40

### G3 Review — 2026-12-17 09:10

**Q1**: 纯规格文档追平的 Design 方案（历史 BH 编号不重排 + 新场景续编 SC 编号；test_surface: none 以静态核对 + mvn test 回归验收；G2 冷审补充 SC-49）是否可行、可作为 Implement 蓝图？
**A**: 通过（推荐）。

**Q2**: 逐条人审（2 个任务 T1/T2 + 3 条 ADR-01/02/03，相对基准 7b0fe6b）：确认已阅读整组且无疑义？
**A**: 确认阅读整组，无疑义（human_review: confirmed=true, objections=[]）。

**review_id**: fe2d00aa7f96b0cdf0f90d8efc85c199394a520d9e15165f2d13cfbd7f3bd062
**reviewed_commit**: 31f7180dea5398e0d08e827d411ca07f90b89b2e

**Decision**: passed — 2026-12-17 09:10

### G4 Review — 2026-12-17 11:11

**Q1**: 本次纯规格文档追平交付的验证结果：T1 静态一致性核验 6 组逐文件机械断言全 PASS（含 11 个 OS 默认目录承载文档、6 个 macOS 打开分支/异常提示承载文档、16 个计数类文档逐文件断言与脚本归档）、T2 `mvn test` 8/8 PASS；无 API/UI 运行时测试面（test_surface: none），本地 UI 已由你选择跳过；无失败、无 Flaky、loop_count=0；L2 冷审 F-001 已修复并复验。是否满足 G4 放行条件？
**A**: 通过（推荐）—— 实测证据与仓库事实一致，test_surface: none 豁免理由成立，无未修复缺陷。

**review_id**: f2091bb4bf975c070f3d217735ea10ab95bb5b057116ec242f347dbf793440b7
**reviewed_commit**: 5e29e1dd2a90f56839942c8cab2df37e6419d227

**Decision**: passed — 2026-12-17 11:11

### G5 Review — 2026-12-17 13:50

**Q1**: 修订版确认（目标提交 ee4732e）：是否确认将交付分支 D-001-fix-spec-semantic-drift 以 --no-ff 合入 main 并完成交付（G5 通过 = 执行合入）？相较首次审核（13:41 已答通过，因 `g5-ddl-reconcile` 拦截后补登 `algorithms.md` DDL 信号「误报否决」留痕并重新渲染）仅新增 `ops-checklist.md` 误报否决登记与发布前条件说明，其余内容与风险不变（仅 27 个规格文档 + 交付记录，src/ 零 diff、无部署物、不需要灰度、回滚 < 10 分钟）。
**A**: 通过（推荐）—— 变更与 G4 已验收内容一致、DDL 信号已误报否决留痕、无未审变更夹带、风险低且回滚路径可执行。

**review_id**: 5f6a594d483c0249912800133b6b6825b9854f34615c65404dcedd65848df96b
**reviewed_commit**: ee4732e42945ed610f30998aac9bfdbf5b4420fa

**Decision**: passed — 2026-12-17 13:50

---

## 知识复合回馈（Deliver）

- **新需求发现**：无新增（本次为存量规格追平；resync 自动语义层仅落模板注记的缺陷已在本条目 scope 中声明不解决，若后续需要可另立 backlog）。
- **技术债务**：无新增（`g5-ddl-reconcile` 对 `algorithms.md` 的 catalog hybrid 误判已在 `ops-checklist.md` 登记「误报否决」留痕）。
- **验收差距**：无。
- **度量数据**：G1–G5 全通过，verify loop_count=0，Flaky 0，无回环。
- **本次无新增 backlog 回馈条目**；可复用经验已沉淀于 `sdlc/retrospectives/D-001-fix-spec-semantic-drift.md`。
