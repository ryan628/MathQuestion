---
test_id_version: v2
derived_from_gherkin_hash: 662ff82d523d69d893d9913980057f4c994f15b5f8c8bb84a1b2b573ae8b0ffc
---

# 测试点清单

Feature：question-generation（口算题生成）/ 分片：simplest-form-answers（答案化到最简）
生成时间：2026-12-29

> 编号格式 `TP-{FORM}-{FOCUS}-xxx`（FORM ∈ {api, ui}，FOCUS 闭集见 `knowledge/test/test-id-taxonomy.md`）。
>
> `covers (SC)` 列反指 `behaviors/simplest-form-answers.gherkin` 的 SC-NN。
>
> 本项目是单机桌面应用：api 指 JUnit 5 直接调用进程内公开方法并读写真实文件；ui 指 TestFX 操作真实窗口。

## 知识来源

> **知识来源**
> - `sdlc/specs/features/question-generation/algorithms.md` → ALG-003 各类答案的化简规则和示例；ALG-004 小数点移动的示例、「详解不再取随机数」
> - `sdlc/specs/features/question-generation/contracts.md` → 答案写法约定、`generateSingle`、`QuestionGenerator(long seed)`、`Question`、详解约束
> - `sdlc/specs/features/paper-export/contracts.md` → `Exporter.exportPages`、答案文件名、详解的传入方式
> - `sdlc/specs/features/desktop-ui/ui/views/pc-preview-dialog.md` → 「参考答案」页签显示完整等式、分数上下显示
> - `[知识库无对应记录，依赖需求文档]`：项目没有独立的领域知识库目录

## 信源清单

<!-- sources-manifest:begin -->
### feat-answer-explanation @ 2026-12-29

- specs：`sdlc/specs/features/question-generation/behaviors/simplest-form-answers.gherkin#SC-81`（SC-81 ~ SC-88，主输入）
- specs：`sdlc/specs/features/question-generation/algorithms.md#ALG-001`、`sdlc/specs/features/question-generation/algorithms.md#ALG-003`、`sdlc/specs/features/question-generation/algorithms.md#ALG-004`
- specs：`sdlc/specs/features/question-generation/contracts.md#答案写法约定`、`sdlc/specs/features/question-generation/contracts.md#详解`、`sdlc/specs/features/question-generation/contracts.md#数据传递契约`
- specs：`sdlc/specs/features/question-generation/_index.md#不变量`、`sdlc/specs/features/question-generation/ui/views/_index.md`
- specs：`sdlc/specs/features/paper-export/contracts.md#数据传递契约`、`sdlc/specs/features/paper-export/contracts.md#题号与详解段`
- specs：`sdlc/specs/features/desktop-ui/ui/views/pc-preview-dialog.md#功能点`、`sdlc/specs/features/desktop-ui/ui/views/pc-count-input.md`
- deliveries：本次交付的 `decisions.md#ADR-01`、`tasks.md#capture-baseline`、`tasks.md#simplify-answers`、`tasks.md#verify-same-questions`、`coverage.md`
- code（只核对示例算式能否抽到、题型名称和答案的外形，不取期望值）：`src/main/java/com/mathquestion/generator/QuestionGenerator.java:821`（821 ~ 1665）、`src/main/java/com/mathquestion/model/QuestionType.java`
- knowledge：`knowledge/test/test-id-taxonomy.md`、`knowledge/test/test-coverage-rules.md`、`knowledge/test/business-coverage-rules.md`、`knowledge/test/knowledge-usage.md`
<!-- sources-manifest:end -->

## 测试点总览

