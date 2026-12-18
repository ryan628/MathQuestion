# 参数输入页

> 单页页面规格（JavaFX 桌面视图，非 Web 路由）。索引入口在 [_index.md](_index.md)；端到端业务主线在 [../../storylines/desktop-paper-flow.md](../../storylines/desktop-paper-flow.md)。

<!-- covers: BH-09 输入每页题量与页数并确认, BH-10 点击预设题量快捷按钮填入题量, BH-11 点击预设页数快捷按钮填入页数, BH-12 题量与页数均为正数时显示总题数, BH-13 题量或页数为零时提示输入有效数字, BH-14 题量超过二百时提示并阻止生成, BH-15 页数超过五十时提示并阻止生成, BH-16 输入非数字时提示输入合法数字, BH-17 按回车键触发确定, BH-18 按退出键返回题型选择页, BH-19 更改目录时当前目录存在则作为初始目录, BH-20 更改目录后保存路径文本与偏好更新 -->

- **路由**【必填】: 无 URL 路由 — JavaFX 视图方法 `MainView.showCountInputPage()`
- **描述**【必填】: 展示所选学期/题型（年级综合模式只展示「X年级综合」，并提供「关闭年级综合」），输入每页题量（默认 100）、页数（默认 1）与保存路径，校验后确认生成
- **功能点**【必填】（7 个）:
  1. 展示当前选择: 页面加载 → 单学期模式左侧显示 `selectedGrade.getTitleName()` 与 `selectedType.getName()`；**综合模式（`gradeMixedMode=true`）只显示「X年级综合」（X 为中文年级名，如「七年级综合」），不显示题型标签**；covers: SC-51, SC-55
  2. 关闭年级综合（仅综合模式显示）: 点击「关闭年级综合」→ `gradeMixedMode=false` → 退出综合模式并返回学期选择页，恢复单学期单题型选择状态；covers: SC-53, SC-54
  3. 题量输入: TextField（默认 100）+ 预设芯片 20/50/80/100 题 → 点击芯片写入输入框
  4. 页数输入: TextField（默认 1）+ 预设芯片 1/2/3/5/10 页 → 点击芯片写入输入框
  5. 汇总提示: 题量/页数变更 → 两者为正数显示「共计 N 道题」，否则提示有效数字 / 有效题目数与页数
  6. 保存目录: 显示 `outputDirectory` 路径 + 「更改目录...」按钮 → DirectoryChooser 选目录 → `saveOutputDirectory` 写 Preferences
  7. 确认生成: 「确 定」按钮 / 回车 → 校验题量 1~200、页数 1~50 → `executeGenerate()` → 成功进结果页 / 失败 Alert
- **covers**: sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin#SC-51, sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin#SC-53, sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin#SC-54, sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin#SC-55, sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin#SC-56
- **权限**【必填】: public（单机桌面应用，无权限体系）
- **组件文件**【必填】: `src/main/java/com/mathquestion/ui/MainView.java`
- **入口**【必填】:
  - [题型选择页](pc-type-selection.md)：点击题型按钮（携带 selectedType）
  - [首页](pc-home.md)：点击年级卡片「年级综合」按钮（gradeMixedMode = true，不经过题型选择；covers: SC-50）
  - [参数输入页] 自循环: 校验失败停留在本页
- **出口**:
  - 校验通过 → 生成题目并导出 → [生成结果页](pc-result.md)（经 `executeGenerate()` → `showResultPage()`）
  - 「返 回」按钮 / ESC → 单学期：[题型选择页](pc-type-selection.md)；综合模式：关闭综合模式并回[首页](pc-home.md)（covers: SC-56）
  - 「关闭年级综合」→ 返回学期选择页（[首页](pc-home.md)）

## 数据源

| API | 绑定到 | 刷新策略 |
|-----|--------|---------|
| 无（本地读取 `outputDirectory`、`selectedGrade/selectedType`、`gradeMixedMode`） | 路径文本与左侧信息 | 页面加载 / 更改目录事件触发 |

## 路由与字段映射

| 项 | 内容 |
|----|------|
| 路由 | 无 URL 路由；`MainView.showCountInputPage()` |
| 左侧年级标签 ← | 单学期：`selectedGrade.getTitleName()`；综合模式（`gradeMixedMode=true`）：「X年级综合」（covers: SC-51, SC-55） |
| 左侧题型标签 ← | 单学期：`selectedType.getName()`；综合模式：不显示 |
| countField / pageField → | `questionsPerPage` / `pageCount` |
| 「关闭年级综合」→ | `gradeMixedMode=false`（covers: SC-53, SC-54） |

## 内部状态

**dataFields**:

