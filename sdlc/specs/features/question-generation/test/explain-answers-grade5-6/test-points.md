---
test_id_version: v2
derived_from_gherkin_hash: e3fda53323d95891dfbc9ac086c91f612ca938a7d9bf127356e980a8f7871315
---

# 测试点清单

Feature：question-generation（口算题生成）/ 分片：explain-answers-grade5-6（五六年级题目的详解）
生成时间：2026-12-29

> 编号格式 `TP-{FORM}-{FOCUS}-xxx`（FORM ∈ {api, ui}，FOCUS 闭集见 `knowledge/test/test-id-taxonomy.md`）。
>
> `covers (SC)` 列反指 `behaviors/explain-answers-grade5-6.gherkin` 的 SC-NN。不使用 `us:` / `US` 列。
>
> 本分片范围：SC-65 ~ SC-70。form=api 指进程内公开方法调用（JUnit 5），不是 HTTP。

## 知识来源

> **知识来源**
> - `sdlc/specs/features/question-generation/algorithms.md` → ALG-003（答案写法）、ALG-004（详解的通用规则、两个数相加、五六年级表）
> - `sdlc/specs/features/question-generation/contracts.md` → `generateBatch`、`QuestionGenerator(long seed)`、`Question.getExplanation()`、`Explanation(bases, steps)`、`Explanation.Step(text, basis)`
> - `[知识库无对应记录，依赖需求文档]`：项目无独立领域知识库目录；五条业务轴均不触发，见 review-report

## 信源清单

<!-- sources-manifest:begin -->
### feat-answer-explanation @ 2026-12-29

- specs：`sdlc/specs/features/question-generation/behaviors/explain-answers-grade5-6.gherkin#SC-65`（SC-65 ~ SC-70，主输入）
- specs：`sdlc/specs/features/question-generation/algorithms.md#ALG-003`、`sdlc/specs/features/question-generation/algorithms.md#ALG-004`
- specs：`sdlc/specs/features/question-generation/contracts.md#详解`、`sdlc/specs/features/question-generation/contracts.md#数据传递契约`、`sdlc/specs/features/question-generation/contracts.md#答案写法约定`
- specs：`sdlc/specs/features/question-generation/ui/views/_index.md`（本 Feature 无独立页面）
- deliveries：本交付 `decisions.md#ADR-01`、`tasks.md#explain-grade5-6`
- code（只核对示例题在出题范围内、会出现哪些算式形式，不取答案和详解）：`src/main/java/com/mathquestion/generator/QuestionGenerator.java:1019`（1019 ~ 1324）
- knowledge：`knowledge/test/test-id-taxonomy.md`、`knowledge/test/test-coverage-rules.md`、`knowledge/test/business-coverage-rules.md`
<!-- sources-manifest:end -->

## 测试点总览

