---
test_id_version: v2
derived_from_gherkin_hash: 001adf23b2d34cc3225c2ff0b4f38801b7b22ce4cf062a108c7c1ea7346c70b8
---

# 测试点清单

Feature：paper-export（分片 answer-explanation-export，SC-29 ~ SC-37）
生成时间：2026-12-29

> 编号格式 `TP-{FORM}-{FOCUS}-xxx`（FORM ∈ {api, ui}，FOCUS 闭集见插件 `knowledge/test/test-id-taxonomy.md`）。
>
> `covers (SC)` 列反指 `behaviors/answer-explanation-export.gherkin` 的 SC-NN；Extension TP 段填 `(EXT)`。**不使用 `us:` 字段 / `US` 列**。
>
> 本项目是单机桌面应用，没有 HTTP 端点：`form=api` 指调用进程内公开 API 导出真实文件，再解压核对，或用脚本让本机 WPS 打开后测量；`form=ui` 指用 TestFX 操作真实窗口导出。

## 知识来源

> **知识来源**
> - `[知识库无对应记录，依赖需求文档]`：本项目没有独立的领域知识库，期望值全部取自下列规格。
> - `sdlc/specs/features/paper-export/contracts.md#题号与详解段` → 题号、页码、表宽、字号、颜色、分栏、分组、重载方法
> - `sdlc/specs/features/paper-export/algorithms.md#ALG-003` → 带题号表格的宽度估算和字号判断
> - `sdlc/specs/features/paper-export/algorithms.md#ALG-004` → 详解段的顺序、缩进、分数写法、节属性

## 信源清单

<!-- sources-manifest:begin -->
### feat-answer-explanation @ 2026-12-29

- specs：`sdlc/specs/features/paper-export/behaviors/answer-explanation-export.gherkin#SC-29`（SC-29 ~ SC-37，主输入，sha256 见 frontmatter）
- specs：`sdlc/specs/features/paper-export/contracts.md#题号与详解段`、`#DOCX 固定文本与版式常量`、`#数据传递契约`、`#错误码`
- specs：`sdlc/specs/features/paper-export/algorithms.md#ALG-001`、`#ALG-003`、`#ALG-004`
- specs：`sdlc/specs/features/question-generation/contracts.md#详解`（构造带详解的题目）
- specs：`sdlc/specs/features/desktop-ui/ui/views/pc-count-input.md`（界面入口）
- delivery 文档：`decisions.md#ADR-02`、`#ADR-03`、`#ADR-04`、`#验证范围与已知限制`；`tasks.md`（测试类名约定）
<!-- sources-manifest:end -->

## 测试点总览

