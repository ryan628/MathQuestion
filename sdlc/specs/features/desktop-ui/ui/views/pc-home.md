# 首页（学期选择）

> 单页页面规格（JavaFX 桌面视图，非 Web 路由）。索引入口在 [_index.md](_index.md)；端到端业务主线在 [../../storylines/desktop-paper-flow.md](../../storylines/desktop-paper-flow.md)。

<!-- covers: BH-01 首页展示小学与初中年级卡片, BH-02 年级卡片显示上下册题型总数, BH-03 点击上册进入该学期题型选择页, BH-04 点击下册进入该学期题型选择页, SC-50 点击年级综合进入综合模式输入页, SC-56 综合模式返回首页并关闭综合模式 -->

- **路由**【必填】: 无 URL 路由 — JavaFX 视图方法 `MainView.showHomePage()`（`contentStack` 切换）
- **描述**【必填】: 首页按学段展示 9 张年级卡片，点击上册/下册按钮进入对应学期的题型选择页，点击「年级综合」按钮进入该年级的综合模式参数输入页
- **功能点**【必填】（4 个）:
  1. 展示学期卡片: 页面加载 → `showHomePage()` 构建小学阶段 6 张（一~六年级）+ 初中阶段 3 张（七~九年级）卡片
  2. 显示题型数量: 卡片构建 → `QuestionType.getByGrade(term1).size()` + `getByGrade(term2).size()` 合并显示为「(N 种题型)」
  3. 进入题型选择: 点击「上 册」/「下 册」按钮 → `gradeMixedMode=false` + 设置 `selectedGrade` → `showTypeSelectionPage()`
  4. 进入年级综合: 点击卡片「年级综合」按钮 → `gradeMixedMode=true` + `selectedGrade`=该年级上册 → 直接进入参数输入页（跳过题型选择）；covers: SC-50
- **covers**: sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin#SC-50, sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin#SC-56
- **权限**【必填】: public（单机桌面应用，无权限体系）
- **组件文件**【必填】: `src/main/java/com/mathquestion/ui/MainView.java`
- **入口**【必填】（本页从哪些页面跳来；无入口时填「无入口（顶层路由 / 单独可访问）」）:
  - 顶层视图：`MainView` 构造器默认调用 `showHomePage()`
  - [题型选择页](pc-type-selection.md)：点击「返 回」按钮 / 按 ESC
  - [生成结果页](pc-result.md)：点击「🏠 返回主菜单」按钮
  - [参数输入页](pc-count-input.md)：综合模式下点击「返 回」/ 按 ESC（同时关闭综合模式，covers: SC-56）或点击「关闭年级综合」（covers: SC-53）
- **出口**（本页会跳到哪些页面）:
  - 卡片「上 册」按钮 → [题型选择页](pc-type-selection.md)（selectedGrade = term1）
  - 卡片「下 册」按钮 → [题型选择页](pc-type-selection.md)（selectedGrade = term2）
  - 卡片「年级综合」按钮 → [参数输入页](pc-count-input.md)（gradeMixedMode = true，跳过题型选择；covers: SC-50）

## 数据源

| API | 绑定到 | 刷新策略 |
|-----|--------|---------|
| 无（本地 `QuestionType.getByGrade` 读取题型数量，无网络请求） | 年级卡片数量标签 | 页面加载时 |

## 路由与字段映射

| 项 | 内容 |
|----|------|
| 路由 | 无 URL 路由；`MainView.showHomePage()` |
| 「上 册」/「下 册」按钮 → 状态 | `gradeMixedMode=false`；`selectedGrade`=该年级 term1 / term2 |
| 「年级综合」按钮 → 状态 | `gradeMixedMode=true`；`selectedGrade`=该年级上册（covers: SC-50） |

## 内部状态

**dataFields**（核心字段）:

| 字段 | 类型 | 默认值 | 说明 |
|------|------|--------|------|
| selectedGrade | Grade | null | 当前选中的学期（点击卡片按钮后写入） |
| gradeMixedMode | boolean | false | 是否处于年级综合模式：「年级综合」按钮置 true；「上 册」/「下 册」按钮、输入页「返 回」/ESC、输入页「关闭年级综合」置 false |
| titleText | Text | APP_TITLE | 顶栏标题（showHomePage 时设为 APP_TITLE） |

**computed**:

| 名称 | 依赖 | 说明 |
|------|------|------|
| 题型数量 | QuestionType.getByGrade(term1/term2) | 每张卡片显示上下册题型总数 |

**watch**:

| 监听 | 触发 | 说明 |
|------|------|------|
| 无 | — | — |

## 组件

### Header 标题栏 (header)

- **数据绑定**: `titleText`（`Text`，样式类 `main-title`）
- **显示条件**: 始终

### 提示条 (tipBox)

- **数据绑定**: 固定文案「💡 覆盖苏教版小学 1-6 年级及初中 7-9 年级全 18 个学期 · 点击学期直达对应口算速算题型」
- **显示条件**: 始终

### 小学阶段卡片区 (card/grid)

- **数据绑定**: 6 张年级卡片（createGradeCard：名称 + 题型数 + 上/下册按钮 + 「年级综合」按钮），3 列网格
- **显示条件**: 始终

### 初中阶段卡片区 (card/grid)

- **数据绑定**: 3 张年级卡片（七年级/八年级/九年级）
- **显示条件**: 始终

### 滚动容器 (ScrollPane)

- **数据绑定**: 包裹整个首页内容，`fitToWidth=true`
- **显示条件**: 始终

## 操作

| 按钮 | 触发 | data-testid | 确认弹窗 | 显示条件 | 禁用条件 |
|------|------|-------------|---------|---------|---------|
| 上 册 | 设置 selectedGrade → showTypeSelectionPage() | `-` | 否 | 始终 | 无 |
| 下 册 | 设置 selectedGrade → showTypeSelectionPage() | `-` | 否 | 始终 | 无 |
| 年级综合 | gradeMixedMode=true，selectedGrade=该年级上册 → showCountInputPage()（covers: SC-50） | `-` | 否 | 始终 | 无 |

**操作语义**（业务关键操作）:

| 按钮 | 前置条件 | 状态变更 | 成功反馈 | 失败反馈 |
|------|---------|---------|---------|---------|
| 上 册 | 无 | selectedGrade = 该年级第一学期；视图切换至题型选择页 | 显示该学期题型选择页 | 无 |
| 下 册 | 无 | selectedGrade = 该年级第二学期；视图切换至题型选择页 | 显示该学期题型选择页 | 无 |
| 年级综合 | 无 | gradeMixedMode = true；selectedGrade = 该年级上册；视图切换至参数输入页（跳过题型选择） | 显示该年级综合模式参数输入页，年级标签「X年级综合」 | 无 |

## 页面事件

| 事件 | 处理 |
|------|------|
| 页面加载（showHomePage） | 设置 titleText=APP_TITLE，构建卡片与滚动容器，切到 contentStack |
