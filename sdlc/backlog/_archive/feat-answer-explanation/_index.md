---
slug: feat-answer-explanation
status: done
priority: P1
feature_type: cross-feature
related_features: [question-generation, paper-export, desktop-ui]
created_at: 2026-12-26
updated_at: 2027-01-02
rollback_from: feat-answer-explanation
rollback_reason: "技术设计时发现本机没有微软 Word，用户选择只用 WPS 验收，与已批准的 US-02 AC-6（Word 能打开）不一致；只退回重批需求，交付分支和已完成的规格、设计保留"
rollback_at: 2026-12-29
intake_skipped: false
lineage_kind: none
assigned_to: null
release_branch: main
knowledge_capture_backlog: null
impact_analysis:
  features: [question-generation, paper-export, desktop-ui]
  complexity: Feature
ready_checklist:
  clear_goal: true
  business_value: true
  priority_set: true
  impact_analyzed: true
  no_conflict: true
  granularity_ok: true
  related_features_locked: true
  backlog_relation_scanned: true
quality_checkpoint:
  schema_version: 2
  by_gate:
    g1:
      contract_ref: supply-g1-ready
      units:
        - unit_id: US-01
          subject_fingerprint: "sha256:5ae64d11f9ac"
          state: satisfied
          trigger_trace:
            signals: [1, 2, 3]
            decision: evaluate
            signal_trace:
              - { signal: 1, hit: true, reason: "故事和验收标准已写完" }
              - { signal: 2, hit: true, reason: "勾选状态跨年级组合多，容易有歧义" }
              - { signal: 3, hit: true, reason: "复审后补充了清除和恢复勾选的规则" }
              - { signal: 4, hit: false, reason: "歧义已由信号 2 覆盖" }
              - { signal: 5, hit: false, reason: "两轮问题不同，没有重复失败" }
              - { signal: 6, hit: false, reason: "指纹与审查时一致" }
          loop_control:
            round: 3
            consecutive_no_progress: 0
            root_cause_studied: false
          evaluation_provenance:
            reviewer_mode: fresh-subagent
            runtime: claude-code
            fallback: none
        - unit_id: US-02
          subject_fingerprint: "sha256:35a15f761caf"
          state: satisfied
          trigger_trace:
            signals: [1, 2, 3]
            decision: evaluate
            signal_trace:
              - { signal: 1, hit: true, reason: "故事和验收标准已写完" }
              - { signal: 2, hit: true, reason: "验收软件只剩 WPS，要与规格和手工用例保持一致" }
              - { signal: 3, hit: true, reason: "用户选择只用 WPS 验收，AC-6 随之修改" }
              - { signal: 4, hit: false, reason: "风险已由信号 2 覆盖" }
              - { signal: 5, hit: false, reason: "每次改动原因不同，没有重复失败" }
              - { signal: 6, hit: false, reason: "指纹与审查时一致" }
          loop_control:
            round: 5
            consecutive_no_progress: 0
            root_cause_studied: false
          evaluation_provenance:
            reviewer_mode: fresh-subagent
            runtime: claude-code
            fallback: none
        - unit_id: US-03
          subject_fingerprint: "sha256:de9ff03341dd"
          state: satisfied
          trigger_trace:
            signals: [1, 2, 4]
            decision: evaluate
            signal_trace:
              - { signal: 1, hit: true, reason: "故事和验收标准已写完" }
              - { signal: 2, hit: true, reason: "详解要与答案写法一致，依赖 US-05" }
              - { signal: 3, hit: false, reason: "第二轮后本故事内容没有改动" }
              - { signal: 4, hit: true, reason: "结构合格但现有答案可能没化到最简" }
              - { signal: 5, hit: false, reason: "求倒数的漏项已由 US-05 的审查员确认关闭" }
              - { signal: 6, hit: false, reason: "指纹与审查时一致" }
          loop_control:
            round: 2
            consecutive_no_progress: 0
            root_cause_studied: false
          evaluation_provenance:
            reviewer_mode: fresh-subagent
            runtime: claude-code
            fallback: none
        - unit_id: US-04
          subject_fingerprint: "sha256:0d0ac2f3cfe4"
          state: satisfied
          trigger_trace:
            signals: [1, 2, 3]
            decision: evaluate
            signal_trace:
              - { signal: 1, hit: true, reason: "故事和验收标准已写完" }
              - { signal: 2, hit: true, reason: "依据写到什么程度需要统一口径" }
              - { signal: 3, hit: true, reason: "复审后补充了三角函数混合运算的要求" }
              - { signal: 4, hit: false, reason: "例子已与源码取值范围核对" }
              - { signal: 5, hit: false, reason: "没有重复失败" }
              - { signal: 6, hit: false, reason: "指纹与审查时一致" }
          loop_control:
            round: 3
            consecutive_no_progress: 0
            root_cause_studied: false
          evaluation_provenance:
            reviewer_mode: fresh-subagent
            runtime: claude-code
            fallback: none
        - unit_id: US-05
          subject_fingerprint: "sha256:962368a284bc"
          state: satisfied
          trigger_trace:
            signals: [1, 2, 3, 5]
            decision: evaluate
            signal_trace:
              - { signal: 1, hit: true, reason: "故事和验收标准已写完" }
              - { signal: 2, hit: true, reason: "题型清单可能不完整，并影响 US-03 和 US-04" }
              - { signal: 3, hit: true, reason: "范围从 5 种题型扩大到 14 种" }
              - { signal: 4, hit: false, reason: "写法已逐条核对数学正确性" }
              - { signal: 5, hit: true, reason: "清单两次漏项，已改为全量扫描找齐" }
              - { signal: 6, hit: false, reason: "指纹与审查时一致" }
          loop_control:
            round: 2
            consecutive_no_progress: 0
            root_cause_studied: true
          evaluation_provenance:
            reviewer_mode: fresh-subagent
            runtime: claude-code
            fallback: none
      node_closure:
        state: satisfied
        round: 3
        subject_fingerprint: "sha256:9de2a10b3a85"
  pending:
    - id: us02-min-font-size
      raised_at_gate: g1
      owner: design
      unit_id: US-02
      pointer: sdlc/backlog/feat-answer-explanation/stories.md
      action: revise
      blocking: false
      settlements: {}