| TP-ID | covers (SC) | 验证条件摘要 | 期望结果摘要 | form | 来源 |
|-------|-------------|------------|------------|------|------|
| TP-API-FUNCTIONAL-001 | SC-29 | 勾选答案和详解，导出多页 | 每行 4 题的答案表全部结束后才是详解 | api | ALG-004 步骤 1、6 |
| TP-API-FUNCTIONAL-002 | SC-29 | 勾与不勾详解各导出一次 | 都只有试卷和答案两个文件，文件名相同 | api | gherkin SC-29 |
| TP-API-FUNCTIONAL-003 | SC-29 | 用 WPS 打开答案文档 | 详解首段在答案表末页的下一页 | api | contracts 详解位置 |
| TP-UI-FUNCTIONAL-001 | SC-29 | 界面勾两项后导出 | 一个试卷、一个答案，答案内先表后详解 | ui | gherkin SC-29 |
| TP-API-FUNCTIONAL-004 | SC-30 | 3 页、每页 20 题，算式有数字开头的，也有括号、字母、负号开头的 | 三处题号每页都是 `1.` 到 `20.`，只有数字开头的题号后空一格 | api | contracts 题号样式、范围 |
| TP-API-FUNCTIONAL-005 | SC-30 | 同上 | 三处都写明第几页 | api | contracts 页码标注 |
| TP-API-FUNCTIONAL-006 | SC-30 | 按页码和题号取题 | 三处是同一道题 | api | contracts 出现位置 |
| TP-API-BOUNDARY-001 | SC-30 | 题目含分数 | 题号为正体，题号和算式靠左 | api | ALG-003 步骤 6.2 |
| TP-UI-FUNCTIONAL-002 | SC-30 | 界面设 20 题、3 页导出 | 三处题号和页码一致 | ui | gherkin SC-30 |
| TP-API-FUNCTIONAL-007 | SC-31 | 3 页、每页 20 题 | 详解 60 道，3 个组标题，各组接着排 | api | ALG-004 步骤 2 |
| TP-API-BOUNDARY-002 | SC-31 | 1 页 20 题 | 详解 20 道，没有组标题 | api | contracts 详解分组 |
| TP-UI-FUNCTIONAL-003 | SC-31 | 界面分别导出 3 页和 1 页 | 60 道有标题，20 道无标题 | ui | gherkin SC-31 |
| TP-API-FUNCTIONAL-008 | SC-32 | 依据和步骤含分数 | 分数上下排，中文不进公式 | api | ALG-004 步骤 4、5 |
| TP-API-FUNCTIONAL-009 | SC-32 | 依据和步骤含乘方 | 指数是上标，没有 `^` | api | contracts 详解数学写法 |
| TP-UI-FUNCTIONAL-004 | SC-32 | 界面导出分数题和乘方题 | 分数上下排，指数为上标 | ui | gherkin SC-32 |
| TP-API-FUNCTIONAL-010 | SC-33 | 不勾详解，只导试卷 | 与增加功能前的文档内容相同 | api | ADR-02、ALG-003 步骤 1 |
| TP-API-FUNCTIONAL-011 | SC-33 | 不勾详解，同时导答案 | 与增加功能前的文档内容相同 | api | ADR-02、ALG-003 步骤 1 |
| TP-API-BOUNDARY-003 | SC-33 | 详解为真、答案为假 | 只有试卷，试卷没有题号 | api | contracts `Exporter.exportPages` 行 |
| TP-API-BOUNDARY-004 | SC-33 | 原签名与新重载传 false | 文档内容相同 | api | contracts 详解的传入方式 |
| TP-UI-FUNCTIONAL-005 | SC-33 | 界面不勾详解导出 | 没有题号和详解，表宽为原值 | ui | gherkin SC-33 |
| TP-API-FUNCTIONAL-012 | SC-34 | 200 题、50 页 | 两个文件生成，详解 10000 道 | api | contracts 最大题量 |
| TP-API-FUNCTIONAL-013 | SC-34 | 用 WPS 打开最大题量的两个文档 | 都能打开，最后一题能读到 | api | gherkin SC-34 |
| TP-UI-BOUNDARY-001 | SC-34 | 界面设 200 题、50 页导出 | 进入结果页，两个文件生成 | ui | gherkin SC-34 |
| TP-API-BOUNDARY-005 | SC-35 | 顶点坐标题 200 题 | 试卷 19 半磅，答案表 18 半磅 | api | ALG-003 |
| TP-API-BOUNDARY-006 | SC-35 | 估算宽度 118.94 和 119.13 磅（都含题号后的空格） | 前者 19 半磅，后者 18 半磅 | api | ALG-003 步骤 3 ~ 5 |
| TP-API-BOUNDARY-007 | SC-35 | 200 题、题号到 200 | 每行 4 题，表宽 9636、列宽 2409，单元格左边距 30、右边距 0 | api | contracts 带题号的表格 |
| TP-API-BOUNDARY-008 | SC-35 | 完整等式最长的普通题型 200 题 | 试卷和答案表都用 19 半磅 | api | ALG-003 |
| TP-API-BOUNDARY-009 | SC-35 | 用 WPS 测量 200 题文档 | 每题一行，不超出单元格 | api | gherkin SC-35 |
| TP-API-BOUNDARY-011 | SC-35 | 两页中只有一页放不下 | 只有这一页用 18 半磅，另一页不变 | api | contracts 带题号的字号（REVIEW-SUPPLEMENT-MATRIX-GAP） |
| TP-UI-BOUNDARY-002 | SC-35 | 界面导出两种题型各 200 题 | 每行 4 题，不折行、不裁切 | ui | gherkin SC-35 |
| TP-API-FUNCTIONAL-014 | SC-36 | 100 题试卷 | 行高 500，字号 19 半磅 | api | contracts 带题号的表格、字号 |
| TP-API-BOUNDARY-010 | SC-36 | 用 WPS 测量 100 题、3 页试卷 | 每页试卷正好占一页 A4 | api | gherkin SC-36 |
| TP-UI-BOUNDARY-003 | SC-36 | 界面设 100 题导出 | 试卷占一页 A4 | ui | gherkin SC-36 |
| TP-API-FUNCTIONAL-015 | SC-37 | 详解一题的段落 | 等式、依据、①②③ 步骤依次排列 | api | ALG-004 步骤 3 |
| TP-API-FUNCTIONAL-016 | SC-37 | 详解的颜色和字号 | 等式深红 19，依据和步骤黑色 18 | api | ALG-004 步骤 3 |
| TP-API-FUNCTIONAL-017 | SC-37 | 详解所在节 | 两栏，栏距 400，有分隔线 | api | ALG-004 步骤 6 |
| TP-API-FUNCTIONAL-018 | SC-37 | 用 WPS 测量详解位置 | 先左后右，一题不拆开 | api | contracts 详解完整性 |
| TP-UI-FUNCTIONAL-006 | SC-37 | 界面导出后看详解 | 顺序、分栏、颜色正确 | ui | gherkin SC-37 |

