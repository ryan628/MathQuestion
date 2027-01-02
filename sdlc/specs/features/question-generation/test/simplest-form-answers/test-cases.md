---
test_id_version: v2
---

# 验收测试规格

> 生成自：`behaviors/simplest-form-answers.gherkin` + `test/simplest-form-answers/test-points.md`
> 版本：2026-12-29
> Feature：question-generation（口算题生成）/ 分片：simplest-form-answers（答案化到最简，SC-81 ~ SC-88）

> 编号格式 `TC-{FORM}-{FOCUS}-xxx`（FORM ∈ {api, ui}，FOCUS 闭集见 `knowledge/test/test-id-taxonomy.md`）。
>
> `covers (SC)` 列反指 `behaviors/simplest-form-answers.gherkin` 的 SC-NN。
>
> **form 的落地方式**：
> - **form=api** = JUnit 5 直接调用进程内公开方法，导出时写真实文件。没有 HTTP 端点。
> - **form=ui** = TestFX 操作真实窗口。

## 知识来源

> **知识来源**
> - `sdlc/specs/features/question-generation/algorithms.md` → ALG-003 化简规则、ALG-004 小数点移动示例
> - `sdlc/specs/features/question-generation/contracts.md` → 答案写法约定、出题方法、`Question`
> - `sdlc/specs/features/paper-export/contracts.md` → 导出方法、答案文件名、详解参数
> - `sdlc/specs/features/desktop-ui/ui/views/pc-preview-dialog.md` → 预览弹窗的页签和分数显示
> - `[知识库无对应记录，依赖需求文档]`：项目没有独立的领域知识库目录

## 信源清单

<!-- sources-manifest:begin -->
### feat-answer-explanation @ 2026-12-29

- specs：`sdlc/specs/features/question-generation/behaviors/simplest-form-answers.gherkin#SC-81`（SC-81 ~ SC-88）
- specs：`sdlc/specs/features/question-generation/algorithms.md#ALG-003`、`sdlc/specs/features/question-generation/algorithms.md#ALG-004`
- specs：`sdlc/specs/features/question-generation/contracts.md#答案写法约定`、`sdlc/specs/features/question-generation/contracts.md#数据传递契约`、`sdlc/specs/features/question-generation/contracts.md#公共数据结构`
- specs：`sdlc/specs/features/question-generation/test/simplest-form-answers/test-points.md`、`sdlc/specs/features/question-generation/test/simplest-form-answers/review-report.md`
- specs：`sdlc/specs/features/paper-export/contracts.md#数据传递契约`、`sdlc/specs/features/paper-export/contracts.md#题号与详解段`
- specs：`sdlc/specs/features/desktop-ui/ui/views/pc-preview-dialog.md#功能点`、`sdlc/specs/features/desktop-ui/ui/views/pc-count-input.md`
- deliveries：本次交付的 `decisions.md#ADR-01`、`tasks.md#capture-baseline`、`tasks.md#simplify-answers`、`tasks.md#verify-same-questions`、`tasks.md#verify-preview`
- code（只核对示例算式能否抽到、题型名称和答案的外形，不取期望值）：`src/main/java/com/mathquestion/generator/QuestionGenerator.java:821`（821 ~ 1665）、`src/main/java/com/mathquestion/model/QuestionType.java`
- knowledge：`knowledge/test/test-id-taxonomy.md`、`knowledge/test/test-coverage-rules.md`、`knowledge/test/business-coverage-rules.md`、`knowledge/test/knowledge-usage.md`、`knowledge/test/autotest-constraints.md`
<!-- sources-manifest:end -->

---

## BH form 适用性声明

| BH-ID | form | 理由 |
|-------|------|------|
| SC-81 | api | 直接核对示例算式的答案；界面显示另有 TC-UI-FUNCTIONAL-001 |
| SC-82 | api | 同上 |
| SC-83 | api | 同上 |
| SC-84 | api | 同上 |
| SC-85 | api | 同上 |
| SC-86 | api | 核对出题结果和答案文档；预览显示另有 TC-UI-FUNCTIONAL-002 |
| SC-87 | api | 要指定随机种子才能逐题比较，界面没有种子输入 |
| SC-88 | api | 共 665000 道题，只能在程序内逐题检查 |

