# 桌面出卷界面（desktop-ui） 接口契约

> 单机桌面应用：无 HTTP/RPC 外部接口；本 Feature 的契约 = JavaFX 视图入口与进程内跨模块调用 / 本地偏好 / 启动参数。

## 契约索引

| 类型 | 名称 | 描述 |
|------|------|------|
| ui | MainView（4 页面 + 预览弹窗） | JavaFX 桌面主视图与页面流转控制器 |
| launch | App（JavaFX Application） | 应用启动、窗口/图标/CSS 初始化、`--snapshot` 参数 |
| ui-call | QuestionGenerator.generateBatch | 输入页确定后调用（生成题目） |
| ui-call | Exporter.exportPages | 输入页确定后调用（导出文档） |
| pref | Preferences key `custom_output_dir` | 导出目录偏好持久化 |
| seam | 启动参数 `--snapshot` / `--exit-after-snapshot` | 界面截图（无人值守 UI 截图能力） |

## 外部接口契约

无 HTTP / RPC 对外接口（本项目为单机桌面应用，端点数 0）。

## 数据传递契约（被引用的 schema / 内部传参约束 / 跨模块数据形状）

| 类型 | 名称 | 拥有者 | 字段 | 备注 |
|------|------|-------|------|------|
| ui | `MainView(Stage primaryStage)` | desktop-ui | 构造器：主窗口 Stage；内部创建 `QuestionGenerator` | 继承 BorderPane；构造时默认进入首页；covers: BH-01 |
| launch | `App.start(Stage primaryStage)` / `Launcher.main` | desktop-ui | JavaFX 应用入口（Launcher 为 fat jar 主类，转发 App.main） | 标题/尺寸/图标/CSS/截图参数；covers: BH-43 ~ BH-47 |
| ui-call | `MainView.executeGenerate()` → `QuestionGenerator.generateBatch(QuestionType type, int count)` | desktop-ui → question-generation | 每页调用一次，共 `pageCount` 次；`count = questionsPerPage` | 返回 `List<Question>` 存入 `lastGeneratedPages`；covers: BH-21 |
| ui-call | `MainView.executeGenerate()` → `Exporter.exportPages(File targetDir, Grade grade, QuestionType type, List<List<Question>> pages, boolean exportAnswer, boolean gradeMixed, boolean withExplanation)` | desktop-ui → paper-export | `targetDir = outputDirectory`；`pages = lastGeneratedPages`；返回 `ExportResult` 存入 `lastExportResult`；`withExplanation` = 五到九年级且 `exportAnswer` 且 `exportExplanation` | 抛出异常时弹 Alert「导出文件失败: {message}」；covers: BH-21, BH-24, SC-59, SC-61, SC-65 |
| pref | `Preferences`（`Preferences.userNodeForPackage(MainView.class)`）key=`custom_output_dir` | desktop-ui | 读取：`prefs.get(key, null)`；写入：`prefs.put` + `prefs.flush()` | 读取失败静默忽略回退默认目录；covers: BH-38 ~ BH-42 |
| seam | 启动参数 `--snapshot=<路径>` / `--exit-after-snapshot` | desktop-ui | 命中 `--snapshot=` 时在 JavaFX 线程对 Scene 截图写 PNG；带 `--exit-after-snapshot` 则退出 | 截图失败打印栈不中断；covers: BH-45, BH-46 |

## 事件契约（本服务发出）

无（无消息队列/事件总线）。

## Consumer（本服务消费）

无（无 MQ 消费者）。

## Job 触发契约（本服务定时任务）

无（无定时任务）。

## Fusion 跨域 Seam 声明（本服务触达其他 domain 的 MQ/Job/HTTP seam）

无（无跨域 seam）。

## 模型可调工具（本服务暴露给模型自主调用的工具）

无（无 agent / 模型工具）。

## 公共数据结构

### MainView 界面状态字段

