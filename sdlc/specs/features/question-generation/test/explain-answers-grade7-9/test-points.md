---
test_id_version: v2
derived_from_gherkin_hash: 214dbb9b16fb76f2b9190d4cbd55c526031b08644df790547d80a8f57915882a
---

# 测试点清单

Feature：question-generation（口算题生成）/ 分片：explain-answers-grade7-9（七到九年级题目的详解）
生成时间：2026-12-29

> 编号格式 `TP-{FORM}-{FOCUS}-xxx`（FORM ∈ {api, ui}，FOCUS 闭集见 `knowledge/test/test-id-taxonomy.md`）。
>
> `covers (SC)` 列反指 `behaviors/explain-answers-grade7-9.gherkin` 的 SC-NN。不使用 `us:` / `US` 列。
>
> 本分片范围：SC-71 ~ SC-80。form=api 指进程内公开方法调用（JUnit 5），不是 HTTP。

## 知识来源

> **知识来源**
> - `sdlc/specs/features/question-generation/algorithms.md` → ALG-003（答案写法）、ALG-004（详解的通用规则、两个数相加、七到九年级表）
> - `sdlc/specs/features/question-generation/contracts.md` → `generateBatch`、`QuestionGenerator(long seed)`、`Question.getExplanation()`、`Explanation(bases, steps)`、`Explanation.Step(text, basis)`
> - `[知识库无对应记录，依赖需求文档]`：项目无独立领域知识库目录；五条业务轴均不触发，见 review-report

## 信源清单

<!-- sources-manifest:begin -->
### feat-answer-explanation @ 2026-12-29

- specs：`sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin#SC-71`（SC-71 ~ SC-80，主输入）
- specs：`sdlc/specs/features/question-generation/algorithms.md#ALG-003`、`sdlc/specs/features/question-generation/algorithms.md#ALG-004`
- specs：`sdlc/specs/features/question-generation/contracts.md#详解`、`sdlc/specs/features/question-generation/contracts.md#数据传递契约`、`sdlc/specs/features/question-generation/contracts.md#答案写法约定`
- specs：`sdlc/specs/features/question-generation/_index.md#不变量`（INV-001）
- specs：`sdlc/specs/features/question-generation/ui/views/_index.md`（本 Feature 无独立页面）
- deliveries：本交付 `decisions.md#ADR-01`、`tasks.md#explain-grade7`、`tasks.md#explain-grade8`、`tasks.md#explain-grade9`
- code（只核对示例题在出题范围内、会出现哪些算式形式，不取答案和详解）：`src/main/java/com/mathquestion/generator/QuestionGenerator.java:1329`（1329 ~ 1665）
- knowledge：`knowledge/test/test-id-taxonomy.md`、`knowledge/test/test-coverage-rules.md`、`knowledge/test/business-coverage-rules.md`
<!-- sources-manifest:end -->

## 测试点总览