---

## SC-29：答案表后另起一页写逐题详解

### TP-API-FUNCTIONAL-001 答案表在前、详解在后

> covers (SC): SC-29

- **验证条件**：导出答案和详解都为真，2 页、每页 8 题，解压答案文档。
- **期望结果**：先是 2 个答案表，每行 4 格；最后一个表之后有一个高 1 磅的空段落，带第一节的节属性（单栏）；详解全部在它之后；文档末尾的节类型为 `nextPage`。
- **form**：api（focus = functional）
- **来源**：algorithms.md ALG-004 步骤 1、6；gherkin SC-29 第一条 Then

### TP-API-FUNCTIONAL-002 仍是一个答案文件

> covers (SC): SC-29

- **验证条件**：同一批题在两个空目录里各导出一次，一次勾详解，一次不勾。
- **期望结果**：两个目录都只有 `五年级上册_口算题.docx` 和 `五年级上册_答案.docx`。
- **form**：api（focus = functional）
- **来源**：gherkin SC-29 第二条；contracts.md 答案文件名

### TP-API-FUNCTIONAL-003 详解从新的一页开始

> covers (SC): SC-29

- **验证条件**：用脚本让 WPS 打开答案文档，读最后一个答案表末行和详解第一段的页码。
- **期望结果**：详解第一段的页码 = 答案表末行的页码 + 1。
- **form**：api（focus = functional）
- **来源**：contracts.md 详解位置；gherkin SC-29 第一条 Then

### TP-UI-FUNCTIONAL-001 界面导出带详解的答案

> covers (SC): SC-29

- **验证条件**：五年级上册输入页勾「同时导出答案」和「详解」，确认生成。
- **期望结果**：导出目录只有一个试卷和一个答案文件，文件名与不勾详解时相同；答案文档先是答案表，后是详解。
- **form**：ui（focus = functional）
- **来源**：gherkin SC-29

## SC-30：试卷、答案表和详解使用相同的题号

### TP-API-FUNCTIONAL-004 每页题号都从 1 到 20

> covers (SC): SC-30