| 字段 | 类型 | 默认值 | 说明 |
|------|------|--------|------|
| selectedGrade | Grade | null | 首页选择的学期 |
| selectedType | QuestionType | null | 题型选择页选中的题型 |
| questionsPerPage | integer | 100 | 每页题目数（1~200 校验） |
| pageCount | integer | 1 | 出题页数（1~50 校验） |
| outputDirectory | File | `loadSavedOutputDirectory()` | 当前保存目录（默认按 OS 解析：Windows `C:\口算题`，其他 `${user.home}/口算题`；或偏好值） |
| gradeMixedMode | boolean | false | 是否年级综合模式 |
| exportAnswer | boolean | false | 是否同时导出答案；软件不关闭时保留 |
| exportExplanation | boolean | false | 记住的「详解」勾选；软件不关闭时保留，取消「同时导出答案」时清除，不写入磁盘；covers: SC-58, SC-61, SC-63 ~ SC-66 |
| lastGeneratedPages | List<List<Question>> | null | 最近一次按页生成的题目（预览弹窗复用） |
| lastExportResult | Exporter.ExportResult | null | 最近一次导出结果 |

### 常量与界面文案（MainView）

| 项 | 值 |
|----|----|
| APP_TITLE | `中小学数学口算题出题系统 (苏教版 1-9年级)` |
| PREF_KEY_OUTPUT_DIR | `custom_output_dir` |
| 窗口尺寸 | 880 × 620（最小 840 × 580，居中显示） |
| 预设题量芯片 | 20 / 50 / 80 / 100 题 |
| 预设页数芯片 | 1 / 2 / 3 / 5 / 10 页 |
| 答案勾选项 | 同时导出答案 / 详解 |
| 详解不支持说明 | 五年级起支持（仅一到四年级显示，covers: SC-62） |
| 校验提示 | 每页题目数请输入 1 到 200 之间的正整数！ / 出题页数请输入 1 到 50 之间的正整数！ / 请输入合法的数字！ / 导出文件失败: {原因} |
| 打开失败提示 | 系统不支持自动打开，请手动访问: {路径}（仅非 macOS 且不支持 Desktop 时） / 打开失败: {原因}\n请手动访问: {路径}（`ProcessBuilder.start()` 或 `Desktop.open` 抛异常时） |
| 预览弹窗 | 标题 `题目与答案实时预览 - {题型名}`（年级综合模式为 `题目与答案实时预览 - X年级综合`，不显示题型名，covers SC-57）；页签「试卷题目」「参考答案」；答案文字深红 #C00000 |

### 引用其他 Feature 的公共数据结构

| 结构 | 信源位置 | 用法 | 说明 |
|------|---------|------|------|
| Question | [question-generation/contracts.md](../question-generation/contracts.md#公共数据结构) | readonly | 读取 `getExpression()` / `getFullEquation()` 渲染预览 |
| Grade / QuestionType | [question-generation/contracts.md](../question-generation/contracts.md#公共数据结构) | readonly | 读取名称；`QuestionType.getByGrade(grade)` 获取题型列表 |
| Exporter.ExportResult | [paper-export/contracts.md](../paper-export/contracts.md#公共数据结构) | readonly | 读取 `questionDocx()` / `totalQuestions()` 展示结果页 |

## 错误码

无统一错误码体系；失败信息经 JavaFX `Alert`（INFORMATION）弹窗提示（消息文本见上表「校验提示 / 打开失败提示」）。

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

- code: `src/main/java/com/mathquestion/ui/MainView.java`, `App.java`, `Launcher.java`, `src/main/resources/css/style.css`

### feat-answer-explanation @ 2026-12-26

- backlog：`sdlc/backlog/feat-answer-explanation/stories.md#US-01`
- code：`src/main/java/com/mathquestion/ui/MainView.java:525`（导出调用的现有参数）
<!-- sources-manifest:end -->
