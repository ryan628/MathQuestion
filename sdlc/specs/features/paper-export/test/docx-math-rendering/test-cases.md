---
test_id_version: v2
---

# 验收测试规格

> 生成自：`behaviors/docx-math-rendering.gherkin`（SC-17 ~ SC-21）+ `test/docx-math-rendering/test-points.md`
> 版本：2026-12-29
> Feature：paper-export（分片 docx-math-rendering）

> 编号格式 `TC-{FORM}-{FOCUS}-xxx`（FORM ∈ {api, ui}，FOCUS 闭集见插件 `knowledge/test/test-id-taxonomy.md`）。
>
> `covers (SC)` 列反指 `behaviors/docx-math-rendering.gherkin` 的 SC-NN。
>
> 本项目是单机桌面应用，无 HTTP 端点：`form=api` = 进程内公开 API 真实导出文件 + 解压核对，用 JUnit 5；`form=ui` = 操作 JavaFX 真实窗口后核对导出的文件，用 TestFX。
>
> SC-20、SC-21 是本次改动（着色扩到详解的完整等式）；SC-17 ~ SC-19 是回归。详解段的版式见分片 answer-explanation-export。

## 知识来源

> **知识来源**
> - `[知识库无对应记录，依赖需求文档]`：本项目无独立领域知识库，期望值取自本 Feature 的 specs。
> - `sdlc/specs/features/paper-export/algorithms.md#ALG-002` → 普通文本与真分式的写法、字体、字号、颜色
> - `sdlc/specs/features/paper-export/algorithms.md#ALG-004` → 详解各段的颜色、`tan30°` 示例
> - `sdlc/specs/features/paper-export/contracts.md#DOCX 固定文本与版式常量`、`#题号与详解段` → 着色范围、算式字号

## 信源清单

<!-- sources-manifest:begin -->
### feat-answer-explanation @ 2026-12-29

- specs：`sdlc/specs/features/paper-export/behaviors/docx-math-rendering.gherkin#SC-17 ~ SC-21`
- specs：`sdlc/specs/features/paper-export/algorithms.md#ALG-001`、`#ALG-002`、`#ALG-004`
- specs：`sdlc/specs/features/paper-export/contracts.md#数据传递契约`、`#DOCX 固定文本与版式常量`、`#题号与详解段`
- specs：`sdlc/specs/features/question-generation/contracts.md#Question`、`#详解`（只用来构造样例题）
- specs：`sdlc/specs/features/desktop-ui/ui/views/pc-count-input.md`（「同时导出答案」「详解」两个勾选框）
- 同分片产物：`test/docx-math-rendering/test-points.md`、`test/docx-math-rendering/review-report.md`
- delivery 文档：`tasks.md`（测试类名 `ExportWithExplanationTest`、`MainViewExplanationUiTest`）
- code（只确认既有测试形态）：`src/test/java/com/mathquestion/generator/ExporterTest.java`、`src/test/java/com/mathquestion/ui/MainViewMixedModeUiTest.java`
<!-- sources-manifest:end -->

---

## BH form 适用性声明

> 五个场景在进程内 API 和界面两侧都能核对，下表取 `api` 作主声明；界面侧由 `TC-UI-*` 承接。

| BH-ID | form | 理由 |
|-------|------|------|
| SC-17 | api | 导出文件可解压核对；界面侧见 TC-UI-FUNCTIONAL-001 |
| SC-18 | api | 同上；界面侧见 TC-UI-FUNCTIONAL-002 |
| SC-19 | api | 同上；界面侧见 TC-UI-FUNCTIONAL-003 |
| SC-20 | api | 同上；界面侧见 TC-UI-FUNCTIONAL-004 |
| SC-21 | api | 同上；界面侧见 TC-UI-FUNCTIONAL-005 |

---

## Overview Table

> 全 TC 一览。

