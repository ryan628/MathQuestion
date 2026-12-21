---
test_id_version: v2
---

# 验收测试规格

> 生成自：`behaviors/answer-export.gherkin`（SC-23 ~ SC-28）+ `test/answer-export/test-points.md`
> 版本：2026-12-18
> Feature：paper-export（分片 answer-export）

> 编号格式 `TC-{FORM}-{FOCUS}-xxx`（FORM ∈ {api, ui}，FOCUS 闭集见插件 `knowledge/test/test-id-taxonomy.md`）。
>
> `covers (SC)` 列反指 `behaviors/answer-export.gherkin` 的 SC-NN；Extension TC 段填 `(EXT)`。**不使用 `us:` 字段 / `US` 列**。
>
> 本项目是单机桌面应用，无 HTTP 端点：`form=api` = 进程内公开 API 调用 + 解包 DOCX 断言，用 JUnit 5 实现，可重复自动化；`form=ui` = 操作 JavaFX 桌面界面，由 TestFX 自动化用例 `MainViewMixedModeUiTest` 承接（decisions.md ADR-04），Verify 阶段再补一次实机走查。

## 知识来源

> **知识来源**
> - `[知识库无对应记录，依赖需求文档]`：本项目无独立领域知识库，命名与标题常量、边界取自本 Feature 的 specs 与交付决策。
> - `sdlc/specs/features/paper-export/contracts.md#DOCX 固定文本与版式常量` → 文件名前缀、主 / 副标题、答案文件名、答案着色 `B22222`、学生信息栏文字
> - `sdlc/specs/features/paper-export/contracts.md#年级综合模式的传入方式` → `gradeMixed` 重载、`Grade.getMixedName()`
> - `sdlc/specs/features/paper-export/algorithms.md#ALG-001` → 多页追加页码、单页不追加
> - `sdlc/specs/features/desktop-ui/ui/views/pc-result.md` → 结果页保存路径显示、「在 Word 中打开试卷」按钮

## 信源清单

<!-- sources-manifest:begin -->
### fix-grade-mixed-mode @ 2026-12-18

- specs：`sdlc/specs/features/paper-export/behaviors/answer-export.gherkin#SC-23 ~ SC-28`
- specs：`sdlc/specs/features/paper-export/contracts.md#数据传递契约`、`#公共数据结构`、`#DOCX 固定文本与版式常量`、`#年级综合模式的传入方式`、`#错误码`
- specs：`sdlc/specs/features/paper-export/algorithms.md#ALG-001`
- specs：`sdlc/specs/features/paper-export/ui/views/_index.md`
- specs：`sdlc/specs/features/desktop-ui/ui/views/pc-result.md#功能点`、`#操作`
- 同分片产物：`test/answer-export/test-points.md`、`test/answer-export/review-report.md`
- delivery 文档：`decisions.md#ADR-01`、`#ADR-02`、`#ADR-04`；`tasks.md`（JUnit 用例名约定：`ExporterTest.testMixedModeDocxTitles`、`ExporterTest.testMixedModeFileNames`、`GradeTest.testMixedNameCoversAllEighteenTerms`）
- code（只确认既有测试形态）：`src/test/java/com/mathquestion/generator/ExporterTest.java`
<!-- sources-manifest:end -->

---

## BH form 适用性声明

> 声明轴 form 为单值闭集（api / ui / none）。本分片 6 个 SC 在进程内 API 与界面两个面都有可观察结果，下表取可重复自动化的 `api` 作主声明；界面面由 `TC-UI-*`（TestFX 自动化 + Verify 补充实机走查）承接，无任何 BH 声明 none。

| BH-ID | form | 理由 |
|-------|------|------|
| SC-23 | api | 导出入口 + 答案文档内容均可进程内断言；界面面见 TC-UI-FUNCTIONAL-001 |
| SC-24 | api | 同上；界面面见 TC-UI-FUNCTIONAL-002 |
| SC-25 | api | 文件名可进程内断言；界面面见 TC-UI-FUNCTIONAL-003 |
| SC-26 | api | 标题文本可解包断言；界面面见 TC-UI-FUNCTIONAL-004 |
| SC-27 | api | 同上；界面面见 TC-UI-FUNCTIONAL-005 |
| SC-28 | api | 回归可进程内断言；界面面见 TC-UI-FUNCTIONAL-006 |

---

## Overview Table

> 全 TC 一览（Extension TC 见独立段）。