## Step 1b 测试点对齐

| 测试点 | covers (SC) | 状态 |
|--------|-------------|------|
| TP-API-FUNCTIONAL-001 ~ 010 | SC-81 ~ SC-87 | ✅ 依次对应 TC-API-FUNCTIONAL-001 ~ 010 |
| TP-API-BOUNDARY-001、002 | SC-88；SC-82 ~ SC-85 | ✅ 依次对应 TC-API-BOUNDARY-001、002 |
| TP-UI-FUNCTIONAL-001、002 | SC-81 ~ SC-85；SC-86 | ✅ 依次对应 TC-UI-FUNCTIONAL-001、002 |

---

## Overview Table

| ID | covers (SC) | Type | Title | Priority |
|----|-------------|------|-------|----------|
| TC-API-FUNCTIONAL-001 | SC-81 | API | 核对化简比示例 | P0 |
| TC-API-FUNCTIONAL-002 | SC-82 | API | 核对分数示例 | P0 |
| TC-API-FUNCTIONAL-003 | SC-83 | API | 核对合并同类项示例 | P0 |
| TC-API-FUNCTIONAL-004 | SC-84 | API | 核对二次根式乘法示例 | P0 |
| TC-API-FUNCTIONAL-005 | SC-85 | API | 核对小数示例 | P0 |
| TC-API-FUNCTIONAL-006 | SC-81, SC-82, SC-83, SC-84, SC-85 | API | 独立验算 14 种题型的随机题 | P0 |
| TC-API-FUNCTIONAL-007 | SC-86 | API | 比较综合出题与单独练习的答案 | P0 |
| TC-API-FUNCTIONAL-008 | SC-86 | API | 核对答案文档中的等式 | P0 |
| TC-API-FUNCTIONAL-009 | SC-87 | API | 比较算式与修改前的对照 | P0 |
| TC-API-FUNCTIONAL-010 | SC-87 | API | 比较带详解与不带详解的题目 | P0 |
| TC-API-BOUNDARY-001 | SC-88 | API | 抽查 133 种题型各 5000 道 | P0 |
| TC-API-BOUNDARY-002 | SC-82, SC-83, SC-84, SC-85 | API | 核对边界结果的写法 | P1 |
| TC-UI-FUNCTIONAL-001 | SC-81, SC-82, SC-83, SC-84, SC-85 | UI | 查看单独练习的预览答案 | P0 |
| TC-UI-FUNCTIONAL-002 | SC-86 | UI | 查看综合出题的预览答案 | P0 |

> Type 列闭集：`API` / `UI`；Priority 列闭集：`P0` / `P1`。

---

## 主表（按 SC-NN 顺序分组）

### SC-81 ~ SC-85：各类答案的最简写法

| TC-ID | covers (SC) | Type | Title | Priority |
|-------|-------------|------|-------|----------|
| TC-API-FUNCTIONAL-001 | SC-81 | API | 核对化简比示例 | P0 |
| TC-API-FUNCTIONAL-002 | SC-82 | API | 核对分数示例 | P0 |
| TC-API-FUNCTIONAL-003 | SC-83 | API | 核对合并同类项示例 | P0 |
| TC-API-FUNCTIONAL-004 | SC-84 | API | 核对二次根式乘法示例 | P0 |
| TC-API-FUNCTIONAL-005 | SC-85 | API | 核对小数示例 | P0 |
| TC-API-FUNCTIONAL-006 | SC-81, SC-82, SC-83, SC-84, SC-85 | API | 独立验算 14 种题型的随机题 | P0 |
| TC-API-BOUNDARY-002 | SC-82, SC-83, SC-84, SC-85 | API | 核对边界结果的写法 | P1 |
| TC-UI-FUNCTIONAL-001 | SC-81, SC-82, SC-83, SC-84, SC-85 | UI | 查看单独练习的预览答案 | P0 |

### SC-86：综合练习、年级综合和预览使用同一份修正后的答案