| ID | SC | Type | Title | Priority |
|----|----|------|-------|----------|
| TC-API-FUNCTIONAL-001 | SC-17 | API | 普通算式写成普通文本 | P1 |
| TC-UI-FUNCTIONAL-001 | SC-17 | UI | 界面导出普通题型 | P1 |
| TC-API-FUNCTIONAL-002 | SC-18 | API | 分数写成上下分式 | P1 |
| TC-API-BOUNDARY-001 | SC-18 | API | 紧凑排版下一题两个分数 | P1 |
| TC-UI-FUNCTIONAL-002 | SC-18 | UI | 界面导出分数题型 | P1 |
| TC-API-FUNCTIONAL-003 | SC-19 | API | 分数前后的文字顺序不变 | P1 |
| TC-UI-FUNCTIONAL-003 | SC-19 | UI | 试卷与答案表同题一致 | P1 |
| TC-API-FUNCTIONAL-004 | SC-20 | API | 答案表的普通等式为深红 | P0 |
| TC-API-FUNCTIONAL-005 | SC-20 | API | 详解的普通等式为深红且依据和步骤为黑色 | P0 |
| TC-UI-FUNCTIONAL-004 | SC-20 | UI | 界面勾选详解后普通等式的颜色 | P0 |
| TC-API-FUNCTIONAL-006 | SC-21 | API | 答案表的分子分母为深红 | P0 |
| TC-API-FUNCTIONAL-007 | SC-21 | API | 详解等式的分子分母为深红且步骤的为黑色 | P0 |
| TC-API-BOUNDARY-002 | SC-20, SC-21 | API | 同一页混排时颜色互不影响 | P0 |
| TC-UI-FUNCTIONAL-005 | SC-21 | UI | 界面勾选详解后分子分母的颜色 | P0 |

> Type 列闭集：`API` / `UI`；Priority 列闭集：`P0` / `P1`。

---

## 主表（按 SC-NN 顺序分组）

### SC-17：不含分数的算式按普通数学文本渲染

| TC-ID | covers (SC) | Type | Title | Priority |
|-------|-------------|------|-------|----------|
| TC-API-FUNCTIONAL-001 | SC-17 | API | 普通算式写成普通文本 | P1 |
| TC-UI-FUNCTIONAL-001 | SC-17 | UI | 界面导出普通题型 | P1 |

### SC-18：含分数的算式渲染为上下真分式

| TC-ID | covers (SC) | Type | Title | Priority |
|-------|-------------|------|-------|----------|
| TC-API-FUNCTIONAL-002 | SC-18 | API | 分数写成上下分式 | P1 |
| TC-API-BOUNDARY-001 | SC-18 | API | 紧凑排版下一题两个分数 | P1 |
| TC-UI-FUNCTIONAL-002 | SC-18 | UI | 界面导出分数题型 | P1 |

### SC-19：分数前后的算式文本原样保留

| TC-ID | covers (SC) | Type | Title | Priority |
|-------|-------------|------|-------|----------|
| TC-API-FUNCTIONAL-003 | SC-19 | API | 分数前后的文字顺序不变 | P1 |
| TC-UI-FUNCTIONAL-003 | SC-19 | UI | 试卷与答案表同题一致 | P1 |

### SC-20：答案卷的普通算式文字显示为深红色

| TC-ID | covers (SC) | Type | Title | Priority |
|-------|-------------|------|-------|----------|
| TC-API-FUNCTIONAL-004 | SC-20 | API | 答案表的普通等式为深红 | P0 |
| TC-API-FUNCTIONAL-005 | SC-20 | API | 详解的普通等式为深红且依据和步骤为黑色 | P0 |
| TC-UI-FUNCTIONAL-004 | SC-20 | UI | 界面勾选详解后普通等式的颜色 | P0 |

### SC-21：答案卷真分式的分子与分母显示为深红色

