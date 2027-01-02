---
test_id_version: v2
derived_from_gherkin_hash: 001adf23b2d34cc3225c2ff0b4f38801b7b22ce4cf062a108c7c1ea7346c70b8
---

# 验收测试规格

> 生成自：`behaviors/answer-explanation-export.gherkin`（SC-29 ~ SC-37）+ `test/answer-explanation-export/test-points.md`
> 版本：2026-12-29
> Feature：paper-export（分片 answer-explanation-export）

> 编号格式 `TC-{FORM}-{FOCUS}-xxx`（FORM ∈ {api, ui}，FOCUS 闭集见插件 `knowledge/test/test-id-taxonomy.md`）。`covers (SC)` 列反指 gherkin 的 SC-NN；Extension TC 段填 `(EXT)`。**不使用 `us:` 字段 / `US` 列**。每条 TC 对应同编号的 TP。
>
> 本项目是单机桌面应用，没有 HTTP 端点。`form=api` = 调用进程内公开 API 导出真实文件（JUnit 5），再解压核对，或用脚本让 WPS 打开后测量；`form=ui` = TestFX 操作真实窗口导出。
>
> **验收用的软件**：只用 WPS（用户 2026-12-29 选定）。微软 Word 没有验证，交付时写明。

## 知识来源

> **知识来源**
> - `[知识库无对应记录，依赖需求文档]`：本项目没有独立的领域知识库，期望值全部取自下列规格。
> - `sdlc/specs/features/paper-export/contracts.md#题号与详解段` → 题号、页码、表宽、字号、颜色、分栏、分组、重载方法
> - `sdlc/specs/features/paper-export/algorithms.md#ALG-003` → 宽度估算和字号判断
> - `sdlc/specs/features/paper-export/algorithms.md#ALG-004` → 详解段的顺序、缩进、分数写法、节属性

## 信源清单

<!-- sources-manifest:begin -->
### feat-answer-explanation @ 2026-12-29

- specs：`sdlc/specs/features/paper-export/behaviors/answer-explanation-export.gherkin#SC-29`（SC-29 ~ SC-37）
- specs：`sdlc/specs/features/paper-export/contracts.md#题号与详解段`、`#DOCX 固定文本与版式常量`、`#数据传递契约`、`#错误码`
- specs：`sdlc/specs/features/paper-export/algorithms.md#ALG-001`、`#ALG-003`、`#ALG-004`
- specs：`sdlc/specs/features/question-generation/contracts.md#详解`
- specs：`sdlc/specs/features/desktop-ui/ui/views/pc-count-input.md`、`sdlc/specs/features/desktop-ui/ui/views/pc-result.md`
- 同分片产物：`test/answer-explanation-export/test-points.md`、`review-report.md`
- delivery 文档：`decisions.md#ADR-02`、`#ADR-03`、`#ADR-04`、`#验证范围与已知限制`；`tasks.md`（测试类名约定）
- code（只确认测试形态和题型名）：`src/test/java/com/mathquestion/ui/MainViewMixedModeUiTest.java`、`src/main/java/com/mathquestion/generator/QuestionGenerator.java`
<!-- sources-manifest:end -->

## BH form 适用性声明

> form 为单值，下表取主要的验证方式；9 个场景的界面操作另由 `TC-UI-*` 承接，没有声明 none 的场景。

| BH-ID | form | 理由 |
|-------|------|------|
| SC-29 | api | 文件和文档结构可解压核对；界面见 TC-UI-FUNCTIONAL-001 |
| SC-30 | api | 题号和页码可解压核对；界面见 TC-UI-FUNCTIONAL-002 |
| SC-31 | api | 详解数量和组标题可解压核对；界面见 TC-UI-FUNCTIONAL-003 |
| SC-32 | api | 分数和上标可解压核对；界面见 TC-UI-FUNCTIONAL-004 |
| SC-33 | api | 可与改动前的文档内容比对；界面见 TC-UI-FUNCTIONAL-005 |
| SC-34 | api | 生成和 WPS 打开可自动执行；界面见 TC-UI-BOUNDARY-001 |
| SC-35 | api | 字号可核对，折行可用 WPS 测量；界面见 TC-UI-BOUNDARY-002 |
| SC-36 | api | 页数可用 WPS 测量；界面见 TC-UI-BOUNDARY-003 |
| SC-37 | api | 段落、分栏可核对，位置可用 WPS 测量；界面见 TC-UI-FUNCTIONAL-006 |

## Overview Table

> 主表 TC 一览（Extension TC 见独立段）。

| ID | SC | Type | Title | Priority |
|----|----|------|-------|----------|
| TC-API-FUNCTIONAL-001 | SC-29 | API | 答案表在前、详解在后 | P0 |
| TC-API-FUNCTIONAL-002 | SC-29 | API | 仍是一个答案文件且文件名不变 | P0 |
| TC-API-FUNCTIONAL-003 | SC-29 | API | WPS 中详解从新的一页开始 | P0 |
| TC-UI-FUNCTIONAL-001 | SC-29 | UI | 界面导出带详解的答案 | P0 |
| TC-API-FUNCTIONAL-004 | SC-30 | API | 每页题号都从 1 到 20 | P0 |
| TC-API-FUNCTIONAL-005 | SC-30 | API | 三处都写明第几页 | P0 |
| TC-API-FUNCTIONAL-006 | SC-30 | API | 凭页码和题号只能找到一道题 | P0 |
| TC-API-BOUNDARY-001 | SC-30 | API | 分数题的题号为正体并靠左 | P1 |
| TC-UI-FUNCTIONAL-002 | SC-30 | UI | 界面导出三页后题号对应 | P0 |
| TC-API-FUNCTIONAL-007 | SC-31 | API | 三页时按页分组 | P0 |
| TC-API-BOUNDARY-002 | SC-31 | API | 只有一页时不写组标题 | P0 |
| TC-UI-FUNCTIONAL-003 | SC-31 | UI | 界面分别导出三页和一页 | P0 |
| TC-API-FUNCTIONAL-008 | SC-32 | API | 详解里的分数上下排 | P0 |
| TC-API-FUNCTIONAL-009 | SC-32 | API | 详解里的乘方用上标 | P0 |
| TC-UI-FUNCTIONAL-004 | SC-32 | UI | 界面导出分数题和乘方题 | P0 |
| TC-API-FUNCTIONAL-010 | SC-33 | API | 只导试卷时与原来相同 | P0 |
| TC-API-FUNCTIONAL-011 | SC-33 | API | 同时导答案时与原来相同 | P0 |
| TC-API-BOUNDARY-003 | SC-33 | API | 只传详解不导答案时没有题号 | P1 |
| TC-API-BOUNDARY-004 | SC-33 | API | 原签名等价于不带详解 | P1 |
| TC-UI-FUNCTIONAL-005 | SC-33 | UI | 界面不勾详解导出 | P0 |
| TC-API-FUNCTIONAL-012 | SC-34 | API | 一万道详解能生成 | P0 |
| TC-API-FUNCTIONAL-013 | SC-34 | API | 最大题量的文档能在 WPS 打开 | P0 |
| TC-UI-BOUNDARY-001 | SC-34 | UI | 界面按最大题量导出 | P1 |
| TC-API-BOUNDARY-005 | SC-35 | API | 顶点坐标题只缩小答案表 | P0 |
| TC-API-BOUNDARY-006 | SC-35 | API | 宽度刚好放得下和刚好放不下 | P1 |
| TC-API-BOUNDARY-007 | SC-35 | API | 二百题仍是每行四题 | P0 |
| TC-API-BOUNDARY-008 | SC-35 | API | 其他最长的题型不缩小 | P0 |
| TC-API-BOUNDARY-009 | SC-35 | API | 二百题在 WPS 里不折行不裁切 | P0 |
| TC-API-BOUNDARY-011 | SC-35 | API | 字号按页分别判断 | P1 |
| TC-UI-BOUNDARY-002 | SC-35 | UI | 界面导出最长题型 | P0 |
| TC-API-FUNCTIONAL-014 | SC-36 | API | 一百题沿用紧凑排版 | P1 |
| TC-API-BOUNDARY-010 | SC-36 | API | 一百题的试卷正好一页 | P0 |
| TC-UI-BOUNDARY-003 | SC-36 | UI | 界面导出一百题 | P0 |
| TC-API-FUNCTIONAL-015 | SC-37 | API | 等式、依据、步骤依次排列 | P0 |
| TC-API-FUNCTIONAL-016 | SC-37 | API | 等式深红，依据和步骤黑色 | P0 |
| TC-API-FUNCTIONAL-017 | SC-37 | API | 详解分两栏 | P0 |
| TC-API-FUNCTIONAL-018 | SC-37 | API | 先左后右，一题不拆开 | P0 |
| TC-UI-FUNCTIONAL-006 | SC-37 | UI | 界面导出后查看详解 | P0 |

