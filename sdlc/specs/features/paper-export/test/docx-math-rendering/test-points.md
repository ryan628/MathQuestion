---
test_id_version: v2
derived_from_gherkin_hash: ca69fb1f97abadfc0cd6a68ddc6039bcb030937692b4cff7cb40989f69c79884
---

# 测试点清单

Feature：paper-export（分片 docx-math-rendering，SC-17 ~ SC-21）
生成时间：2026-12-29

> 编号格式 `TP-{FORM}-{FOCUS}-xxx`（FORM ∈ {api, ui}，FOCUS 闭集见插件 `knowledge/test/test-id-taxonomy.md`）。
>
> `covers (SC)` 列反指 `behaviors/docx-math-rendering.gherkin` 的 SC-NN。
>
> 本项目为单机桌面应用，无 HTTP 端点：`form=api` 指**进程内公开 API 真实导出文件 + 解压核对**（JUnit 5）；`form=ui` 指**操作 JavaFX 真实窗口后核对导出的文件**（TestFX）。
>
> 重点是 SC-20、SC-21：深红色从答案表扩到详解里的完整等式，依据和步骤是黑色。SC-17 ~ SC-19 行为没变，只作回归。详解段的分栏、分组、字号、题号由分片 answer-explanation-export 负责，这里不重复。

## 知识来源

> **知识来源**
> - `[知识库无对应记录，依赖需求文档]`：本项目无独立领域知识库目录，期望值全部取自本 Feature 的 specs。
> - `sdlc/specs/features/paper-export/algorithms.md#ALG-002` → 普通文本与真分式的写法、字体、分子分母字号、答案颜色
> - `sdlc/specs/features/paper-export/algorithms.md#ALG-004` → 详解里等式为深红、依据和步骤为黑色；`tan30°` 示例
> - `sdlc/specs/features/paper-export/contracts.md#DOCX 固定文本与版式常量`、`#题号与详解段` → 着色范围、常规与紧凑排版的算式字号

## 信源清单

<!-- sources-manifest:begin -->
### feat-answer-explanation @ 2026-12-29

- specs：`sdlc/specs/features/paper-export/behaviors/docx-math-rendering.gherkin#SC-17 ~ SC-21`（主输入，sha256 见 frontmatter）
- specs：`sdlc/specs/features/paper-export/algorithms.md#ALG-002`、`#ALG-004`
- specs：`sdlc/specs/features/paper-export/contracts.md#DOCX 固定文本与版式常量`、`#题号与详解段`
- specs：`sdlc/specs/features/question-generation/contracts.md#Question`、`#详解`（只用来构造样例题）
- specs：`sdlc/specs/features/paper-export/ui/views/_index.md`（本 Feature 无独立页面）
<!-- sources-manifest:end -->

## 样例题

> 用公开构造器 `Question(算式, 答案, 详解)` 直接造题，内容固定，不依赖随机出题。

| 代号 | 算式 | 答案 | 详解（依据 / 步骤） |
|------|------|------|------|
| 甲 | `3＋5＝` | `8` | 加法的意义 / `3＋5＝8` |
| 乙 | `1/2＋1/4＝` | `3/4` | 不需要 |
| 丙 | `2＋1/2×3＝` | `7/2` | 不需要 |
| 丁 | `tan30°＝` | `√3/3` | 照抄 ALG-004 示例，步骤里含 `1/√3` 和 `√3/3` |
| 戊 | `0.5×4＝` | `2` | 小数乘法的计算法则 / `0.5×4＝1/2×4＝2` |

**黑色的判定**：文字没有颜色标记，或颜色为 `000000`、`auto`。

## 测试点总览