| TC-ID | covers (SC) | Type | Title | Priority |
|-------|-------------|------|-------|----------|
| TC-API-FUNCTIONAL-006 | SC-21 | API | 答案表的分子分母为深红 | P0 |
| TC-API-FUNCTIONAL-007 | SC-21 | API | 详解等式的分子分母为深红且步骤的为黑色 | P0 |
| TC-API-BOUNDARY-002 | SC-20, SC-21 | API | 同一页混排时颜色互不影响 | P0 |
| TC-UI-FUNCTIONAL-005 | SC-21 | UI | 界面勾选详解后分子分母的颜色 | P0 |

---

## form=api 详细规格（`TC-API-{focus}-{序号}`）

> 公共约定：
>
> - 用 JUnit 5 临时目录作导出目录，调用 `Exporter.exportPages` 真实导出，再把 docx 当 ZIP 解压，按 XML 解析 `word/document.xml`。学期用「九年级上册」，题型用该学期任一题型，综合模式为关。
> - 样例题用公开构造器直接造，内容固定：
>   - 甲：`3＋5＝`，答案 `8`；依据「加法的意义」，步骤 `3＋5＝8`
>   - 乙：`1/2＋1/4＝`，答案 `3/4`；带详解时依据「异分母分数加法的法则」，步骤 `1/2＋1/4＝2/4＋1/4＝3/4`
>   - 丙：`2＋1/2×3＝`，答案 `7/2`
>   - 丁：`tan30°＝`，答案 `√3/3`；依据和步骤照抄 algorithms.md ALG-004 的示例
>   - 戊：`0.5×4＝`，答案 `2`；依据「小数乘法的计算法则」，步骤 `0.5×4＝1/2×4＝2`
> - 详解里一道题分三类段落：等式段（紧接在「依据：」段之前）、以「依据：」开头的依据段、以 ① 等序号开头的步骤段。
> - 黑色 = 没有颜色标记，或颜色为 `000000`、`auto`。颜色按每一小段文字逐个核对，不能只查文档里有没有 `B22222`。

### TC-API-FUNCTIONAL-001

- **Title**: 普通算式写成普通文本
- **covers (SC)**: SC-17
- **Preconditions**: 空临时目录；1 页，只有甲题
- **Steps**: 不带答案、不带详解导出，解压试卷
- **断言**:
  - 甲题单元格文字 = `3＋5＝`，是普通文字，单元格内没有 `m:oMath`
  - 西文字体 = `Times New Roman`，中文字体 = `SimSun`，字号 = 22
  - 试卷里没有 `B22222`
- **Script Path**: 建议 `src/test/java/com/mathquestion/generator/ExporterTest.java`，新增方法（注释写明 TC-API-FUNCTIONAL-001）

### TC-API-FUNCTIONAL-002

- **Title**: 分数写成上下分式
- **covers (SC)**: SC-18
- **Preconditions**: 空临时目录；1 页，只有乙题
- **Steps**: 不带答案、不带详解导出，解压试卷
- **断言**:
  - 单元格内有 1 个 `m:oMath`，其中 2 个 `m:f`，类型都是 `bar`
  - 分子、分母依次为 1 和 2、1 和 4
  - 分子分母字号 = 21，`＋` 和 `＝` 字号 = 22
  - 单元格的任何文字都不含 `/`
- **Script Path**: 建议 `src/test/java/com/mathquestion/generator/ExporterTest.java`，新增方法（注释写明 TC-API-FUNCTIONAL-002）

### TC-API-FUNCTIONAL-003

- **Title**: 分数前后的文字顺序不变
- **covers (SC)**: SC-19
- **Preconditions**: 空临时目录；1 页，只有丙题
- **Steps**: 不带答案、不带详解导出，解压试卷，按出现顺序读出单元格内容
- **断言**: 内容恰好三项，依次为文字 `2＋`、分式（分子 1、分母 2）、文字 `×3＝`
- **Script Path**: 建议 `src/test/java/com/mathquestion/generator/ExporterTest.java`，新增方法（注释写明 TC-API-FUNCTIONAL-003）

### TC-API-FUNCTIONAL-004