| TP-ID | covers (SC) | 验证条件摘要 | 期望结果摘要 | form | 来源 |
|-------|-------------|------------|------------|------|------|
| TP-API-FUNCTIONAL-001 | SC-71 | 33 种题型各随机 5000 道取详解 | 每道都有依据和步骤，没有空白项 | api | SC-71 |
| TP-API-IDEMPOTENT-001 | SC-71 | 同一随机种子出两次题 | 题目和详解逐题相同 | api | contracts.md 构造器行；REVIEW-SUPPLEMENT-MATRIX-GAP |
| TP-API-FUNCTIONAL-002 | SC-72 | 题目 `3－(-5)＝` 的详解 | 两条依据、两步，文字与规格一致 | api | SC-72；ALG-004 |
| TP-API-FUNCTIONAL-003 | SC-72 | 随机题的步骤是否从本题出发、步步相接 | 出现本题原式，后一步接着前一步写 | api | SC-72；ALG-004 |
| TP-API-FUNCTIONAL-004 | SC-73 | 随机题最后一步与答案对照，并独立重算原题 | 写法逐字相同，数值也正确 | api | SC-73；ALG-004 规则 3 |
| TP-API-FUNCTIONAL-005 | SC-73 | 题目 `√2×√4＝` 的详解 | 三步，最后得 `2√2` | api | SC-73；ALG-004 |
| TP-API-FUNCTIONAL-006 | SC-74 | 除三角函数外 25 种题型的固定题目 | 依据和步骤与 ALG-004 表一致 | api | SC-74；ALG-004 |
| TP-API-FUNCTIONAL-007 | SC-74 | 33 种题型随机题的依据列表 | 每步依据都已列出，没有多列；综合练习按抽到的题型取 | api | SC-74；ALG-004 规则 2、6 |
| TP-API-FUNCTIONAL-008 | SC-75 | `(x＋3)(x－3)＝` 与随机公式题 | 先写公式，再写代入，代入的数取自本题 | api | SC-75；ALG-004 |
| TP-API-FUNCTIONAL-009 | SC-76 | 题目 `3x－5＝10, x＝` 的详解 | 两步文字与规格一致 | api | SC-76 |
| TP-API-FUNCTIONAL-010 | SC-76 | 随机两步方程 | 两边同时加、除以的数取自本题，代入解后成立 | api | SC-76；ALG-004 |
| TP-API-FUNCTIONAL-011 | SC-77 | 两类有两个解的方程 | 写出两个解的来历，两个解都成立 | api | SC-77；ALG-004 |
| TP-API-BOUNDARY-001 | SC-78 | 四道特殊数字题的详解 | 结果依次为 `3a`、`-a`、`0`、`-2` | api | SC-78 |
| TP-API-BOUNDARY-002 | SC-78 | 用独立计算器核对随机题的每一步 | 等式两边相等，方程代入解后成立 | api | SC-78；ALG-004 边界 |
| TP-API-BOUNDARY-003 | SC-78 | 步数按本题情况该多则多、该少则少 | 步数与情况对应，没有多余步骤 | api | ALG-004；REVIEW-SUPPLEMENT-MATRIX-GAP |
| TP-API-FUNCTIONAL-012 | SC-79 | 八个特殊角题目的详解 | 来历与规格表逐字相同 | api | SC-79 |
| TP-API-FUNCTIONAL-013 | SC-80 | 题目 `2sin30°＋tan45°＝` 的详解 | 两个函数值各写来历，再代入计算 | api | SC-80 |
| TP-API-FUNCTIONAL-014 | SC-80 | 混合运算的其他五种题目 | 用到的每个函数值都写来历 | api | SC-80；ALG-004；REVIEW-SUPPLEMENT-MATRIX-GAP |

---

## SC-71：全部题型的每道题都有详解

### TP-API-FUNCTIONAL-001 每道题都有依据和步骤

> covers (SC): SC-71

- **验证条件**：七到九年级六个学期共 33 种题型，每种批量生成 5000 道题
- **期望结果**：
  - 题型数正好 33，其中综合练习 6 种，每种返回 5000 道
  - 每道题 `getExplanation()` 不为 null，`bases` 至少 1 条，`steps` 至少 1 步
  - 每条依据、每步的 `text` 和 `basis` 去掉空白后长度都大于 0
  - 详解文字里没有字符 `^`，也没有「同上」两个字
- **form**：api（focus = functional）
- **来源**：SC-71 Then#1、Then#2；contracts.md「详解」；INV-001；ALG-004 七到九年级表后的说明

### TP-API-IDEMPOTENT-001 同一种子的详解可重复（REVIEW-SUPPLEMENT-MATRIX-GAP）

> covers (SC): SC-71

- **验证条件**：用同一种子建两个生成器，按相同顺序为 33 种题型出题；再对同一道题连续两次取详解
- **期望结果**：两次的算式、答案、依据列表、步骤列表逐题相同；连续两次取得的详解内容相同
- **form**：api（focus = idempotent）
- **来源**：contracts.md「相同 seed 的两次批量生成结果逐题一致」；ALG-004 规则 1（详解不再取随机数）

---

## SC-72：先列依据，再逐步写算式

### TP-API-FUNCTIONAL-002 `3－(-5)＝` 的详解

> covers (SC): SC-72

