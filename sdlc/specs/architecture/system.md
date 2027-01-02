# 系统架构

### 技术栈

| 层级 | 技术选型 | 版本 |
|------|---------|------|
| 前端 | JavaFX (OpenJFX) 桌面 GUI（纯代码构建，无 FXML） | 17.0.2 |
| 后端 | Java（单进程桌面应用内业务逻辑：model / generator） | 17 |
| 数据库 | 无（单机应用；仅 java.util.prefs.Preferences 存用户导出目录偏好） | — |
| 缓存 | 无 | — |
| 消息队列 | 无 | — |
| 基础设施 | Maven 3.8+ / maven-shade-plugin（fat JAR，主类 com.mathquestion.Launcher）/ maven-surefire-plugin；macOS 打包脚本 `package-mac.sh`（jpackage 构建 `.app`/`.dmg`；缺 `app.icns` 时由 `sips`/`iconutil` 从 `src/main/resources/icons/app.png` 生成仓库根 `app.icns`） | 3.5.1 / 3.2.2 |

### 核心设计原则

<!-- 约束所有 Feature 设计的顶层原则，前置于细节之前 -->

1. 单机桌面单进程：UI 与出题/导出逻辑同进程直接方法调用，不依赖网络、数据库与外部服务
2. 题型字典驱动：`QuestionType` 枚举是题型—学期—显示名的单一字典（133 题型 × 18 学期）；`QuestionGenerator.generateSingle` 以单个 switch 按枚举值分发到对应生成方法
3. 原生 OpenXML 生成：`DocxGenerator` 手写 ECMA-376 包（`[Content_Types].xml`、`_rels/.rels`、`word/document.xml` 等），不依赖第三方 DOCX 库
4. 规范数学符号：题面/答案以 Unicode 数学字符表达（上标 `²`、根号 `√`、`±`、`∛`、`π`、`°` 等），严禁程序员字符 `^`（`QuestionGenerator.toSuperscript` 统一转换，单测守护）
5. 用户偏好本地持久化：导出目录通过 `java.util.prefs.Preferences`（key=`custom_output_dir`）保存，读取失败时回退默认目录

### 系统结构图

```
┌──────────────────────────────────────────────────────────────┐
│ com.mathquestion (JavaFX 桌面单进程)                          │
│                                                              │
│  Launcher ──→ App (JavaFX Application：窗口/图标/CSS/--snapshot)│
│                  │                                           │
│                  ▼                                           │
│            ui.MainView (BorderPane 单文件 4 页面 + 预览弹窗)     │
│                  │                                           │
│                  ▼                                           │
│            generator.QuestionGenerator (133 题型随机生成)       │
│                  │ 产出 List<Question>                        │
│                  ▼                                           │
│            generator.Exporter ──→ generator.DocxGenerator     │
│                  │               (原生 OpenXML → 口算题.docx)  │
│                  ▼                                           │
│            文件系统 (输出目录/口算题.docx)                        │
│            java.util.prefs.Preferences (导出目录偏好)          │
│                                                              │
│  model: Grade(18学期) / QuestionType(133题型) / Question / Explanation │
│  util.IconConverter (一次性开发工具，main 入口，不属运行路径)      │
└──────────────────────────────────────────────────────────────┘
```

### 内部逻辑模块

| 模块 | 对应 Feature | 核心职责 | 关键组件 |
|------|-------------|---------|---------|
| model（数据模型） | question-generation | 学期枚举、题型枚举、题目值对象、详解值对象 | `Grade`、`QuestionType`、`Question`、`Explanation` |
| generator（出题引擎） | question-generation | 按题型随机生成口算题（算式 + 答案），五到九年级附依据和步骤 | `QuestionGenerator`（generateSingle/generateBatch/toSuperscript 等）、`ExplanationBuilder` |
| generator（试卷导出） | paper-export | 试卷分页排版与 DOCX 写入 | `Exporter`、`DocxGenerator` |
| ui（桌面界面） | desktop-ui | 学期/题型选择、参数输入、生成结果、预览弹窗 | `MainView`、`App`、`Launcher`、`style.css` |
| util（开发期工具） | —（不属产品 Feature） | 一次性图标转换 | `IconConverter` |

### 对外服务门面

