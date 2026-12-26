---
schema_version: 1
name: "desktop-ui"
lifecycle: stable
spec_level: L3
artifacts:
  behavior_spec:
    path: behaviors/
    role: 行为契约（Gherkin GWT，覆盖基准）
  contracts:
    path: contracts.md
    role: 进程内接口契约（界面入口 + 跨模块调用 + 偏好 + 启动参数）
  ui_views:
    path: ui/views/_index.md
    role: JavaFX 桌面页面规格（5 视图）
  storylines:
    path: storylines/_index.md
    role: Feature 内端到端业务主线（desktop-paper-flow）
  algorithms:
    path: algorithms.md
    role: 算法与业务逻辑（ALG-001 预览分数渲染）
  conditional: []
---

# 桌面出卷界面（desktop-ui）

## 概述

让教师/家长能够通过 JavaFX 桌面窗口完成「选学期 → 选题型 → 设题量/页数/保存目录 → 生成结果 → 预览题目与参考答案 → 在 Word 中打开」的完整出卷流程，以便无需命令行即可操作出题与导出。核心能力包括：首页 9 张年级卡片（上册/下册）入口、题型选择页、题量与页数输入与校验、生成结果页、题目/答案预览弹窗、导出目录偏好持久化、应用启动（图标/CSS/截图参数）。不包括：题目生成引擎（见 question-generation）、DOCX 排版导出（见 paper-export）。

## Spec 地图

| 文件 | 摘要 |
|------|------|
| [behaviors/_index.md](behaviors/_index.md) | 9 Rules, 67 Scenarios（学期选择 / 题型选择 / 题量页数目录输入 / 生成结果页 / 预览弹窗 / 输出目录偏好 / 应用启动 / 年级综合模式界面 / 选择答案是否带详解） |
| [contracts.md](contracts.md) | 6 条契约索引项 + 界面状态字段 + 文案常量 + 跨模块调用（QuestionGenerator / Exporter / Preferences / 启动参数） |
| [ui/views/_index.md](ui/views/_index.md) | 5 视图（首页 / 题型选择页 / 参数输入页 / 生成结果页 / 预览弹窗）+ 跳转关系图 |
| [storylines/_index.md](storylines/_index.md) | 1 业务主线: desktop-paper-flow（7 步） |
| [algorithms.md](algorithms.md) | 1 算法: 预览题目与分数的数学渲染（ALG-001） |

## Spec Coverage（行为覆盖）

| Scenario（behaviors.gherkin） | 实现位置 |
|------------------------------|---------|
| BH-01 ~ BH-04 首页按学段选择年级学期（4） | `ui/views/pc-home.md` + `ui/MainView.java`（showHomePage / createGradeCard） |
| BH-05 ~ BH-08 题型选择页选择题型（4） | `ui/views/pc-type-selection.md` + `ui/MainView.java`（showTypeSelectionPage） |
| BH-09 ~ BH-20 题量页数输入与保存目录选择（12） | `ui/views/pc-count-input.md` + `ui/MainView.java`（showCountInputPage） |
| BH-21 ~ BH-29 生成并展示结果页（9）+ SC-48 macOS 下打开文件分支（1）+ SC-49 打开异常提示（1） | `ui/views/pc-result.md` + `ui/MainView.java`（executeGenerate / showResultPage / openFileInDesktop） |
| BH-30 ~ BH-37 预览题目与参考答案（8） | `ui/views/pc-preview-dialog.md` + `algorithms.md#ALG-001` + `ui/MainView.java`（showPreviewDialog / buildMathPreviewNode） |
| BH-38 ~ BH-42 输出目录偏好记忆（5） | `contracts.md#数据传递契约`（Preferences key `custom_output_dir`）+ `ui/MainView.java`（loadSavedOutputDirectory / saveOutputDirectory） |
| BH-43 ~ BH-47 应用启动与窗口初始化（5） | `contracts.md#数据传递契约`（App.start / 启动参数）+ `App.java`、`Launcher.java` |
| SC-50 ~ SC-57 年级综合模式界面（8） | `ui/views/pc-home.md` / `pc-count-input.md` / `pc-result.md` / `pc-preview-dialog.md` + `ui/MainView.java`（showHomePage / showCountInputPage / showResultPage / showPreviewDialog） |
| SC-58 ~ SC-67 选择答案是否带详解（10） | `ui/views/pc-count-input.md` / `pc-preview-dialog.md` + `ui/MainView.java`（showCountInputPage / executeGenerate） |