- **验证条件**：3 页、每页 20 题，算式有数字开头的，也有括号、字母、负号开头的，带详解导出，按页取出三处的题号；另导出 1 页 79 题，看第 77 ~ 79 题的两位数题号。
- **期望结果**：试卷、答案表、详解的每一页题号依次为 `1.`、`2.` … `20.`，同页不重复。数字开头的题号后有一个半角空格（如 `79. 3.82－2.07＝`），所在的 `<w:t>` 写了 `xml:space="preserve"`；括号、字母、负号开头的不空格（如 `78.(a＋b)²＝`）。三处写法相同。
- **form**：api（focus = functional）
- **来源**：contracts.md 题号样式、题号范围；ALG-003 步骤 3；ALG-004 步骤 3.1；gherkin SC-30 第一、二条

### TP-API-FUNCTIONAL-005 三处都写明第几页

> covers (SC): SC-30

- **验证条件**：同上，取试卷和答案表的副标题、详解的组标题。
- **期望结果**：试卷和答案表的副标题带「（第 1 页 / 共 3 页）」到「（第 3 页 / 共 3 页）」；详解有「第 1 页，第 1 ~ 20 题」到「第 3 页，第 1 ~ 20 题」。
- **form**：api（focus = functional）
- **来源**：contracts.md 页码标注；ALG-004 步骤 2

### TP-API-FUNCTIONAL-006 凭页码和题号只能找到一道题

> covers (SC): SC-30

- **验证条件**：以传入的题目列表为准，按（页码，题号）取三处的内容。
- **期望结果**：60 个（页码，题号）互不重复；每一个在试卷是该题算式，在答案表和详解是该题完整等式。
- **form**：api（focus = functional）
- **来源**：contracts.md 出现位置；gherkin SC-30 第四条

### TP-API-BOUNDARY-001 含分数的题也带正体题号并靠左

> covers (SC): SC-30

- **验证条件**：用「异分母分数加法口算」加一道括号开头的分数题导出，看试卷和答案表的单元格。
- **期望结果**：单元格是左对齐的公式段落，第一个 run 是题号且为正体；数字开头的题号带一个空格，`<m:t>` 写了 `xml:space="preserve"`，括号开头的不带空格；分数为上下分式。
- **form**：api（focus = boundary）
- **来源**：ALG-003 步骤 3、6.2；contracts.md 带题号的对齐

### TP-UI-FUNCTIONAL-002 界面导出三页后题号对应

> covers (SC): SC-30

- **验证条件**：界面设每页 20 题、3 页，勾详解后导出。
- **期望结果**：三处的题号都是每页 1 到 20，算式以数字开头时题号后空一格，页码写法齐全，同页同号是同一道题。
- **form**：ui（focus = functional）
- **来源**：gherkin SC-30

## SC-31：多页出题时每一页的题都有详解

### TP-API-FUNCTIONAL-007 三页时按页分组

> covers (SC): SC-31

- **验证条件**：3 页、每页 20 题，取详解段。
- **期望结果**：60 道详解；3 个组标题依次为「第 1 页，第 1 ~ 20 题」「第 2 页，第 1 ~ 20 题」「第 3 页，第 1 ~ 20 题」，21 半磅加粗；每组标题后有 20 道；各组之间没有分页符和新的节。
- **form**：api（focus = functional）
- **来源**：ALG-004 步骤 2；contracts.md 详解分组、详解分组位置

### TP-API-BOUNDARY-002 只有一页时不写组标题

> covers (SC): SC-31

- **验证条件**：1 页 20 题，取详解段。
- **期望结果**：20 道详解；没有「第 1 页，第 1 ~ 20 题」。
- **form**：api（focus = boundary）
- **来源**：contracts.md 详解分组；gherkin SC-31 第二条

### TP-UI-FUNCTIONAL-003 界面分别导出三页和一页

> covers (SC): SC-31

- **验证条件**：界面每页 20 题，先按 3 页导出，再按 1 页导出。
- **期望结果**：3 页时 60 道、有 3 个组标题；1 页时 20 道、没有组标题。
- **form**：ui（focus = functional）
- **来源**：gherkin SC-31

## SC-32：详解中的分数和乘方与答案表写法一致

### TP-API-FUNCTIONAL-008 详解里的分数上下排

> covers (SC): SC-32