| TP-ID | covers (SC) | 验证条件摘要 | 期望结果摘要 | form | 来源 |
|-------|-------------|------------|------------|------|------|
| TP-API-FUNCTIONAL-001 | SC-17 | 题目卷导出甲题 | 普通文本、规范字体、无公式对象 | api | ALG-002 步骤 1 |
| TP-UI-FUNCTIONAL-001 | SC-17 | 界面导出不含分数的题型 | 题目为普通文本、规范字体 | ui | SC-17 |
| TP-API-FUNCTIONAL-002 | SC-18 | 题目卷导出乙题 | 分数为带横线的上下分式，字号小 1 半磅 | api | ALG-002 步骤 2 |
| TP-API-BOUNDARY-001 | SC-18 | 一页 80 题，题首就是分数且一题两个分数 | 每题两个分式，字号 19 / 18，题首没有空文字 | api | ALG-002 边界与示例 |
| TP-UI-FUNCTIONAL-002 | SC-18 | 界面导出含分数的题型 | 每题都有上下分式，没有写成 a/b 的文字 | ui | SC-18 |
| TP-API-FUNCTIONAL-003 | SC-19 | 题目卷导出丙题 | 依次为 `2＋`、分式、`×3＝` | api | ALG-002 步骤 2.3、2.4 |
| TP-UI-FUNCTIONAL-003 | SC-19 | 界面导出分数与整数混合的题型 | 试卷每题与答案表同题的开头一致 | ui | SC-19 |
| TP-API-FUNCTIONAL-004 | SC-20 | 答案表里的甲题，带与不带详解各一次 | 完整等式都是 `B22222` | api | contracts.md 答案着色 |
| TP-API-FUNCTIONAL-005 | SC-20 | 详解里的甲题 | 完整等式 `B22222`，依据和步骤黑色 | api | contracts.md 答案着色 / 详解颜色 |
| TP-UI-FUNCTIONAL-004 | SC-20 | 界面勾选详解，导出不含分数的题型 | 答案表和详解的等式深红，依据和步骤黑色 | ui | SC-20 |
| TP-API-FUNCTIONAL-006 | SC-21 | 答案表里的乙题，带与不带详解各一次 | 分子、分母和其余文字都是 `B22222` | api | ALG-002 步骤 3 |
| TP-API-FUNCTIONAL-007 | SC-21 | 详解里的丁题 | 等式的分子分母 `B22222`，步骤里的分子分母黑色 | api | ALG-004 步骤 3、示例 |
| TP-UI-FUNCTIONAL-005 | SC-21 | 界面勾选详解，导出含分数的题型 | 答案表和详解等式的分子分母深红，步骤的黑色 | ui | SC-21 |
| TP-API-BOUNDARY-002 | SC-20, SC-21 | 同一页有丁题和戊题，戊题只有步骤含分数 | 两题等式都深红，两题步骤都黑色 | api | contracts.md 答案着色（REVIEW-SUPPLEMENT-MATRIX-GAP） |

---

## SC-17：不含分数的算式按普通数学文本渲染

### TP-API-FUNCTIONAL-001 普通算式写成普通文本

> covers (SC): SC-17

- **验证条件**：导出只含甲题的题目卷，不带详解，解压读取 `word/document.xml`。
- **期望结果**：甲题单元格的文字为 `3＋5＝`；西文字体 `Times New Roman`、中文字体 `SimSun`、字号 22；单元格内没有 `m:oMath`；没有 `B22222`。
- **form**：api（focus = functional）
- **来源**：algorithms.md ALG-002 步骤 1；contracts.md 常规排版行

### TP-UI-FUNCTIONAL-001 界面导出普通题型

> covers (SC): SC-17

- **验证条件**：界面选「三年级上册」「整十整百数乘一位数」，生成试卷。
- **期望结果**：试卷每道题都是普通文本，字体为 `Times New Roman` / `SimSun`，没有公式对象。
- **form**：ui（focus = functional）
- **来源**：docx-math-rendering.gherkin SC-17；algorithms.md ALG-002 步骤 1

---

## SC-18：含分数的算式渲染为上下真分式

### TP-API-FUNCTIONAL-002 分数写成上下分式