| TP-ID | covers (SC) | 验证条件摘要 | 期望结果摘要 | form | 来源 |
|-------|-------------|------------|------------|------|------|
| TP-API-FUNCTIONAL-001 | SC-65 | 24 种题型各随机 5000 道取详解 | 每道都有依据和步骤，没有空白项 | api | SC-65 |
| TP-API-FUNCTIONAL-002 | SC-66 | 题目 `0.3×0.4＝` 的详解 | 依据和两步文字与规格一致 | api | SC-66；ALG-004 |
| TP-API-FUNCTIONAL-003 | SC-66 | 随机题的步骤是否从本题出发、步步相接 | 出现本题原式，后一步接着前一步的结果写 | api | SC-66；ALG-004 |
| TP-API-FUNCTIONAL-004 | SC-67 | 随机题最后一步与答案对照，并独立重算原题 | 写法逐字相同，数值也正确 | api | SC-67；ALG-004 规则 3 |
| TP-API-FUNCTIONAL-005 | SC-67 | 题目 `1/6＋1/3＝` 的详解 | 三步，最后得 `1/2` | api | SC-67；ALG-004 |
| TP-API-FUNCTIONAL-006 | SC-68 | 20 种题型的固定题目 | 依据和步骤与 ALG-004 表一致 | api | SC-68；ALG-004 |
| TP-API-FUNCTIONAL-007 | SC-68 | 24 种题型随机题的依据列表 | 依据列表正好是各步用到的依据；综合练习按抽到的题型取 | api | SC-68；ALG-004 规则 2、6 |
| TP-API-FUNCTIONAL-008 | SC-69 | 题目 `x＋5＝20, x＝` 的详解 | 依据 `等式的性质`，步骤 `两边同时减 5，得 x＝15` | api | SC-69 |
| TP-API-FUNCTIONAL-009 | SC-69 | 随机方程题，加法和乘法两种形式 | 两边同时减或除以的数取自本题，解代入原方程成立 | api | SC-69；ALG-004 |
| TP-API-BOUNDARY-001 | SC-70 | 五道特殊数字题的详解 | 结果依次为 -3、0、6、4、3，依据正确 | api | SC-70 |
| TP-API-BOUNDARY-002 | SC-70 | 用独立计算器核对随机题的每一步 | 等式两边相等，结论正确 | api | SC-70；ALG-004 边界 |
| TP-API-BOUNDARY-003 | SC-70 | 化简步和去 0 步该有才有 | 需要时有且只有一步，不需要时没有 | api | ALG-004 规则 4、5；REVIEW-SUPPLEMENT-MATRIX-GAP |
| TP-API-IDEMPOTENT-001 | SC-65 | 同一随机种子出两次题 | 题目和详解逐题相同 | api | contracts.md 构造器行；REVIEW-SUPPLEMENT-MATRIX-GAP |

---

## SC-65：全部题型的每道题都有详解

### TP-API-FUNCTIONAL-001 每道题都有依据和步骤

> covers (SC): SC-65

- **验证条件**：五、六年级四个学期共 24 种题型，每种批量生成 5000 道题
- **期望结果**：
  - 题型数正好 24，每种返回 5000 道
  - 每道题 `getExplanation()` 不为 null，`bases` 至少 1 条，`steps` 至少 1 步
  - 每条依据、每步的 `text` 和 `basis` 去掉空白后长度都大于 0
- **form**：api（focus = functional）
- **来源**：SC-65 Then#1、Then#2；contracts.md「详解」

### TP-API-IDEMPOTENT-001 同一种子的详解可重复（REVIEW-SUPPLEMENT-MATRIX-GAP）

> covers (SC): SC-65

- **验证条件**：用同一种子建两个生成器，按相同顺序为 24 种题型出题；再对同一道题连续两次取详解
- **期望结果**：两次的算式、答案、依据列表、步骤列表逐题相同；连续两次取得的详解内容相同
- **form**：api（focus = idempotent）
- **来源**：contracts.md「相同 seed 的两次批量生成结果逐题一致」；ALG-004 规则 1（详解不再取随机数）

---

## SC-66：先列依据，再逐步写算式

### TP-API-FUNCTIONAL-002 `0.3×0.4＝` 的详解

> covers (SC): SC-66

- **验证条件**：取得题目 `0.3×0.4＝` 的详解
- **期望结果**：
  - 依据只有一条，短名为 `小数乘法的计算法则`
  - 步骤依次为 `先按整数乘，3×4＝12`、`因数共有 2 位小数，得 0.3×0.4＝0.12`
  - 两步的依据都是 `小数乘法的计算法则`
- **form**：api（focus = functional）
- **来源**：SC-66 全部 Then；ALG-004「小数乘整数与小数口算」

### TP-API-FUNCTIONAL-003 步骤从本题出发并步步相接

> covers (SC): SC-66

- **验证条件**：24 种题型的随机题，对照本题算式检查步骤文字
- **期望结果**：
  - 直接写算式的题型，第一步「＝」左边与本题算式逐字相同；小学总复习里先算一部分的两种形式，本题算式出现在后面的指定步骤
  - 用文字引出算式的题型，写着「得」或「所以」的那一步里有本题原式；百分数化小数写 `10%＝`，方程和解比例不写原式，改为核对步骤里的数由本题算出
  - 连续的等式步骤，后一步左边与前一步右边逐字相同；小学总复习先算一部分的步骤，核对算出的结果被后面的步骤用上
