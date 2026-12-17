---
slug: fix-grade-mixed-mode
status: in_delivery
priority: P1
feature_type: cross-feature
related_features: [question-generation, paper-export, desktop-ui]
release_branch: main
created_at: 2026-12-17
updated_at: 2026-12-17
intake_skipped: false
assigned_to: null
knowledge_capture_backlog: null
origin_delivery: D-003
defect_phase: escape
impact_analysis:
  features: [question-generation, desktop-ui, paper-export]
  complexity: 小 Feature
ready_checklist:
  clear_goal: true
  business_value: true
  priority_set: true
  impact_analyzed: true
  no_conflict: true
---

# 综合模式文档命名误导 + 缺关闭开关（综合出题功能遗留缺陷）

**slug**：fix-grade-mixed-mode
**优先级**：P1
**类型**：fix（cross-feature）
**状态**：ready
**创建于**：2026-12-17
**更新于**：2026-12-17

---

## Intake 覆盖账本（五问留痕）

| 五问 | 状态 | 覆盖来源 |
|------|------|---------|
| 用户 | covered | 初始输入：教师/家长（打印试卷的使用者，发现卷子名实不符） |
| 场景 | covered | 初始输入：选"年级综合"导出后，桌面文件名为"七年级上册_口算题.docx"，实际是上下册混合题（用户截图实锤） |
| 任务 | covered | 初始输入：综合模式导出的文件名/标题/副标题应如实反映"年级综合"，且综合模式可关闭 |
| 成功判据 | covered | 方案对话：文件名/标题/副标题与"X年级综合"一致、UI 不显示误导题型名、有关闭开关恢复单学期单题型 |
| 边界 | covered | 方案对话：不改混合抽题逻辑（已验证正确）、单学期模式命名与行为不变 |

---

## Spec 交叉验证（triage）

**相关 Feature**：`question-generation`（主）、`desktop-ui`、`paper-export`

**关键 Spec 证据**：
- `behaviors/grade-mixed-quiz.gherkin` 场景 2："用户关闭「年级综合」模式切换按钮 → 界面恢复原有的单学期与单题型选择状态" — **Spec 明确要求关闭能力，实现缺失**（MainView 中"年级综合"是无状态进入按钮，无关闭控件）
- `behaviors/grade-mixed-quiz.gherkin` 场景 1：仅定义"合并上下册题型池随机抽题"，**未定义**综合模式下的文档元信息（文件名/标题/副标题）与 UI 题型标签规则 → Spec 缺口，实现取了误导性默认值（复用上册学期名 + 上册第一题型名）
- `behaviors/answer-export.gherkin`："导出目录下生成「三年级上册_口算题.docx」" — 命名规则按单学期定义，综合模式无对应规则

**判定**：bug（场景 2 属 Spec 与实现不一致）+ 功能增强（元信息规则属 Spec 未覆盖，需补 spec 再实现）

**理由**：缺陷由两处根因构成——一处 spec 已写未实现，一处 spec 缺口导致误导性实现；修复时需在 Define 阶段补齐综合模式元信息的行为规格。

**类型**：fix（cross-feature，涉及 question-generation / desktop-ui / paper-export）
**优先级**：P1（Spec 与实现不一致的 bug 默认 ≥ P1；刚交付功能的核心使用路径出错）
**粒度预判**：小 Feature（1 条 backlog，预计 3-4 文件：MainView、Exporter、DocxGenerator + 测试；无新 Domain、无架构变更）

---

## 产品意图（Product Intent）

**目标用户**：使用出题工具的教师/家长，每次综合出题导出都会遇到。

**当前情境与痛点**：
> 当 教师 处于 选"年级综合"模式出题并导出的情境 时，
> 面临 文件名/标题/副标题套用"上册学期名 + 上册第一个题型名"（如"七年级第一学期口算题·有理数加法（含负数）"）而内容实为上下册混合 的障碍，
> 导致 打印出来的卷子名实不符，直接使用会被误导；且进入综合模式后没有关闭开关，只能返回重选学期退出 。

**用户真正想完成的任务**：选综合模式出一份全年级混合卷，导出的文件名称和文档标题如实标注"X年级综合"，并能在综合与单学期模式间自由切换。