- **Title**: 答案表的普通等式为深红
- **covers (SC)**: SC-20
- **Preconditions**: 两个空临时目录；1 页，只有甲题（有详解内容）
- **Steps**: 带答案导出两次：第一次不带详解，第二次带详解；分别解压答案文档，读答案表
- **断言**:
  - 第一次：单元格文字 = `3＋5＝8`，颜色 = `B22222`
  - 第二次：单元格文字以 `3＋5＝8` 结尾（前面是题号），组成等式的文字颜色 = `B22222`
- **Script Path**: 建议 `src/test/java/com/mathquestion/generator/ExportWithExplanationTest.java`，新增方法（注释写明 TC-API-FUNCTIONAL-004）

### TC-API-FUNCTIONAL-005

- **Title**: 详解的普通等式为深红且依据和步骤为黑色
- **covers (SC)**: SC-20
- **Preconditions**: 空临时目录；1 页，只有甲题
- **Steps**: 带答案、带详解导出，解压答案文档，读详解的三类段落
- **断言**:
  - 等式段文字以 `3＋5＝8` 结尾，组成等式的文字颜色 = `B22222`
  - 依据段含「加法的意义」，全部文字为黑色
  - 步骤段含 `3＋5＝8`，全部文字为黑色
- **Script Path**: 建议 `src/test/java/com/mathquestion/generator/ExportWithExplanationTest.java`，新增方法（注释写明 TC-API-FUNCTIONAL-005）

### TC-API-FUNCTIONAL-006

- **Title**: 答案表的分子分母为深红
- **covers (SC)**: SC-21
- **Preconditions**: 两个空临时目录；1 页，只有乙题（有详解内容）
- **Steps**: 带答案导出两次：第一次不带详解，第二次带详解；分别解压答案文档，读答案表
- **断言**（两次都要满足）:
  - 单元格内 3 个分式，分子、分母依次为 1 和 2、1 和 4、3 和 4
  - 6 个分子分母的颜色都是 `B22222`
  - `＋` 和 `＝` 的颜色也是 `B22222`
- **Script Path**: 建议 `src/test/java/com/mathquestion/generator/ExportWithExplanationTest.java`，新增方法（注释写明 TC-API-FUNCTIONAL-006）

### TC-API-FUNCTIONAL-007

- **Title**: 详解等式的分子分母为深红且步骤的为黑色
- **covers (SC)**: SC-21
- **Preconditions**: 空临时目录；1 页，只有丁题
- **Steps**: 带答案、带详解导出，解压答案文档，读详解的等式段和步骤段
- **断言**:
  - 等式段有 1 个分式，分子 `√3`、分母 `3`，颜色都是 `B22222`；`tan30°＝` 的颜色也是 `B22222`
  - 步骤段有 2 个分式，依次为 `1` 和 `√3`、`√3` 和 `3`，分子分母都是黑色
  - 步骤段其余文字为黑色
- **Script Path**: 建议 `src/test/java/com/mathquestion/generator/ExportWithExplanationTest.java`，新增方法（注释写明 TC-API-FUNCTIONAL-007）

### TC-API-BOUNDARY-001

- **Title**: 紧凑排版下一题两个分数
- **covers (SC)**: SC-18
- **Preconditions**: 空临时目录；1 页，80 道乙题
- **Steps**: 不带答案、不带详解导出，解压试卷
- **断言**:
  - 全文共 160 个 `m:f`
  - 每题内容依次为分式 1/2、文字 `＋`、分式 1/4、文字 `＝`；第一个分式前没有空文字
  - `＋` 和 `＝` 字号 = 19，分子分母字号 = 18
- **Script Path**: 建议 `src/test/java/com/mathquestion/generator/ExporterTest.java`，新增方法（注释写明 TC-API-BOUNDARY-001）

### TC-API-BOUNDARY-002

