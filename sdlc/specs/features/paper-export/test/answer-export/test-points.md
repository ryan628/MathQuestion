---
test_id_version: v2
derived_from_gherkin_hash: 93c1647485148fb629220b08c1bba8eda8bcdd057b287e9fb95327bcc712b2ee
---

# 测试点清单

Feature：paper-export（分片 answer-export，SC-23 ~ SC-28）
生成时间：2026-12-18

> 编号格式 `TP-{FORM}-{FOCUS}-xxx`（FORM ∈ {api, ui}，FOCUS 闭集见插件 `knowledge/test/test-id-taxonomy.md`）。
>
> `covers (SC)` 列反指 `behaviors/answer-export.gherkin` 的 SC-NN；Extension TP 段填 `(EXT)`。**不使用 `us:` 字段 / `US` 列**。
>
> 本项目为单机桌面应用，无 HTTP 端点：`form=api` 指**进程内公开 API 调用 + 解包 DOCX 断言**（JUnit 5 可重复自动化，不开界面）；`form=ui` 指**操作 JavaFX 桌面界面**（由 TestFX 自动化用例承担，Verify 阶段补充实机走查）。

## 知识来源

> **知识来源**
> - `[知识库无对应记录，依赖需求文档]`：本项目无独立领域知识库目录，业务规则、命名与标题常量全部取自本 Feature 的 specs 与交付决策文档。
> - `sdlc/specs/features/paper-export/contracts.md#DOCX 固定文本与版式常量` → 文件名前缀 / 主副标题 / 答案文件命名常量；末尾「年级综合模式的传入方式」→ `gradeMixed` 重载约定与 `Grade.getMixedName()`
> - `sdlc/specs/features/paper-export/algorithms.md#ALG-001` → 多页副标题追加页码、单页不追加页码的边界
> - `sdlc/specs/features/desktop-ui/ui/views/pc-result.md` → 结果页「保存路径」显示带前缀文件名

## 信源清单

<!-- sources-manifest:begin -->
### fix-grade-mixed-mode @ 2026-12-18

- specs：`sdlc/specs/features/paper-export/behaviors/answer-export.gherkin#SC-23 ~ SC-28`（主输入，sha256 见 frontmatter）
- specs：`sdlc/specs/features/paper-export/contracts.md#数据传递契约`、`#DOCX 固定文本与版式常量`、`#年级综合模式的传入方式`
- specs：`sdlc/specs/features/paper-export/algorithms.md#ALG-001`
- specs：`sdlc/specs/features/paper-export/ui/views/_index.md`（本 Feature 无独立页面）
- specs：`sdlc/specs/features/desktop-ui/ui/views/pc-result.md#功能点`、`#路由与字段映射`
- delivery 文档：`decisions.md#ADR-01`、`#ADR-02`、`#ADR-04`；`tasks.md`（任务 add-grade-mixed-name / docx-mixed-titles / export-mixed-file-name，JUnit 用例名约定）
- code（只为确认既有测试形态与签名，不取业务逻辑）：`src/test/java/com/mathquestion/generator/ExporterTest.java`
<!-- sources-manifest:end -->

## 测试点总览