| 字段 | 类型 | 默认值 | 说明 |
|------|------|--------|------|
| questionsPerPage | integer | 100 | 每页题目数（原值回填 countField） |
| pageCount | integer | 1 | 出题页数（原值回填 pageField） |
| outputDirectory | File | loadSavedOutputDirectory() | 当前保存目录 |
| selectedGrade | Grade | 来自首页 | 当前学期 |
| selectedType | QuestionType | 来自题型选择页 | 当前题型 |
| gradeMixedMode | boolean | 来自首页 | 是否年级综合模式；true 时左侧只显示「X年级综合」且显示「关闭年级综合」开关，X 取自 `selectedGrade` 所属年级的中文年级名（取值来源待 Design 确定） |

**computed**:

| 名称 | 依赖 | 说明 |
|------|------|------|
| summaryLabel | countField.text / pageField.text | 共计: (c×p) 道题（共 p 页，每页 c 题）；c/p 非正数 → 提示输入大于 0 的有效数字；解析异常 → 提示输入有效的题目数与页数 |

## 组件

### form 类型详情 — 题量与页数输入

| 字段 | 标签 | 类型 | 验证 | 默认值 |
|------|------|------|------|--------|
| countField | 输入题目数 (每页): | string（数字文本） | required; between:1,200（确定时校验，失败弹窗提示） | 100 |
| pageField | 出多少页: | string（数字文本） | required; between:1,50（确定时校验，失败弹窗提示） | 1 |

**联动**:
- countField.text 变更 → 更新 summaryLabel（总题数或有效数字提示）
- pageField.text 变更 → 更新 summaryLabel
- countField 回车 → pageField 获取焦点
- pageField 回车 → 触发「确 定」按钮

### 预设芯片 (chip/button)

- **数据绑定**: 题量芯片 {20, 50, 80, 100} 写入 countField；页数芯片 {1, 2, 3, 5, 10} 写入 pageField
- **显示条件**: 始终

### 保存目录区 (card)

- **数据绑定**: dirLabel「保存路径: {outputDirectory 绝对路径}」+「更改目录...」按钮
- **显示条件**: 始终

**操作**: 更改目录 → DirectoryChooser（初始目录 = outputDirectory 若存在）→ 选中后更新 outputDirectory、写 Preferences、刷新 dirLabel

### 底部按钮区 (button)

- **数据绑定**: 「确 定」（button-classic button-primary）+「返 回」
- **显示条件**: 始终

## 操作

| 按钮 | 触发 | data-testid | 确认弹窗 | 显示条件 | 禁用条件 |
|------|------|-------------|---------|---------|---------|
| 确 定 | 校验后 executeGenerate() → 导出 → showResultPage() | `-` | 否（失败时 Alert） | 始终 | 无 |
| 返 回 | 单学期：showTypeSelectionPage()；综合模式：`gradeMixedMode=false` → showHomePage()（covers: SC-56） | `-` | 否 | 始终 | 无 |
| 关闭年级综合 | gradeMixedMode=false → 返回学期选择页（首页） | `-` | 否 | 仅 `gradeMixedMode=true` | 无 |
| 更改目录... | DirectoryChooser → saveOutputDirectory() | `-` | 否 | 始终 | 无 |
| 预设题量/页数芯片 | 写入对应输入框 | `-` | 否 | 始终 | 无 |
| 键盘 ENTER | 触发「确 定」 | `-` | 否 | 始终 | 无 |
| 键盘 ESC | 触发「返 回」（综合模式同样关闭综合模式并回首页） | `-` | 否 | 始终 | 无 |

**操作语义**:

| 按钮 | 前置条件 | 状态变更 | 成功反馈 | 失败反馈 |
|------|---------|---------|---------|---------|
| 确 定 | count 为 1~200 且 pages 为 1~50 | questionsPerPage=count; pageCount=pages; lastGeneratedPages 按页生成; lastExportResult=exportPages 结果 | 切换到生成结果页 | NumberFormatException → Alert「请输入合法的数字！」；越界 → Alert 范围提示 |
| 更改目录... | — | outputDirectory=所选目录；saveOutputDirectory 写 Preferences | dirLabel 文本更新为新路径 | — |

## 页面事件

| 事件 | 处理 |
|------|------|
| 页面加载（showCountInputPage） | 回填输入框与选择摘要；初始化 summaryLabel；挂载键盘事件 |
| countField / pageField 文本变化 | updateSummary 刷新汇总提示 |
| 页面按键 ENTER | confirmBtn.fire() |
| 页面按键 ESC | backBtn.fire() → 单学期返回题型选择页；综合模式关闭综合模式并回首页 |