- **Title**: 同一页混排时颜色互不影响
- **covers (SC)**: SC-20, SC-21
- **Preconditions**: 空临时目录；1 页，依次为丁题、戊题
- **Steps**: 带答案、带详解导出，解压答案文档，读答案表和详解
- **断言**:
  - 答案表：两题的完整等式颜色都是 `B22222`，包括丁题的分子分母
  - 详解：两题等式段的完整等式颜色都是 `B22222`
  - 详解：两题的依据段、步骤段全部为黑色，包括戊题步骤里分式 1/2 的分子和分母
- **Script Path**: 建议 `src/test/java/com/mathquestion/generator/ExportWithExplanationTest.java`，新增方法（注释写明 TC-API-BOUNDARY-002）

---

## form=ui 详细规格（`TC-UI-{focus}-{序号}`）

> 公共约定：用 TestFX 操作真实窗口，导出目录为测试临时目录，每条开始前清空；生成后解压文件核对。每页题量填 12，页数 1。黑色的判定同上。几条用例可以合并在一个测试方法里执行，但要在注释里写明各自的 TC 编号。用 Word 或 WPS 看实际效果的步骤见 `manual-cases.md`。

### TC-UI-FUNCTIONAL-001

- **Title**: 界面导出普通题型
- **covers (SC)**: SC-17
- **Preconditions**: 应用在首页；导出目录为空
- **Steps**: 选「三年级上册」→「整十整百数乘一位数」→ 点「确 定」→ 解压 `三年级上册_口算题.docx`
- **断言**: 12 道题都是普通文字，字体为 `Times New Roman` / `SimSun`；试卷里没有 `m:oMath`
- **Script Path**: 建议 `src/test/java/com/mathquestion/ui/MainViewExplanationUiTest.java`

### TC-UI-FUNCTIONAL-002

- **Title**: 界面导出分数题型
- **covers (SC)**: SC-18
- **Preconditions**: 应用在首页；导出目录为空
- **Steps**: 选「六年级上册」→「分数乘整数口算」→ 点「确 定」→ 解压 `六年级上册_口算题.docx`
- **断言**: 12 道题每题至少有 1 个类型为 `bar` 的分式；题目文字里没有 `/`
- **Script Path**: 建议 `src/test/java/com/mathquestion/ui/MainViewExplanationUiTest.java`

### TC-UI-FUNCTIONAL-003

- **Title**: 试卷与答案表同题一致
- **covers (SC)**: SC-19
- **Preconditions**: 应用在首页；导出目录为空
- **Steps**: 选「六年级上册」→「分数乘整数口算」→ 勾选「同时导出答案」，不勾「详解」→ 点「确 定」→ 解压试卷和答案，把分式按「分子/分母」读成一行文字
- **断言**: 两份文件各 12 题；答案表每题的文字都以试卷同一位置的题目文字开头，且比题目长
- **Script Path**: 建议 `src/test/java/com/mathquestion/ui/MainViewExplanationUiTest.java`

### TC-UI-FUNCTIONAL-004

- **Title**: 界面勾选详解后普通等式的颜色
- **covers (SC)**: SC-20
- **Preconditions**: 应用在首页；导出目录为空
- **Steps**: 选「五年级上册」→「两位小数加法口算」→ 勾选「同时导出答案」和「详解」→ 点「确 定」→ 解压 `五年级上册_答案.docx`
- **断言**:
  - 答案表 12 题的完整等式颜色都是 `B22222`
  - 详解 12 题的等式段颜色都是 `B22222`；依据段和步骤段都是黑色
- **Script Path**: 建议 `src/test/java/com/mathquestion/ui/MainViewExplanationUiTest.java`

### TC-UI-FUNCTIONAL-005

- **Title**: 界面勾选详解后分子分母的颜色
- **covers (SC)**: SC-21
- **Preconditions**: 应用在首页；导出目录为空
- **Steps**: 选「六年级上册」→「分数乘整数口算」→ 勾选「同时导出答案」和「详解」→ 点「确 定」→ 解压 `六年级上册_答案.docx`
- **断言**:
  - 答案表和详解等式段里，每题至少有 1 个分式，分子分母颜色都是 `B22222`
  - 依据段和步骤段里的分子分母都是黑色，且步骤段里至少出现过 1 个分式