| ID | SC | Type | Title | Priority |
|----|----|------|-------|----------|
| TC-API-FUNCTIONAL-001 | SC-23 | API | 单学期勾选答案生成两份文件 | P0 |
| TC-API-FUNCTIONAL-002 | SC-23 | API | 答案文档深红色且无学生信息栏 | P0 |
| TC-UI-FUNCTIONAL-001 | SC-23 | UI | 界面勾选后导出两份文件 | P0 |
| TC-API-FUNCTIONAL-003 | SC-24 | API | 不勾选仅生成试卷 | P0 |
| TC-UI-FUNCTIONAL-002 | SC-24 | UI | 界面不勾选仅得到试卷 | P1 |
| TC-API-FUNCTIONAL-004 | SC-25 | API | 综合模式试卷文件名 | P0 |
| TC-API-BOUNDARY-001 | SC-25 | API | 十八个学期综合名称与上下册一致 | P0 |
| TC-API-BOUNDARY-005 | SC-25, SC-26, SC-27 | API | 综合模式题型参数为空时不抛异常 | P1 |
| TC-UI-FUNCTIONAL-003 | SC-25 | UI | 界面综合模式结果页文件名 | P0 |
| TC-API-FUNCTIONAL-005 | SC-26 | API | 综合试卷主副标题 | P0 |
| TC-API-BOUNDARY-002 | SC-26, SC-27 | API | 多页副标题追加页码 | P0 |
| TC-API-BOUNDARY-004 | SC-26 | API | 单页副标题不追加页码 | P1 |
| TC-UI-FUNCTIONAL-004 | SC-26 | UI | Word 中查看综合试卷标题 | P1 |
| TC-API-FUNCTIONAL-006 | SC-27 | API | 综合加答案的两个文件名 | P0 |
| TC-API-FUNCTIONAL-007 | SC-27 | API | 综合答案文档标题 | P0 |
| TC-UI-FUNCTIONAL-005 | SC-27 | UI | 界面综合模式勾选答案 | P0 |
| TC-API-FUNCTIONAL-008 | SC-28 | API | 单学期标题与文件名回归 | P0 |
| TC-API-BOUNDARY-003 | SC-28 | API | 旧签名等价于 gradeMixed 为 false | P0 |
| TC-UI-FUNCTIONAL-006 | SC-28 | UI | 界面单学期流程回归 | P0 |

> Type 列闭集：`API` / `UI`；Priority 列闭集：`P0` / `P1`。

---

## 主表（按 SC-NN 顺序分组）

### SC-23：勾选「同时导出答案」时一并生成试卷与答案 DOCX

| TC-ID | covers (SC) | Type | Title | Priority |
|-------|-------------|------|-------|----------|
| TC-API-FUNCTIONAL-001 | SC-23 | API | 单学期勾选答案生成两份文件 | P0 |
| TC-API-FUNCTIONAL-002 | SC-23 | API | 答案文档深红色且无学生信息栏 | P0 |
| TC-UI-FUNCTIONAL-001 | SC-23 | UI | 界面勾选后导出两份文件 | P0 |

### SC-24：未勾选「同时导出答案」时仅生成试卷 DOCX

| TC-ID | covers (SC) | Type | Title | Priority |
|-------|-------------|------|-------|----------|
| TC-API-FUNCTIONAL-003 | SC-24 | API | 不勾选仅生成试卷 | P0 |
| TC-UI-FUNCTIONAL-002 | SC-24 | UI | 界面不勾选仅得到试卷 | P1 |

### SC-25：综合模式导出文件名为「X年级综合_口算题.docx」

| TC-ID | covers (SC) | Type | Title | Priority |
|-------|-------------|------|-------|----------|
| TC-API-FUNCTIONAL-004 | SC-25 | API | 综合模式试卷文件名 | P0 |
| TC-API-BOUNDARY-001 | SC-25 | API | 十八个学期综合名称与上下册一致 | P0 |
| TC-API-BOUNDARY-005 | SC-25, SC-26, SC-27 | API | 综合模式题型参数为空时不抛异常 | P1 |
| TC-UI-FUNCTIONAL-003 | SC-25 | UI | 界面综合模式结果页文件名 | P0 |

### SC-26：综合模式文档主标题与副标题如实标注综合

