# 预览弹窗

> 单独弹窗页面规格（JavaFX Dialog，非路由）。索引入口在 [_index.md](_index.md)；端到端业务主线在 [../../storylines/desktop-paper-flow.md](../../storylines/desktop-paper-flow.md)。

<!-- covers: BH-30 预览弹窗显示题目与答案两个标签页, BH-31 多页时预览弹窗显示页码选择器, BH-32 切换页码更新题目与答案内容, BH-33 单页时不显示页码选择器, BH-34 预览中不含分数的题目按普通文本显示, BH-35 预览中含分数的题目渲染为上下分数, BH-36 预览分数的分子分母与前后文本分段显示, BH-37 答案页签以深红色显示完整等式, SC-67 预览弹窗显示修正后的答案且不显示题号和详解 -->

- **路由**【必填】: 无 URL 路由 — JavaFX 弹窗 `MainView.showPreviewDialog()`（`Dialog<Void>`）
- **描述**【必填】: 预览弹窗：题目/参考答案两页签 + 多页页码选择器 + 分数上下真分数渲染
- **功能点**【必填】（4 个）:
  1. 打开弹窗: 结果显示页点击「实时预览题目」→ 构建 680×520 弹窗（单学期标题「题目与答案实时预览 - {题型名}」；年级综合模式标题「题目与答案实时预览 - X年级综合」，X 为中文年级名，不显示题型名；covers: SC-57）
  2. 页签展示: TabPane 两个页签「试卷题目」「参考答案」（各自含 ScrollPane）
  3. 多页切换: 多页时显示 ComboBox 页码选择器（第 N 页 (共 M 题)）+ 总页数/总题数汇总；切换刷新两页签内容
  4. 题目渲染: 4 列网格（buildPreviewGrid）逐题渲染 buildMathPreviewNode（分数上下结构，答案深红）；勾选「详解」时也不显示题号和详解；covers: SC-67
- **covers**: sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin#SC-57, sdlc/specs/features/desktop-ui/behaviors/choose-answer-explanation.gherkin#SC-67
- **权限**【必填】: public（单机桌面应用，无权限体系）
- **组件文件**【必填】: `src/main/java/com/mathquestion/ui/MainView.java`
- **入口**【必填】:
  - [生成结果页](pc-result.md)：点击「👁 实时预览题目」按钮（`lastGeneratedPages` 非空时）
- **出口**:
  - 关闭按钮（ButtonType.CLOSE）→ 关闭弹窗回到 [生成结果页](pc-result.md)

## 数据源

| API | 绑定到 | 刷新策略 |
|-----|--------|---------|
| 无（读取 `lastGeneratedPages` / `lastExportResult`） | 页签网格内容与汇总 | 弹窗打开时 / 切换页码事件触发 |

## 路由与字段映射

| 项 | 内容 |
|----|------|
| 路由 | 无 URL 路由；`MainView.showPreviewDialog()` |
| 弹窗标题 ← | 单学期：「题目与答案实时预览 - 」+ `selectedType.getName()`；综合模式（`gradeMixedMode=true`）：「题目与答案实时预览 - 」+ `selectedGrade.getMixedName()`（与界面标签、文件名前缀、主标题同源，见 paper-export 契约；covers: SC-57）。`gradeMixedMode`、`selectedType` 读取自结果页，不是本页自有状态；本页无 HTTP 接口 |
| 页签与网格 ← | `lastGeneratedPages` / `lastExportResult` |

## 内部状态

**dataFields**:

| 字段 | 类型 | 默认值 | 说明 |
|------|------|--------|------|
| pageSelector | ComboBox<String> | 第 1 页 | 当前预览页码选择（仅多页时显示） |
| selectedIdx | integer | 0 | 选中页下标（越界时直接返回） |

## 组件

### 页码导航条 (hbox)

- **数据绑定**: `pageSelector` 选项「第 N 页 (共 M 题)」+ 汇总「共 N 页 / 总计 M 题」
- **显示条件**: `lastGeneratedPages.size() > 1`（多页时显示）

### 题目页签 (tabs)

- **数据绑定**: `questionTab`「试卷题目 (第 N 页 · M 题)」→ `qScroll` ← `buildPreviewGrid(currentQs, false)`
- **显示条件**: 始终

### 答案页签 (tabs)

- **数据绑定**: `answerTab`「参考答案」→ `aScroll` ← `buildPreviewGrid(currentQs, true)`（完整等式，答案为化到最简后的写法，深红 #C00000）
- **显示条件**: 始终

### 分数渲染节点 (MathPreviewNode — ALG-001)

- **数据绑定**: `buildMathPreviewNode(text, showAnswer)`：不含 `/` → 普通 Label；含 `/` → HBox[文本 Label, VBox(分子/分隔线/分母), …]
- **显示条件**: 始终

## 操作

| 按钮 | 触发 | data-testid | 确认弹窗 | 显示条件 | 禁用条件 |
|------|------|-------------|---------|---------|---------|
| 页码选择器 | onChange → refreshPageContent() | `-` | 否 | 多页时显示 | 无 |
| 「试卷题目」「参考答案」页签 | 切换显示对应页签的内容 | `-` | 否 | 始终 | 无 |
| 关闭（ButtonType.CLOSE） | 关闭弹窗（showAndWait 返回） | `-` | 否 | 始终 | 无 |

**操作语义**:

| 按钮 | 前置条件 | 状态变更 | 成功反馈 | 失败反馈 |
|------|---------|---------|---------|---------|
| 页码选择器 | selectedIdx 在有效范围 | 刷新题目/答案 Tab 文本与网格内容 | 显示所选页题目与答案 | 越界 → 不刷新（直接返回） |

## 页面事件

| 事件 | 处理 |
|------|------|
| 弹窗打开（showPreviewDialog） | 初始渲染第 1 页；pageSelector 默认选中第 1 项 |
| pageSelector 选择变更 | refreshPageContent：重建题目与答案网格并更新 Tab 标题 |