---

## 主表（按 SC-NN 顺序分组）

| TC-ID | covers (SC) | Type | Title | Priority |
|-------|-------------|------|-------|----------|
| TC-API-FUNCTIONAL-001 | SC-29 | API | 答案表在前、详解在后 | P0 |
| TC-API-FUNCTIONAL-002 | SC-29 | API | 仍是一个答案文件且文件名不变 | P0 |
| TC-API-FUNCTIONAL-003 | SC-29 | API | WPS 中详解从新的一页开始 | P0 |
| TC-UI-FUNCTIONAL-001 | SC-29 | UI | 界面导出带详解的答案 | P0 |
| TC-API-FUNCTIONAL-004 | SC-30 | API | 每页题号都从 1 到 20 | P0 |
| TC-API-FUNCTIONAL-005 | SC-30 | API | 三处都写明第几页 | P0 |
| TC-API-FUNCTIONAL-006 | SC-30 | API | 凭页码和题号只能找到一道题 | P0 |
| TC-API-BOUNDARY-001 | SC-30 | API | 分数题的题号为正体并靠左 | P1 |
| TC-UI-FUNCTIONAL-002 | SC-30 | UI | 界面导出三页后题号对应 | P0 |
| TC-API-FUNCTIONAL-007 | SC-31 | API | 三页时按页分组 | P0 |
| TC-API-BOUNDARY-002 | SC-31 | API | 只有一页时不写组标题 | P0 |
| TC-UI-FUNCTIONAL-003 | SC-31 | UI | 界面分别导出三页和一页 | P0 |
| TC-API-FUNCTIONAL-008 | SC-32 | API | 详解里的分数上下排 | P0 |
| TC-API-FUNCTIONAL-009 | SC-32 | API | 详解里的乘方用上标 | P0 |
| TC-UI-FUNCTIONAL-004 | SC-32 | UI | 界面导出分数题和乘方题 | P0 |
| TC-API-FUNCTIONAL-010 | SC-33 | API | 只导试卷时与原来相同 | P0 |
| TC-API-FUNCTIONAL-011 | SC-33 | API | 同时导答案时与原来相同 | P0 |
| TC-API-BOUNDARY-003 | SC-33 | API | 只传详解不导答案时没有题号 | P1 |
| TC-API-BOUNDARY-004 | SC-33 | API | 原签名等价于不带详解 | P1 |
| TC-UI-FUNCTIONAL-005 | SC-33 | UI | 界面不勾详解导出 | P0 |
| TC-API-FUNCTIONAL-012 | SC-34 | API | 一万道详解能生成 | P0 |
| TC-API-FUNCTIONAL-013 | SC-34 | API | 最大题量的文档能在 WPS 打开 | P0 |
| TC-UI-BOUNDARY-001 | SC-34 | UI | 界面按最大题量导出 | P1 |
| TC-API-BOUNDARY-005 | SC-35 | API | 顶点坐标题只缩小答案表 | P0 |
| TC-API-BOUNDARY-006 | SC-35 | API | 宽度刚好放得下和刚好放不下 | P1 |
| TC-API-BOUNDARY-007 | SC-35 | API | 二百题仍是每行四题 | P0 |
| TC-API-BOUNDARY-008 | SC-35 | API | 其他最长的题型不缩小 | P0 |
| TC-API-BOUNDARY-009 | SC-35 | API | 二百题在 WPS 里不折行不裁切 | P0 |
| TC-API-BOUNDARY-011 | SC-35 | API | 字号按页分别判断 | P1 |
| TC-UI-BOUNDARY-002 | SC-35 | UI | 界面导出最长题型 | P0 |
| TC-API-FUNCTIONAL-014 | SC-36 | API | 一百题沿用紧凑排版 | P1 |
| TC-API-BOUNDARY-010 | SC-36 | API | 一百题的试卷正好一页 | P0 |
| TC-UI-BOUNDARY-003 | SC-36 | UI | 界面导出一百题 | P0 |
| TC-API-FUNCTIONAL-015 | SC-37 | API | 等式、依据、步骤依次排列 | P0 |
| TC-API-FUNCTIONAL-016 | SC-37 | API | 等式深红，依据和步骤黑色 | P0 |
| TC-API-FUNCTIONAL-017 | SC-37 | API | 详解分两栏 | P0 |
| TC-API-FUNCTIONAL-018 | SC-37 | API | 先左后右，一题不拆开 | P0 |
| TC-UI-FUNCTIONAL-006 | SC-37 | UI | 界面导出后查看详解 | P0 |

---

## form=api 详细规格（`TC-API-{focus}-{序号}`）