| TC-ID | covers (SC) | Type | Title | Priority |
|-------|-------------|------|-------|----------|
| TC-API-FUNCTIONAL-005 | SC-26 | API | 综合试卷主副标题 | P0 |
| TC-API-BOUNDARY-002 | SC-26, SC-27 | API | 多页副标题追加页码 | P0 |
| TC-API-BOUNDARY-004 | SC-26 | API | 单页副标题不追加页码 | P1 |
| TC-UI-FUNCTIONAL-004 | SC-26 | UI | Word 中查看综合试卷标题 | P1 |

### SC-27：综合模式勾选同时导出答案生成配套答案文档

| TC-ID | covers (SC) | Type | Title | Priority |
|-------|-------------|------|-------|----------|
| TC-API-FUNCTIONAL-006 | SC-27 | API | 综合加答案的两个文件名 | P0 |
| TC-API-FUNCTIONAL-007 | SC-27 | API | 综合答案文档标题 | P0 |
| TC-UI-FUNCTIONAL-005 | SC-27 | UI | 界面综合模式勾选答案 | P0 |

### SC-28：单学期模式命名与文档标题保持不变

| TC-ID | covers (SC) | Type | Title | Priority |
|-------|-------------|------|-------|----------|
| TC-API-FUNCTIONAL-008 | SC-28 | API | 单学期标题与文件名回归 | P0 |
| TC-API-BOUNDARY-003 | SC-28 | API | 旧签名等价于 gradeMixed 为 false | P0 |
| TC-UI-FUNCTIONAL-006 | SC-28 | UI | 界面单学期流程回归 | P0 |

---

## form=api 详细规格（`TC-API-{focus}-{序号}`）

> 公共约定：以下 TC 均在 JUnit 5 中以临时目录作导出目录；题目用题目生成器按所给题型生成 N 道；「解包」= 把生成的 docx 当 ZIP 读取 `word/document.xml` 取文本；业务入参中的学期、题型取枚举值，无需唯一化；临时目录由测试框架自动清理（Cleanup）。

### TC-API-FUNCTIONAL-001

- **Title**: 单学期勾选答案生成两份文件
- **covers (SC)**: SC-23
- **Preconditions**: 一个空的临时导出目录；用「整十整百数乘一位数」之外的任一三年级上册题型生成 12 道题，放成 1 页
- **Steps**: 调用导出（入参：该目录、三年级上册、该题型、1 页题目、导出答案 = 开、综合模式 = 关）
- **断言**:
  - `questionDocx.getName()` = `三年级上册_口算题.docx`，文件存在且长度 > 0
  - `answerDocx` 非 null，`answerDocx.getName()` = `三年级上册_答案.docx`，文件存在且长度 > 0
  - `totalPages` = 1，`totalQuestions` = 12
  - 目录内恰有这两个 `.docx` 文件
- **Script Path**: 建议 `src/test/java/com/mathquestion/generator/ExporterTest.java`，形态同既有 `testExportWithAnswerGeneratesBothGradeNamedDocx`（该用例用三年级下册，本 TC 的三年级上册由 Implement 参数化或另加方法，方法名含 `TC-API-FUNCTIONAL-001`）

### TC-API-FUNCTIONAL-002

- **Title**: 答案文档深红色且无学生信息栏
- **covers (SC)**: SC-23
- **Preconditions**: 同 TC-API-FUNCTIONAL-001 的导出结果（试卷与答案两份文件）
- **Steps**: 解包试卷文档与答案文档的 `word/document.xml`
- **断言**:
  - 答案文档的 `document.xml` 含 `B22222`
  - 答案文档不含「班级：」「学号：」「姓名：」「成绩：」
  - 试卷文档含「班级：」「学号：」「姓名：」「成绩：」，且不含 `B22222`
- **Script Path**: 建议 `src/test/java/com/mathquestion/generator/ExporterTest.java`，新增方法（方法名含 `TC-API-FUNCTIONAL-002`，名称由 Implement 定）

### TC-API-FUNCTIONAL-003

- **Title**: 不勾选仅生成试卷
- **covers (SC)**: SC-24
- **Preconditions**: 一个空的临时导出目录；用三年级上册任一题型生成 10 道题，放成 1 页
- **Steps**: 调用导出（入参：该目录、三年级上册、该题型、1 页题目、导出答案 = 关、综合模式 = 关）
- **断言**:
  - `questionDocx.getName()` = `三年级上册_口算题.docx`，文件存在且长度 > 0
  - `answerDocx` = null
  - 目录内不存在名为 `三年级上册_答案.docx` 的文件；目录内 `.docx` 文件数 = 1