| TC-ID | covers (SC) | Type | Title | Priority |
|-------|-------------|------|-------|----------|
| TC-API-FUNCTIONAL-007 | SC-86 | API | 比较综合出题与单独练习的答案 | P0 |
| TC-API-FUNCTIONAL-008 | SC-86 | API | 核对答案文档中的等式 | P0 |
| TC-UI-FUNCTIONAL-002 | SC-86 | UI | 查看综合出题的预览答案 | P0 |

### SC-87：题目的出题方式和数字范围不变且不受详解影响

| TC-ID | covers (SC) | Type | Title | Priority |
|-------|-------------|------|-------|----------|
| TC-API-FUNCTIONAL-009 | SC-87 | API | 比较算式与修改前的对照 | P0 |
| TC-API-FUNCTIONAL-010 | SC-87 | API | 比较带详解与不带详解的题目 | P0 |

### SC-88：大量随机题目中没有未化简的答案

| TC-ID | covers (SC) | Type | Title | Priority |
|-------|-------------|------|-------|----------|
| TC-API-BOUNDARY-001 | SC-88 | API | 抽查 133 种题型各 5000 道 | P0 |

---

## 公用约定

### 约定 1：怎样取到指定的示例题

题目是随机的，没有按算式出题的方法。做法：用固定种子构造生成器，对指定题型反复调用 `generateSingle`，直到示例算式全部出现；每种题型最多 500 万道，找齐就停。

- 同一算式每次出现，答案都要等于期望值。
- 到上限仍有算式没出现，用例判失败，并写明缺哪一个；不能跳过。

### 约定 2：14 种题型

同分母分数加法口算、同分母分数减法口算、一位小数加法口算、一位小数减法口算、两位小数加法口算、两位小数减法口算、小数移动小数点乘除法、分数加减混合运算口算、求一个数的倒数口算、分数除法口算、化简比与求比值口算、百分数与小数分数互化、合并同类项口算、二次根式乘除法口算。

### 约定 3：独立验算

测试只看算式，自己算出结果并写成最简形式，不调用产品里的化简方法。

| 算式的样子 | 怎么算 | 怎么写（ALG-003） |
|-----------|--------|------------------|
| 只含整数、`a/b` 和 ＋ － × ÷，且至少有一个 `a/b` | `a/b` 当作一个数，先乘除后加减，用整数分子分母精确计算 | 第 1 条：0 写 `0`，能整除写整数，否则约到最简 |
| `a/b的倒数＝` | 交换分子分母 | 第 1 条 |
| `a : b 化简＝` | 两项同除以最大公因数 | 第 2 条 |
| `ma＋na＝`，m、n 可为负 | m + n | 第 3 条：1 写 `a`，-1 写 `-a` |
| `√a×√b＝` | 被开方数相乘，开出最大的完全平方因数 | 第 4 条 |
| 两个数加减乘除，且至少有一个小数 | 用精确小数计算，不用 double | 第 5 条：去掉末尾的 0，不用科学计数法 |
| `p%化为小数＝` | p 除以 100，精确小数 | 第 5 条 |

综合出题中不符合上表的算式跳过，由 TC-API-BOUNDARY-001 检查写法。

小数除以 10 或 100 时按精确结果写，如 `8.89÷10＝0.889`（ALG-004 示例），不按题面的两位小数取舍。

### 约定 4：最简写法检查

对答案文字查下面几类问题，任何一类命中就算不合格。数字只认 `0-9`，不认上标数字。

```text
A 分数未约分  ：(?<![0-9√.])([0-9]+)/([0-9]+)      两数的最大公因数大于 1
A 带根号的分数：([0-9]+)√[0-9]+/([0-9]+)           根号前的数与分母的最大公因数大于 1
B 分母为 1    ：/1(?![0-9])
C 比未化简    ：([0-9]+):([0-9]+)                  两数的最大公因数大于 1
D 根式未化简  ：√([0-9]+)                          被开方数是 0、1，或能被大于 1 的完全平方数整除
E 系数 1 没省 ：(?<![0-9.])1(?=[a-zA-Z√])
F 小数多余的 0：[0-9]+\.[0-9]*0(?![0-9]) 或 [0-9]+\.(?![0-9])
G 科学计数法  ：[0-9][eE][+-]?[0-9]
```

正式检查前，先用下面两组文字检查规则本身：