**产品承诺**：综合模式导出的文档元信息与内容一致（文件名如"七年级综合_口算题.docx"，共识来源：方案性陈述 + 未否定）；界面提供关闭综合模式的开关。

**本次不解决**：混合抽题逻辑本身（已验证正确）；单学期模式的命名与行为。

---

## 存量 Backlog 关联扫描

| 候选条目 | 关系 | 证据 | 处置 |
|----------|------|------|------|
| feat-grade-mixed-quiz | related | 本条目修的是综合出题功能交付引入的两个缺陷：综合模式元信息误导（`MainView.java:204` 用 term1 + 上册第一题型充当综合模式元信息）、gherkin 场景 2"关闭切换按钮"未实现 | 新建独立（缺陷修复不归并进已 done 功能条目） |
| feat-answer-docx | reference | 文件名前缀机制由答案导出功能引入（`Exporter.java:82-84`），本条目要调整综合模式下的前缀取值 | 仅参考，不建立依赖 |

**结论**：新建独立条目，与 feat-grade-mixed-quiz 记录 related 关系。

---

## 影响分析

**业务影响**：高 — 刚交付的功能（2026-12-17 合并）核心使用路径出错：教师打印的卷子标题与内容矛盾，是使用层面的直接误导。
**技术风险**：低 — 改动集中在元信息组装（Exporter/DocxGenerator 标题入参）与 MainView 一个开关控件，不触碰出题算法。
**依赖关系**：无外部依赖；依赖已合并的综合出题功能代码（综合模式入口）。
**粗粒度估算**：小 Feature

---

## G1 DoD 检查清单

- [x] 有清晰目标（能写出验收的方向）
- [x] 有业务价值（明确受益方和可观测改善）
- [x] 有优先级（已与 Product 对齐）
- [x] 有影响分析（依赖关系已识别）
- [x] 无 Feature 冲突（与已有 Feature 不重叠）

---

## 备注

- 缺陷实锤：2026-12-17 用户桌面截图 `七年级上册_口算题.docx` / `七年级上册_答案.docx`，解包确认标题"七年级第一学期口算题"、副标题"有理数加法（含负数）"，内容混有上下册题型（幂运算、平方差公式为下册内容）。
- 缺陷引入链：`MainView.java` 综合模式入口将 `selectedGrade = term1`、`selectedType = 上册第一题型`，随后 `Exporter` 用 grade.displayName 拼文件名前缀、`DocxGenerator` 用 grade.titleName + type.name 拼标题/副标题 → 元信息全面套用单学期值。
- 上一轮审查另发现综合题池无空池防御（`QuestionGenerator.java:60`，当前数据不会触发），未纳入本条目范围，后续视情况单独立项。

---

## Gate Reviews

### G1 Review — 2026-12-17 15:58

**Q1**: 是否批准 `fix-grade-mixed-mode` 进入 `ready` 状态？
**A**: 通过。确认修复范围含「文档命名误导」+「综合模式关闭开关」；分派：暂不分派（assigned_to: null）。

**Q2**: 优先级 P1 是否合适？
**A**: 同意 P1（刚交付功能的核心使用路径出错）。

**Decision**: passed — 2026-12-17 15:58

---

## 信源清单

<!-- sources-manifest:begin -->
### fix-grade-mixed-mode @ 2026-12-17

- specs：`sdlc/specs/features/question-generation/behaviors/grade-mixed-quiz.gherkin`（场景 2 关闭切换按钮）
- specs：`sdlc/specs/features/paper-export/behaviors/answer-export.gherkin`（文件名命名规则）
- code：`src/main/java/com/mathquestion/ui/MainView.java:204`（综合模式入口 selectedGrade/selectedType 赋值）
- code：`src/main/java/com/mathquestion/generator/Exporter.java:82-84`（文件名前缀拼装）
- code：`src/main/java/com/mathquestion/generator/DocxGenerator.java:61-62,79-80`（标题/副标题拼装）
- 实证：桌面 docx 解包（用户截图对应文件，2026-12-17）
<!-- sources-manifest:end -->