> **公共约定**
> - 「带详解导出」= 调用 `Exporter.exportPages`，导出答案为真、综合模式为假、`withExplanation` 为真；每条用例用独立的空临时目录。
> - 题目默认用固定种子的题目生成器按题型生成；写明「手工构造」的，用三参构造器直接给出算式、答案和详解。
> - 「解压」= 把 docx 当 ZIP 读 `word/document.xml`。最后一个表格之后的内容是详解段。段落文字按文档顺序拼接普通文字和公式文字，分数按「分子/分母」拼。
> - 「题号文本」= 「题号.」，算式第一个字符是 0 ~ 9 时后面再加一个半角空格；以括号、字母、负号等开头时不加。
> - 「估算宽度」按 ALG-003 的字宽表由测试自己计算（题号文本里的空格也算，字宽 0.28），不调用产品代码。单元格可用宽度 118.95 磅。
> - 「WPS 测量脚本」= 用 PowerShell 驱动 `KWPS.Application` 只读打开 docx，读取页码和字符位置，建议放 `tests/api/paper-export/measure-docx-wps.ps1`，由 Implement 编写。用接口导出的文档，WPS 检查统一放在 `MaxSizeExportTest`，等真实导出和各年级详解都完成后一起执行；从界面导出的文档，由 `MainViewExplanationUiTest` 在同一条用例里直接调用这个脚本，不跨测试类传文件。脚本不关闭提示弹窗，超时未打开算失败；超时要给足：最大题量的文档每份至少等 15 分钟（620 页的样张在电脑很忙时打开用了 258 秒）。用时只记录，不判定；结束时关闭文档和 WPS。本机没有 WPS 时用例失败，不能跳过后算通过。
> - 方法名是建议，须能对应 TC 编号。

### TC-API-FUNCTIONAL-001
- **Title**: 答案表在前、详解在后
- **covers (SC)**: SC-29
- **Preconditions**: 「两位小数加法口算」2 页、每页 8 题
- **Steps**: 带详解导出，解压答案文档，按顺序读段落和表格
- **断言**:
  - 有 2 个答案表，每个 2 行、每行 4 格，格内是完整等式
  - 最后一个表之后有一个行高 1 磅的空段落，内含单栏的节属性
  - 第一个「依据：」出现在这个空段落之后；答案表之前和两表之间没有「依据：」
  - 文档末尾的节属性类型为 `nextPage`
- **Script Path**: `src/test/java/com/mathquestion/generator/ExplanationSectionTest.java`，`sectionFollowsSpec`（tasks.md 约定名）

### TC-API-FUNCTIONAL-002
- **Title**: 仍是一个答案文件且文件名不变
- **covers (SC)**: SC-29
- **Preconditions**: 五年级上册同一批 20 题；两个空目录 A、B
- **Steps**: A 带详解导出；B 同样导出答案，但 `withExplanation` 为假；列出两个目录
- **断言**:
  - A、B 都恰有 2 个文件：`五年级上册_口算题.docx`、`五年级上册_答案.docx`
  - 返回结果的 `questionDocx`、`answerDocx` 指向这两个文件，`totalPages` = 1，`totalQuestions` = 20
- **Script Path**: `src/test/java/com/mathquestion/generator/ExportWithExplanationTest.java`，`exportsPaperAndAnswerWithMatchingNumbers`（tasks.md 约定名）

### TC-API-FUNCTIONAL-003
- **Title**: WPS 中详解从新的一页开始
- **covers (SC)**: SC-29
- **Preconditions**: 本机装有 WPS；「两位小数加法口算」1 页 20 题和 3 页各 20 题的带详解答案文档
- **Steps**: 用 WPS 测量脚本打开两份文档，读最后一个答案表末行和详解第一段的页码
- **断言**:
  - 两份文档里，详解第一段的页码都 = 答案表末行的页码 + 1
- **Script Path**: 建议 `MaxSizeExportTest.explanationStartsOnNewPageInWps`，调用 WPS 测量脚本

### TC-API-FUNCTIONAL-004
- **Title**: 每页题号都从 1 到 20
- **covers (SC)**: SC-30
- **Preconditions**: 题型参数传「两位小数加法口算」，题目手工构造两组。甲组 3 页、每页 20 题，按 `3.82－2.07＝`、`(x＋5)²＝`、`a²·a³＝`、`-3－(-8)＝` 循环排列；乙组 1 页 79 题，第 77 ~ 79 题依次是 `-3－(-8)＝`、`(a＋b)²＝`、`3.82－2.07＝`，其余都是 `1＋1＝`
- **Steps**: 两组分别带详解导出，解压两份文档，按页读试卷单元格、答案表单元格、详解等式段开头的题号
- **断言**:
  - 甲组三处的每一页，题号依次为 `1.`、`2.` … `20.`，共 20 个，不重复、不跳号
  - 第 2、3 页也从 `1.` 开始
  - 数字开头的题，题号后有且只有一个半角空格：甲组每页第 1 题以 `1. 3.82－2.07＝` 开头，乙组第 79 题以 `79. 3.82－2.07＝` 开头；带这个空格的 `<w:t>` 都写了 `xml:space="preserve"`
  - 括号、字母、负号开头的题不空格：甲组每页第 2 ~ 4 题以 `2.(x＋5)²＝`、`3.a²·a³＝`、`4.-3－(-8)＝` 开头，乙组第 77、78 题以 `77.-3－(-8)＝`、`78.(a＋b)²＝` 开头
  - 同一道题的题号文本（含空格）在三处完全相同
- **Script Path**: `ExportWithExplanationTest.exportsPaperAndAnswerWithMatchingNumbers`（tasks.md 约定名）

### TC-API-FUNCTIONAL-005
- **Title**: 三处都写明第几页
- **covers (SC)**: SC-30
- **Preconditions**: 同 TC-API-FUNCTIONAL-004 甲组（3 页）的导出结果
- **Steps**: 读试卷和答案表的副标题、详解的组标题
- **断言**:
  - 试卷和答案文档各依次有「两位小数加法口算（第 1 页 / 共 3 页）」「…（第 2 页 / 共 3 页）」「…（第 3 页 / 共 3 页）」
  - 详解依次有「第 1 页，第 1 ~ 20 题」「第 2 页，第 1 ~ 20 题」「第 3 页，第 1 ~ 20 题」
- **Script Path**: `ExportWithExplanationTest.exportsPaperAndAnswerWithMatchingNumbers`（tasks.md 约定名）

### TC-API-FUNCTIONAL-006
- **Title**: 凭页码和题号只能找到一道题
- **covers (SC)**: SC-30
- **Preconditions**: 手工构造 60 道算式各不相同的题，分 3 页
- **Steps**: 带详解导出，把三处内容按（页码，题号）存成三张对照表，与传入的题目逐一比较
- **断言**:
  - 三张表都有 60 个不重复的（页码，题号）
  - 第 p 页第 n 题，去掉题号文本（含空格）后：试卷 = 传入题的算式，答案表 = 该题完整等式，详解 = 该题完整等式和该题自己的依据、步骤