- **form**：api（focus = functional）
- **来源**：SC-66 Then#3「不是通用例子」；ALG-004 各题型步骤

---

## SC-67：最后一步与答案写法相同

### TP-API-FUNCTIONAL-004 最后一步与答案对照

> covers (SC): SC-67

- **验证条件**：24 种题型的随机题，取最后一步最后一个「＝」后面的文字；另用独立计算器按题面重算
- **期望结果**：
  - 取出的文字与 `getAnswer()` 逐字相同
  - 该结果的数值与独立重算的结果相等
- **form**：api（focus = functional）
- **来源**：SC-67 Then#1；ALG-004 规则 3；contracts.md「答案写法约定」

### TP-API-FUNCTIONAL-005 `1/6＋1/3＝` 的详解

> covers (SC): SC-67

- **验证条件**：取得题目 `1/6＋1/3＝` 的详解
- **期望结果**：步骤依次为 `1/6＋1/3＝1/6＋2/6`、`1/6＋2/6＝3/6`、`3/6＝1/2`；最后结果是 `1/2`，不是 `3/6`
- **form**：api（focus = functional）
- **来源**：SC-67 Then#2；ALG-004「异分母分数加法口算」

---

## SC-68：各题型使用对应的依据

### TP-API-FUNCTIONAL-006 各题型固定题目的依据和步骤

> covers (SC): SC-68

- **验证条件**：20 种单项题型各取固定题目（含每种不同写法），题目清单见 test-cases.md「固定题目对照表」
- **期望结果**：依据短名、说明文字、步骤文字和每步依据都与 ALG-004 表一致
- **form**：api（focus = functional）
- **来源**：SC-68 表；ALG-004「两个数相加」「五、六年级」

### TP-API-FUNCTIONAL-007 依据列表与步骤依据一致

> covers (SC): SC-68

- **验证条件**：24 种题型的随机题，核对依据列表和每步依据；综合练习先按题面形式认出题型
- **期望结果**：
  - 每步依据都能在依据列表里找到
  - 依据列表没有重复，也没有任何一步都没用到的依据，顺序是首次用到的顺序
  - 列表含有该题型在 SC-68 表中应列的依据；综合练习按认出的题型核对
  - 分数加减混合题里需要通分的题，通分那一步的依据是 `分数的基本性质`；含 1 时化成分数那一步的依据是 `分数与除法的关系`
  - 分数除法里除数分子是 1 时倒数直接写整数，其他情况只交换分子分母，如 `4÷2/4＝4×4/2`
- **form**：api（focus = functional）
- **来源**：SC-68 Then#1、Then#2；ALG-004 规则 2、6

---

## SC-69：一步方程写明两边的变化

### TP-API-FUNCTIONAL-008 `x＋5＝20, x＝` 的详解

> covers (SC): SC-69

- **验证条件**：取得题目 `x＋5＝20, x＝` 的详解
- **期望结果**：依据只有 `等式的性质`；步骤只有一步 `两边同时减 5，得 x＝15`，该步依据为 `等式的性质`
- **form**：api（focus = functional）
- **来源**：SC-69 全部 Then

### TP-API-FUNCTIONAL-009 随机方程的两边变化

> covers (SC): SC-69

- **验证条件**：随机 5000 道「一步简易方程求解口算」，从题面读出 `x＋b＝c` 或 `kx＝c`
- **期望结果**：
  - `x＋b＝c` 的步骤为 `两边同时减 b，得 x＝(c－b 的值)`
  - `kx＝c` 的步骤为 `两边同时除以 k，得 x＝(c÷k 的值)`
  - 把解代回原方程，两边相等；两种形式都要出现过
- **form**：api（focus = functional）
- **来源**：SC-69；ALG-004「一步简易方程求解口算」、边界第 2 条

---

## SC-70：特殊数字仍然成立

### TP-API-BOUNDARY-001 五道特殊题

> covers (SC): SC-70