---

# 答案增加详解选项（详细步骤 + 所用定理或公式）

**slug**：feat-answer-explanation
**优先级**：P1（2026-12-26 确认）
**类型**：新功能，跨三个 Feature（cross-feature）
**状态**：done（2026-12-29 重新批准后继续原交付，2027-01-02 合入主线）
**创建于**：2026-12-26
**更新于**：2027-01-02

---

## Intake 覆盖账本（五问留痕）

| 五问 | 状态 | 覆盖来源 |
|------|------|---------|
| 用户 | covered | 第 1 轮回答：不会做题的小朋友 |
| 场景 | covered | 第 1 轮回答：自学时使用 |
| 任务 | covered | 初始输入：答案增加详细步骤和使用定理或公式选项 |
| 成功判据 | covered | 第 2 轮回答：先写用到的公式或定理，再逐步写算式，每步注明依据 |
| 边界 | covered | 第 1 轮回答：从小学五年级开始有详解；补充确认：只放答案文档 |

---

## 产品意图（Product Intent）

**目标用户**：五年级及以上、遇到不会做的题需要自学的孩子。

**当前情境与痛点**：
> 当 孩子 处于 自学、对照答案 的情境时，
> 面临 答案文档只有完整等式，没有过程和依据 的障碍，
> 导致 只知道结果，不知道这一步为什么这样算。

**用户真正想完成的任务**：对着答案自己看懂每道题怎么做、用了什么公式或定理。

**产品承诺**：选择详解后，五年级到九年级的每道题在答案文档中先列出所用公式或定理，再逐步写出算式，每步注明依据。

示例（`3x＋5＝20`）：
- 所用依据：等式的性质
- 两边同时减 5，得 `3x＝15`
- 两边同时除以 3，得 `x＝5`

**本次不解决**：
- 一年级到四年级的详解
- 软件内预览弹窗显示详解（仍只显示完整等式）

---

## 存量 Backlog 关联扫描