- **验证条件**：取得题目 `3－(-5)＝` 的详解
- **期望结果**：
  - 依据依次为 `有理数减法法则：减去一个数，等于加这个数的相反数`、`有理数加法法则（同号两数相加，取相同的符号，并把绝对值相加）`
  - 步骤依次为 `3－(-5)＝3＋5`（有理数减法法则）、`3＋5＝8`（有理数加法法则）
- **form**：api（focus = functional）
- **来源**：SC-72 全部 Then；ALG-004「有理数减法（含负数）」「两个数相加」

### TP-API-FUNCTIONAL-003 步骤从本题出发并步步相接

> covers (SC): SC-72

- **验证条件**：33 种题型的随机题，对照本题算式检查步骤文字
- **期望结果**：
  - 直接写算式的题型，第一步「＝」左边就是本题算式
  - 用文字引出算式的题型，写着「得」「由」或「所以」的那一步里有本题原式
  - 先逐项求值的题型，每一项都来自本题，代入步左边是本题算式，右边用的是前面求出的值
  - 连续的等式步骤，后一步左边与前一步右边逐字相同；没有左右两边写得一样的空步骤
- **form**：api（focus = functional）
- **来源**：SC-72 Then#3「不是通用例子」；ALG-004 各题型步骤

---

## SC-73：最后一步与答案写法相同

### TP-API-FUNCTIONAL-004 最后一步与答案对照

> covers (SC): SC-73

- **验证条件**：33 种题型的随机题，取最后一步最后一个「＝」后面的文字；另用独立计算器按题面重算
- **期望结果**：
  - 取出的文字与 `getAnswer()` 逐字相同，方程取的就是「x＝」后面的值
  - 该结果与独立重算的结果相等，含两个解的题两个解都相同
- **form**：api（focus = functional）
- **来源**：SC-73 Then#1；ALG-004 规则 3

### TP-API-FUNCTIONAL-005 `√2×√4＝` 的详解

> covers (SC): SC-73

- **验证条件**：取得题目 `√2×√4＝` 的详解
- **期望结果**：步骤依次为 `√2×√4＝√8`、`√8＝√4×√2`、`√4×√2＝2√2`；最后结果是 `2√2`，不是 `√8`
- **form**：api（focus = functional）
- **来源**：SC-73 Then#2；ALG-004「二次根式乘除法口算」

---

## SC-74：各题型使用对应的依据

### TP-API-FUNCTIONAL-006 各题型固定题目的依据和步骤

> covers (SC): SC-74

- **验证条件**：25 种题型各取固定题目（含每种不同写法），题目清单见 test-cases.md「固定题目对照表」；两种三角函数题型由 TP-API-FUNCTIONAL-012 ~ 014 验证
- **期望结果**：依据短名、说明文字、步骤文字和每步依据都与 ALG-004 表一致；合并同类项第一个系数是负数时不另加括号，`(√5)²＝5` 的依据是 `算术平方根的定义`
- **form**：api（focus = functional）
- **来源**：SC-74 表；ALG-004「两个数相加」「七到九年级」

### TP-API-FUNCTIONAL-007 依据列表与步骤依据一致

> covers (SC): SC-74

- **验证条件**：33 种题型的随机题，核对依据列表和每步依据；综合练习先按题面形式认出题型
- **期望结果**：
  - 每步依据都能在依据列表里找到
  - 依据列表没有重复，没有任何一步都没用到的依据，顺序是首次用到的顺序；三角函数的来历是例外，它单独列为依据，步骤写的是 `锐角三角函数的定义`
  - 列表含有该题型在 SC-74 表中应列的依据；综合练习按认出的题型核对
- **form**：api（focus = functional）
- **来源**：SC-74 Then#1、Then#2；ALG-004 规则 2、6

---

## SC-75：先写公式，再写代入

### TP-API-FUNCTIONAL-008 公式题的公式与代入

> covers (SC): SC-75