- **必须合格**：`10`、`-10a`、`10a`、`11a`、`x＝10`、`√3/2`、`√2/2`、`√3/3`、`0.05`、`1.05`、`1/10`、`1/64`、`2√2`、`10√3`、`1:2`、`±11`、`0或1`、`(1,3)`、`x²＋10x＋25`、`a⁷`、`a－b`、`m/p`
- **必须不合格**：`2/4`、`6/6`、`0/6`、`3/1`、`4:8`、`√8`、`√4`、`√1`、`2√2/2`、`1a`、`-1a`、`1√2`、`0.60`、`889.0`、`7.00`、`1.0E-4`

`√2/2` 里的 2 在根号里，不能和分母约分，所以 A 类要排除紧跟在 `√` 后面的数。

---

## form=api 详细规格（`TC-API-{focus}-{序号}`）

### TC-API-FUNCTIONAL-001

- **Title**: 核对化简比示例
- **covers (SC)**: SC-81
- **Preconditions**: 用固定种子构造 `QuestionGenerator`；题型为「化简比与求比值口算」
- **Steps**: 按约定 1 取到 `4 : 8 化简＝`
- **Then→断言**: ✅ 答案是 `1:2` → `getAnswer()` 等于 `1:2`
- **断言**:
  - `getAnswer()` 等于 `1:2`
  - `getFullEquation()` 等于 `4 : 8 化简＝1:2`
- **Script Path**: `src/test/java/com/mathquestion/generator/SimplestAnswerTest.java`，用例名含 `TC-API-FUNCTIONAL-001`，标注 `SC-81`

### TC-API-FUNCTIONAL-002

- **Title**: 核对分数示例
- **covers (SC)**: SC-82
- **Preconditions**: 用固定种子构造 `QuestionGenerator`
- **Steps**: 按约定 1 取到下表的 10 个算式
- **Then→断言**: ✅ 最简分数或整数 → 逐行核对 `getAnswer()`
- **断言**:

| 题型 | 算式 | `getAnswer()` |
|------|------|---------------|
| 同分母分数加法口算 | `1/4＋1/4＝` | `1/2` |
| 同分母分数减法口算 | `3/6－3/6＝` | `0` |
| 同分母分数减法口算 | `7/8－3/8＝` | `1/2` |
| 同分母分数加法口算 | `5/10＋5/10＝` | `1` |
| 分数加减混合运算口算 | `1－1/6－2/6＝` | `1/2` |
| 分数加减混合运算口算 | `3/5＋3/5－1/5＝` | `1` |
| 分数除法口算 | `2/2÷2＝` | `1/2` |
| 分数除法口算 | `6/3÷2＝` | `1` |
| 求一个数的倒数口算 | `2/6的倒数＝` | `3` |
| 求一个数的倒数口算 | `4/6的倒数＝` | `3/2` |

- **Script Path**: `src/test/java/com/mathquestion/generator/SimplestAnswerTest.java`，用例名含 `TC-API-FUNCTIONAL-002`，标注 `SC-82`

### TC-API-FUNCTIONAL-003

- **Title**: 核对合并同类项示例
- **covers (SC)**: SC-83
- **Preconditions**: 用固定种子构造 `QuestionGenerator`；题型为「合并同类项口算」
- **Steps**: 按约定 1 取到 `3a＋-2a＝` 和 `2a＋-3a＝`
- **Then→断言**: ✅ 依次是 `a` 和 `-a` → 逐条核对 `getAnswer()`
- **断言**:
  - `3a＋-2a＝` 的答案等于 `a`
  - `2a＋-3a＝` 的答案等于 `-a`
- **Script Path**: `src/test/java/com/mathquestion/generator/SimplestAnswerTest.java`，用例名含 `TC-API-FUNCTIONAL-003`，标注 `SC-83`

### TC-API-FUNCTIONAL-004

- **Title**: 核对二次根式乘法示例
- **covers (SC)**: SC-84
- **Preconditions**: 用固定种子构造 `QuestionGenerator`；题型为「二次根式乘除法口算」
- **Steps**: 按约定 1 取到 `√2×√2＝`、`√2×√4＝`、`√2×√3＝`
- **Then→断言**: ✅ 依次是 `2`、`2√2`、`√6` → 逐条核对 `getAnswer()`
- **断言**:
  - `√2×√2＝` 的答案等于 `2`
  - `√2×√4＝` 的答案等于 `2√2`
  - `√2×√3＝` 的答案等于 `√6`