- **Script Path**: `ExportWithExplanationTest.exportsPaperAndAnswerWithMatchingNumbers`（tasks.md 约定名）

### TC-API-FUNCTIONAL-007
- **Title**: 三页时按页分组
- **covers (SC)**: SC-31
- **Preconditions**: 「两位小数加法口算」3 页、每页 20 题
- **Steps**: 带详解导出，解压答案文档，读详解段
- **断言**:
  - 详解等式段共 60 个，与试卷题数相同
  - 组标题共 3 个，文字同 TC-API-FUNCTIONAL-005，21 半磅、加粗、与下段同页
  - 每个组标题之后、下一个组标题之前正好 20 道题
  - 详解段内没有分页符，也没有新的节属性（文档末尾那个除外）
- **Script Path**: `ExplanationSectionTest.sectionFollowsSpec`（tasks.md 约定名）

### TC-API-FUNCTIONAL-008
- **Title**: 详解里的分数上下排
- **covers (SC)**: SC-32
- **Preconditions**: 手工构造一题：算式 `tan30°＝`、答案 `√3/3`；依据为「锐角三角函数的定义」「30° 角的对边为 1 时，斜边为 2，邻边为 √3」；步骤「30° 角的对边为 1 时，斜边为 2，邻边为 √3，所以 tan30°＝1/√3＝√3/3」，步骤依据「锐角三角函数的定义」
- **Steps**: 带详解导出，解压答案文档，读详解段
- **断言**:
  - 等式段有 1 个分式：分子 `√3`、分母 `3`
  - 步骤段有 2 个分式：分子 `1`、分母 `√3`；分子 `√3`、分母 `3`
  - 每个分式各在一个行内 `m:oMath` 里，不在 `m:oMathPara` 里；分子分母为正体、24 半磅
  - 公式文字里没有汉字；详解段的普通文字里没有 `/`
- **Script Path**: `ExplanationSectionTest.sectionFollowsSpec`（tasks.md 约定名）

### TC-API-FUNCTIONAL-009
- **Title**: 详解里的乘方用上标
- **covers (SC)**: SC-32
- **Preconditions**: 手工构造一题：算式 `(-2)³＝`、答案 `-8`，步骤文字含 `(-2)³＝(-2)×(-2)×(-2)＝-8`
- **Steps**: 带详解导出，解压答案文档，读答案表和详解段
- **断言**:
  - 答案表、详解等式段、步骤段都有 `(-2)³`
  - 详解段没有 `^`，也没有 `(-2)3`
- **Script Path**: `ExplanationSectionTest.sectionFollowsSpec`（tasks.md 约定名）

### TC-API-FUNCTIONAL-010
- **Title**: 只导试卷时与原来相同
- **covers (SC)**: SC-33
- **Preconditions**: 改动前用固定题目（算式和答案写死，含普通题和分数题）保存的试卷 `word/document.xml`，分 20 题 1 页、20 题 3 页、100 题 1 页三组
- **Steps**: 用同一批题导出，导出答案为假、`withExplanation` 为假，解压试卷
- **断言**:
  - 三组的 `word/document.xml` 都与保存的内容完全相同
  - 没有答案文件
- **Script Path**: `src/test/java/com/mathquestion/generator/NumberedTableTest.java`，`numberedAndPlainTablesFollowSpec`（tasks.md 约定名）；对照内容由 `BaselineCompareTest` 在改动前生成

### TC-API-FUNCTIONAL-011
- **Title**: 同时导答案时与原来相同
- **covers (SC)**: SC-33
- **Preconditions**: 同上，另有改动前保存的三组答案 `word/document.xml`；同一批题附上详解，用来确认详解不会漏进文档
- **Steps**: 导出答案为真、`withExplanation` 为假，解压试卷和答案
- **断言**:
  - 三组的试卷和答案 `word/document.xml` 都与保存的内容完全相同
  - 答案文档没有「依据：」，没有分栏设置
- **Script Path**: `NumberedTableTest.numberedAndPlainTablesFollowSpec`（tasks.md 约定名）

### TC-API-FUNCTIONAL-012
- **Title**: 一万道详解能生成
- **covers (SC)**: SC-34
- **Preconditions**: 五到九年级题型混合出题，每页 200 题、50 页；不为本用例单独调大内存
- **Steps**: 带详解导出，用流式方式读出两份文档的全部条目和 XML
- **断言**:
  - 导出没有异常或内存不足；`totalPages` = 50，`totalQuestions` = 10000
  - 两份 docx 都含 contracts.md 列出的 6 个条目，每个条目能完整读出，XML 能解析到结尾
  - 试卷 10000 题；详解 10000 道、50 个组标题，最后一个是「第 50 页，第 1 ~ 200 题」
- **Script Path**: `src/test/java/com/mathquestion/generator/MaxSizeExportTest.java`，`tenThousandExplanationsExport`（tasks.md 约定名）

### TC-API-FUNCTIONAL-013
- **Title**: 最大题量的文档能在 WPS 打开
- **covers (SC)**: SC-34
- **Preconditions**: 本机装有 WPS；TC-API-FUNCTIONAL-012 的两份文档
- **Steps**: 用 WPS 测量脚本依次打开试卷和答案，每份的打开超时设为至少 15 分钟，读最后一题；总页数和用时只记录作参考，不判定
- **断言**:
  - 两份文档都打开，没有出现损坏提示或其他提示弹窗
  - 试卷最后一题是 `200.` 开头，答案的详解里能读到第 50 组的第 200 题
- **Script Path**: 建议 `MaxSizeExportTest.maxSizeDocumentsOpenInWps`，调用 WPS 测量脚本

### TC-API-FUNCTIONAL-014
- **Title**: 一百题沿用紧凑排版
- **covers (SC)**: SC-36
- **Preconditions**: 「两位小数加法口算」100 题 1 页
- **Steps**: 同一批题分别带详解和不带详解导出，解压两份试卷比较
- **断言**:
  - 带详解的试卷有 25 行，行高都是 500、固定值；算式 19 半磅
  - 主标题、副标题、学生信息栏段落两份完全相同；学生信息栏存在
  - 纸张 11906 × 16838，上下边距 800、左右 1134
- **Script Path**: `NumberedTableTest.numberedAndPlainTablesFollowSpec`（tasks.md 约定名）

### TC-API-FUNCTIONAL-015
- **Title**: 等式、依据、步骤依次排列
- **covers (SC)**: SC-37
- **Preconditions**: 手工构造 2 题：第 1 题算式 `12×3＝`、答案 `36`，依据「依据甲」「依据乙」，步骤「第一步」「第二步」「第三步」，步骤依据「理由一」「理由二」「理由三」；第 2 题为普通题
- **Steps**: 带详解导出，解压答案文档，读详解段
- **断言**:
  - 第 1 题的 5 个段落依次为：`1. 12×3＝36`、`依据：依据甲；依据乙`、`① 第一步（理由一）`、`② 第二步（理由二）`、`③ 第三步（理由三）`
  - 紧接着是第 2 题的 `2.` 等式段