- **验证条件**：取得 `(x＋3)(x－3)＝` 的详解；再随机生成平方差公式、完全平方公式各 5000 道
- **期望结果**：
  - `(x＋3)(x－3)＝`：依据里有 `平方差公式 (a＋b)(a－b)＝a²－b²`；步骤依次为 `公式中的 a 是 x、b 是 3，得 (x＋3)(x－3)＝x²－3²`、`x²－3²＝x²－9`
  - 随机题：步骤里写的 b 就是题面里的数，展开式与独立展开的结果相同
- **form**：api（focus = functional）
- **来源**：SC-75 全部 Then；ALG-004「平方差公式口算展开」「完全平方公式口算展开」

---

## SC-76：两步方程写明两边的变化

### TP-API-FUNCTIONAL-009 `3x－5＝10, x＝` 的详解

> covers (SC): SC-76

- **验证条件**：取得题目 `3x－5＝10, x＝` 的详解
- **期望结果**：依据只有 `等式的性质`；步骤依次为 `两边同时加 5，得 3x＝15`、`两边同时除以 3，得 x＝5`
- **form**：api（focus = functional）
- **来源**：SC-76 全部 Then

### TP-API-FUNCTIONAL-010 随机方程的两边变化

> covers (SC): SC-76

- **验证条件**：随机 5000 道「一元一次方程口算求解」，从题面读出 `kx－b＝c`
- **期望结果**：步骤依次为 `两边同时加 b，得 kx＝(c＋b 的值)`、`两边同时除以 k，得 x＝(解)`；解代回原方程成立；解为正、0、负三种情况都出现过
- **form**：api（focus = functional）
- **来源**：SC-76；ALG-004「一元一次方程口算求解」

---

## SC-77：两个解的来历

### TP-API-FUNCTIONAL-011 两类有两个解的方程

> covers (SC): SC-77

- **验证条件**：取得 `x²＝9, x＝`、`x(x－4)＝0, x＝` 的详解；再各随机生成 5000 道同题型的题
- **期望结果**：
  - 第一题一步：`因为 3²＝9，(-3)²＝9，所以 x＝±3`，依据 `平方根的定义`
  - 第二题两步：`由 x(x－4)＝0，得 x＝0 或 x－4＝0`、`由 x－4＝0 得 x＝4，所以 x＝0或4`
  - 随机题的数字取自本题，两个解代回原方程都成立
- **form**：api（focus = functional）
- **来源**：SC-77 全部 Then；ALG-004「一元二次方程直接开平方」「一元二次方程因式分解求根」

---

## SC-78：特殊数字仍然成立

### TP-API-BOUNDARY-001 四道特殊题

> covers (SC): SC-78

- **验证条件**：取得 `0a＋3a＝`、`-2a＋1a＝`、`2x－3＝-3, x＝`、`3x－1＝-7, x＝` 的详解
- **期望结果**：最后结果依次是 `3a`、`-a`、`0`、`-2`；两道方程的步骤依次为 `两边同时加 3，得 2x＝0`、`两边同时除以 2，得 x＝0` 和 `两边同时加 1，得 3x＝-6`、`两边同时除以 3，得 x＝-2`
- **form**：api（focus = boundary）
- **来源**：SC-78 Then#1；ALG-004 边界第 1 条

### TP-API-BOUNDARY-002 每一步用独立计算器核对

> covers (SC): SC-78

- **验证条件**：33 种题型各 5000 道随机题，用测试自带的精确计算器核对每一步；先用故意写错的步骤确认计算器能报错
- **期望结果**：
  - 不含未知数的等式和化简式子的步骤，左右两边恒等
  - 方程的步骤，代入解后两边相等
  - 没有认不出、被略过的步骤
- **form**：api（focus = boundary）
- **来源**：SC-78 Then#2；ALG-004 边界第 2 条

### TP-API-BOUNDARY-003 步数按本题情况该多则多、该少则少（REVIEW-SUPPLEMENT-MATRIX-GAP）

> covers (SC): SC-78

- **验证条件**：随机题按本题情况分类：加数有 0、互为相反数、同号、异号；指数是 -1 或其他；根式相乘后不能化简、能开尽、能化简
- **期望结果**：每类的步数与 ALG-004 表一致，各类都至少出现一次
- **form**：api（focus = boundary）
- **来源**：ALG-004「两个数相加」「负整数指数幂口算」「二次根式乘除法口算」