> covers (SC): SC-18

- **验证条件**：导出只含乙题的题目卷，不带详解，解压核对。
- **期望结果**：单元格内有一个 `m:oMath`，其中两个 `m:f`，类型都是 `bar`；分子分母依次为 1 和 2、1 和 4；分子分母字号 21，其余文字字号 22；文字里没有 `/`。
- **form**：api（focus = functional）
- **来源**：algorithms.md ALG-002 步骤 2.1 ~ 2.3；contracts.md 常规排版行

### TP-API-BOUNDARY-001 紧凑排版下一题两个分数且分数在题首

> covers (SC): SC-18

- **验证条件**：一页 80 道乙题，导出题目卷。
- **期望结果**：共 160 个分式；每题依次为分式 1/2、`＋`、分式 1/4、`＝`；普通文字字号 19，分子分母字号 18；第一个分式前没有空文字。
- **form**：api（focus = boundary）
- **来源**：algorithms.md ALG-002 边界（多个分数、分数位于文本首尾）与示例；contracts.md 紧凑排版行（题目数 ≥ 80）

### TP-UI-FUNCTIONAL-002 界面导出分数题型

> covers (SC): SC-18

- **验证条件**：界面选「六年级上册」「分数乘整数口算」，生成试卷。
- **期望结果**：每道题至少有一个上下分式，题目文字里没有 `/`。
- **form**：ui（focus = functional）
- **来源**：docx-math-rendering.gherkin SC-18

---

## SC-19：分数前后的算式文本原样保留

### TP-API-FUNCTIONAL-003 分数前后的文字顺序不变

> covers (SC): SC-19

- **验证条件**：导出只含丙题的题目卷，按出现顺序读出单元格内容。
- **期望结果**：依次为文字 `2＋`、分式（分子 1、分母 2）、文字 `×3＝`，没有多余或缺少的内容。
- **form**：api（focus = functional）
- **来源**：algorithms.md ALG-002 步骤 2.3.1、2.3.2、2.4

### TP-UI-FUNCTIONAL-003 界面导出的试卷与答案表同题一致

> covers (SC): SC-19

- **验证条件**：界面选「六年级上册」「分数乘整数口算」，勾选「同时导出答案」，生成；把两份文件的分式都按「分子/分母」读成一行文字。
- **期望结果**：答案表每一题的文字都以试卷同一位置的题目文字开头。
- **form**：ui（focus = functional）
- **来源**：docx-math-rendering.gherkin SC-19；algorithms.md ALG-001 步骤 2.8.2（试卷取算式，答案取完整等式）

---

## SC-20：答案卷的普通算式文字显示为深红色

### TP-API-FUNCTIONAL-004 答案表的普通等式为深红

> covers (SC): SC-20

- **验证条件**：同一道甲题导出答案文档两次：不带详解、带详解。
- **期望结果**：两次的答案表里，组成 `3＋5＝8` 的文字颜色都是 `B22222`。
- **form**：api（focus = functional）
- **来源**：docx-math-rendering.gherkin SC-20；contracts.md 答案着色行

### TP-API-FUNCTIONAL-005 详解的普通等式为深红，依据和步骤为黑色

> covers (SC): SC-20

- **验证条件**：甲题带详解导出答案文档，读取详解里这道题的三段：等式、依据、步骤。
- **期望结果**：等式段组成 `3＋5＝8` 的文字颜色为 `B22222`；依据段和步骤段的全部文字为黑色。
- **form**：api（focus = functional）
- **来源**：docx-math-rendering.gherkin SC-20；contracts.md 答案着色行、详解颜色行

### TP-UI-FUNCTIONAL-004 界面勾选详解后普通等式的颜色

> covers (SC): SC-20

- **验证条件**：界面选「五年级上册」「两位小数加法口算」，勾选「同时导出答案」和「详解」，生成。
- **期望结果**：答案表和详解里每题的完整等式都是 `B22222`；依据和步骤为黑色。
- **form**：ui（focus = functional）
- **来源**：docx-math-rendering.gherkin SC-20；contracts.md 答案着色行