- **Script Path**: 建议 `src/test/java/com/mathquestion/ui/MainViewExplanationUiTest.java`

---

## Extension TC（gherkin 外补强）

（无）

---

## 覆盖率统计

### 矩阵：focus × form

| focus \ form | api | ui |
|--------------|-----|-----|
| functional | TP-API-FUNCTIONAL-001 ~ 007, TC-API-FUNCTIONAL-001 ~ 007 | TP-UI-FUNCTIONAL-001 ~ 005, TC-UI-FUNCTIONAL-001 ~ 005 |
| boundary | TP-API-BOUNDARY-001 ~ 002, TC-API-BOUNDARY-001 ~ 002 | N/A(界面只有选题型和勾选，没有本分片的输入取值；题量边界属于 desktop-ui) |
| security | N/A(单机应用，无登录、角色、租户) | N/A(同左) |
| idempotent | N/A(规格没有重复导出的规则，写法和颜色只由题目决定) | N/A(同左) |
| exception | N/A(五个场景没有失败路径；目录建不了的报错由 answer-export 分片覆盖) | N/A(导出失败弹窗属于 desktop-ui) |
| performance | N/A(五个场景没有性能要求；最大题量在 answer-explanation-export 分片) | N/A(同左) |

### 硬下限校验

| 维度 | 新增/修改数 | 当前主表合计（不含 Extension） | 状态 |
|------|------------|------------------------------|------|
| `form=api` ≥ 分片端点数 | 0（无 HTTP 端点，分片头部无 `# 端点:` 注释） | 9 | 9 ≥ 0 通过 |
| `form=ui` ≥ max(分片页面数, ui_facing BH 数) | 5（页面数 0，五个场景的 Given / When 都有用户导出或查看文档） | 5 | 通过（5 ≥ 5） |
| （多租户场景）`focus=security` × `form=api` ≥ 3 | 不触发 | 0 | 不适用 |

### SC-NN 覆盖率

SC-NN 覆盖率：5 / 5，每条都有 api 和 ui 两种 TC。主表 TC 14 条（api 9 + ui 5），Extension TC 0 条。

### gap 检查说明（覆盖率铁律段）

每条 SC 的 api 侧（固定样例题，核对准确内容）和 ui 侧（真实操作界面后得到的文件）各有 TC，没有用一侧代替另一侧。0 格依据见上方矩阵。

**Then → 断言逐条翻译核对**：

```
SC-17 ✅ 普通文本且使用规范字体        → TC-API-FUNCTIONAL-001 / TC-UI-FUNCTIONAL-001
SC-18 ✅ 分数以上下真分式呈现          → TC-API-FUNCTIONAL-002 / TC-API-BOUNDARY-001 / TC-UI-FUNCTIONAL-002
SC-19 ✅ 分数前后的文本按原顺序呈现    → TC-API-FUNCTIONAL-003 / TC-UI-FUNCTIONAL-003
SC-20 ✅ 答案表的完整等式为深红色      → TC-API-FUNCTIONAL-004 / TC-UI-FUNCTIONAL-004
SC-20 ✅ 详解的完整等式为深红色        → TC-API-FUNCTIONAL-005 / TC-API-BOUNDARY-002 / TC-UI-FUNCTIONAL-004
SC-21 ✅ 答案表的分子与分母为深红色    → TC-API-FUNCTIONAL-006 / TC-UI-FUNCTIONAL-005
SC-21 ✅ 详解等式的分子与分母为深红色  → TC-API-FUNCTIONAL-007 / TC-API-BOUNDARY-002 / TC-UI-FUNCTIONAL-005
```

---

## Supplementary Notes

### Test Data Uniqueness

样例题内容固定，导出目录是测试临时目录，没有需要唯一化的业务键。

### Environment Identifier

本文档不出现域名、IP、URL 或环境标识符。

### Cleanup Strategy

临时目录由测试框架清理；ui 类用例结束后关闭测试窗口。