| TP-ID | covers (SC) | 验证条件摘要 | 期望结果摘要 | form | 来源 |
|-------|-------------|------------|------------|------|------|
| TP-API-FUNCTIONAL-001 | SC-23 | 单学期 + 勾选同时导出答案 | 生成 `三年级上册_口算题.docx` 与 `三年级上册_答案.docx` | api | contracts.md Exporter.exportPages |
| TP-API-FUNCTIONAL-002 | SC-23 | 打开答案文档内容 | 含深红色 `B22222`，不含学生信息栏 | api | contracts.md 答案着色 / 学生信息栏 |
| TP-UI-FUNCTIONAL-001 | SC-23 | 界面选三年级上册并勾选复选框后导出 | 导出目录出现两个文件 | ui | answer-export.gherkin SC-23 |
| TP-API-FUNCTIONAL-003 | SC-24 | 单学期 + 不勾选 | 仅试卷文件，`answerDocx` 为 null | api | contracts.md ExportResult |
| TP-UI-FUNCTIONAL-002 | SC-24 | 界面不勾选后导出 | 目录仅一个试卷文件 | ui | answer-export.gherkin SC-24 |
| TP-API-FUNCTIONAL-004 | SC-25 | 综合模式（七年级）导出 | 文件名 `七年级综合_口算题.docx` | api | contracts.md 文件名前缀 |
| TP-API-BOUNDARY-001 | SC-25 | 一年级 / 九年级、上册 / 下册各取一个 | 前缀均为「X年级综合」，上下册相同 | api | decisions.md ADR-02 |
| TP-UI-FUNCTIONAL-003 | SC-25 | 界面选七年级「年级综合」生成 | 结果页保存路径文件名为 `七年级综合_口算题.docx` | ui | pc-result.md 功能点 2 |
| TP-API-FUNCTIONAL-005 | SC-26 | 综合模式试卷标题 | 主标题「七年级综合口算题」，副标题含「全册综合」，无「第一学期」 | api | contracts.md 题目卷主标题 / 副标题 |
| TP-API-BOUNDARY-002 | SC-26, SC-27 | 综合模式导出 2 页 | 副标题「全册综合（第 1 页 / 共 2 页）」「全册综合（第 2 页 / 共 2 页）」 | api | contracts.md 副标题行 |
| TP-UI-FUNCTIONAL-004 | SC-26 | 用 Word 打开综合试卷 | 标题与副标题可见且正确 | ui | answer-export.gherkin SC-26 |
| TP-API-FUNCTIONAL-006 | SC-27 | 综合模式 + 勾选答案 | 生成 `七年级综合_口算题.docx` 与 `七年级综合_答案.docx` | api | contracts.md 答案文件名 |
| TP-API-FUNCTIONAL-007 | SC-27 | 综合答案文档标题 | 主标题「七年级综合口算题答案」，副标题「全册综合」 | api | contracts.md 答案卷主标题 |
| TP-UI-FUNCTIONAL-005 | SC-27 | 界面综合模式勾选答案生成 | 目录两个综合命名文件，答案文档标题正确 | ui | answer-export.gherkin SC-27 |
| TP-API-FUNCTIONAL-008 | SC-28 | 单学期（三年级上册 + 整十整百数乘一位数） | 文件名与标题保持原样 | api | contracts.md 主标题 / 副标题（单学期） |
| TP-API-BOUNDARY-003 | SC-28 | 旧签名与 `gradeMixed=false` 新重载对同一入参 | 文件名、标题完全一致 | api | contracts.md「年级综合模式的传入方式」 |
| TP-UI-FUNCTIONAL-006 | SC-28 | 界面走单学期流程生成 | 结果页与文件名为单学期形态 | ui | answer-export.gherkin SC-28 |
| TP-API-BOUNDARY-004 | SC-26 | 综合模式只导出 1 页 | 副标题仅「全册综合」，不追加页码 | api | algorithms.md ALG-001 边界（REVIEW-SUPPLEMENT-MATRIX-GAP） |
| TP-API-BOUNDARY-005 | SC-25, SC-26, SC-27 | 综合模式下 `type` 传 null | 不抛异常，文件名与标题与传入题型时一致 | api | decisions.md ADR-01 代价（REVIEW-SUPPLEMENT-MATRIX-GAP） |

---

## SC-23：勾选「同时导出答案」时一并生成试卷与答案 DOCX

### TP-API-FUNCTIONAL-001 单学期勾选答案生成两份文件

> covers (SC): SC-23

- **验证条件**：对「三年级上册」调用导出，导出答案开关为开，入参为单学期（非综合）。
- **期望结果**：`ExportResult.questionDocx` 文件名 = `三年级上册_口算题.docx`；`ExportResult.answerDocx` 非 null 且文件名 = `三年级上册_答案.docx`；两个文件均存在于目标目录且长度 > 0；`totalPages` = 传入页数，`totalQuestions` = 各页题数之和。
- **form**：api（focus = functional）
- **来源**：contracts.md 数据传递契约 `Exporter.exportPages` / `Exporter.ExportResult` 行；answer-export.gherkin SC-23

### TP-API-FUNCTIONAL-002 答案文档沿用深红色与无学生信息栏

> covers (SC): SC-23

- **验证条件**：解包上一条导出的 `三年级上册_答案.docx` 的 `word/document.xml`，并与同次导出的试卷文档对照。
- **期望结果**：答案文档的 `document.xml` 含颜色值 `B22222`；不含学生信息栏文字「班级：」「学号：」「姓名：」「成绩：」；试卷文档含这四项且不含 `B22222`。
- **form**：api（focus = functional）
- **来源**：contracts.md「DOCX 固定文本与版式常量」答案着色 / 学生信息栏行；answer-export.gherkin SC-23 第三条 Then

### TP-UI-FUNCTIONAL-001 界面勾选后导出得到两份文件