- **Script Path**: `src/test/java/com/mathquestion/generator/SimplestAnswerTest.java`，用例名含 `TC-API-FUNCTIONAL-004`，标注 `SC-84`

### TC-API-FUNCTIONAL-005

- **Title**: 核对小数示例
- **covers (SC)**: SC-85
- **Preconditions**: 用固定种子构造 `QuestionGenerator`
- **Steps**: 按约定 1 取到下表的 6 个算式
- **Then→断言**: ✅ 没有多余的 0、整数写整数 → 逐行核对 `getAnswer()`
- **断言**:

| 题型 | 算式 | `getAnswer()` |
|------|------|---------------|
| 一位小数加法口算 | `3.5＋3.5＝` | `7` |
| 一位小数减法口算 | `5.2－3.2＝` | `2` |
| 两位小数加法口算 | `0.25＋0.35＝` | `0.6` |
| 两位小数减法口算 | `1.75－0.75＝` | `1` |
| 小数移动小数点乘除法 | `8.89×100＝` | `889` |
| 百分数与小数分数互化 | `10%化为小数＝` | `0.1` |

- **Script Path**: `src/test/java/com/mathquestion/generator/SimplestAnswerTest.java`，用例名含 `TC-API-FUNCTIONAL-005`，标注 `SC-85`

### TC-API-FUNCTIONAL-006

- **Title**: 独立验算 14 种题型的随机题
- **covers (SC)**: SC-81, SC-82, SC-83, SC-84, SC-85
- **Preconditions**: 用固定种子构造 `QuestionGenerator`；题型为约定 2 的 14 种
- **Steps**:
  1. 先用 SC-81 ~ SC-85 的 22 道示例检查验算方法本身，结果须与规格相同
  2. 每种题型调用 `generateBatch(type, 5000)`
  3. 按约定 3 逐题算出最简写法
- **断言**:
  - 每种题型返回 5000 道
  - 14 种题型的每个算式都能被约定 3 识别，没有跳过的题
  - 每题 `getAnswer()` 与独立结果逐字相同；不同时写出题型、算式、期望和实际
- **Script Path**: `src/test/java/com/mathquestion/generator/SimplestAnswerTest.java`，用例名含 `TC-API-FUNCTIONAL-006`，标注 `SC-81` ~ `SC-85`

### TC-API-FUNCTIONAL-007

- **Title**: 比较综合出题与单独练习的答案
- **covers (SC)**: SC-86
- **Preconditions**: 用固定种子构造 `QuestionGenerator`
- **Steps**:
  1. 约定 2 的 14 种题型各出 5000 道，记下「算式 → 答案」
  2. 8 种综合练习各出 5000 道：三年级上学期、三年级下学期、五年级上学期、五年级下学期、六年级上学期、六年级下学期、七年级上学期、八年级下学期
  3. 三、五、六、七、八年级的年级综合各出 5000 道（`generateGradeMixedBatch`）
- **Then→断言**: ✅ 写法与单独练习相同 → 同一算式比较答案，并逐题独立验算
- **断言**:
  - 每组综合题与第 1 步至少有一个相同算式，且相同算式的答案都相同
  - 每组综合题中能被约定 3 识别的题，答案都与独立结果相同
  - 该学期或年级包含的 14 种题型的算式样子，每种至少出现一次，避免没抽到也算通过
- **Script Path**: `src/test/java/com/mathquestion/generator/SimplestAnswerTest.java`，用例名含 `TC-API-FUNCTIONAL-007`，标注 `SC-86`

### TC-API-FUNCTIONAL-008

- **Title**: 核对答案文档中的等式
- **covers (SC)**: SC-86
- **Preconditions**: 用固定种子构造 `QuestionGenerator`；临时目录可写
- **Steps**:
  1. 准备三组题，每组 100 道：单独练习「化简比与求比值口算」、综合练习「六年级上学期综合练习」、「八年级综合」
  2. 每组导出到各自的临时目录：导出答案、不带详解；第三组按年级综合导出
  3. 解压答案文档，读 `word/document.xml` 的表格，按顺序把每个单元格还原成文字，分数还原成「分子/分母」