- **验证条件**：题目 `tan30°＝√3/3`，依据和步骤用 ALG-004 示例的文字，含 `1/√3` 和 `√3/3`。
- **期望结果**：每个分数单独是一个行内公式，分子在上、分母在下，正体 24 半磅；`1/√3` 的分母为 `√3`；中文都在普通文字里；段落里看不到斜杠分数。
- **form**：api（focus = functional）
- **来源**：ALG-004 步骤 4、5 和示例；gherkin SC-32 第一条 Then

### TP-API-FUNCTIONAL-009 详解里的乘方用上标

> covers (SC): SC-32

- **验证条件**：题目 `(-2)³＝-8`，步骤文字含 `(-2)³`。
- **期望结果**：详解里保留 `(-2)³`，指数是上标字符；没有 `^`，没有写成 `(-2)3`。
- **form**：api（focus = functional）
- **来源**：contracts.md 详解数学写法；gherkin SC-32 第二条

### TP-UI-FUNCTIONAL-004 界面导出分数题和乘方题

> covers (SC): SC-32

- **验证条件**：界面分别用「异分母分数加法口算」和「有理数乘方口算」勾详解导出。
- **期望结果**：详解的依据和步骤里没有斜杠分数，分数都是上下分式；乘方题的指数为上标。
- **form**：ui（focus = functional）
- **来源**：gherkin SC-32

## SC-33：不勾选详解时文档与原来一致

### TP-API-FUNCTIONAL-010 只导试卷时与原来相同

> covers (SC): SC-33

- **验证条件**：用改动前保存的同一批固定题目，不勾详解、只导试卷。
- **期望结果**：试卷的 `word/document.xml` 与改动前保存的对照内容完全相同。
- **form**：api（focus = functional）
- **来源**：gherkin SC-33；ALG-003 步骤 1；tasks.md capture-baseline

### TP-API-FUNCTIONAL-011 同时导答案时与原来相同

> covers (SC): SC-33

- **验证条件**：同上，同时导出答案；固定题目直接写死算式和答案，不受答案写法修正影响。
- **期望结果**：试卷和答案的 `word/document.xml` 都与对照内容完全相同；答案文档没有「依据：」和两栏设置。
- **form**：api（focus = functional）
- **来源**：gherkin SC-33；ADR-02

### TP-API-BOUNDARY-003 只传详解、不导答案

> covers (SC): SC-33

- **验证条件**：导出答案为假、详解为真。
- **期望结果**：没有答案文件；试卷与不勾详解时完全相同，没有题号。
- **form**：api（focus = boundary）
- **来源**：contracts.md `Exporter.exportPages` 行（两者同时为真才按题号与详解段输出）

### TP-API-BOUNDARY-004 原签名等价于不带详解

> covers (SC): SC-33

- **验证条件**：同一批题分别用原签名和末位传 false 的新重载导出。
- **期望结果**：试卷和答案的 `word/document.xml` 两边完全相同。
- **form**：api（focus = boundary）
- **来源**：contracts.md 详解的传入方式

### TP-UI-FUNCTIONAL-005 界面不勾详解导出

> covers (SC): SC-33

- **验证条件**：五年级上册输入页只勾「同时导出答案」，确认生成。
- **期望结果**：试卷和答案没有题号和详解；表宽 9026、列宽 2256；20 题时字号 22 半磅。
- **form**：ui（focus = functional）
- **来源**：gherkin SC-33；contracts.md 表格、常规排版

## SC-34：最大题量勾选详解能正常生成和打开

### TP-API-FUNCTIONAL-012 一万道详解能生成

> covers (SC): SC-34

- **验证条件**：每页 200 题、50 页，带详解导出。
- **期望结果**：两个文件都生成；压缩包和 XML 能完整读出；详解共 10000 道，50 个组标题。
- **form**：api（focus = functional）
- **来源**：contracts.md 最大题量；gherkin SC-34 第一条 Then

### TP-API-FUNCTIONAL-013 最大题量的文档能在 WPS 打开

> covers (SC): SC-34