- **Script Path**: `ExplanationSectionTest.sectionFollowsSpec`（tasks.md 约定名）

### TC-API-FUNCTIONAL-016
- **Title**: 等式深红，依据和步骤黑色
- **covers (SC)**: SC-37
- **Preconditions**: TC-API-FUNCTIONAL-008、015 的题目
- **Steps**: 带详解导出，解压答案文档，读详解各段的颜色、字号、缩进
- **断言**:
  - 等式段所有文字（含题号和分数）颜色为 `B22222`；普通文字 19 半磅；段前 60
  - 依据段和步骤段所有文字（含分数）为黑色：颜色为 `000000`，或不写颜色；普通文字 18 半磅；左缩进 200
- **Script Path**: `ExplanationSectionTest.sectionFollowsSpec`（tasks.md 约定名）

### TC-API-FUNCTIONAL-017
- **Title**: 详解分两栏
- **covers (SC)**: SC-37
- **Preconditions**: 「两位小数加法口算」20 题 1 页
- **Steps**: 带详解导出，解压答案文档，读全部节属性
- **断言**:
  - 共 2 个节属性：第一个单栏；末尾一个为 2 栏、栏距 400、有分隔线
  - 两个节的纸张都是 11906 × 16838，边距都是上下 800、左右 1134
- **Script Path**: `ExplanationSectionTest.sectionFollowsSpec`（tasks.md 约定名）

### TC-API-FUNCTIONAL-018
- **Title**: 先左后右，一题不拆开
- **covers (SC)**: SC-37
- **Preconditions**: 本机装有 WPS；「特殊角三角函数口算」100 题 1 页
- **Steps**: 带详解导出；解压看段落设置；用 WPS 测量脚本读每题首段开头和末段末尾的页码、横向和纵向位置
- **断言**:
  - 每题除最后一段外都设「与下段同页」，最后一段不设；每一段都设「段中不分页」
  - 每题的首段开头和末段末尾在同一页、同一栏，且末段在下方
  - 同一页内，左栏的题号都小于右栏的题号，同栏内从上到下递增
- **Script Path**: 段落设置 `ExplanationSectionTest.sectionFollowsSpec`；位置测量建议 `MaxSizeExportTest.questionsStayInOneColumnInWps`，调用 WPS 测量脚本

### TC-API-BOUNDARY-001
- **Title**: 分数题的题号为正体并靠左
- **covers (SC)**: SC-30
- **Preconditions**: 1 页 20 题：前 19 题为「异分母分数加法口算」，第 20 题手工构造为 `(1/2＋1/4)×8＝`、答案 `6`
- **Steps**: 带详解导出，解压试卷和答案，读表格单元格
- **断言**:
  - 含分数的单元格是一个 `m:oMathPara`，对齐为 `left`，内含一个 `m:oMath`
  - 其中第一个 run 是题号文本，带正体标记 `m:nor`：前 19 题算式以数字开头，题号后带一个空格（如 `1. `），所在的 `<m:t>` 写了 `xml:space="preserve"`；第 20 题以括号开头，题号是 `20.`，不带空格
  - 分数是上下分式，分子分母字号 = 本页字号减 1
- **Script Path**: `NumberedTableTest.numberedAndPlainTablesFollowSpec`（tasks.md 约定名）

### TC-API-BOUNDARY-002
- **Title**: 只有一页时不写组标题
- **covers (SC)**: SC-31
- **Preconditions**: 「两位小数加法口算」20 题 1 页
- **Steps**: 带详解导出，解压答案文档，读详解段
- **断言**:
  - 详解等式段共 20 个，题号 `1.` 到 `20.`
  - 没有「第 1 页，第 1 ~ 20 题」；副标题没有「共 1 页」
- **Script Path**: `ExplanationSectionTest.sectionFollowsSpec`（tasks.md 约定名）

### TC-API-BOUNDARY-003
- **Title**: 只传详解不导答案时没有题号
- **covers (SC)**: SC-33
- **Preconditions**: 固定题目 20 题 1 页，都附详解
- **Steps**: 导出答案为假、`withExplanation` 为真；另用 `withExplanation` 为假导出一次；解压两份试卷
- **断言**:
  - 两次都没有答案文件，`answerDocx` 为 null
  - 两份试卷的 `word/document.xml` 完全相同，单元格文字等于算式，没有题号
- **Script Path**: 建议 `ExportWithExplanationTest.explanationNeedsAnswerExport`

### TC-API-BOUNDARY-004
- **Title**: 原签名等价于不带详解
- **covers (SC)**: SC-33
- **Preconditions**: 固定题目 20 题 2 页，都附详解
- **Steps**: `Exporter.exportPages`、`generateQuestionDocxPages`、`generateAnswerDocxPages` 各用原签名（到综合模式参数为止）和末位传 false 的新重载调用一次
- **断言**:
  - 三个方法各自两次产出的 `word/document.xml` 完全相同
- **Script Path**: 建议 `ExportWithExplanationTest.oldSignaturesMeanNoExplanation`

### TC-API-BOUNDARY-005
- **Title**: 顶点坐标题只缩小答案表
- **covers (SC)**: SC-35
- **Preconditions**: 「二次函数顶点坐标口算」200 题 1 页
- **Steps**: 带详解导出，解压试卷和答案，读表格里文字的字号
- **断言**:
  - 试卷全部单元格 19 半磅（最宽的第 100 ~ 200 题估算 105.26 磅）
  - 答案表全部单元格 18 半磅，包括题号较短的第 1 题（第 100 ~ 200 题在 9.5 磅下估算 123.88 磅，超过 118.95；在 9 磅下为 117.36 磅）
- **Script Path**: `NumberedTableTest.numberedAndPlainTablesFollowSpec`（tasks.md 约定名）

### TC-API-BOUNDARY-006
- **Title**: 宽度刚好放得下和刚好放不下
- **covers (SC)**: SC-35
- **Preconditions**: 手工构造两组题，每组 80 题 1 页，第 2 ~ 80 题的算式都是 `1＋1＝`。甲组第 1 题算式为 `12.5＋(128＋375)＋2468＝`；乙组第 1 题算式为 `12.5×24＋36×125＋2468＝`
- **Steps**: 先由测试按字宽表核对第 1 题连题号和空格的宽度，再分别带详解导出，解压试卷读字号
- **断言**:
  - 甲组第 1 题 `1. 12.5＋(128＋375)＋2468＝` 字宽 12.52，在 9.5 磅下为 118.94 磅，不超过 118.95 → 整页 19 半磅
  - 乙组第 1 题 `1. 12.5×24＋36×125＋2468＝` 字宽 12.54，在 9.5 磅下为 119.13 磅，超过 118.95 → 整页 18 半磅（漏算空格只有 116.47 磅，会误用 19 半磅）
