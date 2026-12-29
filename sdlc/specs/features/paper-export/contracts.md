# 试卷 DOCX 导出（paper-export） 接口契约

> 单机桌面应用：无 HTTP/RPC 外部接口；本 Feature 的契约 = 进程内公开 API 与公共数据结构（由同进程 `desktop-ui` 与测试调用）。

## 契约索引

| 类型 | 名称 | 描述 |
|------|------|------|
| api | Exporter.export | 单页导出便捷入口 |
| api | Exporter.exportPages | 多页导出核心方法（创建目录并生成 `{前缀}_口算题.docx`，勾选时另生成 `{前缀}_答案.docx`） |
| api | Exporter.ExportResult | 导出结果记录（题目卷文件 / 答案文件 / 页数 / 总题数） |
| api | Exporter.DEFAULT_EXPORT_DIR | 默认导出目录常量 |
| api | DocxGenerator.generateQuestionDocx / generateQuestionDocxPages | 生成题目卷 DOCX |
| api | DocxGenerator.generateAnswerDocx / generateAnswerDocxPages | 生成答案卷 DOCX |
| api | DocxGenerator.buildMultiPageDocumentXml | 构建多页 `word/document.xml` |
| api | DocxGenerator.buildCellMathXml | 向 StringBuilder 追加单元格数学内容 XML |

## 外部接口契约

无 HTTP / RPC 对外接口（本项目为单机桌面应用，端点数 0）。

## 数据传递契约（被引用的 schema / 内部传参约束 / 跨模块数据形状）

| 类型 | 名称 | 拥有者 | 字段 | 备注 |
|------|------|-------|------|------|
| api | `Exporter.export(File targetDir, Grade grade, QuestionType type, List<Question> questions)` | paper-export | 返回 `ExportResult`；questions 作为单页题目 | throws IOException；等价于 exportPages 单页列表；covers: BH-01 |
| api | `Exporter.exportPages(File targetDir, Grade grade, QuestionType type, List<List<Question>> pages)` | paper-export | 返回 `ExportResult(questionDocx, totalPages=pages.size(), totalQuestions=各页题数之和)` | throws IOException；targetDir 不存在时尝试 mkdirs，失败抛 "无法创建输出目录: " + 绝对路径；输出文件 `{前缀}_口算题.docx`，勾选「同时导出答案」时另生成 `{前缀}_答案.docx`，前缀与标题规则见下方「DOCX 固定文本与版式常量」；另有末位参数 `boolean withExplanation` 的重载（由 desktop-ui 传入，不传等于 false），与 `exportAnswer` 同时为 true 时按「题号与详解段」输出；covers: BH-02 ~ BH-06, SC-23 ~ SC-37 |
| api | `Exporter.ExportResult(File questionDocx, File answerDocx, int totalPages, int totalQuestions)` | paper-export | record 四字段（answerDocx 未勾选同时导出答案时为 null） | 不可变结果记录；covers: BH-01, BH-02, SC-23 ~ SC-27 |
| api | `Exporter.DEFAULT_EXPORT_DIR` | paper-export | 按 `os.name` 解析：Windows → `C:\口算题`；其他系统 → `${user.home}/口算题` | 静态常量（public static final String，类加载时解析）；covers: BH-06, SC-22 |
| api | `DocxGenerator.generateQuestionDocx(File outputFile, Grade grade, QuestionType type, List<Question> questions)` | paper-export | 单页题目卷 DOCX | throws IOException；委托 generateQuestionDocxPages 单页封装；covers: BH-07, BH-08 |
| api | `DocxGenerator.generateQuestionDocxPages(File outputFile, Grade grade, QuestionType type, List<List<Question>> pages)` | paper-export | 多页题目卷 DOCX | 单学期：主标题 = `{grade.titleName}口算题`，副标题 = `{type.name}`；年级综合模式：主标题 = 「X年级综合口算题」，副标题 = 「全册综合」；学生信息栏 = 班级/学号/姓名/成绩；covers: BH-07 ~ BH-16, SC-26, SC-28 |
| api | `DocxGenerator.generateAnswerDocx(File outputFile, Grade grade, QuestionType type, List<Question> questions)` / `generateAnswerDocxPages(...)` | paper-export | 答案卷 DOCX | 单学期：主标题 = `{grade.titleName}口算题答案`；年级综合模式：主标题 = 「X年级综合口算题答案」，副标题 = 「全册综合」；不显示学生信息栏；isAnswer=true；covers: BH-16, SC-20, SC-21, SC-27 |
| api | `DocxGenerator.buildMultiPageDocumentXml(String mainTitle, String baseSubTitle, String studentInfo, List<List<Question>> pages, boolean isAnswer)` | paper-export | 返回 `word/document.xml` 字符串 | 见 ALG-001；covers: BH-07 ~ BH-16 |
| api | `DocxGenerator.buildCellMathXml(StringBuilder sb, String text, int fontSize, boolean isAnswer)` | paper-export | 向 sb 追加单元格 XML | 见 ALG-002；covers: SC-17 ~ SC-21 |