- **Then→断言**: ✅ 答案文档显示这个写法 → 单元格文字与完整等式比较；预览部分由 TC-UI-FUNCTIONAL-002 验证
- **断言**:
  - 三个答案文档依次名为 `六年级上册_答案.docx`、`六年级上册_答案.docx`、`八年级综合_答案.docx`，都存在且能解压
  - 每个文档有内容的单元格数等于 100
  - 第 i 个单元格的文字等于第 i 题的 `getFullEquation()`
  - 单元格中能被约定 3 识别的等式，答案与独立结果相同
- **Script Path**: `src/test/java/com/mathquestion/generator/SimplestAnswerTest.java`，用例名含 `TC-API-FUNCTIONAL-008`，标注 `SC-86`

### TC-API-FUNCTIONAL-009

- **Title**: 比较算式与修改前的对照
- **covers (SC)**: SC-87
- **Preconditions**: `src/test/resources/` 下有对照文件，由未修改答案写法的代码生成，记录种子、每种题型的题数和算式。对照文件不能用修改后的代码重新生成
- **Steps**:
  1. 读对照文件
  2. 每种题型按生成对照时的同一方式构造生成器、使用同一种子和题数重新出题
- **Then→断言**: ✅ 一到九年级每种题型的算式都与对照相同 → 逐题比较 `getExpression()`
- **断言**:
  - 对照文件含 133 种题型，每种的题数大于 0
  - 每种题型的题数与对照相同，第 i 题的 `getExpression()` 与对照第 i 条逐字相同
  - 只比较算式，不比较答案
- **Script Path**: `src/test/java/com/mathquestion/generator/BaselineCompareTest.java`，方法 `expressionsMatchBaseline`，用例名含 `TC-API-FUNCTIONAL-009`，标注 `SC-87`

### TC-API-FUNCTIONAL-010

- **Title**: 比较带详解与不带详解的题目
- **covers (SC)**: SC-87
- **Preconditions**: 五到九年级 57 种题型；临时目录可写。出题方法没有「是否带详解」的参数，勾选只在导出时传入（decisions.md ADR-01），所以每次出题后要接着导出
- **Steps**:
  1. 每种题型用固定种子构造生成器 A，出 100 道，记下算式和答案，再按「导出答案、带详解」导出
  2. 用同一种子构造生成器 B，出 100 道，记下算式和答案，再按「导出答案、不带详解」导出
  3. A、B 各自接着再出 100 道
- **Then→断言**: ✅ 勾选和不勾选得到的算式和答案逐题相同 → 逐题比较
- **断言**:
  - 参加比较的题型数等于 57
  - 导出前后，两组题各自的算式和答案没有变化
  - 前 100 道和后 100 道，A 与 B 的 `getExpression()`、`getAnswer()` 逐题相同
- **Script Path**: `src/test/java/com/mathquestion/generator/BaselineCompareTest.java`，用例名含 `TC-API-FUNCTIONAL-010`，标注 `SC-87`

### TC-API-BOUNDARY-001

- **Title**: 抽查 133 种题型各 5000 道
- **covers (SC)**: SC-88
- **Preconditions**: 用固定种子构造 `QuestionGenerator`；题型取 `QuestionType` 的全部常量
- **Steps**:
  1. 用约定 4 的两组文字检查规则本身
  2. 每种题型调用 `generateBatch(type, 5000)`
  3. 按约定 4 逐个检查答案
- **Then→断言**:
  - ✅ 没有未约分的分数或分母为 1 的分数 → A、B 类命中数为 0
  - ✅ 没有未化简的比、根式、没省略的系数 1、小数末尾多余的 0 → C、D、E、F 类命中数为 0
- **断言**:
  - 「必须合格」的 22 条都不命中，「必须不合格」的 16 条都命中
  - 题型数等于 133，题目总数等于 665000，答案都不为空
  - A ~ G 各类命中数都等于 0；不为 0 时写出题型、算式、答案和类别
