---
schema_version: 1
name: "paper-export"
lifecycle: stable
spec_level: L3
artifacts:
  behavior_spec:
    path: behaviors/
    role: 行为契约（Gherkin GWT，覆盖基准）
  contracts:
    path: contracts.md
    role: 进程内接口契约（公开 API + 公共数据结构）
  algorithms:
    path: algorithms.md
    role: 算法与业务逻辑
  ui_views:
    path: ui/views/_index.md
    role: 页面规格索引（本 Feature 无独立前端页面 — 占位声明）
  conditional: []
---

# 试卷 DOCX 导出（paper-export）

## 概述

让用户能够把分页组织的口算题目导出为规范排版的 Word 试卷 `口算题.docx`（原生 OpenXML / ECMA-376，A4 四列无边框表格、学生信息栏、分数 OMML 真分式、幂上标、多页分页），以便直接打印。核心能力包括：导出编排与目标目录创建、多页文档 XML 构建、单元格数学内容渲染、DOCX ZIP 包写入。不包括：题目生成（见 question-generation）、桌面操作界面（见 desktop-ui）。

## Spec 地图

| 文件 | 摘要 |
|------|------|
| [behaviors/_index.md](behaviors/_index.md) | 5 Rules, 37 Scenarios（导出试卷文档 / 试卷排版与分页 / 分数的数学排版与答案着色 / 可选导出答案文档与按年级命名 / 带详解的答案文档） |
| [contracts.md](contracts.md) | 8 条契约索引项（Exporter / DocxGenerator 进程内公开 API）+ 公共数据结构 `ExportResult` + 版式常量 |
| [algorithms.md](algorithms.md) | 4 算法: 多页 DOCX 文档 XML 构建（ALG-001）、单元格数学内容渲染（ALG-002）、带题号表格（ALG-003）、详解段（ALG-004） |
| [ui/views/_index.md](ui/views/_index.md) | 本 Feature 无独立前端页面（占位声明） |

## Spec Coverage（行为覆盖）

| Scenario（behaviors.gherkin） | 实现位置 |
|------------------------------|---------|
| BH-01 ~ BH-06 导出试卷文档（6） + SC-22 非 Windows 默认导出目录（1） | `contracts.md#数据传递契约`（Exporter.export / exportPages / DEFAULT_EXPORT_DIR）+ `generator/Exporter.java` |
| BH-07 ~ BH-16 试卷排版与分页（10） | `contracts.md#DOCX-固定文本与版式常量` + `algorithms.md#ALG-001` + `generator/DocxGenerator.java` |
| SC-17 ~ SC-21 分数的数学排版与答案着色（5） | `contracts.md#DOCX-固定文本与版式常量` + `algorithms.md#ALG-002` + `generator/DocxGenerator.java` |
| SC-23 ~ SC-28 可选导出答案文档与按年级命名（6） | `contracts.md#DOCX-固定文本与版式常量` + `generator/Exporter.java`（exportPages 命名前缀 / answerDocx）+ `generator/DocxGenerator.java`（generateAnswerDocxPages） |
| SC-29 ~ SC-37 带详解的答案文档（9） | `contracts.md#题号与详解段` + `algorithms.md#ALG-003`、`ALG-004` + `generator/Exporter.java`、`generator/DocxGenerator.java` |

## 不变量

| ID | 规则 | 来源 | 说明 |
|----|------|------|------|
| INV-001 | 默认仅生成试卷文档；勾选「同时导出答案」时另生成配套答案文档；不生成 `.doc` / `.htm` 等废弃格式文件 | business | 单测 `testExporter` / `testMultiPageExporterMiddleSchool` / `ExporterTest` 守护 |
| INV-002 | 含分数的算式以 OMML 真分式（`m:oMath` / `m:f`）排版 | technical | `buildCellMathXml`；`AllFeaturesVerificationTest.testDocxSinglePageStrictConstraint` 守护 |
| INV-003 | 答案表和详解中的完整等式为深红色 `B22222`（详解的依据和步骤为黑色），答案卷不显示学生信息栏 | technical | `buildCellMathXml` / `appendOmmlRun` / `generateAnswerDocxPages` |
| INV-004 | 多页导出每页独立标题、页间插入分页符、副标题带页码 | business | `buildMultiPageDocumentXml` |
| INV-005 | 题目表格固定 4 列无边框，页面为 A4 | technical | `buildMultiPageDocumentXml` 表格与 sectPr |
| INV-006 | 只有勾选详解时才有题号和详解；同一道题在试卷、答案表、详解三处题号相同，多页时三处都写明第几页 | business | SC-30、SC-31、SC-33 |

## 依赖的其他功能

- [question-generation](../question-generation/) — 使用其 `Question` 题目模型（算式表达式 + 答案）、五到九年级题目的详解（依据 + 步骤）、`Grade` / `QuestionType` 字典读取标题与题型名

## 边界声明

### owns（本功能拥有的资源）

| 类别 | 资源 | 业务概念 | 说明 |
|------|------|---------|------|
| API | `Exporter.export` / `exportPages` / `DEFAULT_EXPORT_DIR` | 试卷导出 | 进程内公开入口 |
| API | `DocxGenerator.generateQuestionDocx*` / `generateAnswerDocx*` / `buildMultiPageDocumentXml` / `buildCellMathXml` | DOCX 生成 | 进程内公开方法 |
| 文件产物 | `口算题.docx` | 口算题试卷文档 | 导出到目标目录（默认目录按 OS 解析：Windows `C:\口算题`，其他 `${user.home}/口算题`） |

### uses（本功能依赖的资源）

| 类别 | 资源 | 业务概念 | 说明 |
|------|------|---------|------|
| 模型 | `Question`、详解、`Grade`、`QuestionType` | 题目 / 详解 / 学期 / 题型 | 只读（见 question-generation/contracts.md） |

### 外部服务依赖

| 服务 | 用途 | 调用接口 | 失败策略 | 必需 |
|------|------|---------|---------|------|
| 无 | — | — | — | — |

## 信源清单

<!-- sources-manifest:begin -->
### adopt @ 2026-12-15

- code: `src/main/java/com/mathquestion/generator/Exporter.java`, `generator/DocxGenerator.java`
- code tests: `src/test/java/com/mathquestion/generator/QuestionGeneratorTest.java`, `AllFeaturesVerificationTest.java`

### feat-answer-explanation @ 2026-12-26

- backlog：`sdlc/backlog/feat-answer-explanation/stories.md#US-02`
<!-- sources-manifest:end -->