| TP-ID | covers (SC) | 验证条件摘要 | 期望结果摘要 | form | 来源 |
|-------|-------------|------------|------------|------|------|
| TP-API-FUNCTIONAL-001 | SC-81 | 化简比题 `4 : 8 化简＝` | 答案 `1:2` | api | SC-81；ALG-003 第 2 条 |
| TP-API-FUNCTIONAL-002 | SC-82 | SC-82 表中 10 道分数题 | 答案与表中逐条相同 | api | SC-82；ALG-003 第 1 条 |
| TP-API-FUNCTIONAL-003 | SC-83 | `3a＋-2a＝`、`2a＋-3a＝` | 答案 `a`、`-a` | api | SC-83；ALG-003 第 3 条 |
| TP-API-FUNCTIONAL-004 | SC-84 | `√2×√2＝`、`√2×√4＝`、`√2×√3＝` | 答案 `2`、`2√2`、`√6` | api | SC-84；ALG-003 第 4 条 |
| TP-API-FUNCTIONAL-005 | SC-85 | SC-85 表中 6 道小数题 | 答案与表中逐条相同 | api | SC-85；ALG-003 第 5 条 |
| TP-API-FUNCTIONAL-006 | SC-81, SC-82, SC-83, SC-84, SC-85 | 14 种题型随机出题，用算式独立算出答案 | 系统答案与独立结果逐字相同 | api | ALG-003；ALG-001「公式」 |
| TP-API-FUNCTIONAL-007 | SC-86 | 综合练习和年级综合抽到上述题型 | 同一算式的答案与单独练习时相同 | api | SC-86；ALG-003「边界」 |
| TP-API-FUNCTIONAL-008 | SC-86 | 导出这些题的答案文档 | 文档中的完整等式等于算式加答案 | api | SC-86；paper-export 契约 |
| TP-API-FUNCTIONAL-009 | SC-87 | 133 种题型用对照的种子重新出题 | 算式与对照逐题相同 | api | SC-87；contracts.md 构造器 |
| TP-API-FUNCTIONAL-010 | SC-87 | 五到九年级 57 种题型，带详解和不带详解各走一遍 | 算式和答案逐题相同 | api | SC-87；ALG-004 通用规则第 1 条 |
| TP-API-BOUNDARY-001 | SC-88 | 133 种题型各随机 5000 道 | 没有未化简的答案，合法写法不误判 | api | SC-88；答案写法约定 |
| TP-API-BOUNDARY-002 | SC-82, SC-83, SC-84, SC-85 | 结果为 0、1、±10 倍字母、很小的小数等边界 | 写法符合 ALG-003 | api | ALG-003；REVIEW-SUPPLEMENT-MATRIX-GAP |
| TP-UI-FUNCTIONAL-001 | SC-81, SC-82, SC-83, SC-84, SC-85 | 单独练习 5 种题型后看预览的参考答案 | 等式中的答案是最简写法 | ui | SC-81 ~ SC-85；REVIEW-SUPPLEMENT-MATRIX-GAP |
| TP-UI-FUNCTIONAL-002 | SC-86 | 综合练习和年级综合生成后看预览的参考答案 | 等式中的答案与单独练习时写法相同 | ui | SC-86；pc-preview-dialog.md |

---

## SC-81：化简比的答案是最简整数比

### TP-API-FUNCTIONAL-001 化简比示例

> covers (SC): SC-81

- **验证条件**：按「化简比与求比值口算」出题，取到算式 `4 : 8 化简＝`
- **期望结果**：`getAnswer()` 等于 `1:2`（英文冒号，两边没有空格）
- **form**：api（focus = functional）
- **来源**：gherkin SC-81；ALG-003 示例 `4:8 → "1:2"`

## SC-82：分数答案约成最简分数或整数

### TP-API-FUNCTIONAL-002 分数示例

> covers (SC): SC-82

- **验证条件**：在同分母分数加法、同分母分数减法、分数加减混合、分数除法、求倒数五种题型中，取到 SC-82 表中的 10 个算式
- **期望结果**：答案依次为 `1/2`、`0`、`1/2`、`1`、`1/2`、`1`、`1/2`、`1`、`3`、`3/2`
- **form**：api（focus = functional）
- **来源**：gherkin SC-82 表；ALG-003 第 1 条

## SC-83：合并同类项的答案省略系数 1

### TP-API-FUNCTIONAL-003 合并同类项示例

> covers (SC): SC-83

- **验证条件**：按「合并同类项口算」出题，取到 `3a＋-2a＝` 和 `2a＋-3a＝`
- **期望结果**：答案依次为 `a`、`-a`
- **form**：api（focus = functional）
- **来源**：gherkin SC-83；ALG-003 第 3 条

## SC-84：二次根式乘法的答案是最简二次根式或整数

### TP-API-FUNCTIONAL-004 二次根式示例