| 候选条目 | 关系 | 证据 | 处置 |
|----------|------|------|------|
| feat-answer-docx | related | 已完成的「同时导出答案」功能，本条目在其产出的答案文档里增加详解；原条目不含步骤和公式 | 新建独立，不归并进已完成条目 |
| feat-grade-mixed-quiz | reference | 年级综合模式也会导出答案文档，五年级及以上的综合卷同样涉及详解 | 仅参考，不建立依赖 |

**结论**：新建独立条目，与 feat-answer-docx 为 related 关系。

---

## 影响分析

**业务影响**：高 — 自学的孩子目前只能看到完整等式，看不到过程；本条目覆盖五到九年级全部 57 种题型（五年级 13、六年级 11、七年级 13、八年级 12、九年级 8）。
**技术风险**：中 — 57 种题型都要各自产出步骤和依据，内容量大，且步骤结果必须与随机生成的答案一致；现在题目只有算式和答案两个字段，没有步骤信息。
**影响范围**：
- 题目生成（question-generation）：为五到九年级题型产出所用依据和逐步算式；修正 14 种题型的答案写法（含三年级 4 种）
- 试卷导出（paper-export）：答案文档在答案表后增加详解部分；勾选详解时试卷和答案增加题号
- 桌面界面（desktop-ui）：参数输入页增加「详解」勾选项

**依赖关系**：无未完成的前置条目，无外部服务依赖；基于已上线的「同时导出答案」和「年级综合」功能。当前没有进行中的交付，无范围冲突。
**粗粒度估算**：Feature（多条故事、跨三个 Feature）

---

## Spec 交叉验证（Triage）

**相关 Feature**：question-generation、paper-export、desktop-ui

**关键 Spec 证据**：
- `answer-export.gherkin` SC-23、SC-24：勾选「同时导出答案」才生成答案文档，规格中没有详解
- `paper-export/contracts.md`：答案卷使用完整等式，4 列表格、单元格不换行，放不下多行步骤
- `question-generation/contracts.md`：题目只有算式和答案两个字段

- `question-generation/algorithms.md`：分数除法应约成最简、能整除时写整数；源码 `QuestionGenerator.java:1227` 会输出 `1/1`，与规格不符

**判定**：以功能增强为主（详解是规格未覆盖的新能力），附带修正 14 种题型的旧答案写法（US-05）

**需要同步修改的现有规格**：`question-generation/algorithms.md` 第 42 行写明同分母分数加法的答案为「和/分母」，不约分；按 US-05 改为约成最简分数，在 Define 阶段更新

**发现的规格缺口（既有）**：`pc-count-input.md` 没有记录已上线的「同时导出答案」勾选框（源码 `MainView.java:405` 有）。本条目会改同一处界面，Define 阶段一并补上。

---

## Triage 确认记录（2026-12-26）

| 问题 | 用户选择 |
|------|---------|
| 详解怎么排 | 先答案后详解：保留 4 列答案表，后面另起一页按题号逐题写详解 |
| 与「同时导出答案」的关系 | 勾了答案才能勾详解，默认不勾；不勾时答案文档和现在一样 |
| 一到四年级怎么显示 | 显示但不能勾，写明「五年级起支持」 |
| 优先级和范围 | P1，57 种题型一条整体做 |
| 写法不规范的旧答案 | 共 14 种题型，并入本条目一起修：未约分或未化简 8 种（三年级同分母分数加、减，五年级分数加减混合，六年级分数除法、求倒数、化简比，七年级合并同类项，八年级二次根式乘除），小数末尾多 0 的 6 种 |
| 题号 | 勾选「详解」时试卷和答案表都加题号，每行 4 题、100 题一页的版式不变；写成「1.」，每页都从 1 开始（2026-12-28 确认） |
| 是否记住「详解」勾选 | 软件不关闭就记住，与「同时导出答案」一致 |
| 用什么软件验收文档 | 只用 WPS；不取消对微软 Word 的支持，但本次不验收，交付时写明没有验证（2026-12-29 确认） |

---

## 备注