> covers (SC): SC-23

- **验证条件**：在桌面界面选择「三年级上册」任一题型，在参数输入页勾选「同时导出答案」，确认生成。
- **期望结果**：结果页「保存路径」显示的试卷文件名为 `三年级上册_口算题.docx`；在该路径所在文件夹中同时可见 `三年级上册_答案.docx`；用 Word 打开答案文档，文字为深红色且页面顶部无班级/学号/姓名/成绩栏。
- **form**：ui（focus = functional）
- **来源**：answer-export.gherkin SC-23；pc-result.md 功能点 2（保存路径）

---

## SC-24：未勾选「同时导出答案」时仅生成试卷 DOCX

### TP-API-FUNCTIONAL-003 不勾选只生成试卷

> covers (SC): SC-24

- **验证条件**：对「三年级上册」调用导出，导出答案开关为关，入参为单学期。
- **期望结果**：`ExportResult.questionDocx` 文件名 = `三年级上册_口算题.docx` 且存在；`ExportResult.answerDocx` = null；目标目录内不存在文件名为 `三年级上册_答案.docx` 的文件。
- **form**：api（focus = functional）
- **来源**：contracts.md `Exporter.ExportResult`（answerDocx 未勾选时为 null）；answer-export.gherkin SC-24

### TP-UI-FUNCTIONAL-002 界面不勾选只得到试卷

> covers (SC): SC-24

- **验证条件**：在桌面界面选择「三年级上册」，保持「同时导出答案」未勾选，确认生成。
- **期望结果**：结果页保存路径文件名为 `三年级上册_口算题.docx`；该文件夹内不出现 `三年级上册_答案.docx`。
- **form**：ui（focus = functional）
- **来源**：answer-export.gherkin SC-24

---

## SC-25：综合模式导出文件名为「X年级综合_口算题.docx」

### TP-API-FUNCTIONAL-004 综合模式试卷文件名

> covers (SC): SC-25

- **验证条件**：以七年级学期、综合模式开关为开调用导出（导出答案开关为关）。
- **期望结果**：`ExportResult.questionDocx` 文件名 = `七年级综合_口算题.docx`，文件存在且长度 > 0；文件名不含「上册」「下册」。
- **form**：api（focus = functional）
- **来源**：contracts.md「DOCX 固定文本与版式常量」文件名前缀 / 口算题文件名行；answer-export.gherkin SC-25

### TP-API-BOUNDARY-001 年级名称取值范围与上下册一致

> covers (SC): SC-25

- **验证条件**：分别取一年级上册、一年级下册、九年级上册、九年级下册（年级序号两端），以及七年级上册与七年级下册，读取综合名称。
- **期望结果**：一年级两册均为「一年级综合」；九年级两册均为「九年级综合」；七年级两册均为「七年级综合」；18 个学期逐个得到非空名称，且上下册结果相同。
- **form**：api（focus = boundary）
- **来源**：contracts.md 末尾说明（`Grade.getMixedName()` 上下册相同）；decisions.md ADR-02（数组按 `year-1` 取值，两端为下标边界）；tasks.md add-grade-mixed-name 验证项

### TP-UI-FUNCTIONAL-003 界面综合模式结果页文件名

> covers (SC): SC-25

- **验证条件**：在首页选择「七年级」的「年级综合」，按界面流程确认生成。
- **期望结果**：结果页「保存路径」显示的文件名为 `七年级综合_口算题.docx`，不出现「七年级上册」。
- **form**：ui（focus = functional）
- **来源**：pc-result.md 功能点 2；answer-export.gherkin SC-25

---

## SC-26：综合模式文档主标题与副标题如实标注综合

### TP-API-FUNCTIONAL-005 综合试卷主副标题

> covers (SC): SC-26

- **验证条件**：以七年级学期、综合模式开关为开导出试卷，解包试卷文档 `word/document.xml`；`type` 参数传入七年级上册首个题型（模拟界面实际传值）。
- **期望结果**：含主标题「七年级综合口算题」；含副标题「全册综合」；不含「七年级第一学期」；不含传入题型的名称。
- **form**：api（focus = functional）
- **来源**：contracts.md 题目卷主标题 / 副标题行；decisions.md ADR-01（`gradeMixed=true` 时 `type` 不参与命名）；tasks.md docx-mixed-titles

### TP-API-BOUNDARY-002 多页副标题追加页码

> covers (SC): SC-26, SC-27