> covers (SC): SC-84

- **验证条件**：按「二次根式乘除法口算」出题，取到 `√2×√2＝`、`√2×√4＝`、`√2×√3＝`
- **期望结果**：答案依次为 `2`、`2√2`、`√6`
- **form**：api（focus = functional）
- **来源**：gherkin SC-84；ALG-003 第 4 条

## SC-85：小数答案去掉末尾多余的 0

### TP-API-FUNCTIONAL-005 小数示例

> covers (SC): SC-85

- **验证条件**：在一位小数加法、一位小数减法、两位小数加法、两位小数减法、小数点移动、百分数化小数六种题型中，取到 SC-85 表中的 6 个算式
- **期望结果**：答案依次为 `7`、`2`、`0.6`、`1`、`889`、`0.1`
- **form**：api（focus = functional）
- **来源**：gherkin SC-85 表；ALG-003 第 5 条

## SC-81 ~ SC-85：随机题和边界

### TP-API-FUNCTIONAL-006 用算式独立验算 14 种题型

> covers (SC): SC-81, SC-82, SC-83, SC-84, SC-85

- **验证条件**：14 种题型各随机出 5000 道，测试只看算式，用整数和精确小数自己算出结果，再按 ALG-003 写成最简形式
- **期望结果**：每题 `getAnswer()` 与独立结果逐字相同。只查写法发现不了「写得最简但数值算错」，所以要单独验算
- **form**：api（focus = functional）
- **来源**：ALG-003 第 1 ~ 5 条；ALG-001「公式」

### TP-API-BOUNDARY-002 边界结果的写法（REVIEW-SUPPLEMENT-MATRIX-GAP）

> covers (SC): SC-82, SC-83, SC-84, SC-85

- **验证条件**：取到结果为 0、等于 1、系数为 10 或 -10、根号全部开尽、小数很小的算式
- **期望结果**：`0`、`1`、`10a`、`-10a`、`4`、`0.05`、`0.001`；不出现 `0/3`、`1/1`、`1.0E-3` 这类写法
- **form**：api（focus = boundary）
- **来源**：ALG-003 第 1、3、4、5 条（n = 0、d/g = 1、r = 1、不用科学计数法）

### TP-UI-FUNCTIONAL-001 单独练习时预览的答案写法（REVIEW-SUPPLEMENT-MATRIX-GAP）

> covers (SC): SC-81, SC-82, SC-83, SC-84, SC-85

- **验证条件**：在界面上分别用化简比、同分母分数减法、合并同类项、二次根式乘除法、小数移动小数点这 5 种题型生成题目（五类写法各一种），打开预览的「参考答案」
- **期望结果**：每个等式里「＝」后面的答案，与用该算式独立算出的最简写法相同
- **form**：ui（focus = functional）
- **来源**：gherkin SC-81 ~ SC-85「系统给出答案」；pc-preview-dialog.md「答案页签」。题目随机，界面上不能指定某一道示例，所以按规则核对

## SC-86：综合练习、年级综合和预览使用同一份修正后的答案

### TP-API-FUNCTIONAL-007 综合出题与单独练习的写法相同

> covers (SC): SC-86

- **验证条件**：抽到上述 14 种题型的 8 个学期综合练习，以及三、五、六、七、八年级的年级综合，各出 5000 道
- **期望结果**：与单独练习出现的同一算式，答案相同；抽到的上述题型答案都与独立验算结果相同
- **form**：api（focus = functional）
- **来源**：gherkin SC-86 Then；ALG-003「边界」第 2 条

### TP-API-FUNCTIONAL-008 答案文档显示修正后的答案

> covers (SC): SC-86

- **验证条件**：把单独练习、综合练习、年级综合三组题导出成真实的答案文档，再解压读取内容
- **期望结果**：每个有题的单元格还原成文字后，与该题 `getFullEquation()` 相同（分数按「分子/分母」还原）
- **form**：api（focus = functional）
- **来源**：gherkin SC-86 And；paper-export/contracts.md `Exporter.exportPages`、`{前缀}_答案.docx`

### TP-UI-FUNCTIONAL-002 综合出题时预览的答案写法

> covers (SC): SC-86