## 不变量

| ID | 规则 | 来源 | 说明 |
|----|------|------|------|
| INV-001 | 题量输入必须 1~200、页数必须 1~50，越界或非数字阻止生成并弹窗提示 | business | `showCountInputPage` 确定按钮校验 + catch NumberFormatException |
| INV-002 | 导出目录默认按 OS 解析（Windows `C:\口算题`，其他 `${user.home}/口算题`），用户更改后经 Preferences（key `custom_output_dir`）跨会话记忆 | business | `loadSavedOutputDirectory` / `saveOutputDirectory` |
| INV-003 | 生成按 `pageCount` 页循环调用生成器并一次性导出 `口算题.docx` | technical | `executeGenerate` |
| INV-004 | 预览中分数以分子在上、分母在下的上下结构呈现，答案文字深红 `#C00000` | technical | `buildMathPreviewNode`（见 ALG-001） |
| INV-005 | 窗口标题为 `中小学数学口算题出题系统 (苏教版 1-9年级)`，初始尺寸 880×620（最小 840×580） | technical | `App.start` / `MainView.APP_TITLE` |
| INV-006 | 首页展示 9 张年级卡片（小学 6 + 初中 3），题型选择页按学期列出全部题型 | business | `showHomePage` / `showTypeSelectionPage` |
| INV-007 | 只有五到九年级且勾选「同时导出答案」时才可能带详解；取消「同时导出答案」一定清除详解勾选 | business | SC-59 ~ SC-62、SC-66 |

## 依赖的其他功能

- [question-generation](../question-generation/) — 调用 `QuestionGenerator.generateBatch` 生成题目、读取 `Grade` / `QuestionType` 字典
- [paper-export](../paper-export/) — 调用 `Exporter.exportPages` 导出 `口算题.docx`，并传递是否导出答案、是否带详解

## 边界声明

### owns（本功能拥有的资源）

| 类别 | 资源 | 业务概念 | 说明 |
|------|------|---------|------|
| UI | `MainView`（4 页面 + 预览弹窗）、`App`、`Launcher`、`style.css` | 桌面出卷界面 | `com.mathquestion.ui.*` / `App.java` / `Launcher.java` |
| 偏好 | Preferences key `custom_output_dir`（用户节点 MainView 包） | 保存目录偏好 | 仅存导出目录路径 |
| Seam | 启动参数 `--snapshot` / `--exit-after-snapshot` | 界面截图能力 | `App.start` 解析 |

### uses（本功能依赖的资源）

| 类别 | 资源 | 业务概念 | 说明 |
|------|------|---------|------|
| API | `QuestionGenerator.generateBatch` / `toSuperscript` 等 | 题目生成 | 见 question-generation/contracts.md |
| API | `Exporter.exportPages` / `ExportResult` | 试卷导出 | 见 paper-export/contracts.md |
| 模型 | `Grade`、`QuestionType`、`Question` | 学期/题型/题目 | 见 question-generation/contracts.md |

### 外部服务依赖

| 服务 | 用途 | 调用接口 | 失败策略 | 必需 |
|------|------|---------|---------|------|
| 无 | — | — | — | — |

## 信源清单

<!-- sources-manifest:begin -->
### adopt @ 2026-12-15

- code: `src/main/java/com/mathquestion/ui/MainView.java`, `App.java`, `Launcher.java`, `src/main/resources/css/style.css`

### feat-answer-explanation @ 2026-12-26

- backlog：`sdlc/backlog/feat-answer-explanation/stories.md#US-01`
<!-- sources-manifest:end -->
