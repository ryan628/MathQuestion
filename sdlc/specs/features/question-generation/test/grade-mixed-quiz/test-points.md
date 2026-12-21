---
test_id_version: v2
derived_from_gherkin_hash: b7d1c63f7fb94d4ddc8fbeed5f0159bf81113df720c1270b21ab027f3acda66a
---

# 测试点清单

Feature：question-generation（口算题生成）/ 分片：grade-mixed-quiz（年级综合出题）
生成时间：2026-12-18

> 编号格式 `TP-{FORM}-{FOCUS}-xxx`（FORM ∈ {api, ui}，FOCUS 闭集见 `knowledge/test/test-id-taxonomy.md`）。
>
> `covers (SC)` 列反指 `behaviors/grade-mixed-quiz.gherkin` 的 SC-NN；Extension TP 段填 `(EXT)`。不使用 `us:` / `US` 列。
>
> 本分片范围：SC-63（既有综合出题行为，本次交付不改动，作为对照基线）与 SC-64（关闭综合模式后恢复单学期单题型出题）。

## 知识来源

> **知识来源**
> - `sdlc/specs/features/question-generation/contracts.md` → 进程内 API 契约（`generateBatch`、`QuestionGenerator(long seed)`、`Question`、`getByGrade`）；契约未列 `generateGradeMixedBatch`（见 decisions「覆盖豁免」：存量缺口）
> - `sdlc/specs/features/desktop-ui/ui/views/pc-count-input.md` → 「关闭年级综合」按钮的显示条件 / 动作 / 页面标签规则
> - `sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin#SC-51/SC-53/SC-54` → 与 SC-64 同源的界面行为（仅作理解，不属本分片）
> - `[知识库无对应记录，依赖需求文档]`：项目无独立领域知识库目录；业务轴（多端 / 数据查询 / 权限 / 多租户 / 异步）均不触发，见 review-report

## 信源清单

<!-- sources-manifest:begin -->
### fix-grade-mixed-mode @ 2026-12-18

- specs：`sdlc/specs/features/question-generation/behaviors/grade-mixed-quiz.gherkin#SC-63`、`#SC-64`（主输入）
- specs：`sdlc/specs/features/question-generation/contracts.md#数据传递契约`、`#公共数据结构`、`#错误码`
- specs：`sdlc/specs/features/question-generation/_index.md#Spec Coverage`、`#不变量`（INV-001 题面无 `^`）
- specs：`sdlc/specs/features/question-generation/ui/views/_index.md`（本 Feature 无独立页面）
- specs：`sdlc/specs/features/desktop-ui/ui/views/pc-count-input.md#功能点`、`#操作`、`#操作语义`
- specs：`sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin#SC-50`、`#SC-51`、`#SC-53`、`#SC-54`、`#SC-56`
- deliveries：`decisions.md#ADR-03`、`#ADR-04`、`#覆盖豁免`；`tasks.md#mainview-close-switch`
- code（仅指向既有单测位置，不取其业务逻辑）：`src/test/java/com/mathquestion/generator/QuestionGeneratorTest.java:135-148`
- knowledge：`knowledge/test/test-id-taxonomy.md`、`test-coverage-rules.md`、`business-coverage-rules.md`、`knowledge-usage.md`
<!-- sources-manifest:end -->

## 测试点总览

| TP-ID | covers (SC) | 验证条件摘要 | 期望结果摘要 | form | 来源 |
|-------|-------------|------------|------------|------|------|
| TP-API-FUNCTIONAL-001 | SC-63 | 以三年级、60 题调用年级综合批量出题 | 返回 60 道题，每题算式与答案非空，不含 `^` | api | gherkin SC-63；contracts.md `Question`；INV-001 |
| TP-API-FUNCTIONAL-002 | SC-63 | 年级综合出题的题型池 = 该年级上册 ∪ 下册全部题型 | `[待Human确认]` 题面如何反推所属题型 | api | gherkin SC-63 Then#1/#2 |
| TP-API-BOUNDARY-001 | SC-63 | 年级综合批量出题传入非法年级 0 与 10 | 抛 `IllegalArgumentException` `[AI推断-待确认]` | api | 既有单测线索（非 spec）；GAP-003 |
| TP-API-FUNCTIONAL-003 | SC-64 | 对所选单学期单题型调用批量出题（综合模式关闭后的出题路径） | 返回指定条数，算式与答案非空；同种子两次结果逐题一致 | api | gherkin SC-64 Then#2；contracts.md `generateBatch`、构造器行 |
| TP-UI-FUNCTIONAL-001 | SC-63 | 首页点「三年级」的「年级综合」，输入 60 题并确定 | 进入综合输入页，标签「三年级综合」；生成成功进结果页 | ui | gherkin SC-63；pc-count-input.md 功能点 1、7 |
| TP-UI-FUNCTIONAL-002 | SC-64 | 综合模式输入页点「关闭年级综合」 | 返回首页，综合模式关闭，不保留进入前的学期/题型 | ui | gherkin SC-64；pc-count-input.md 功能点 2、操作表；ADR-03 |
| TP-UI-FUNCTIONAL-003 | SC-64 | 关闭后重选「三年级上册」+「整十整百数乘一位数」进输入页并生成 | 标签「三年级第一学期」+ 题型名；无「关闭年级综合」按钮；生成成功 | ui | gherkin SC-64 Then#1/#2；pc-count-input.md 操作表显示条件 |
| TP-UI-FUNCTIONAL-004 | SC-64 | 抽检关闭综合后导出的试卷题面 | 题面均为整十整百数乘一位数形态 `[AI推断-待确认]` | ui | gherkin SC-64 Then#2；REVIEW-SUPPLEMENT-MATRIX-GAP |