- **验证条件**：用脚本让 WPS 依次打开上面的试卷和答案。
- **期望结果**：两个文档都打开，没有损坏提示；能读到最后一页的第 200 题。用时和页数只作参考，不判定；等待时间要给足。
- **form**：api（focus = functional）
- **来源**：gherkin SC-34 第二条；contracts.md 最大题量（以 WPS 验收）；decisions.md 验证范围与已知限制

### TP-UI-BOUNDARY-001 界面按最大题量导出

> covers (SC): SC-34

- **验证条件**：界面设每页 200 题、50 页，勾详解后确认生成。
- **期望结果**：进入结果页，没有错误弹窗；两个文件都在，详解 10000 道。在 WPS 中打开由 TP-API-FUNCTIONAL-013 和手工用例 MTC-UI-006 检查。
- **form**：ui（focus = boundary）
- **来源**：gherkin SC-34

## SC-35：加题号后每题完整显示在一行内

### TP-API-BOUNDARY-005 顶点坐标题只缩小答案表

> covers (SC): SC-35

- **验证条件**：「二次函数顶点坐标口算」200 题 1 页，带详解导出。
- **期望结果**：试卷算式 19 半磅（`200.y＝(x－1)²＋3 顶点＝` 估算 105.26 磅）；答案表整页 18 半磅（`200.y＝(x－1)²＋3 顶点＝(1,3)` 在 9.5 磅下为 123.88 磅，超过 118.95；在 9 磅下为 117.36 磅）。
- **form**：api（focus = boundary）
- **来源**：ALG-003 步骤 3 ~ 5 和字宽表；contracts.md 带题号的字号

### TP-API-BOUNDARY-006 宽度刚好放得下和刚好放不下

> covers (SC): SC-35

- **验证条件**：每页 80 题，第 1 题手工构造，算式以数字开头，使「题号. + 空格 + 算式」估算为 118.94 磅和 119.13 磅，其余题很短。
- **期望结果**：118.94 磅时整页 19 半磅；119.13 磅时整页 18 半磅（漏算空格会得到 116.47 磅，误判为放得下）。
- **form**：api（focus = boundary）
- **来源**：ALG-003 步骤 3 ~ 5（可用宽度 118.95 磅，空格计入，不超过就用原字号）

### TP-API-BOUNDARY-007 二百题仍是每行四题

> covers (SC): SC-35

- **验证条件**：200 题 1 页，带详解导出，看试卷和答案表的表格。
- **期望结果**：各 50 行，每行 4 格；末格题号为 `200.`；表宽 9636、4 列各 2409、固定列宽、单元格不换行、左边距 30、右边距 0、行高 500。
- **form**：api（focus = boundary）
- **来源**：contracts.md 带题号的表格；ALG-003 步骤 2

### TP-API-BOUNDARY-008 其他最长的题型不缩小

> covers (SC): SC-35

- **验证条件**：200 题 1 页，由 `24×3/4＋24×1/4＝24` 和 `(x＋5)²＝x²＋10x＋25` 交替排列（连题号和空格算，这两题是除顶点坐标题外估算最宽的）。
- **期望结果**：试卷和答案表都是 19 半磅（三位数题号时，前者估算 106.97 磅，后者 105.83 磅，都不超过 118.95）。
- **form**：api（focus = boundary）
- **来源**：ALG-003 边界（只有顶点坐标题的完整等式用 18 半磅）

### TP-API-BOUNDARY-009 二百题在 WPS 里不折行、不裁切

> covers (SC): SC-35

- **验证条件**：分别用「小学总复习数与代数计算」「二次函数顶点坐标口算」和各题型最长题混排，各出 200 题，用脚本让 WPS 打开试卷和答案测量。
- **期望结果**：每个单元格的内容只占一行，末尾不超出单元格右边，字高不超过行高。
- **form**：api（focus = boundary）
- **来源**：gherkin SC-35 第二条

### TP-API-BOUNDARY-011 字号按页分别判断

> covers (SC): SC-35
> 标注：REVIEW-SUPPLEMENT-MATRIX-GAP（test-review 视角 B 回写）