- **Script Path**: `NumberedTableTest.numberedAndPlainTablesFollowSpec`（tasks.md 约定名）

### TC-API-BOUNDARY-007
- **Title**: 二百题仍是每行四题
- **covers (SC)**: SC-35
- **Preconditions**: 「完全平方公式口算展开」200 题 1 页
- **Steps**: 带详解导出，解压试卷和答案，读表格
- **断言**:
  - 两份文档各 1 个表，50 行，每行 4 格，没有空格；最后一格以 `200.` 开头
  - 表宽 9636，4 列各 2409，布局为固定列宽；单元格左边距 30、右边距 0；每格都设不换行；行高 500、固定值
- **Script Path**: `NumberedTableTest.numberedAndPlainTablesFollowSpec`（tasks.md 约定名）

### TC-API-BOUNDARY-008
- **Title**: 其他最长的题型不缩小
- **covers (SC)**: SC-35
- **Preconditions**: 手工构造 200 题 1 页：单数题是 `24×3/4＋24×1/4＝` 与 `24`，双数题是 `(x＋5)²＝` 与 `x²＋10x＋25`（连题号和空格算，除顶点坐标题外估算最宽的两种完整等式）
- **Steps**: 带详解导出，解压试卷和答案，读字号
- **断言**:
  - 试卷和答案表都是 19 半磅（在 9.5 磅下，`199. 24×3/4＋24×1/4＝24` 估算 106.97 磅，`200.(x＋5)²＝x²＋10x＋25` 估算 105.83 磅，都不超过 118.95）
- **Script Path**: `NumberedTableTest.numberedAndPlainTablesFollowSpec`（tasks.md 约定名）

### TC-API-BOUNDARY-009
- **Title**: 二百题在 WPS 里不折行不裁切
- **covers (SC)**: SC-35
- **Preconditions**: 本机装有 WPS；三组题，每组 200 题 1 页：①「小学总复习数与代数计算」；②「二次函数顶点坐标口算」；③ 混排：用固定种子给 57 种题型各出 2000 题，各取连题号和空格估算最宽的完整等式（去掉含「顶点」的题），轮流排满 200 题
- **Steps**: 三组都带详解导出；先用一份故意放入超长算式的样张确认脚本能报出折行；再用 WPS 测量脚本检查 6 份文档的每个单元格
- **断言**:
  - 超长样张被报为折行
  - 每个单元格的首字和末字在同一行（含分数时看公式所在行）
  - 每个单元格最后一个字的右边不超过单元格右边；内容高度不超过行高 25 磅
  - 每行 4 题；第 200 题的题号和题目文字完整
- **Script Path**: 建议 `MaxSizeExportTest.numberedCellsStayOnOneLineInWps`，调用 WPS 测量脚本

### TC-API-BOUNDARY-010
- **Title**: 一百题的试卷正好一页
- **covers (SC)**: SC-36
- **Preconditions**: 本机装有 WPS；「完全平方公式口算展开」「异分母分数加法口算」「二次函数顶点坐标口算」各 3 页、每页 100 题
- **Steps**: 带详解导出三份试卷，用 WPS 测量脚本读总页数，以及每页试卷的主标题、学生信息栏、第 1 题、第 100 题所在的纸张页码
- **断言**:
  - 三份试卷的总页数都是 3
  - 第 N 页试卷的上述四处都在纸张第 N 页；纸张为 A4
- **Script Path**: 建议 `MaxSizeExportTest.hundredQuestionsFitOnePageInWps`，调用 WPS 测量脚本

### TC-API-BOUNDARY-011
- **Title**: 字号按页分别判断
- **covers (SC)**: SC-35
- **Preconditions**: 2 页、每页 200 题：第 1 页全是「二次函数顶点坐标口算」，第 2 页全是「完全平方公式口算展开」
- **Steps**: 带详解导出，解压试卷和答案，按页读字号
- **断言**:
  - 答案表第 1 页 18 半磅，第 2 页 19 半磅
  - 试卷两页都是 19 半磅
- **Script Path**: `NumberedTableTest.numberedAndPlainTablesFollowSpec`（tasks.md 约定名）

---

## form=ui 详细规格（`TC-UI-{focus}-{序号}`）

> **公共约定**：每条用例新构造 `MainView`，保存目录指向本用例专用的空临时目录。未另写时每页 20 题、1 页。「勾两项」= 勾选「同时导出答案」和「详解」。点「确 定」后等结果页出现，再解压导出目录里的文件核对。界面操作的测试类统一为 `src/test/java/com/mathquestion/ui/MainViewExplanationUiTest.java`，要用 WPS 打开的检查也在同一条用例里直接调用 WPS 测量脚本；对应手工用例见 `manual-cases.md`。

### TC-UI-FUNCTIONAL-001
- **Title**: 界面导出带详解的答案
- **covers (SC)**: SC-29
- **Preconditions**: 首页点「五年级」「上 册」，选「两位小数加法口算」
- **Steps**: 1. 勾两项，点「确 定」 2. 列出导出目录并解压答案文档
- **断言**:
  - 目录恰有 `五年级上册_口算题.docx`、`五年级上册_答案.docx`
  - 答案表每行 4 题；表之后是分页的新节，再是 20 道详解
- **Script Path**: `MainViewExplanationUiTest`；MTC-UI-001

### TC-UI-FUNCTIONAL-002
- **Title**: 界面导出三页后题号对应
- **covers (SC)**: SC-30
- **Preconditions**: 同 TC-UI-FUNCTIONAL-001，页数填 3
- **Steps**: 1. 勾两项，点「确 定」 2. 解压两份文档，按页读三处题号
- **断言**:
  - 三处每页题号都是 `1.` 到 `20.`；这个题型的算式都以数字开头，题号后都空一格
  - 试卷和答案表有「（第 1 页 / 共 3 页）」到「（第 3 页 / 共 3 页）」，详解有 3 个对应的组标题
  - 同一页码和题号，试卷的算式是答案表和详解完整等式的开头部分，且后两处相同
- **Script Path**: `MainViewExplanationUiTest`；MTC-UI-002

### TC-UI-FUNCTIONAL-003
- **Title**: 界面分别导出三页和一页
- **covers (SC)**: SC-31
- **Preconditions**: 同 TC-UI-FUNCTIONAL-001
- **Steps**: 1. 页数填 3，勾两项，生成并核对 2. 清空目录，返回主菜单重新进入，页数填 1，确认两项已勾，生成并核对
- **断言**:
  - 3 页时详解 60 道，有「第 2 页，第 1 ~ 20 题」等 3 个组标题
  - 1 页时详解 20 道，没有组标题
- **Script Path**: `MainViewExplanationUiTest`；MTC-UI-003