---

## SC-79：特殊角函数值的来历

### TP-API-FUNCTIONAL-012 八个特殊角题目

> covers (SC): SC-79

- **验证条件**：取得八个特殊角函数值题目的详解
- **期望结果**：各题只有一步，文字与 SC-79 表「来历」逐字相同；依据列出 `锐角三角函数的定义` 和来历中「所以」之前的那句；依据里没有「特殊角三角函数值」
- **form**：api（focus = functional）
- **来源**：SC-79 全部 Then；ALG-004「特殊角三角函数口算」

---

## SC-80：混合运算里每个函数值的来历

### TP-API-FUNCTIONAL-013 `2sin30°＋tan45°＝` 的详解

> covers (SC): SC-80

- **验证条件**：取得题目 `2sin30°＋tan45°＝` 的详解
- **期望结果**：四步：sin30° 的来历、tan45° 的来历、`2sin30°＋tan45°＝2×1/2＋1`、`2×1/2＋1＝2`
- **form**：api（focus = functional）
- **来源**：SC-80 全部 Then；ALG-004「特殊角三角函数混合运算」

### TP-API-FUNCTIONAL-014 混合运算的其他五种题目（REVIEW-SUPPLEMENT-MATRIX-GAP）

> covers (SC): SC-80

- **验证条件**：取得 `2cos60°－1＝`、`tan45°＋cos60°＝`、`4sin30°－tan45°＝`、`√3tan30°＋1＝`、`2sin30°×tan45°＝` 的详解
- **期望结果**：题里出现的每个函数值各有一步来历，没有题里没出现的函数值；随后代入、计算，结果依次为 `0`、`3/2`、`1`、`2`、`1`
- **form**：api（focus = functional）
- **来源**：SC-80 标题「每个特殊角函数值都写明来历」；ALG-004「特殊角三角函数混合运算」

---

## Extension TP（gherkin 外补强）

> 「一到四年级没有详解」「详解内容不能被外部改动」两项对所有年级通用，已由五六年级分片承接，这里不重复。

（无）

---

## 覆盖率自检（focus × form 单张矩阵）

| focus \ form | api | ui |
|--------------|-----|-----|
| functional | TP-API-FUNCTIONAL-001 ~ 014 | N/A(见下) |
| boundary | TP-API-BOUNDARY-001, 002, 003 | N/A(见下) |
| security | N/A(见下) | N/A(见下) |
| idempotent | TP-API-IDEMPOTENT-001 | N/A(见下) |
| exception | N/A(见下) | N/A(见下) |
| performance | N/A(见下) | N/A(见下) |

### gap 检查说明（0 格依据）

- `ui` 列逐条判断：SC-71 ~ SC-80 的断言对象都是出题方法返回的依据和步骤。软件窗口里没有显示详解的地方：本 Feature 无独立页面（`ui/views/_index.md`），预览弹窗也不显示详解（desktop-ui 的 SC-67）。
  - SC-71：要每种题型 5000 道，窗口每页最多 200 题，且窗口不显示详解。
  - SC-72、SC-73、SC-75、SC-76、SC-77、SC-78、SC-79、SC-80：要指定题目，窗口只能随机出题，不能输入题目。
  - SC-74：依据只写进答案文档，文档内容由 paper-export 的 SC-29 ~ SC-37 验证，勾选「详解」由 desktop-ui 的 SC-58 ~ SC-66 验证。
- `security / api`：单机桌面应用，进程内调用，没有登录、角色和租户。
- `exception / api`：出题是纯计算，没有外部依赖。ALG-004 规则 7（构造出错时题目照常返回）没有公开入口能制造错误，放到实现阶段的 `ExplanationBuilder` 单元测试里验证，本分片不设 TC（测试安排，见 review-report GAP-003）。
- `performance / api`：gherkin 与 decisions 都没有对详解生成提性能要求。

---

## 兼容说明

- frontmatter `derived_from_gherkin_hash` 锁定 `behaviors/explain-answers-grade7-9.gherkin` 当前内容的 sha256；gherkin 变更后须重算。