- **验证条件**：取得 `0＋(-3)＝`、`(-4)＋4＝`、`[3, 6]最小公倍数＝`、`[4, 4]最小公倍数＝`、`2/6的倒数＝` 的详解
- **期望结果**：最后结果依次是 `-3`、`0`、`6`、`4`、`3`；前两题的依据分别是 `一个数同 0 相加仍得这个数`、`互为相反数的两个数相加得 0`
- **form**：api（focus = boundary）
- **来源**：SC-70 Then#1、Then#2；ALG-004

### TP-API-BOUNDARY-002 每一步用独立计算器核对

> covers (SC): SC-70

- **验证条件**：24 种题型各 5000 道随机题，用测试自带的精确分数计算器核对每一步；先用故意写错的步骤确认计算器能报错
- **期望结果**：
  - 等式步骤左右两边的精确值相等
  - 方程和比例的步骤，代入解后两边相等
  - 因数、倍数、倒数、最简比等结论，与独立枚举或计算的结果相同
- **form**：api（focus = boundary）
- **来源**：SC-70 Then#3；ALG-004 边界第 2 条

### TP-API-BOUNDARY-003 化简步和去 0 步该有才有（REVIEW-SUPPLEMENT-MATRIX-GAP）

> covers (SC): SC-70

- **验证条件**：随机题按「化简前的结果」分成四类：已最简、可约分但不是整数、是整数、小数末尾有 0
- **期望结果**：
  - 已最简或小数末尾没有 0：没有多余的一步
  - 可约分但不是整数：末尾有一步约分，依据 `分数的基本性质`
  - 是整数（含 0）：末尾只有一步写成整数，如 `36/4＝9`，依据 `分数与除法的关系`
  - 小数末尾有 0：末尾有一步去 0，依据 `小数的性质`
- **form**：api（focus = boundary）
- **来源**：ALG-004 规则 4、5；SC-70 Given「结果可以写成整数」

---

## Extension TP（gherkin 外补强）

> 校验钩子不允许 test-points.md 使用 `(EXT)`，所以这里不写编号。两项补强直接在 test-cases.md 的 Extension TC 段承接：一到四年级题目没有详解、详解内容不能被外部改动（来源都是 contracts.md「详解」）。

（无）

---

## 覆盖率自检（focus × form 单张矩阵）

| focus \ form | api | ui |
|--------------|-----|-----|
| functional | TP-API-FUNCTIONAL-001 ~ 009 | N/A(见下) |
| boundary | TP-API-BOUNDARY-001, 002, 003 | N/A(见下) |
| security | N/A(见下) | N/A(见下) |
| idempotent | TP-API-IDEMPOTENT-001 | N/A(见下) |
| exception | N/A(见下) | N/A(见下) |
| performance | N/A(见下) | N/A(见下) |

### gap 检查说明（0 格依据）

- `ui` 列逐条判断：SC-65 ~ SC-70 都是「系统生成详解」，断言对象是出题方法返回的依据和步骤。软件窗口里没有显示详解的地方：本 Feature 无独立页面（`ui/views/_index.md`），预览弹窗也不显示详解（desktop-ui 的 SC-67）。
  - SC-65：要每种题型 5000 道，窗口每页最多 200 题，且窗口不显示详解。
  - SC-66、SC-67、SC-69、SC-70：要指定题目，窗口只能随机出题，不能输入题目。
  - SC-68：依据只写进答案文档，文档内容由 paper-export 的 SC-29 ~ SC-37 验证，勾选「详解」由 desktop-ui 的 SC-58 ~ SC-66 验证。
- `security / api`：单机桌面应用，进程内调用，没有登录、角色和租户。
- `exception / api`：出题是纯计算，没有外部依赖。ALG-004 规则 7（构造出错时题目照常返回）没有公开入口能制造错误，放到实现阶段的 `ExplanationBuilder` 单元测试里验证，见 GAP-004。
- `performance / api`：gherkin 与 decisions 都没有对详解生成提性能要求。

---

## 兼容说明

- frontmatter `derived_from_gherkin_hash` 锁定 `behaviors/explain-answers-grade5-6.gherkin` 当前内容的 sha256；gherkin 变更后须重算。