## 事件契约（本服务发出）

无（单机桌面应用，无消息队列/事件总线）。

## Consumer（本服务消费）

无（无 MQ 消费者）。

## Job 触发契约（本服务定时任务）

无（无定时任务）。

## Fusion 跨域 Seam 声明（本服务触达其他 domain 的 MQ/Job/HTTP seam）

无（无跨域 seam）。

## 模型可调工具（本服务暴露给模型自主调用的工具）

无（无 agent / 模型工具）。

## 公共数据结构

### Exporter.ExportResult

| 字段 | 类型 | 说明 |
|------|------|------|
| questionDocx | File | 生成的 `{前缀}_口算题.docx` 文件对象（位于 targetDir） |
| answerDocx | File | 生成的 `{前缀}_答案.docx` 文件对象（位于 targetDir）；未勾选「同时导出答案」时为 null |
| totalPages | integer | 页数 = `pages.size()` |
| totalQuestions | integer | 总题数 = 各页题目数累加 |

### 引用其他 Feature 的公共数据结构

| 结构 | 信源位置 | 用法 | 说明 |
|------|---------|------|------|
| Question | [question-generation/contracts.md](../question-generation/contracts.md#公共数据结构) | readonly | 消费 `getExpression()` / `getFullEquation()`（答案卷用全等式） |
| 详解 | [question-generation/contracts.md](../question-generation/contracts.md#详解) | readonly | 勾选详解时写入答案文档 |
| Grade | [question-generation/contracts.md](../question-generation/contracts.md#公共数据结构) | readonly | 读取 `getTitleName()` 作为主标题前缀 |
| QuestionType | [question-generation/contracts.md](../question-generation/contracts.md#公共数据结构) | readonly | 读取 `getName()` 作为副标题 |

### DOCX 固定文本与版式常量

| 项 | 值 |
|----|----|
| 文件名前缀 | 单学期：学期名（如「三年级上册」）；年级综合模式：「X年级综合」（如「七年级综合」）（covers: SC-23, SC-25, SC-28） |
| 口算题文件名 | `{前缀}_口算题.docx`（如 `三年级上册_口算题.docx`、`七年级综合_口算题.docx`） |
| 答案文件名 | `{前缀}_答案.docx`，仅勾选「同时导出答案」时生成（covers: SC-23, SC-24, SC-27） |
| 题目卷主标题 | 单学期：`{grade.titleName}口算题`（如「一年级第一学期口算题」）；年级综合：「X年级综合口算题」（如「七年级综合口算题」）（covers: SC-26, SC-28） |
| 答案卷主标题 | 单学期：`{grade.titleName}口算题答案`；年级综合：「X年级综合口算题答案」（covers: SC-27） |
| 副标题 | 单学期：`{type.name}`；年级综合：「全册综合」；多页时追加 `（第 X 页 / 共 N 页）`（covers: SC-26, SC-27, SC-28） |
| 学生信息栏 | `班级：__________    学号：________    姓名：__________    成绩：__________` |
| 纸张与页边距 | A4（11906 × 16838 twip），上下 800 twip、左右 1134 twip |
| 表格 | 4 列无边框表格，表宽 9026 twip，列宽 2256 twip，单元格不换行（noWrap） |
| 常规排版（题目数 < 80） | 标题字号 32 半磅（16pt 黑体）、副标题 22 半磅（宋体）、学生信息 18 半磅（宋体）、行高 540 twip、算式字号 22 半磅 |
| 紧凑排版（题目数 ≥ 80） | 标题间距缩小、行高 500 twip、算式字号 19 半磅（9.5pt） |
| 答案着色 | 答案表和详解中的完整等式 `B22222`（深红）（covers: SC-20, SC-21）；详解的依据和步骤为黑色，见「题号与详解段」 |
| DOCX 包条目 | `[Content_Types].xml`、`_rels/.rels`、`word/_rels/document.xml.rels`、`word/styles.xml`、`word/settings.xml`、`word/document.xml` |

### 题号与详解段

只在勾选「详解」时出现；不勾选时上表各项不变（SC-33）。

| 项 | 值 |
|----|----|
| 题号样式 | `1.`，写在算式前；算式以数字 0 ~ 9 开头时题号后加一个半角空格（如 `79. 3.82－2.07＝`），以括号、字母或负号等开头时不加；三处写法相同（covers: SC-30） |
| 题号范围 | 每页都从 1 开始，编到该页题数，最大 200（covers: SC-30, SC-35） |
| 出现位置 | 试卷、答案表、详解三处，同一道题的页码和题号都相同（covers: SC-30） |
| 页码标注 | 多页时三处都写明试卷的第几页（指出题时设置的页，不是 Word 的纸张页）：试卷和答案表用副标题的 `（第 X 页 / 共 N 页）`，详解用组标题（covers: SC-30, SC-31） |
| 带题号的表格 | 仍为 4 列、单元格不换行、行高不变；表宽 9636 twip（与左右页边距对齐），列宽固定 2409 twip，单元格左边距 30 twip、右边距 0（covers: SC-35, SC-36） |
| 带题号的字号 | 放得下就用原来的字号（不到 80 题 22 半磅，80 题及以上 19 半磅）；这一页有题放不下时，这一页用 18 半磅（9 磅），这是最小字号。试卷和答案表按各自的内容分别判断，判断规则见 [algorithms.md](algorithms.md) 的 ALG-003（covers: SC-35） |
| 带题号的对齐 | 题号和算式都靠左、题号为正体；含分数的题也靠左（covers: SC-30, SC-35） |
| 详解字号 | 题号和完整等式 19 半磅，依据和步骤 18 半磅，分数的分子分母 24 半磅、正体，使行内分数看得清（covers: SC-32, SC-37） |
| 详解分组位置 | 各组接着往下排，不另起一页（covers: SC-31） |
| 详解完整性 | 一道题的等式、依据和步骤不拆到两栏或两页（covers: SC-37） |
| 详解位置 | 全部答案表之后另起一页，在同一个答案文件内（covers: SC-29） |
| 详解分组 | 多页出题时按试卷页分组，组标题写明试卷的第几页和这一页的题号范围；只出一页时不写组标题（covers: SC-31） |
| 最大题量 | 每页 200 题、50 页，共 10000 道详解；打开文档以 WPS 验收（covers: SC-34） |
| 详解分栏 | 左右两栏（covers: SC-37） |
| 单题结构 | 题号和完整等式 → 依据 → 按顺序的步骤，每步带依据（covers: SC-37） |
| 详解颜色 | 题号和完整等式 `B22222`，依据和步骤黑色（covers: SC-37） |
| 详解数学写法 | 分数为上下分式，乘方为上标，与答案表相同（covers: SC-32） |

> 详解的传入方式：`Exporter.exportPages`、`DocxGenerator.generateQuestionDocxPages`、`DocxGenerator.generateAnswerDocxPages` 各提供一个在 `gradeMixed` 之后再多 `boolean withExplanation` 末位参数的重载，`DocxGenerator.buildMultiPageDocumentXml` 也提供一个在 `isAnswer` 之后多这个参数的重载；原签名都保留，等价于 `withExplanation=false`。`Exporter.exportPages` 在 `exportAnswer=false` 时把 `withExplanation` 当作 false。为 true 时试卷带题号，答案文档带题号并在答案表后写详解；某道题没有详解时只写题号和完整等式，并记录日志。

> 年级综合模式的传入方式：`Exporter.exportPages` 与 `DocxGenerator.generateQuestionDocxPages` / `generateAnswerDocxPages` 各提供一个多 `boolean gradeMixed` 末位参数的重载，原签名等价于 `gradeMixed=false`；`gradeMixed=true` 时 `type` 参数不参与命名与标题。「X年级综合」中的中文年级名来自 `Grade.getMixedName()`（返回如「七年级综合」，上下册相同），界面标签、文件名前缀、主标题共用该值。本契约约束产出文件名与标题文本，不改变上方各行的字段与 covers。

- **covers**: sdlc/specs/features/paper-export/behaviors/answer-export.gherkin#SC-23, sdlc/specs/features/paper-export/behaviors/answer-export.gherkin#SC-24, sdlc/specs/features/paper-export/behaviors/answer-export.gherkin#SC-25, sdlc/specs/features/paper-export/behaviors/answer-export.gherkin#SC-26, sdlc/specs/features/paper-export/behaviors/answer-export.gherkin#SC-27, sdlc/specs/features/paper-export/behaviors/answer-export.gherkin#SC-28

## 错误码

| HTTP | 错误标识(wire) | 业务码(如有) | 消息 | 源码符号(备注) |
|------|---------------|-------------|------|----------------|
| —（进程内 IOException） | — | — | `无法创建输出目录: {绝对路径}` | `Exporter.exportPages` 抛出 `IOException`（调用方 GUI 捕获弹窗） |

`DocxGenerator.writeDocxZip` / `generate*` 的底层 IO 失败同样以 `IOException` 抛出（FileOutputStream 等）。

## 类型约定

| 写法 | 含义 |
|------|------|
| `string`, `integer`, `long`, `boolean`, `decimal`, `datetime`, `uuid` | 基础类型 |
| `string[]`, `TypeName[]` | 数组 |
| `enum(V1, V2, V3)` | 枚举 |
| `type?` | 可选字段 |
| `TypeName` | 引用公共数据结构或 entities.md 实体 |
| `PagingList<T>` | 分页响应 |
| `CommonList<T>` | 通用列表 |

## 信源清单

<!-- sources-manifest:begin -->
### adopt @ 2026-12-15

- code: `src/main/java/com/mathquestion/generator/Exporter.java`, `generator/DocxGenerator.java`
- code tests: `src/test/java/com/mathquestion/generator/QuestionGeneratorTest.java`, `AllFeaturesVerificationTest.java`

### fix-grade-mixed-mode @ 2026-12-18

- specs：`sdlc/specs/features/paper-export/behaviors/answer-export.gherkin#SC-23 ~ SC-28`（文件名前缀、标题、答案文件）
- backlog：`sdlc/backlog/fix-grade-mixed-mode/stories.md#US-01`（AC-1 ~ AC-4）

### feat-answer-explanation @ 2026-12-26

- backlog：`sdlc/backlog/feat-answer-explanation/stories.md#US-02`
- specs：`sdlc/specs/features/paper-export/behaviors/answer-explanation-export.gherkin#SC-29`（SC-29 ~ SC-37）
- specs：`sdlc/specs/features/paper-export/behaviors/docx-math-rendering.gherkin#SC-20`（着色范围，SC-20、SC-21）
<!-- sources-manifest:end -->