- **Script Path**: 建议 `src/test/java/com/mathquestion/generator/ExporterTest.java`，形态同既有 `testExportWithoutAnswerUsesGradeNamedQuestionDocx`（该用例用一年级上册，本 TC 的三年级上册由 Implement 参数化或另加方法）

### TC-API-FUNCTIONAL-004

- **Title**: 综合模式试卷文件名
- **covers (SC)**: SC-25
- **Preconditions**: 空临时导出目录；用七年级上册首个题型生成 10 道题（模拟界面实际传值），1 页
- **Steps**: 调用导出（入参：该目录、七年级上册、该题型、1 页题目、导出答案 = 关、综合模式 = 开）
- **断言**:
  - `questionDocx.getName()` = `七年级综合_口算题.docx`，文件存在且长度 > 0
  - 文件名不含「上册」「下册」
  - `answerDocx` = null
- **Script Path**: `src/test/java/com/mathquestion/generator/ExporterTest.java`，方法 `testMixedModeFileNames`（tasks.md 约定名）

### TC-API-FUNCTIONAL-005

- **Title**: 综合试卷主副标题
- **covers (SC)**: SC-26
- **Preconditions**: 空临时导出目录；用七年级上册首个题型生成题目，放成 2 页；记录该题型的名称
- **Steps**: 调用导出（综合模式 = 开，导出答案 = 关），解包试卷文档 `document.xml`
- **断言**:
  - 含「七年级综合口算题」
  - 含「全册综合」
  - 不含「七年级第一学期」
  - 不含传入题型的名称
- **Script Path**: `src/test/java/com/mathquestion/generator/ExporterTest.java`，方法 `testMixedModeDocxTitles`（tasks.md 约定名，2 页数据）

### TC-API-FUNCTIONAL-006

- **Title**: 综合加答案的两个文件名
- **covers (SC)**: SC-27
- **Preconditions**: 空临时导出目录；七年级上册首个题型生成 10 道题，1 页
- **Steps**: 调用导出（综合模式 = 开，导出答案 = 开）
- **断言**:
  - `questionDocx.getName()` = `七年级综合_口算题.docx`，存在且长度 > 0
  - `answerDocx` 非 null，`answerDocx.getName()` = `七年级综合_答案.docx`，存在且长度 > 0
  - 目录内 `.docx` 文件数 = 2
- **Script Path**: `src/test/java/com/mathquestion/generator/ExporterTest.java`，方法 `testMixedModeFileNames`（tasks.md 约定名，含「勾选 / 不勾选」两种分支）

### TC-API-FUNCTIONAL-007

- **Title**: 综合答案文档标题
- **covers (SC)**: SC-27
- **Preconditions**: 同 TC-API-FUNCTIONAL-005 的 2 页入参，导出答案 = 开
- **Steps**: 调用导出（综合模式 = 开），解包答案文档 `document.xml`
- **断言**:
  - 含「七年级综合口算题答案」
  - 含「全册综合」
  - 不含「七年级第一学期」
  - 含 `B22222`，不含「班级：」
- **Script Path**: `src/test/java/com/mathquestion/generator/ExporterTest.java`，方法 `testMixedModeDocxTitles`（tasks.md 约定名，答案文档分支）

### TC-API-FUNCTIONAL-008

- **Title**: 单学期标题与文件名回归
- **covers (SC)**: SC-28
- **Preconditions**: 空临时导出目录；用三年级上册题型「整十整百数乘一位数」生成 10 道题，1 页
- **Steps**: 调用导出（导出答案 = 关，综合模式 = 关），解包试卷文档 `document.xml`
- **断言**:
  - `questionDocx.getName()` = `三年级上册_口算题.docx`
  - `document.xml` 含「三年级第一学期口算题」与「整十整百数乘一位数」
  - 不含「全册综合」「三年级综合」
- **Script Path**: 建议 `src/test/java/com/mathquestion/generator/ExporterTest.java`，新增方法（方法名含 `TC-API-FUNCTIONAL-008`）；另需回归 `AllFeaturesVerificationTest` 单学期标题既有断言保持绿

### TC-API-BOUNDARY-001