- **验证条件**：2 页、每页 200 题，第 1 页是顶点坐标题，第 2 页是完全平方公式题，带详解导出。
- **期望结果**：答案表第 1 页 18 半磅，第 2 页 19 半磅；试卷两页都是 19 半磅。
- **form**：api（focus = boundary）
- **来源**：contracts.md 带题号的字号（「这一页有题放不下时，这一页用 18 半磅」，试卷和答案表分别判断）

### TP-UI-BOUNDARY-002 界面导出最长题型

> covers (SC): SC-35

- **验证条件**：界面设 200 题 1 页，分别用「小学总复习数与代数计算」和「二次函数顶点坐标口算」勾详解导出。
- **期望结果**：试卷和答案表每行 4 题，题号到 200；用同一测量脚本检查，不折行、不裁切。
- **form**：ui（focus = boundary）
- **来源**：gherkin SC-35

## SC-36：每页 100 题时加题号仍排在一页 A4 内

### TP-API-FUNCTIONAL-014 一百题沿用紧凑排版

> covers (SC): SC-36

- **验证条件**：100 题 1 页，带详解导出试卷。
- **期望结果**：25 行，行高 500、固定；算式 19 半磅；标题、学生信息栏的间距与不勾详解时相同；纸张 A4。
- **form**：api（focus = functional）
- **来源**：contracts.md 带题号的表格（行高不变）；ALG-001 紧凑排版

### TP-API-BOUNDARY-010 一百题的试卷正好一页

> covers (SC): SC-36

- **验证条件**：100 题、3 页，用普通题、分数题、顶点坐标题各导出一份，用脚本让 WPS 打开试卷测量。
- **期望结果**：每份试卷共 3 页；第 N 页试卷的标题、学生信息栏、第 1 题和第 100 题都在纸张第 N 页。
- **form**：api（focus = boundary）
- **来源**：gherkin SC-36

### TP-UI-BOUNDARY-003 界面导出一百题

> covers (SC): SC-36

- **验证条件**：界面设 100 题、2 页，勾详解后导出，再用同一测量脚本检查试卷。
- **期望结果**：试卷共 2 页，每页的标题、信息栏和 100 题都在同一页。
- **form**：ui（focus = boundary）
- **来源**：gherkin SC-36

## SC-37：详解中每道题按等式、依据、步骤排列

### TP-API-FUNCTIONAL-015 等式、依据、步骤依次排列

> covers (SC): SC-37

- **验证条件**：一道有 2 条依据、3 个步骤的题，带详解导出。
- **期望结果**：段落依次为「题号 + 完整等式」（数字开头时题号后空一格）、「依据：依据一；依据二」、「① 步骤（步骤依据）」、「② …」、「③ …」。
- **form**：api（focus = functional）
- **来源**：ALG-004 步骤 3；gherkin SC-37 第一条 Then

### TP-API-FUNCTIONAL-016 等式深红，依据和步骤黑色

> covers (SC): SC-37

- **验证条件**：同上，看每段的颜色、字号和缩进。
- **期望结果**：题号和完整等式 `B22222`、19 半磅、段前 60；依据和步骤黑色、18 半磅、左缩进 200。
- **form**：api（focus = functional）
- **来源**：ALG-004 步骤 3；contracts.md 详解颜色、详解字号

### TP-API-FUNCTIONAL-017 详解分两栏

> covers (SC): SC-37

- **验证条件**：看文档末尾的节属性。
- **期望结果**：两栏、栏距 400、有分隔线；纸张 11906 × 16838，上下边距 800、左右 1134。
- **form**：api（focus = functional）
- **来源**：ALG-004 步骤 6；contracts.md 详解分栏

### TP-API-FUNCTIONAL-018 先左后右，一题不拆开

> covers (SC): SC-37

- **验证条件**：100 题 1 页，看段落设置，并用脚本让 WPS 打开答案测量每道题的位置。
- **期望结果**：每题除最后一段外都设与下段同页，每段都设段中不分页；每题的首段和末段在同一页同一栏；每页先排满左栏再排右栏，题号依次增大。
- **form**：api（focus = functional）
- **来源**：ALG-004 步骤 3.4；contracts.md 详解完整性；gherkin SC-37 第二条