---

## SC-63：启用「年级综合」模式生成全年级综合题目

### TP-API-FUNCTIONAL-001 年级综合批量出题数量与题目有效性

> covers (SC): SC-63

- **验证条件**：对「三年级」以 60 为题量调用年级综合批量出题（入参为年级数字 3 与数量 60）
- **期望结果**：
  - 返回列表长度 = 60
  - 每道题 `expression` 非空（去空白后长度 > 0），`answer` 非空
  - 每道题 `expression` 与 `answer` 均不含字符 `^`（INV-001：使用规范上标字符）
- **form**：api（focus = functional）
- **来源**：gherkin SC-63 Then#2、#3；contracts.md「公共数据结构 · Question」；question-generation/_index.md INV-001。「合法算式」的更细判据（运算结果正确性）spec 未规定，不在此断言

### TP-API-FUNCTIONAL-002 年级综合题型池为上下册合并

> covers (SC): SC-63

- **验证条件**：对「三年级」以足量题数调用年级综合批量出题，观察题目是否同时来自「三年级上册」与「三年级下册」的题型
- **期望结果**：`[待Human确认]`——gherkin SC-63 Then#1 写「合并上下册全部题型池」，但 spec 未给出「题面 → 所属题型」的可观察映射（`Question` 只有 expression / answer），无法在不读实现的前提下写出确定性断言。见 review-report GAP-001
- **form**：api（focus = functional）
- **来源**：gherkin SC-63 Then#1、Then#2；contracts.md 未列 `generateGradeMixedBatch`（decisions「覆盖豁免」承认的存量缺口）

### TP-API-BOUNDARY-001 年级综合批量出题的非法年级入参

> covers (SC): SC-63

- **验证条件**：年级综合批量出题传入年级数字 0 与 10（合法范围 1~9）
- **期望结果**：抛出 `IllegalArgumentException` `[AI推断-待确认]`——该行为仅见于既有单测（`QuestionGeneratorTest.java:146-147`），contracts.md 未列该方法、未声明入参校验，见 review-report GAP-003
- **form**：api（focus = boundary）
- **来源**：contracts.md「错误码」声明「非法入参行为见 behaviors 边界 Scenario」，但 SC-63 无边界 Scenario；既有单测仅作线索，非 spec 信源

---

## SC-64：关闭「年级综合」模式恢复单学期单题型出题

### TP-API-FUNCTIONAL-003 单学期单题型批量出题（关闭综合后的出题路径）

> covers (SC): SC-64

- **验证条件**：取「三年级上册」下名为「整十整百数乘一位数」的题型，以 20 为题量调用按题型批量出题；同一随机种子构造两个生成器各调用一次
- **期望结果**：
  - 返回列表长度 = 20，每题 `expression`、`answer` 非空
  - 同种子两次结果逐题 `getFullEquation()` 相等（contracts.md：相同 seed 的两次批量生成结果逐题一致）
  - 「题目仅来自所选题型、不混入综合池其他题型」`[待Human确认]`：spec 未给出题面到题型的可观察判据，见 review-report GAP-002
- **form**：api（focus = functional）
- **来源**：gherkin SC-64 Then#2；contracts.md `generateBatch`、`QuestionGenerator(long seed)`、`QuestionType.getByGrade`

---

## SC-63（界面）与 SC-64（界面）

### TP-UI-FUNCTIONAL-001 首页进入年级综合并生成

> covers (SC): SC-63

- **验证条件**：用户在首页点击「三年级」的「年级综合」按钮，进入参数输入页后输入题量 60、页数 1，点「确 定」
- **期望结果**：
  - 进入综合模式参数输入页，左侧年级标签显示「三年级综合」，不显示题型标签（pc-count-input.md 功能点 1）
  - 汇总提示显示「共计 60 道题」
  - 点「确 定」后无 Alert，进入生成结果页
- **form**：ui（focus = functional）
- **来源**：gherkin SC-63 Given/When；pc-count-input.md 功能点 1、5、7；desktop-ui SC-50/SC-51

### TP-UI-FUNCTIONAL-002 点「关闭年级综合」回首页

> covers (SC): SC-64