| 接口模块 | 方法数 | 调用方 | 提供能力 |
|---------|--------|--------|---------|
| `com.mathquestion.generator.QuestionGenerator` | 公开方法 3（generateBatch / generateSingle / toSuperscript；另带 seed 构造器） | 同进程 UI / 测试 | 按题型批量或单题生成 `Question`、数字转 Unicode 上标 |
| `com.mathquestion.generator.Exporter` | 公开方法 2（export / exportPages；另含 record ExportResult 与 main） | 同进程 UI / 测试 | 将分页题目列表导出为 `口算题.docx` 并返回 `ExportResult` |
| `com.mathquestion.generator.DocxGenerator` | 静态公开方法 6（generateQuestionDocx / generateAnswerDocx / generateQuestionDocxPages / generateAnswerDocxPages / buildMultiPageDocumentXml / buildCellMathXml） | 同进程 Exporter / 测试 | 原生 OpenXML 文档 XML 构建与 DOCX ZIP 写入 |
| `com.mathquestion.model.*` | Grade（18 枚举值 + 查询）、QuestionType（133 枚举值 + 按学期查询）、Question、Explanation（不可变值对象） | 全模块 | 业务字典与题目模型 |

**设计要点**：无跨进程/网络接口；上述公开类方法即本产品全部对外可复用能力（Q8 确认「仅进程内公开 API」）。

### 服务路由上下文

| 项 | 值 | 来源 |
|----|-----|------|
| service_prefix | `无` | 单机桌面应用，无网络服务 |
| 完整 URL 模式 | 不适用 | — |
| 验证信源 | 不适用 | — |

### 鉴权与数据隔离

```
无鉴权：单机桌面应用，无用户体系、无远程请求入口。
```

**关键约束**：
- 无账号/权限/租户概念（代码无相关实现）

### 前端应用

| 应用 | 受众 | 覆盖 Feature | 规模 |
|------|------|-------------|------|
| MathQuestion JavaFX 桌面端 | 教师 / 家长 | desktop-ui（承载 question-generation 与 paper-export 能力的操作流程） | 4 个页面视图（首页 / 题型选择页 / 参数输入页 / 生成结果页）+ 1 个预览弹窗 |

### 前端模块组织

| 维度 | 组织方式 | 说明 |
|------|---------|------|
| 视图 | 单文件 `MainView extends BorderPane` 内 `showXxxPage()` 方法切换 `contentStack`（StackPane）子视图 | 4 个页面方法：`showHomePage` / `showTypeSelectionPage` / `showCountInputPage` / `showResultPage`；1 个弹窗 `showPreviewDialog` |
| 状态管理 | `MainView` 成员字段持有当前选择与结果（selectedGrade / selectedType / questionsPerPage / pageCount / outputDirectory / lastGeneratedPages / lastExportResult） | 无全局状态框架；输出目录经 `java.util.prefs.Preferences` 持久化 |

### 组件库依赖

| 组件库 | 定位 | 提供什么 |
|--------|------|---------|
| JavaFX 标准控件（openjfx 17.0.2：javafx-controls / javafx-graphics 等） | 基础 UI | Label / Button / TextField / ScrollPane / GridPane / Dialog / TabPane / ComboBox / Alert 等 |
| `src/main/resources/css/style.css` | 界面样式 | 17 个 CSS 类（header-box / main-title / page-container / button-classic / button-primary / chip-button 等） |

### 异步事件与定时任务

无消息队列、无定时任务。

### 数据架构

| 数据库/存储 | 用途 | 访问模块 |
|------------|------|---------|
| 无数据库 | — | — |
| `java.util.prefs.Preferences`（用户节点 `MainView` 包） | 持久化用户自定义导出目录（key = `custom_output_dir`） | `MainView.loadSavedOutputDirectory` / `saveOutputDirectory` |
| 本地文件系统 | 导出产物 `口算题.docx`（默认目录 `Exporter.DEFAULT_EXPORT_DIR` 按 OS 解析：Windows `C:\口算题`，其他 `${user.home}/口算题`，首次运行可被用户更改） | `Exporter` / `DocxGenerator` |

无缓存。

### 外部依赖

| 服务 | 用途 | 接入方式 |
|------|------|---------|
| 无 | — | 无网络/外部服务依赖；打开文件：macOS 走 `ProcessBuilder("open", path)`，非 macOS 走 `java.awt.Desktop.open` 委托本机系统默认程序；打开调用抛异常时统一 catch → Alert「打开失败: {原因}（换行）请手动访问: {路径}」 |