- **Title**: 十八个学期综合名称与上下册一致
- **covers (SC)**: SC-25
- **Preconditions**: 无（枚举 `Grade` 的 18 个常量）
- **Steps**: 对 18 个学期逐个读取综合名称
- **断言**:
  - 一年级两册均 = 「一年级综合」；七年级两册均 = 「七年级综合」；九年级两册均 = 「九年级综合」
  - 18 个结果均非空，且同一年级的上、下册结果相同
- **Script Path**: `src/test/java/com/mathquestion/model/GradeTest.java`（现有测试目录中尚无该类，Implement 阶段新建），方法 `testMixedNameCoversAllEighteenTerms`（tasks.md 约定名）

### TC-API-BOUNDARY-002

- **Title**: 多页副标题追加页码
- **covers (SC)**: SC-26, SC-27
- **Preconditions**: 空临时导出目录；七年级上册首个题型生成题目，放成 2 页
- **Steps**: 调用导出（综合模式 = 开，导出答案 = 开），分别解包试卷与答案文档
- **断言**:
  - 两份文档均含「全册综合（第 1 页 / 共 2 页）」与「全册综合（第 2 页 / 共 2 页）」
  - `totalPages` = 2
- **Script Path**: `src/test/java/com/mathquestion/generator/ExporterTest.java`，方法 `testMixedModeDocxTitles`（tasks.md 约定名；该方法按 tasks.md 已断言「第 1 页 / 共 2 页」，第 2 页与答案文档分支由 Implement 补齐）

### TC-API-BOUNDARY-003

- **Title**: 旧签名等价于 gradeMixed 为 false
- **covers (SC)**: SC-28
- **Preconditions**: 两个空临时目录 A、B；同一组三年级上册题目（同一份题目对象，避免随机差异）
- **Steps**: 目录 A 用旧签名导出（导出答案 = 开）；目录 B 用带 `gradeMixed = false` 的新重载导出（导出答案 = 开）；分别解包两个目录里的试卷与答案文档
- **断言**:
  - 两目录文件名集合相同（`三年级上册_口算题.docx`、`三年级上册_答案.docx`）
  - 试卷文档里主标题与副标题文本两边相同；答案文档同样相同
- **Script Path**: 建议 `src/test/java/com/mathquestion/generator/ExporterTest.java`，新增方法（方法名含 `TC-API-BOUNDARY-003`）

### TC-API-BOUNDARY-004

- **Title**: 单页副标题不追加页码
- **covers (SC)**: SC-26
- **Preconditions**: 空临时导出目录；七年级上册首个题型生成题目，放成 1 页
- **Steps**: 调用导出（综合模式 = 开，导出答案 = 关），解包试卷文档
- **断言**:
  - 含「全册综合」
  - 不含「（第 1 页 / 共 1 页）」，不含「共 1 页」
  - `totalPages` = 1
- **Script Path**: 建议 `src/test/java/com/mathquestion/generator/ExporterTest.java`，新增方法（方法名含 `TC-API-BOUNDARY-004`）

### TC-API-BOUNDARY-005

- **Title**: 综合模式题型参数为空时不抛异常
- **covers (SC)**: SC-25, SC-26, SC-27
- **Preconditions**: 空临时导出目录；用七年级上册任一题型生成 10 道题，1 页，导出时 `type` 传空
- **Steps**: 调用导出（综合模式 = 开，导出答案 = 开，`type` = null），解包试卷与答案文档
- **断言**:
  - 调用不抛任何异常
  - `questionDocx.getName()` = `七年级综合_口算题.docx`；`answerDocx.getName()` = `七年级综合_答案.docx`
  - 试卷含「七年级综合口算题」与「全册综合」；答案含「七年级综合口算题答案」与「全册综合」
- **Script Path**: 建议 `src/test/java/com/mathquestion/generator/ExporterTest.java`，新增方法（方法名含 `TC-API-BOUNDARY-005`）

---

## form=ui 详细规格（`TC-UI-{focus}-{序号}`）

> 公共约定：界面自动化由 TestFX 承担（decisions.md ADR-04），以下 TC 对应 `MainViewMixedModeUiTest` 的用例，Verify 阶段在真机上按步骤补充走查，对应手工用例见同目录 `manual-cases.md`（MTC-UI-*）。**Script Path 统一写 TestFX 测试类名**。前置：已构建并能启动桌面应用；导出目录用应用默认目录或界面里选定的目录，每次走查前确认目录里没有同名旧文件。

### TC-UI-FUNCTIONAL-001