- **Script Path**: `src/test/java/com/mathquestion/generator/SimplestAnswerTest.java`，方法 `allTypesGiveSimplestAnswers`，用例名含 `TC-API-BOUNDARY-001`，标注 `SC-88`

### TC-API-BOUNDARY-002

- **Title**: 核对边界结果的写法
- **covers (SC)**: SC-82, SC-83, SC-84, SC-85
- **Preconditions**: 用固定种子构造 `QuestionGenerator`
- **Steps**: 按约定 1 取到下表的算式
- **断言**（期望值按 ALG-003 计算）:

| 题型 | 算式 | `getAnswer()` | 边界 |
|------|------|---------------|------|
| 同分母分数减法口算 | `3/3－3/3＝` | `0` | 差为 0 |
| 同分母分数加法口算 | `1/3＋2/3＝` | `1` | 和等于分母 |
| 合并同类项口算 | `3a＋7a＝` | `10a` | 以 1 开头但不是系数 1 |
| 合并同类项口算 | `-3a＋-7a＝` | `-10a` | 同上，负数 |
| 二次根式乘除法口算 | `√4×√4＝` | `4` | 根号全部开尽 |
| 二次根式乘除法口算 | `√3×√4＝` | `2√3` | 只开出一部分 |
| 小数乘整数与小数口算 | `0.1×0.5＝` | `0.05` | 中间的 0 要保留 |
| 小数移动小数点乘除法 | `0.1÷100＝` | `0.001` | 不用科学计数法，不按两位小数取舍 |

- **Script Path**: `src/test/java/com/mathquestion/generator/SimplestAnswerTest.java`，用例名含 `TC-API-BOUNDARY-002`，标注 `SC-82` ~ `SC-85`

---

## form=ui 详细规格（`TC-UI-{focus}-{序号}`）

> 预览里的分数是上下结构，读取时把分子、分母还原成「分子/分母」，再与前后文字按顺序连成完整等式。

### TC-UI-FUNCTIONAL-001

- **Title**: 查看单独练习的预览答案
- **covers (SC)**: SC-81, SC-82, SC-83, SC-84, SC-85
- **Preconditions**: 应用已启动并位于首页；保存目录设为本用例的临时目录
- **Steps**: 对下表每种题型执行一遍
  1. 在首页选学期，再选题型，进入参数输入页
  2. 输入每页 100 题、1 页，点「确 定」
  3. 在结果页点「👁 实时预览题目」，切到「参考答案」页签
  4. 读出全部等式，关闭弹窗，回到首页

| 写法 | 学期 | 题型 |
|------|------|------|
| 比 | 六年级上册 | 化简比与求比值口算 |
| 分数 | 三年级上册 | 同分母分数减法口算 |
| 系数 | 七年级上册 | 合并同类项口算 |
| 根式 | 八年级下册 | 二次根式乘除法口算 |
| 小数 | 五年级上册 | 小数移动小数点乘除法 |

- **断言**:
  - 每种题型显示 100 个等式
  - 每个等式「＝」后面的文字与约定 3 的独立结果相同
  - 每个答案按约定 4 检查都合格
  - 不写死某一道题，因为界面上的题目是随机的
- **Script Path**: `src/test/java/com/mathquestion/ui/MainViewExplanationUiTest.java`，用例名含 `TC-UI-FUNCTIONAL-001 [simplest-form-answers]`；补充手工用例 `manual-cases.md#MTC-UI-001` ~ `MTC-UI-005`

### TC-UI-FUNCTIONAL-002

- **Title**: 查看综合出题的预览答案
- **covers (SC)**: SC-86
- **Preconditions**: 应用已启动并位于首页；保存目录设为本用例的临时目录
- **Steps**:
  1. 选「六年级上册」的「六年级上学期综合练习」，每页 200 题、1 页，点「确 定」
  2. 点「👁 实时预览题目」，切到「参考答案」页签，读出全部等式后关闭
  3. 回到首页，点八年级的「年级综合」，每页 200 题、1 页，点「确 定」，再按第 2 步读取
