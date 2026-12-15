# 题型选择页

> 单页页面规格（JavaFX 桌面视图，非 Web 路由）。索引入口在 [_index.md](_index.md)；端到端业务主线在 [../../storylines/desktop-paper-flow.md](../../storylines/desktop-paper-flow.md)。

<!-- covers: BH-05 题型选择页列出该学期全部题型, BH-06 点击题型进入题量输入页, BH-07 按退出键返回首页, BH-08 点击返回按钮回到首页 -->

- **路由**【必填】: 无 URL 路由 — JavaFX 视图方法 `MainView.showTypeSelectionPage()`
- **描述**【必填】: 以三列按钮列出所选学期全部题型，点击题型进入题量输入页
- **功能点**【必填】（3 个）:
  1. 列出题型: 页面加载 → `QuestionType.getByGrade(selectedGrade)` 渲染三列题型按钮（每按钮 240×40）
  2. 进入题量输入: 点击题型按钮 → 设置 `selectedType` → `showCountInputPage()`
  3. 返回首页: 点击「返 回」按钮 → `showHomePage()`
- **权限**【必填】: public（单机桌面应用，无权限体系）
- **组件文件**【必填】: `src/main/java/com/mathquestion/ui/MainView.java`
- **入口**【必填】:
  - [首页](pc-home.md)：点击某年级「上 册」/「下 册」按钮（携带 selectedGrade）
- **出口**:
  - 题型按钮 → [参数输入页](pc-count-input.md)（selectedType = 所选题型）
  - 「返 回」按钮 / ESC 键 → [首页](pc-home.md)

## 数据源

| API | 绑定到 | 刷新策略 |
|-----|--------|---------|
| 无（本地 `QuestionType.getByGrade(selectedGrade)`） | 题型按钮网格 | 页面加载时 |

## 内部状态

**dataFields**:

| 字段 | 类型 | 默认值 | 说明 |
|------|------|--------|------|
| selectedGrade | Grade | 来自首页 | 当前学期（显示于副标题「请选择题型 — {显示名}」） |
| selectedType | QuestionType | null | 点击题型按钮后写入 |

## 组件

### 副标题 (label)

- **数据绑定**: `selectedGrade.getDisplayName()`
- **显示条件**: 始终

### 题型按钮网格 (grid)

- **数据绑定**: `QuestionType.getByGrade(selectedGrade)`，3 列 × N 行（每行居中对齐）
- **显示条件**: 始终

### 滚动容器 (ScrollPane)

- **数据绑定**: 包裹题型网格，`fitToWidth=true`，`prefHeight=400`
- **显示条件**: 始终

### 返回按钮 (button)

- **数据绑定**: 文案「返 回」
- **显示条件**: 始终

## 操作

| 按钮 | 触发 | data-testid | 确认弹窗 | 显示条件 | 禁用条件 |
|------|------|-------------|---------|---------|---------|
| 题型名称按钮（每题型一个） | 设置 selectedType → showCountInputPage() | `-` | 否 | 始终 | 无 |
| 返 回 | showHomePage() | `-` | 否 | 始终 | 无 |
| 键盘 ESC | 触发返回按钮（backBtn.fire()） | `-` | 否 | 始终 | 无 |

**操作语义**:

| 按钮 | 前置条件 | 状态变更 | 成功反馈 | 失败反馈 |
|------|---------|---------|---------|---------|
| 题型名称按钮 | 无 | selectedType = 该题型；视图切换至参数输入页 | 显示参数输入页 | 无 |
| 返 回 / ESC | 无 | 视图切换至首页 | 显示首页 | 无 |

## 页面事件

| 事件 | 处理 |
|------|------|
| 页面加载（showTypeSelectionPage） | 读 selectedGrade 渲染题型网格，切换到 contentStack |
| 页面按键（ESC） | 触发返回按钮回首页 |