- **Title**: 界面勾选后导出两份文件
- **covers (SC)**: SC-23
- **Preconditions**: 应用已启动，位于首页
- **Steps**:
  1. 在首页进入「三年级上册」，选任一题型，进入参数输入页
  2. 勾选「同时导出答案」，确认生成
  3. 在结果页读「保存路径」，点击「打开文件所在文件夹」
  4. 点击「在 Word 中打开试卷 (DOCX)」，再在文件夹里用 Word 打开 `三年级上册_答案.docx`
- **断言**:
  - 结果页「保存路径」显示的文件名为 `三年级上册_口算题.docx`
  - 文件夹内同时有 `三年级上册_口算题.docx` 与 `三年级上册_答案.docx`
  - 答案文档文字为深红色，页面顶部没有班级 / 学号 / 姓名 / 成绩栏
- **Script Path**: TestFX 自动化用例 MainViewMixedModeUiTest（ADR-04），Verify 补充实机走查，对应 MTC-UI-*

### TC-UI-FUNCTIONAL-002

- **Title**: 界面不勾选仅得到试卷
- **covers (SC)**: SC-24
- **Preconditions**: 应用已启动，位于首页
- **Steps**:
  1. 进入「三年级上册」，选任一题型，进入参数输入页
  2. 不勾选「同时导出答案」，确认生成
  3. 读结果页「保存路径」，点击「打开文件所在文件夹」
- **断言**:
  - 保存路径文件名为 `三年级上册_口算题.docx`
  - 文件夹里没有 `三年级上册_答案.docx`
- **Script Path**: TestFX 自动化用例 MainViewMixedModeUiTest（ADR-04），Verify 补充实机走查，对应 MTC-UI-*

### TC-UI-FUNCTIONAL-003

- **Title**: 界面综合模式结果页文件名
- **covers (SC)**: SC-25
- **Preconditions**: 应用已启动，位于首页
- **Steps**:
  1. 在首页点击「七年级」的「年级综合」，进入参数输入页
  2. 不勾选「同时导出答案」，确认生成
  3. 读结果页「保存路径」与左侧摘要
- **断言**:
  - 保存路径文件名为 `七年级综合_口算题.docx`，不含「上册」
  - 左侧摘要显示「七年级综合」，不显示题型名
- **Script Path**: TestFX 自动化用例 MainViewMixedModeUiTest（ADR-04），Verify 补充实机走查，对应 MTC-UI-*

### TC-UI-FUNCTIONAL-004

- **Title**: Word 中查看综合试卷标题
- **covers (SC)**: SC-26
- **Preconditions**: 已按 TC-UI-FUNCTIONAL-003 生成综合试卷（建议页数设为 2 页，便于核对页码）
- **Steps**: 在结果页点击「在 Word 中打开试卷 (DOCX)」，查看第 1 页和第 2 页顶部
- **断言**:
  - 主标题「七年级综合口算题」居中
  - 副标题「全册综合（第 1 页 / 共 2 页）」「全册综合（第 2 页 / 共 2 页）」
  - 文档里没有「七年级第一学期」
- **Script Path**: TestFX 自动化用例 MainViewMixedModeUiTest（ADR-04），Verify 补充实机走查，对应 MTC-UI-*

### TC-UI-FUNCTIONAL-005

- **Title**: 界面综合模式勾选答案
- **covers (SC)**: SC-27
- **Preconditions**: 应用已启动，位于首页
- **Steps**:
  1. 点击「七年级」的「年级综合」，进入参数输入页，页数设为 2 页
  2. 勾选「同时导出答案」，确认生成
  3. 点击「打开文件所在文件夹」，用 Word 打开 `七年级综合_答案.docx`
- **断言**:
  - 文件夹内有 `七年级综合_口算题.docx` 与 `七年级综合_答案.docx`
  - 答案文档主标题「七年级综合口算题答案」，副标题「全册综合（第 1 页 / 共 2 页）」及第 2 页对应文字
- **Script Path**: TestFX 自动化用例 MainViewMixedModeUiTest（ADR-04），Verify 补充实机走查，对应 MTC-UI-*

### TC-UI-FUNCTIONAL-006

- **Title**: 界面单学期流程回归
- **covers (SC)**: SC-28
- **Preconditions**: 应用已启动，位于首页
- **Steps**:
  1. 进入「三年级上册」，选题型「整十整百数乘一位数」，进入参数输入页，确认生成
  2. 读结果页左侧摘要与「保存路径」；点击「在 Word 中打开试卷 (DOCX)」