### TC-UI-FUNCTIONAL-004
- **Title**: 界面导出分数题和乘方题
- **covers (SC)**: SC-32
- **Preconditions**: 分数题从「五年级」「下 册」选「异分母分数加法口算」；乘方题从「七年级」「上 册」选「有理数乘方口算」
- **Steps**: 1. 分别勾两项生成 2. 解压两份答案文档，读详解段
- **断言**:
  - 分数题的依据和步骤段里有上下分式，普通文字里没有「数字/数字」
  - 乘方题的步骤段里有上标字符，没有 `^`
- **Script Path**: `MainViewExplanationUiTest`；MTC-UI-004

### TC-UI-FUNCTIONAL-005
- **Title**: 界面不勾详解导出
- **covers (SC)**: SC-33
- **Preconditions**: 同 TC-UI-FUNCTIONAL-001，「详解」未勾选
- **Steps**: 1. 不勾任何项，生成并核对 2. 清空目录，重新进入，只勾「同时导出答案」，生成并核对
- **断言**:
  - 第 1 步只有试卷；第 2 步有试卷和答案
  - 所有单元格都不以题号开头；答案文档没有「依据：」，只有一个单栏的节
  - 表宽 9026、列宽 2256，算式 22 半磅
- **Script Path**: `MainViewExplanationUiTest`；MTC-UI-005

### TC-UI-FUNCTIONAL-006
- **Title**: 界面导出后查看详解
- **covers (SC)**: SC-37
- **Preconditions**: 首页点「九年级」「上 册」，选「特殊角三角函数口算」
- **Steps**: 1. 勾两项，点「确 定」 2. 解压答案文档，读详解段
- **断言**:
  - 20 道题每道都依次有：题号和完整等式、「依据：」段、从 ① 开始连续编号的步骤段
  - 每个步骤段以「（…）」结尾，括号里不为空
  - 详解为两栏；等式段 `B22222`，依据和步骤段为黑色
- **Script Path**: `MainViewExplanationUiTest`；MTC-UI-009

### TC-UI-BOUNDARY-001
- **Title**: 界面按最大题量导出
- **covers (SC)**: SC-34
- **Preconditions**: 首页点「九年级」的「年级综合」，每页 200 题，页数 50
- **Steps**: 1. 勾两项，点「确 定」，等结果页（等待上限放宽到 10 分钟，只防卡死，不是用时要求） 2. 解压核对
- **断言**:
  - 出现结果页，没有错误弹窗，显示共计 10000 道题目
  - `九年级综合_口算题.docx`、`九年级综合_答案.docx` 都存在；详解 10000 道
  - 本用例不检查打开；在 WPS 中打开由 TC-API-FUNCTIONAL-013 自动检查，MTC-UI-006 手工走查
- **Script Path**: `MainViewExplanationUiTest`；MTC-UI-006

### TC-UI-BOUNDARY-002
- **Title**: 界面导出最长题型
- **covers (SC)**: SC-35
- **Preconditions**: 本机装有 WPS；「六年级」「下 册」选「小学总复习数与代数计算」；「九年级」「下 册」选「二次函数顶点坐标口算」；每页 200 题
- **Steps**: 1. 两种题型分别勾两项生成 2. 用 WPS 测量脚本检查 4 份文档
- **断言**:
  - 试卷和答案表都是 50 行、每行 4 题，最后一题题号为 `200.`
  - 每个单元格不折行，不超出单元格右边，高度不超过行高
- **Script Path**: 建议 `MainViewExplanationUiTest.uiExportedCellsStayOnOneLineInWps`，导出后直接调用 WPS 测量脚本；MTC-UI-007

### TC-UI-BOUNDARY-003
- **Title**: 界面导出一百题
- **covers (SC)**: SC-36
- **Preconditions**: 本机装有 WPS；「七年级」「下 册」选「完全平方公式口算展开」，每页 100 题，页数 2
- **Steps**: 1. 勾两项，点「确 定」 2. 用 WPS 测量脚本检查试卷
- **断言**:
  - 试卷总页数为 2
  - 每页试卷的主标题、学生信息栏、第 1 题和第 100 题在同一页
- **Script Path**: 建议 `MainViewExplanationUiTest.uiExportedHundredQuestionsFitOnePageInWps`，导出后直接调用 WPS 测量脚本；MTC-UI-008

---

## Extension TC（gherkin 外补强）

> 测试设计阶段发现 gherkin 未覆盖的场景，`covers (SC)` 填 `(EXT)`，不计入硬下限。

| TC-ID | covers (SC) | Type | Title | Priority |
|-------|-------------|------|-------|----------|
| TC-API-BOUNDARY-012 | (EXT) | API | 不到 80 题时原字号也不折行 | P1 |
| TC-API-EXCEPTION-001 | (EXT) | API | 某道题没有详解时仍能导出 | P1 |
| TC-API-EXCEPTION-002 | (EXT) | API | 带详解导出时目录建不了 | P1 |

### TC-API-BOUNDARY-012
- **Title**: 不到 80 题时原字号也不折行
- **covers (SC)**: (EXT)
- **Preconditions**: 本机装有 WPS；两组各 79 题 1 页：① 单数题是 `24×3/4＋24×1/4＝24`，双数题是 `(x＋5)²＝x²＋10x＋25`；②「二次函数顶点坐标口算」
- **Steps**: 带详解导出，解压读字号；用 WPS 测量脚本检查 4 份文档
- **断言**:
  - ① 试卷和答案表都是 22 半磅（在 11 磅下，`79. 24×3/4＋24×1/4＝24` 估算 118.36 磅，`78.(x＋5)²＝x²＋10x＋25` 估算 117.04 磅，都不超过 118.95）
  - ② 试卷 22 半磅（估算 116.38 磅），答案表 18 半磅（11 磅下估算 137.94 磅，超过 118.95；9 磅下为 112.86 磅）
  - 4 份文档的每个单元格都不折行、不裁切
- **Script Path**: 建议 `MaxSizeExportTest.numberedCellsStayOnOneLineInWps`

### TC-API-EXCEPTION-001
- **Title**: 某道题没有详解时仍能导出
- **covers (SC)**: (EXT)
- **Preconditions**: 手工构造 3 题，第 2 题用两参构造器（没有详解）；测试接管日志输出
- **Steps**: 带详解导出，解压答案文档，读详解段和日志
- **断言**:
  - 导出没有异常；试卷和答案表的题号仍是 `1.` 到 `3.`
  - 详解段第 2 题只有 `2.` 开头的等式段，后面直接是第 3 题；第 1、3 题的依据和步骤完整
  - 有日志记录这道题没有详解
- **Script Path**: 建议 `ExplanationSectionTest.questionWithoutExplanationKeepsEquation`