- **验证条件**：在界面上生成「六年级上学期综合练习」和「八年级综合」，分别打开预览的「参考答案」
- **期望结果**：能识别为上述 14 种题型的等式，答案与独立算出的最简写法相同
- **form**：ui（focus = functional）
- **来源**：gherkin SC-86 And；pc-preview-dialog.md 功能点 2、4

## SC-87：题目的出题方式和数字范围不变且不受详解影响

### TP-API-FUNCTIONAL-009 算式与修改前的对照相同

> covers (SC): SC-87

- **验证条件**：用对照文件记录的种子和题数，为 133 种题型重新出题
- **期望结果**：每种题型的 `getExpression()` 与对照逐题相同；对照中有 133 种题型，每种都有题。答案不与对照比较，因为答案写法本来就要改
- **form**：api（focus = functional）
- **来源**：gherkin SC-87 Given、第二个 Then；contracts.md `QuestionGenerator(long seed)`；tasks.md 的 capture-baseline

### TP-API-FUNCTIONAL-010 勾不勾详解题目都一样

> covers (SC): SC-87

- **验证条件**：五到九年级 57 种题型，用同一种子各出题两次，一次按带详解导出，一次按不带详解导出
- **期望结果**：两次的算式和答案逐题相同，导出前后题目也没有变化
- **form**：api（focus = functional）。本 SC 不适用 form=ui，理由：界面没有随机种子的输入，两次生成的题目本来就不同，在界面上无法判断逐题相同
- **来源**：gherkin SC-87 第一个 Then；ALG-004 通用规则第 1 条；decisions.md ADR-01

## SC-88：大量随机题目中没有未化简的答案

### TP-API-BOUNDARY-001 全部题型大量抽查

> covers (SC): SC-88

- **验证条件**：133 种题型各随机生成 5000 道，共 665000 道，逐个检查答案写法
- **期望结果**：
  - 没有未约分的分数、分母为 1 的分数、未化简的比、未化简的根式、没省略的系数 1、小数末尾多余的 0
  - 合法写法不误判，如 `10`、`-10a`、`x＝10`、`√3/2`、`√2/2`、`0.05`
- **form**：api（focus = boundary）。本 SC 不适用 form=ui，理由：参数输入页每次最多 200 题 × 50 页，界面逐题读取 665000 道不可行；界面显示由 TP-UI-FUNCTIONAL-001、002 验证
- **来源**：gherkin SC-88；contracts.md「答案写法约定」；ALG-003

---

## Extension TP（gherkin 外补强）

（无）

---

## 覆盖率自检（focus × form 单张矩阵）

| focus \ form | api | ui |
|--------------|-----|-----|
| functional | TP-API-FUNCTIONAL-001 ~ 010 | TP-UI-FUNCTIONAL-001, 002 |
| boundary | TP-API-BOUNDARY-001, 002 | N/A(见下) |
| security | N/A(见下) | N/A(见下) |
| idempotent | N/A(见下) | N/A(见下) |
| exception | N/A(见下) | N/A(见下) |
| performance | N/A(见下) | N/A(见下) |

### gap 检查说明（0 格依据）

- `boundary / ui`：本分片的边界是答案数值，界面不能指定算式；题量和页数的边界属于参数输入页的行为，不在本分片 gherkin。
- `security / api`、`security / ui`：单机应用，pc-preview-dialog.md「权限」为 public，没有角色和租户，不涉及跨租户操作。
- `idempotent / api`：出题没有持久化和计数，重复调用不会叠加；同一种子的重复性已在 TP-API-FUNCTIONAL-010 验证。
- `idempotent / ui`：预览只读取已生成的题目，没有会叠加的操作。
- `exception / api`：答案化简是进程内计算，`_index.md`「外部服务依赖」为无；详解构造出错的处理属于详解分片。
- `exception / ui`：SC-81 ~ SC-88 没有失败提示类行为，预览读取内存中的题目，不依赖外部服务。
- `performance / api`、`performance / ui`：gherkin 和 decisions.md 没有对答案化简提性能要求。

---

## 兼容说明

- frontmatter `derived_from_gherkin_hash` 是 `behaviors/simplest-form-answers.gherkin` 当前内容的 sha256，gherkin 变更后须重算。