---

## SC-21：答案卷真分式的分子与分母显示为深红色

### TP-API-FUNCTIONAL-006 答案表的分子分母为深红

> covers (SC): SC-21

- **验证条件**：同一道乙题导出答案文档两次：不带详解、带详解。
- **期望结果**：两次的答案表里都有三个分式（1/2、1/4、3/4），分子、分母和 `＋`、`＝` 的颜色都是 `B22222`。
- **form**：api（focus = functional）
- **来源**：docx-math-rendering.gherkin SC-21；algorithms.md ALG-002 步骤 3；contracts.md 答案着色行

### TP-API-FUNCTIONAL-007 详解等式的分子分母为深红，步骤的为黑色

> covers (SC): SC-21

- **验证条件**：丁题带详解导出答案文档，读取详解里的等式段和步骤段。
- **期望结果**：等式段的分式分子 `√3`、分母 `3` 颜色为 `B22222`；步骤段有两个分式（1/√3、√3/3），分子分母都是黑色。
- **form**：api（focus = functional）
- **来源**：docx-math-rendering.gherkin SC-21；algorithms.md ALG-004 步骤 3.1、3.3、5 与示例

### TP-API-BOUNDARY-002 同一页混排时颜色互不影响

> covers (SC): SC-20, SC-21
> 标注：REVIEW-SUPPLEMENT-MATRIX-GAP（test-review 视角 B 回写）

- **验证条件**：同一页依次放丁题和戊题，带详解导出答案文档。戊题的等式不含分数，步骤含分数 1/2。
- **期望结果**：答案表和详解里两题的完整等式都是 `B22222`；两题的依据、步骤都是黑色，包括戊题步骤里 1/2 的分子和分母。
- **form**：api（focus = boundary）
- **来源**：contracts.md 答案着色行（只有完整等式是深红，依据和步骤为黑色）

### TP-UI-FUNCTIONAL-005 界面勾选详解后分子分母的颜色

> covers (SC): SC-21

- **验证条件**：界面选「六年级上册」「分数乘整数口算」，勾选「同时导出答案」和「详解」，生成。
- **期望结果**：答案表和详解里完整等式的分子分母都是 `B22222`；依据和步骤里的分子分母为黑色。
- **form**：ui（focus = functional）
- **来源**：docx-math-rendering.gherkin SC-21；contracts.md 答案着色行

---

## Extension TP（gherkin 外补强）

（无）

---

## 覆盖率自检（focus × form 单张矩阵）

| focus \ form | api | ui |
|--------------|-----|-----|
| functional | TP-API-FUNCTIONAL-001 ~ 007 | TP-UI-FUNCTIONAL-001 ~ 005 |
| boundary | TP-API-BOUNDARY-001, 002 | N/A(见下) |
| security | N/A(见下) | N/A(见下) |
| idempotent | N/A(见下) | N/A(见下) |
| exception | N/A(见下) | N/A(见下) |
| performance | N/A(见下) | N/A(见下) |

### gap 检查说明（0 格依据）

- boundary / ui：SC-17 ~ SC-21 在界面上只有选题型和勾选两种操作，没有本分片的输入取值；题量的边界属于 desktop-ui。
- security / api、ui：单机桌面程序，没有登录、角色和租户；这五个场景只管文字写法和颜色。
- idempotent / api、ui：五个场景和 ALG-002 都没有写重复导出的规则，写法和颜色只由题目内容决定。
- exception / api：五个场景没有失败路径；导出目录建不了的报错由 answer-export 分片的 TC-API-EXCEPTION-001 覆盖。
- exception / ui：五个场景没有失败提示；导出失败的弹窗属于 desktop-ui。
- performance / api、ui：五个场景没有性能要求；最大题量是 answer-explanation-export 分片的 SC-34。