- 需求来源：用户自己想到的新功能（非使用者反馈，非返工）。
- 负责人：暂不分派。
- 「详解」默认不勾选，不勾选时答案文档与现在一致（2026-12-26 用户确认）。
- 留给设计阶段：为放下题号缩小字号时，最小能到多少（US-02 AC-7）。现有字号为 9.5pt（80 题及以上）和 11pt；题号每页重新编后最多 3 位（每页最多 200 题），需要缩小多少未用 Word 实际验证。
- 产品意图中的 `3x＋5＝20` 只示范详解写法；现有题型不会出这道题，实际的两步方程形如 `3x－5＝10`（七年级下册）。

---

## G1 DoD 检查清单

- [x] 有清晰目标：5 条故事，每条都有可验收的 AC
- [x] 有业务价值：自学的孩子能看懂过程，答案写法也更规范
- [x] 有优先级：P1，用户确认
- [x] 有影响分析：涉及三个 Feature，无未完成的前置依赖
- [x] 无 Feature 冲突：当前没有进行中的交付
- [x] 粒度合理：用户确认 57 种题型一条整体做
- [x] related_features 已锁定：3 个，cross-feature
- [x] 存量 Backlog 关联扫描已做

---

## Gate Reviews

### G1 Review — 2026-12-26 14:30

**审查结论**：5 条故事均经独立审查，没有必须改的遗留问题；1 条建议（最小字号）留给设计阶段。

**Q1**: 旧答案除已同意的 5 类外，求倒数、小数末尾的 0、三年级分数加减要不要一起修？
**A**: 甲乙丙都修（AI 推荐只修前两项，用户选择三项都修）

**Q2**: 是否批准「答案增加详解」这条需求开工？范围：五到九年级 57 种题型都有详解；先答案表后逐题讲解；修正 14 种题型的旧答案写法。
**A**: 批准

**Decision**: passed — 2026-12-26 19:47

### G1 Review — 2026-12-28 11:51

**审查结论**：只改 US-02 AC-2；独立复核没有必须改的问题，其余 4 条故事内容未变。

**Q1**: 你选了题号每页重新编，但已批准的 US-02 第 2 条写着「题号在整份文档内不重复」，按哪个来？
**A**: 每页重新编，改需求

**Q2**: 是否批准改后的需求？题号每页都从 1 开始；出多页时，试卷、答案表、详解三处都写明是第几页（页码这句由 AI 补充，因为题号会重复）。
**A**: 批准

**Decision**: passed — 2026-12-28 11:51

### G1 Review — 2026-12-29 14:00

**审查结论**：只改 US-02 AC-6；独立复核没有必须改的问题，其余 4 条故事内容未变。复核提醒：产品简介和兼容性基线仍写 WPS 与微软 Word 都能打开，本次是不验收微软 Word，不是取消支持。

**Q1**: 这台电脑只有 WPS，没有微软 Word，「能在 Word 中打开」怎么验收？
**A**: 只用 WPS 验收（AI 推荐由用户用微软 Word 打开看一次，用户选择只用 WPS）

**Q2**: 是否批准改后的需求？最大题量的文档能正常生成且 WPS 能打开；微软 Word 不在本次验收范围，交付时写明没有验证。
**A**: 批准

**Decision**: passed — 2026-12-29 14:00

---

## 信源清单

<!-- sources-manifest:begin -->
### feat-answer-explanation @ 2026-12-26

- 对话：2026-12-26 收集阶段问答
- specs：`sdlc/specs/features/paper-export/behaviors/answer-export.gherkin#SC-23`（同时导出答案）
- specs：`sdlc/specs/features/paper-export/contracts.md`（答案卷使用完整等式）
- specs：`sdlc/specs/features/question-generation/contracts.md#公共数据结构`（Question 字段、各学期题型数量）
- specs：`sdlc/specs/features/desktop-ui/ui/views/pc-count-input.md`（参数输入页现有控件）
- specs：`sdlc/specs/storylines/paper-generation-flow.md`（出卷主线）
- code：`src/main/java/com/mathquestion/generator/DocxGenerator.java:275`（文档中没有题号）
- code：`src/main/java/com/mathquestion/ui/MainView.java:405`（「同时导出答案」勾选框）
<!-- sources-manifest:end -->