- **验证条件**：综合模式、导出答案开关为开，传入 2 页题目，解包试卷与答案两份文档。
- **期望结果**：两份文档均含「全册综合（第 1 页 / 共 2 页）」与「全册综合（第 2 页 / 共 2 页）」；`ExportResult.totalPages` = 2。
- **form**：api（focus = boundary）
- **来源**：contracts.md 副标题行（多页追加 `（第 X 页 / 共 N 页）`）；algorithms.md ALG-001 步骤 2.2；answer-export.gherkin SC-26 第三条、SC-27 第五条

### TP-API-BOUNDARY-004 综合模式单页不追加页码

> covers (SC): SC-26
> 标注：REVIEW-SUPPLEMENT-MATRIX-GAP（test-review 视角 B 回写）

- **验证条件**：综合模式、七年级、传入 1 页题目，解包试卷文档 `word/document.xml`。
- **期望结果**：含副标题「全册综合」；不含「（第 1 页 / 共 1 页）」，也不含「共 1 页」；`totalPages` = 1。
- **form**：api（focus = boundary）
- **来源**：algorithms.md ALG-001 边界「`totalPages = 1` → 副标题不附加页码」；contracts.md 副标题行「多页时追加」

### TP-API-BOUNDARY-005 综合模式下题型参数为空

> covers (SC): SC-25, SC-26, SC-27
> 标注：REVIEW-SUPPLEMENT-MATRIX-GAP（test-review 视角 B 回写）

- **验证条件**：以七年级学期、综合模式开关为开、`type` = null、导出答案开关为开调用导出。
- **期望结果**：不抛出任何异常；`questionDocx` 文件名 = `七年级综合_口算题.docx`，`answerDocx` 文件名 = `七年级综合_答案.docx`；试卷主标题「七年级综合口算题」、答案主标题「七年级综合口算题答案」、副标题「全册综合」。
- **form**：api（focus = boundary）
- **来源**：decisions.md ADR-01「代价」（`gradeMixed=true` 时 `type` 不再使用，实现按空值安全处理）；contracts.md 末尾「`type` 参数不参与命名与标题」

### TP-UI-FUNCTIONAL-004 Word 中查看综合试卷标题

> covers (SC): SC-26

- **验证条件**：界面综合模式生成后，点击结果页「在 Word 中打开试卷 (DOCX)」。
- **期望结果**：文档首页居中主标题「七年级综合口算题」，其下副标题「全册综合」（多页时带页码后缀）。
- **form**：ui（focus = functional）
- **来源**：answer-export.gherkin SC-26；pc-result.md 操作表（在 Word 中打开试卷）

---

## SC-27：综合模式勾选同时导出答案生成配套答案文档

### TP-API-FUNCTIONAL-006 综合 + 答案的两个文件名

> covers (SC): SC-27

- **验证条件**：七年级、综合模式开、导出答案开，调用导出。
- **期望结果**：`questionDocx` 文件名 = `七年级综合_口算题.docx`；`answerDocx` 非 null，文件名 = `七年级综合_答案.docx`；两者均存在且长度 > 0。
- **form**：api（focus = functional）
- **来源**：contracts.md 答案文件名行；answer-export.gherkin SC-27

### TP-API-FUNCTIONAL-007 综合答案文档标题

> covers (SC): SC-27

- **验证条件**：解包上一条导出的 `七年级综合_答案.docx` 的 `word/document.xml`。
- **期望结果**：含主标题「七年级综合口算题答案」；含副标题「全册综合」；不含「七年级第一学期」；含 `B22222`；不含「班级：」。
- **form**：api（focus = functional）
- **来源**：contracts.md 答案卷主标题行；answer-export.gherkin SC-27 第四、五条

### TP-UI-FUNCTIONAL-005 界面综合模式勾选答案

> covers (SC): SC-27

- **验证条件**：首页选七年级「年级综合」，参数输入页勾选「同时导出答案」，确认生成。
- **期望结果**：导出文件夹内可见 `七年级综合_口算题.docx` 与 `七年级综合_答案.docx`；用 Word 打开答案文档，主标题「七年级综合口算题答案」、副标题「全册综合」。
- **form**：ui（focus = functional）
- **来源**：answer-export.gherkin SC-27

---

## SC-28：单学期模式命名与文档标题保持不变

### TP-API-FUNCTIONAL-008 单学期标题与文件名回归

> covers (SC): SC-28

