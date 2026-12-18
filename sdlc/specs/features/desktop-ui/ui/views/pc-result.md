# 生成结果页

> 单页页面规格（JavaFX 桌面视图，非 Web 路由）。索引入口在 [_index.md](_index.md)；端到端业务主线在 [../../storylines/desktop-paper-flow.md](../../storylines/desktop-paper-flow.md)。

<!-- covers: BH-21 确定后按页生成题目并导出文档, BH-22 结果页显示选择摘要与出题规格, BH-23 结果页显示导出文件路径, BH-24 导出失败时弹窗提示错误, BH-25 点击在 Word 中打开试卷, BH-26 系统不支持自动打开时提示手动访问, BH-27 点击打开所在文件夹, BH-28 点击再出一组题重新生成, BH-29 点击返回主菜单回到首页, SC-48 macOS 下点击在 Word 中打开试卷, SC-49 打开文件过程抛出异常时提示打开失败 -->

- **路由**【必填】: 无 URL 路由 — JavaFX 视图方法 `MainView.showResultPage()`
- **描述**【必填】: 生成并导出完成后，展示选择摘要（年级综合模式只展示「X年级综合」）、导出文件卡片与打开/预览/重生成等操作
- **功能点**【必填】（5 个）:
  1. 展示摘要: 页面加载 → 左侧显示学期/题型/出题规格/共 N 道题；**综合模式只显示「X年级综合」，不显示题型名**；covers: SC-52, SC-55
  2. 展示文件: 文件卡片标题为固定文案「口算题.docx (标准 Word 试卷排版)」，「保存路径」显示实际导出文件的绝对路径（文件名带前缀，如 `三年级上册_口算题.docx` / `七年级综合_口算题.docx`，见 paper-export 契约；covers: SC-25, SC-28）
  3. 打开试卷: 点击「📄 在 Word 中打开试卷 (DOCX)」→ `openFileInDesktop(questionDocx)`
  4. 打开文件夹: 点击「📂 打开文件所在文件夹」→ `openFileInDesktop(outputDirectory)`
  5. 预览/重生成/主页: 「👁 实时预览题目」→ 预览弹窗；「🔄 再出一组题」→ `executeGenerate()`；「🏠 返回主菜单」→ `showHomePage()`
- **covers**: sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin#SC-52, sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin#SC-55, sdlc/specs/features/paper-export/behaviors/answer-export.gherkin#SC-25, sdlc/specs/features/paper-export/behaviors/answer-export.gherkin#SC-28
- **权限**【必填】: public（单机桌面应用，无权限体系）
- **组件文件**【必填】: `src/main/java/com/mathquestion/ui/MainView.java`
- **入口**【必填】:
  - [参数输入页](pc-count-input.md)：点击「确 定」/ 回车校验通过并生成导出成功后进入
  - [生成结果页] 自循环：「再出一组题」重新生成后刷新
- **出口**:
  - 「实时预览题目」→ [预览弹窗](pc-preview-dialog.md)
  - 「返回主菜单」→ [首页](pc-home.md)
  - 「再出一组题」→ 本页（重新生成刷新）

## 数据源

| API | 绑定到 | 刷新策略 |
|-----|--------|---------|
| 无（读取 `lastExportResult` / `lastGeneratedPages` / `selectedGrade` / `selectedType` / `gradeMixedMode` / `questionsPerPage` / `pageCount`） | 摘要与文件卡片 | 页面加载时 |

## 路由与字段映射

| 项 | 内容 |
|----|------|
| 路由 | 无 URL 路由；`MainView.showResultPage()` |
| 左侧年级标签 ← | 单学期：`selectedGrade.getTitleName()`；综合模式（`gradeMixedMode=true`）：「X年级综合」（covers: SC-52, SC-55） |
| 左侧题型标签 ← | 单学期：`selectedType.getName()`；综合模式：不显示 |
| 文件卡片 ← | `lastExportResult` |