### TP-UI-FUNCTIONAL-006 界面导出后查看详解

> covers (SC): SC-37

- **验证条件**：九年级上册「特殊角三角函数口算」勾详解后从界面导出。
- **期望结果**：每题依次是等式、依据、步骤，每步带依据；两栏；等式深红，依据和步骤黑色。
- **form**：ui（focus = functional）
- **来源**：gherkin SC-37

## Extension TP（gherkin 外补强）

> 测试设计阶段发现 gherkin 未覆盖的场景。`covers (SC)` 填 `(EXT)`；默认不回流改 gherkin。
>
> 校验钩子不接受本文件表格行内出现该标记，故本段不设汇总表，只登记详述条目。

### TP-API-BOUNDARY-012 不到 80 题时原字号也不折行

> covers (SC): (EXT)
> 标注：REVIEW-SUPPLEMENT-MATRIX-GAP（test-review 视角 B 回写）

- **验证条件**：每页 79 题，带详解导出两组：① `24×3/4＋24×1/4＝24` 和 `(x＋5)²＝x²＋10x＋25` 交替排列；②「二次函数顶点坐标口算」。看字号，并用脚本让 WPS 打开测量。
- **期望结果**：第 ① 组的试卷和答案表都是 22 半磅（两位数题号时，前者连空格估算 118.36 磅，后者 117.04 磅，都不超过 118.95）；顶点坐标题试卷 22 半磅（116.38 磅）、答案表 18 半磅（11 磅下为 137.94 磅）；都不折行、不裁切。
- **form**：api（focus = boundary）
- **来源**：ALG-003 步骤 3 ~ 5；contracts.md 带题号的字号

### TP-API-EXCEPTION-001 某道题没有详解

> covers (SC): (EXT)
> 标注：REVIEW-SUPPLEMENT-MATRIX-GAP（test-review 视角 B 回写）

- **验证条件**：3 道题中第 2 道没有详解，带详解导出。
- **期望结果**：导出成功；详解段第 2 题只有题号和完整等式，第 1、3 题完整；有一条日志。
- **form**：api（focus = exception）
- **来源**：contracts.md 详解的传入方式；ALG-004 步骤 3.5

### TP-API-EXCEPTION-002 带详解导出时目录建不了

> covers (SC): (EXT)
> 标注：REVIEW-SUPPLEMENT-MATRIX-GAP（test-review 视角 B 回写）

- **验证条件**：目标目录的上一级是一个普通文件，用带详解的重载导出。
- **期望结果**：抛出 `IOException`，消息为「无法创建输出目录: 」加绝对路径；没有留下 docx 文件。
- **form**：api（focus = exception）
- **来源**：contracts.md 错误码

---

## 覆盖率自检（focus × form 单张矩阵）

| focus \ form | api | ui |
|--------------|-----|-----|
| functional   | TP-API-FUNCTIONAL-001 ~ 018 | TP-UI-FUNCTIONAL-001 ~ 006 |
| boundary     | TP-API-BOUNDARY-001 ~ 011<br>EXT: TP-API-BOUNDARY-012 | TP-UI-BOUNDARY-001 ~ 003 |
| security     | N/A(见下) | N/A(见下) |
| idempotent   | N/A(见下) | N/A(见下) |
| exception    | EXT: TP-API-EXCEPTION-001, 002 | N/A(见下) |
| performance  | N/A(见下) | N/A(见下) |

### gap 检查说明（0 格依据）

- security / api、security / ui：单机桌面程序，没有登录、角色和租户；文件名前缀来自学期枚举，题目和详解由程序生成，没有用户输入的文字写进文档。
- idempotent / api、idempotent / ui：SC-29 ~ SC-37 和 contracts.md 都没有规定重复导出的结果，本次也没有改动。
- exception / ui：SC-29 ~ SC-37 没有失败场景；导出失败弹窗属于 desktop-ui。
- performance / api、performance / ui：规格只要求最大题量能生成、能在 WPS 中打开，没有规定用时。