- **断言**:
  - 左侧年级标签「三年级第一学期」，并显示题型名「整十整百数乘一位数」
  - 保存路径文件名为 `三年级上册_口算题.docx`
  - Word 中主标题「三年级第一学期口算题」，副标题「整十整百数乘一位数」
- **Script Path**: TestFX 自动化用例 MainViewMixedModeUiTest（ADR-04），Verify 补充实机走查，对应 MTC-UI-*

---

## Extension TC（gherkin 外补强）

> 测试设计阶段发现 gherkin 未覆盖的场景。`covers (SC)` 列填 `(EXT)`；默认不回流改 gherkin。Extension TC 不计入硬下限分母。

| TC-ID | covers (SC) | Type | Title | Priority |
|-------|-------------|------|-------|----------|
| TC-API-EXCEPTION-001 | (EXT) | API | 综合模式导出目录无法创建时报错 | P1 |

### Extension TC 详细规格

#### TC-API-EXCEPTION-001

- **Title**: 综合模式导出目录无法创建时报错
- **covers (SC)**: (EXT)
- **Preconditions**: 在临时目录里先建一个普通文件，把「该文件路径下再加一级子目录名」作为导出目标目录（父级是文件，目录无法创建）；七年级上册首个题型生成 10 道题，1 页
- **Steps**: 调用导出（综合模式 = 开，导出答案 = 开），捕获异常
- **断言**:
  - 抛出 `IOException`
  - 异常消息以「无法创建输出目录: 」开头，并含该目标路径的绝对路径
  - 临时目录中不存在 `七年级综合_口算题.docx` 与 `七年级综合_答案.docx`
- **Script Path**: 建议 `src/test/java/com/mathquestion/generator/ExporterTest.java`，新增方法（方法名含 `TC-API-EXCEPTION-001`）

---

## 覆盖率统计

### 矩阵：focus × form

| focus \ form | api | ui |
|--------------|-----|-----|
| functional | TP-API-FUNCTIONAL-001 ~ 008, TC-API-FUNCTIONAL-001 ~ 008 | TP-UI-FUNCTIONAL-001 ~ 006, TC-UI-FUNCTIONAL-001 ~ 006 |
| boundary | TP-API-BOUNDARY-001 ~ 005, TC-API-BOUNDARY-001 ~ 005 | N/A(界面只有勾选与否、综合与否的二态选择，无数值或文本输入框，二态已在 functional 两侧覆盖) |
| security | N/A(单机桌面应用，无登录 / 角色 / 租户；文件名前缀取自 `Grade` 枚举，无用户输入拼接，无路径注入面) | N/A(同左) |
| idempotent | N/A(规格未定义同目录重复导出的语义，本交付未改动该行为；已作为 GAP-001 交 Human 确认) | N/A(同左) |
| exception | EXT: TP-API-EXCEPTION-001, TC-API-EXCEPTION-001 | N/A(导出失败弹窗属 desktop-ui 的 BH-24，本分片 SC-23 ~ SC-28 无失败路径场景) |
| performance | N/A(gherkin / contracts / decisions 均未提性能要求) | N/A(同左) |

### 硬下限校验

| 维度 | 新增/修改数 | 当前主表合计（不含 Extension） | 状态 |
|------|------------|------------------------------|------|
| `form=api` ≥ 分片端点数 | 0（无 HTTP 端点，分片头部无 `# 端点:` 注释） | 13 | 13 ≥ 0 通过 |
| `form=ui` ≥ max(分片页面数, ui_facing BH 数) | 6（分片页面数 0，ui_facing 场景数 6，取较大值；paper-export 无独立页面，SC-23 ~ SC-28 的 Given / When 均含界面选择、勾选、点击导出） | 6 | 通过（6 ≥ 6） |
| （多租户场景）`focus=security` × `form=api` ≥ 3 | 不触发（无 `isMultiTenant: true`） | 0 | 不适用 |

### SC-NN 覆盖率

SC-NN 覆盖率：6 / 6（SC-23 ~ SC-28 每条均有 api 与 ui 两个 form 的 TC）。主表 TC 19 条（api 13 + ui 6），Extension TC 1 条。

### gap 检查说明（覆盖率铁律段）