### TC-API-EXCEPTION-002
- **Title**: 带详解导出时目录建不了
- **covers (SC)**: (EXT)
- **Preconditions**: 临时目录里先建一个普通文件，用「该文件路径 + 下一级目录名」作目标目录；20 题 1 页
- **Steps**: 带详解导出，捕获异常
- **断言**:
  - 抛出 `IOException`，消息 = 「无法创建输出目录: 」加目标目录的绝对路径
  - 临时目录里没有任何 docx 文件
- **Script Path**: 建议 `ExportWithExplanationTest.reportsDirectoryFailure`

---

## 覆盖率统计

### 矩阵：focus × form

| focus \ form | api | ui |
|--------------|-----|-----|
| functional | TP-API-FUNCTIONAL-001 ~ 018, TC-API-FUNCTIONAL-001 ~ 018 | TP-UI-FUNCTIONAL-001 ~ 006, TC-UI-FUNCTIONAL-001 ~ 006 |
| boundary | TP-API-BOUNDARY-001 ~ 011, TC-API-BOUNDARY-001 ~ 011<br>EXT: TP-API-BOUNDARY-012, TC-API-BOUNDARY-012 | TP-UI-BOUNDARY-001 ~ 003, TC-UI-BOUNDARY-001 ~ 003 |
| security | N/A(单机应用，无登录 / 角色 / 租户；没有用户输入的文字写进文档) | N/A(同左) |
| idempotent | N/A(规格没有规定重复导出的结果，本次未改动) | N/A(同左) |
| exception | EXT: TP-API-EXCEPTION-001, 002, TC-API-EXCEPTION-001, 002 | N/A(9 个场景没有失败路径，导出失败弹窗属 desktop-ui) |
| performance | N/A(规格没有规定用时) | N/A(同左) |

### 硬下限校验

| 维度 | 新增/修改数 | 当前主表合计（不含 Extension） | 状态 |
|------|------------|------------------------------|------|
| `form=api` ≥ 分片端点数 | 0（没有 HTTP 端点） | 29 | 通过（29 ≥ 0） |
| `form=ui` ≥ max(页面数, ui_facing 场景数) | 9（页面数 0；9 个场景都含勾选、导出或打开操作） | 9 | 通过（9 ≥ 9） |
| （多租户场景）`focus=security` × `form=api` ≥ 3 | 不触发 | 0 | 不适用 |

### SC-NN 覆盖率

9 / 9 个场景都有 api 和 ui 两种 TC。主表 38 条（api 29 + ui 9），Extension 3 条。SC-34 的打开检查只用 WPS；微软 Word 没有验证，交付时写明。

### gap 检查说明（覆盖率铁律段）

每个场景的 api 面和 ui 面分别设计，没有以「api 已覆盖」为由省略 ui。0 格依据见上方矩阵。

**Then → 断言逐条核对**：

```
SC-29 ✅ 先是每行 4 题的答案表，结束后另起一页写详解 → TC-API-FUNCTIONAL-001 / 003、TC-UI-FUNCTIONAL-001
SC-29 ✅ 只有一个答案文件，文件名相同               → TC-API-FUNCTIONAL-002、TC-UI-FUNCTIONAL-001
SC-30 ✅ 题号 "1."，每页 1 到 20，同页不重复         → TC-API-FUNCTIONAL-004、TC-API-BOUNDARY-001、TC-UI-FUNCTIONAL-002
SC-30 ✅ 数字开头的题号后空一格，其他开头不空       → TC-API-FUNCTIONAL-004、TC-API-BOUNDARY-001、TC-UI-FUNCTIONAL-002
SC-30 ✅ 三处都写明第几页                           → TC-API-FUNCTIONAL-005、TC-UI-FUNCTIONAL-002
SC-30 ✅ 三处页码题号相同，只能找到一道             → TC-API-FUNCTIONAL-006、TC-UI-FUNCTIONAL-002
SC-31 ✅ 60 道和 20 道，与试卷一致                   → TC-API-FUNCTIONAL-007、TC-API-BOUNDARY-002、TC-UI-FUNCTIONAL-003
SC-31 ✅ 3 页有组标题，1 页没有                      → TC-API-FUNCTIONAL-007、TC-API-BOUNDARY-002、TC-UI-FUNCTIONAL-003
SC-32 ✅ 依据和步骤里分数上下排                     → TC-API-FUNCTIONAL-008、TC-UI-FUNCTIONAL-004
SC-32 ✅ 乘方指数为上标                             → TC-API-FUNCTIONAL-009、TC-UI-FUNCTIONAL-004
SC-33 ✅ 没有题号和详解                             → TC-API-FUNCTIONAL-010 / 011、TC-API-BOUNDARY-003、TC-UI-FUNCTIONAL-005
SC-33 ✅ 内容、字号、间距、分页与原来一致           → TC-API-FUNCTIONAL-010 / 011、TC-API-BOUNDARY-004
SC-34 ✅ 两个文档生成成功，详解 10000 道             → TC-API-FUNCTIONAL-012、TC-UI-BOUNDARY-001
SC-34 ✅ 在 WPS 中打开，没有损坏提示                → TC-API-FUNCTIONAL-013（另有手工 MTC-UI-006）
SC-35 ✅ 仍是每行 4 题                              → TC-API-BOUNDARY-007、TC-UI-BOUNDARY-002
SC-35 ✅ 完整显示，不折行、不裁切                   → TC-API-BOUNDARY-005 / 006 / 008 / 009 / 011、TC-UI-BOUNDARY-002
SC-36 ✅ 标题、信息栏和 100 题在同一页 A4            → TC-API-FUNCTIONAL-014、TC-API-BOUNDARY-010、TC-UI-BOUNDARY-003
SC-37 ✅ 等式、依据、步骤依次写，每步带依据         → TC-API-FUNCTIONAL-015、TC-UI-FUNCTIONAL-006
SC-37 ✅ 左右两栏，先左后右                         → TC-API-FUNCTIONAL-017 / 018、TC-UI-FUNCTIONAL-006
SC-37 ✅ 等式深红，依据和步骤黑色                   → TC-API-FUNCTIONAL-016、TC-UI-FUNCTIONAL-006
```

---

## Supplementary Notes

- **数据唯一性**：入参是学期、题型和固定题目，导出到临时目录，没有需要唯一化的业务键。
- **环境标识**：本文档不出现域名、IP、URL。
- **清理**：临时目录由测试框架删除；用到 WPS 的用例结束时关闭文档和 WPS 进程，避免文件被占用。
- **「最长的题型」怎么选**：按 ALG-003 的字宽表连题号和空格估算当前 57 种题型，完整等式最宽的是顶点坐标题；其次是「小学总复习数与代数计算」（如 `24×3/4＋24×1/4＝24`，数字开头多一个空格，字宽 9.48），再次是「完全平方公式口算展开」（字宽 9.36）。SC-35 要求「最长的题型」和顶点坐标题分别导出，所以前者取「小学总复习数与代数计算」，另用各题型最宽题混排兜底。答案改为最简写法或增加题型后要重新估算。