- **验证条件**：以「三年级上册」+ 题型「整十整百数乘一位数」、综合模式开关为关，导出试卷并解包。
- **期望结果**：文件名 = `三年级上册_口算题.docx`；`document.xml` 含主标题「三年级第一学期口算题」与副标题「整十整百数乘一位数」；不含「全册综合」「三年级综合」。
- **form**：api（focus = functional）
- **来源**：contracts.md 主标题 / 副标题（单学期）行；answer-export.gherkin SC-28

### TP-API-BOUNDARY-003 旧签名等价于 gradeMixed=false

> covers (SC): SC-28

- **验证条件**：对同一组入参，分别调用不带 `gradeMixed` 的旧签名与传 `gradeMixed=false` 的新重载（含试卷与答案两种文档）。
- **期望结果**：两次产出的文件名完全一致；解包后主标题、副标题文本完全一致。
- **form**：api（focus = boundary）
- **来源**：contracts.md 末尾「原签名等价于 `gradeMixed=false`」；decisions.md ADR-01

### TP-UI-FUNCTIONAL-006 界面单学期流程回归

> covers (SC): SC-28

- **验证条件**：首页选「三年级上册」，选题型「整十整百数乘一位数」，生成。
- **期望结果**：结果页年级标签为「三年级第一学期」并显示题型名；保存路径文件名为 `三年级上册_口算题.docx`；Word 中主标题「三年级第一学期口算题」、副标题「整十整百数乘一位数」。
- **form**：ui（focus = functional）
- **来源**：answer-export.gherkin SC-28；pc-result.md 路由与字段映射（单学期分支）

---

## Extension TP（gherkin 外补强）

> 测试设计阶段发现 gherkin 未覆盖的横切条款。`covers (SC)` 列填 `(EXT)`；默认不回流改 gherkin。

> 校验钩子 `validate-test-id.js` 不接受 test-points.md 表格行内出现 `(EXT)`，故本段不设汇总表，Extension TP 仅以下方详述条目登记（`covers (SC)` 写在引用块里）。共 1 条。

### TP-API-EXCEPTION-001 新重载沿用目录创建失败的报错

> covers (SC): (EXT)
> 标注：REVIEW-SUPPLEMENT-MATRIX-GAP（test-review 视角 B 回写）

- **验证条件**：带 `gradeMixed=true` 的导出重载，目标目录路径被一个同名普通文件占用（无法创建为目录）。
- **期望结果**：抛出 `IOException`，消息为「无法创建输出目录: 」加该路径的绝对路径；调用返回前不留下 `七年级综合_口算题.docx` 与 `七年级综合_答案.docx`。
- **form**：api（focus = exception）
- **来源**：contracts.md 数据传递契约 `Exporter.exportPages` 行（mkdirs 失败抛异常）与「错误码」段；新重载是本交付新增入口，旧入口委托它，需确认错误路径未丢失

---

## 覆盖率自检（focus × form 单张矩阵）

| focus \ form | api | ui |
|--------------|-----|-----|
| functional   | TP-API-FUNCTIONAL-001 ~ 008 | TP-UI-FUNCTIONAL-001 ~ 006 |
| boundary     | TP-API-BOUNDARY-001, 002, 003, 004, 005 | N/A(见下) |
| security     | N/A(见下) | N/A(见下) |
| idempotent   | N/A(见下) | N/A(见下) |
| exception    | EXT: TP-API-EXCEPTION-001 | N/A(见下) |
| performance  | N/A(见下) | N/A(见下) |

### gap 检查说明（0 格依据）

- boundary / ui：SC-23 ~ SC-28 在界面侧只有「勾选 / 不勾选」「综合 / 单学期」这类二态选择，已在 functional 两侧各自覆盖；界面没有这六个场景涉及的数值或文本输入框，不存在取值边界。
- security / api、security / ui：本应用是单机桌面程序，无登录、角色或租户（specs 全部未出现 `isMultiTenant` 与角色分级）；文件名前缀来自枚举 `Grade`，不含用户输入拼接，无路径注入面。
- idempotent / api、idempotent / ui：SC-23 ~ SC-28 与 contracts.md 均未规定同目录重复导出的覆盖语义，本交付也未改动该行为。
- exception / api：SC-23 ~ SC-28 无失败路径场景，由 Extension TP-API-EXCEPTION-001 补目录创建失败路径。
- exception / ui：SC-23 ~ SC-28 无失败路径场景；导出失败弹窗是 desktop-ui 的 BH-24，不在本分片。
- performance / api、performance / ui：gherkin、contracts、decisions 均未提性能要求（taxonomy 约定短期不强制）。