**Step 0（UI 断言扫描）**：SC-23 ~ SC-28 的 Then 子句断言的是导出文件与文档标题，没有「页面显示 / 系统提示 / 按钮禁用」类关键词；但 Given / When 含界面选择、勾选、点击导出操作，因此每条 SC 的 `ui` 格不填 N/A，各配一条 `TC-UI-FUNCTIONAL-*`。界面侧可观察到的是结果页「保存路径」与摘要、文件夹里的文件、Word 打开后的标题。

二 form 独立判断：每条 SC 的 api 面（文件名、标题文本可解包断言）与 ui 面（真实界面操作后得到的文件）各自有 TC，没有以「api 已覆盖」为由省略 ui。

0 格依据见上方矩阵各 N/A 格；idempotent 两格依据是「规格未定义」，已列为 review-report 的 GAP-001 待 Human 确认。

**Then → 断言逐条翻译核对**：

```
SC-23 ✅ 生成 三年级上册_口算题.docx        → TC-API-FUNCTIONAL-001 / TC-UI-FUNCTIONAL-001
SC-23 ✅ 同目录生成 三年级上册_答案.docx    → TC-API-FUNCTIONAL-001 / TC-UI-FUNCTIONAL-001
SC-23 ✅ 沿用 B22222 与无学生信息栏         → TC-API-FUNCTIONAL-002 / TC-UI-FUNCTIONAL-001
SC-24 ✅ 仅生成试卷、不生成答案文件         → TC-API-FUNCTIONAL-003 / TC-UI-FUNCTIONAL-002
SC-25 ✅ 生成 七年级综合_口算题.docx        → TC-API-FUNCTIONAL-004 / TC-UI-FUNCTIONAL-003（名称来源 TC-API-BOUNDARY-001、空题型 TC-API-BOUNDARY-005）
SC-26 ✅ 主标题 七年级综合口算题            → TC-API-FUNCTIONAL-005 / TC-UI-FUNCTIONAL-004
SC-26 ✅ 副标题 全册综合                    → TC-API-FUNCTIONAL-005 / TC-API-BOUNDARY-004
SC-26 ✅ 多页副标题追加页码                 → TC-API-BOUNDARY-002 / TC-UI-FUNCTIONAL-004
SC-27 ✅ 两个综合命名文件                   → TC-API-FUNCTIONAL-006 / TC-UI-FUNCTIONAL-005
SC-27 ✅ 答案主标题 七年级综合口算题答案    → TC-API-FUNCTIONAL-007 / TC-UI-FUNCTIONAL-005
SC-27 ✅ 答案副标题 全册综合 + 多页页码      → TC-API-FUNCTIONAL-007 / TC-API-BOUNDARY-002
SC-28 ✅ 文件名 三年级上册_口算题.docx      → TC-API-FUNCTIONAL-008 / TC-UI-FUNCTIONAL-006
SC-28 ✅ 主标题 三年级第一学期口算题        → TC-API-FUNCTIONAL-008 / TC-UI-FUNCTIONAL-006
SC-28 ✅ 副标题 整十整百数乘一位数          → TC-API-FUNCTIONAL-008 / TC-UI-FUNCTIONAL-006（旧签名等价 TC-API-BOUNDARY-003）
```

---

## Supplementary Notes

### Test Data Uniqueness

本分片的入参是学期与题型枚举，导出目录用 JUnit 临时目录，不涉及需要唯一化的业务键；文件名由规格固定，不加时间戳。

引用 SSoT：插件 `knowledge/test/autotest-constraints.md`「业务键字段必须唯一化」段。

### Environment Identifier

本文档不出现域名、IP、URL 或环境标识符。

### Cleanup Strategy

api 类 TC 的导出目录均为 JUnit 临时目录，由测试框架在用例结束后清理；`TC-API-EXCEPTION-001` 额外建立的占位文件同在该临时目录内，随之清理。ui 类 TC 走查结束后手工删除导出目录中的测试文件。

### 与交付 JUnit 用例的对应

tasks.md 约定的三个用例：`ExporterTest.testMixedModeFileNames` → TC-API-FUNCTIONAL-004、006；`ExporterTest.testMixedModeDocxTitles` → TC-API-FUNCTIONAL-005、007、TC-API-BOUNDARY-002；`GradeTest.testMixedNameCoversAllEighteenTerms` → TC-API-BOUNDARY-001。其余 TC-API 在 Script Path 中标为「建议」，方法名由 Implement 阶段确定，但须在名称中带 TC 编号以便追溯。