- **Then→断言**: ✅ 预览的参考答案显示这个写法 → 逐个等式核对；答案文档由 TC-API-FUNCTIONAL-008 验证
- **断言**:
  - 两次预览各显示 200 个等式
  - 能被约定 3 识别的等式，「＝」后面的文字与独立结果相同
  - 全部答案按约定 4 检查都合格
  - 第一次至少有一道化简比题，第二次至少有一道二次根式乘法题；没抽到时重新生成，最多 5 次，仍没有则判失败
- **Script Path**: `src/test/java/com/mathquestion/ui/MainViewExplanationUiTest.java`，用例名含 `TC-UI-FUNCTIONAL-002 [simplest-form-answers]`；补充手工用例 `manual-cases.md#MTC-UI-006`

---

## Extension TC（gherkin 外补强）

（无）

---

## 覆盖率统计

### 矩阵：focus × form

| focus \ form | api | ui |
|--------------|-----|-----|
| functional | TP-API-FUNCTIONAL-001 ~ 010；TC-API-FUNCTIONAL-001 ~ 010 | TP-UI-FUNCTIONAL-001, 002；TC-UI-FUNCTIONAL-001, 002 |
| boundary | TP-API-BOUNDARY-001, 002；TC-API-BOUNDARY-001, 002 | N/A(见 gap 检查说明) |
| security | N/A(见 gap 检查说明) | N/A(见 gap 检查说明) |
| idempotent | N/A(见 gap 检查说明) | N/A(见 gap 检查说明) |
| exception | N/A(见 gap 检查说明) | N/A(见 gap 检查说明) |
| performance | N/A(见 gap 检查说明) | N/A(见 gap 检查说明) |

### 硬下限校验

| 维度 | 新增/修改数（分母） | 当前主表合计（不含 Extension） | 状态 |
|------|------------------|------------------------------|------|
| `form=api` ≥ 分片涉及端点数 | 0（gherkin 没有 `# 端点:` 行，contracts.md 声明端点数 0） | 12 | 通过（12 ≥ 0） |
| `form=ui` ≥ max(分片页面数, ui_facing BH 数) | 1（分片名没有 `pc-`/`h5-` 前缀，页面数 0；SC-86 含预览显示，ui_facing 数 1） | 2 | 通过（2 ≥ 1） |
| （多租户）`focus=security` × `form=api` ≥ 3 | 0（单机应用，没有租户） | 0 | 不适用 |

### gap 检查说明（覆盖率铁律段）

- `boundary / ui` = `N/A`：本分片的边界是答案数值，界面不能指定算式；题量和页数的边界属于参数输入页。
- `security / api`、`security / ui` = `N/A`：单机应用，预览页权限为 public，不涉及跨租户操作和角色分级。
- `idempotent / api` = `N/A`：出题没有持久化和计数，重复调用不会叠加；同种子重复性在 TC-API-FUNCTIONAL-010 验证。
- `idempotent / ui` = `N/A`：预览只读取已生成的题目，没有会叠加的操作。
- `exception / api` = `N/A`：进程内计算，`_index.md`「外部服务依赖」为无；详解构造出错属于详解分片。
- `exception / ui` = `N/A`：SC-81 ~ SC-88 没有失败提示类行为。
- `performance / api`、`performance / ui` = `N/A`：gherkin 和 decisions 未对答案化简提性能要求。
- SC-87 不适用 form=ui：界面没有随机种子输入，两次生成的题目本来就不同。
- SC-88 不适用 form=ui：665000 道题无法在界面逐题读取。

SC-NN 覆盖率：8 / 8。Extension TC 数：0。

黑盒方法：等价类（五类答案写法各有用例）、边界值（TC-API-BOUNDARY-002）、错误猜测（根号内的数误约分、`10a` 误判、科学计数法、漏抽也算通过）。没有状态机，状态转换不适用。

---

## Supplementary Notes

### Test Data Uniqueness

没有业务唯一键。每条导出用例使用自己的临时目录，不会读到别的用例的文件。随机种子写成固定值，失败时可以重现。

### Environment Identifier

文档不含域名、IP、URL 或环境标识。

### Cleanup Strategy

- 出题用例只用内存，无需清理。
- 导出和界面用例结束后删除自己的临时目录，不使用默认保存目录。

---