## 内部状态

**dataFields**:

| 字段 | 类型 | 默认值 | 说明 |
|------|------|--------|------|
| lastExportResult | Exporter.ExportResult | 来自 executeGenerate | 导出结果（题目卷文件、答案文件（未勾选同时导出答案时为 null）、页数、总题数） |
| gradeMixedMode | boolean | 来自前序页面 | 是否年级综合模式；true 时摘要只显示「X年级综合」，不显示题型名 |
| lastGeneratedPages | List<List<Question>> | 来自 executeGenerate | 可按页预览的题目 |
| selectedGrade / selectedType | Grade / QuestionType | 来自前序页面 | 摘要显示 |
| questionsPerPage / pageCount | integer | 来自输入页 | 规格显示「每页 X 题 × 共 Y 页」 |

## 组件

### 选择摘要区 (card)

- **数据绑定**: 单学期：`selectedGrade.getTitleName()` / `selectedType.getName()`；年级综合模式（`gradeMixedMode=true`）：「X年级综合」，不显示题型名；/ 「每页 N 题 × 共 M 页」/「共计: {totalQuestions} 道题目」
- **显示条件**: 始终

### 文件状态卡片 (card)

- **数据绑定**: 「📘 口算题.docx (标准 Word 试卷排版)」+「保存路径: {questionDocx 绝对路径}」
- **显示条件**: 始终

### 核心操作区 (button)

- **数据绑定**: 在 Word 中打开试卷（320×44 主按钮）+ 打开文件所在文件夹（320×38）
- **显示条件**: 始终

### 底部辅助操作区 (button)

- **数据绑定**: 实时预览题目 / 再出一组题 / 返回主菜单
- **显示条件**: 始终

## 操作

| 按钮 | 触发 | data-testid | 确认弹窗 | 显示条件 | 禁用条件 |
|------|------|-------------|---------|---------|---------|
| 📄 在 Word 中打开试卷 (DOCX) | openFileInDesktop(lastExportResult.questionDocx()) | `-` | 否 | 始终 | 无 |
| 📂 打开文件所在文件夹 | openFileInDesktop(outputDirectory) | `-` | 否 | 始终 | 无 |
| 👁 实时预览题目 | showPreviewDialog() | `-` | 否 | 始终 | 无 |
| 🔄 再出一组题 | executeGenerate() → showResultPage() | `-` | 否 | 始终 | 无 |
| 🏠 返回主菜单 | showHomePage() | `-` | 否 | 始终 | 无 |

**操作语义**:

| 按钮 | 前置条件 | 状态变更 | 成功反馈 | 失败反馈 |
|------|---------|---------|---------|---------|
| 在 Word 中打开试卷 | macOS 或（非 macOS 且 Desktop.isDesktopSupported() 为真） | 无状态变更；macOS 用 `ProcessBuilder("open", file 绝对路径)`，非 macOS 用 `Desktop.getDesktop().open(file)` 委托系统默认程序 | 系统打开文档 | 非 macOS 且不支持 Desktop → Alert「系统不支持自动打开，请手动访问: {路径}」；打开调用（`ProcessBuilder.start()` 或 `Desktop.open`）抛异常 → Alert「打开失败: {原因}\n请手动访问: {路径}」 |
| 打开文件所在文件夹 | 同上 | 同上 | 打开目录 | 同上 |
| 实时预览题目 | lastGeneratedPages 非空（否则直接返回） | 无 | 弹出预览对话框 | — |
| 再出一组题 | — | lastGeneratedPages / lastExportResult 重新生成 | 停留在结果页并刷新数据 | 导出异常 → Alert「导出文件失败: {原因}」 |
| 返回主菜单 | — | 视图切换至首页 | 显示首页 | — |

## 页面事件

| 事件 | 处理 |
|------|------|
| 页面加载（showResultPage） | 构造摘要/文件卡片/操作按钮并切换 contentStack |