- **验证条件**：用户处于综合模式输入页（如「七年级综合」），点击「关闭年级综合」按钮
- **期望结果**：
  - 返回首页（学期选择页）
  - 综合模式已关闭：再从首页点任一学期进入题型页、选题型后进入输入页，左侧显示所选学期名与所选题型名，且无「关闭年级综合」按钮
  - 不保留进入综合前的学期/题型（ADR-03：关闭 = `gradeMixedMode=false` + 回首页，入口按钮重置选择）
- **form**：ui（focus = functional）
- **来源**：gherkin SC-64 When、Then#1；pc-count-input.md 功能点 2、操作表「关闭年级综合」行；ADR-03

### TP-UI-FUNCTIONAL-003 关闭后重选单学期单题型并生成

> covers (SC): SC-64

- **验证条件**：完成 TP-UI-FUNCTIONAL-002 后，用户重新选择「三年级上册」与题型「整十整百数乘一位数」，进入输入页，输入题量与页数并确定
- **期望结果**：
  - 输入页年级标签显示「三年级第一学期」，题型标签显示「整十整百数乘一位数」
  - 页面不出现「关闭年级综合」按钮（该按钮仅 `gradeMixedMode=true` 显示）
  - 点「确 定」后无 Alert，进入生成结果页
- **form**：ui（focus = functional）
- **来源**：gherkin SC-64 Then#1、Then#2；desktop-ui SC-54；pc-count-input.md 操作表「显示条件」列

### TP-UI-FUNCTIONAL-004 关闭后导出题面只来自所选题型（REVIEW-SUPPLEMENT-MATRIX-GAP）

> covers (SC): SC-64

- **验证条件**：在 TP-UI-FUNCTIONAL-003 生成成功后，打开导出的试卷文档，抽检题面
- **期望结果**：抽检的每道题题面均呈现「整十整百数乘一位数」的形态（整十/整百数乘一位数，如 `30×4＝`），不出现分数、小数、代数式或其他题型形态；`[AI推断-待确认]`——形态判据仅来自题型名称语义，spec 未给出该题型的题面规则，见 review-report GAP-002
- **form**：ui（focus = functional）
- **来源**：gherkin SC-64 Then#2「题目仅来自所选学期的所选题型」；2T2 视角 B 补充（Then#2 在 UI 侧原无承接）

---

## Extension TP（gherkin 外补强）

> 测试设计阶段发现 gherkin 未覆盖的补强条款。本分片暂无 Extension TP：校验钩子 `validate-test-id.js` 不允许 test-points.md 使用 `(EXT)`，且 TP-API-BOUNDARY-001 属于 SC-63 所调用方法的入参边界，故挂在 SC-63 下（见上）。

（无）

---

## 覆盖率自检（focus × form 单张矩阵）

| focus \ form | api | ui |
|--------------|-----|-----|
| functional | TP-API-FUNCTIONAL-001, 002, 003 | TP-UI-FUNCTIONAL-001, 002, 003, 004 |
| boundary | TP-API-BOUNDARY-001 | N/A(见下) |
| security | N/A(见下) | N/A(见下) |
| idempotent | N/A(见下) | N/A(见下) |
| exception | N/A(见下) | N/A(见下) |
| performance | N/A(见下) | N/A(见下) |

### gap 检查说明（0 格依据）

- `boundary / ui`：SC-63、SC-64 在界面层没有可变输入——SC-63 题量 60 为固定示例值，题量 1~200 / 页数 1~50 的边界校验属参数输入页另一组行为（pc-count-input.md 功能点 7，不在本分片 gherkin），SC-64 的操作是点击开关，无输入域。
- `security / api`、`security / ui`：单机桌面应用、进程内调用，pc-count-input.md「权限」为 public，无角色/租户体系；`isMultiTenant` 业务轴不触发（单机无租户）。
- `idempotent / api`：年级综合批量出题每次调用都独立随机抽题、无持久化或计数副作用，「重复调用不叠加」无可断言对象；同种子结果一致性已在 TP-API-FUNCTIONAL-003 按 functional 覆盖，不重复归 idempotent。
- `idempotent / ui`：「关闭年级综合」按钮仅在综合模式显示（pc-count-input.md 操作表显示条件），关闭后按钮消失，同一状态下无法再次点击；「再进入再关闭」的状态残留检查已含在 TP-UI-FUNCTIONAL-002、003。
- `exception / api`：进程内纯计算，contracts.md「外部服务依赖」为无、「错误码」声明不抛业务异常；非法入参归 boundary（见 Extension TP）。
- `exception / ui`：pc-count-input.md 操作语义表对「关闭年级综合」未定义失败反馈、无确认弹窗，生成失败的 Alert 属「确 定」按钮另一组行为，不属 SC-63/SC-64 断言范围。
- `performance / api`、`performance / ui`：gherkin 与 decisions.md 均未提性能要求（taxonomy「performance 短期不强制」）。

---

## 兼容说明

- frontmatter `derived_from_gherkin_hash` 锁定 `behaviors/grade-mixed-quiz.gherkin` 当前内容的 sha256；gherkin 变更后须重算。
