---
slug: desktop-paper-flow
status: approved
involved_features:
  - desktop-ui
actors:
  - user
  - system
created_at: 2026-12-15
updated_at: 2026-12-26
---

# Storyline · 桌面出卷流程

## 概述

用户从启动 MathQuestion 桌面应用开始，在 JavaFX 窗口中依次完成学期选择、题型选择、题量与页数设置、生成导出，并在结果页预览题目与参考答案、打开 Word 试卷的端到端操作主线。

## Trigger

用户启动应用（双击 / 运行 jar / run.bat），主窗口显示首页。

## 步骤

### 1. 选择学期
- actor: user
- behavior: desktop-ui/select-grade-term#BH-01, desktop-ui/select-grade-term#BH-03
- 描述：用户在首页查看小学/初中 9 张年级卡片，点击某年级的「上册」或「下册」按钮进入该学期。

### 2. 选择题型
- actor: user
- behavior: desktop-ui/select-question-type#BH-05, desktop-ui/select-question-type#BH-06
- 描述：题型选择页按三列列出该学期全部题型（133 题型按学期分组），用户点击其中一个题型。

### 3. 设置题量、页数与保存目录
- actor: user
- behavior: desktop-ui/input-count-pages-and-dir#BH-09, desktop-ui/input-count-pages-and-dir#BH-12, desktop-ui/input-count-pages-and-dir#BH-19, desktop-ui/input-count-pages-and-dir#BH-20, desktop-ui/choose-answer-explanation#SC-58, desktop-ui/choose-answer-explanation#SC-59
- 描述：输入页显示所选学期/题型，用户输入每页题量（默认 100，可用预设芯片 20/50/80/100）、页数（默认 1，可用预设芯片 1/2/3/5/10），页面动态显示总题数汇总；需要时可点击「更改目录...」更换保存路径（经用户偏好持久化）；可勾选「同时导出答案」，五到九年级勾选后还可勾选「详解」。

### 4. 确认生成并导出
- actor: user → system
- behavior: desktop-ui/input-count-pages-and-dir#BH-09, desktop-ui/generate-result-page#BH-21, desktop-ui/generate-result-page#BH-24
- 描述：用户点击「确 定」（或回车）→ 系统校验题量 1~200、页数 1~50 → 按页循环调用 `QuestionGenerator.generateBatch` 生成题目 → 调用 `Exporter.exportPages` 写出 `口算题.docx` → 跳转结果页；校验失败或导出异常以弹窗提示。

### 5. 查看结果页
- actor: system → user
- behavior: desktop-ui/generate-result-page#BH-22, desktop-ui/generate-result-page#BH-23, desktop-ui/generate-result-page#BH-28
- 描述：结果页显示所选学期/题型/出题规格/总题数与导出文件卡片（文件名 + 保存路径）；用户可点击「再出一组题」重新生成。

### 6. 预览题目与参考答案
- actor: user
- behavior: desktop-ui/preview-questions#BH-30, desktop-ui/preview-questions#BH-31, desktop-ui/preview-questions#BH-32, desktop-ui/preview-questions#BH-34, desktop-ui/preview-questions#BH-35
- 描述：用户点击「实时预览题目」打开预览弹窗，在「试卷题目」「参考答案」两页签查看内容；多页时通过页码选择器切换页；含分数的算式渲染为上下分数结构，答案以深红色显示完整等式。

### 7. 打开试卷文档
- actor: user → system
- behavior: desktop-ui/generate-result-page#BH-25, desktop-ui/generate-result-page#BH-27, desktop-ui/generate-result-page#SC-48, desktop-ui/generate-result-page#SC-49
- 描述：用户点击「在 Word 中打开试卷」或「打开文件所在文件夹」，系统通过默认程序打开 `口算题.docx` 或其所在目录。

## Alternative / Exception Flow

- **退出/返回导航**：题型选择页按 ESC 或点击返回回到首页；输入页按 ESC 或返回回到题型选择页；结果页点击「返回主菜单」回到首页。
- **输入非法**：题量超过 200 / 页数超过 50 / 非数字 → 弹窗提示并停留在输入页，不生成。
- **导出失败**：导出过程抛出异常 → 弹窗「导出文件失败: {原因}」，停留在当前页。
- **系统不支持自动打开**：点击打开按钮 → 弹窗提示手动访问路径。

## Business Rules

- 题量取值范围 1~200，页数取值范围 1~50（越界阻止生成）。
- 默认只导出试卷；勾选「同时导出答案」时另导出答案文档，同时勾选「详解」时答案文档带逐题详解。预览弹窗「参考答案」页签始终可看答案，不显示题号和详解。
- 导出目录默认按 OS 解析（Windows `C:\口算题`，其他 `${user.home}/口算题`），用户更改后经 `java.util.prefs.Preferences`（key `custom_output_dir`）跨会话保留。
- 预览中分数以分子在上、分母在下的上下结构呈现；答案文字深红 `#C00000`。

---

## 信源清单

<!-- sources-manifest:begin -->
### adopt @ 2026-12-15

- code: `src/main/java/com/mathquestion/ui/MainView.java`（各 showXxxPage 与事件处理）、`App.java`
- specs: `specs/features/desktop-ui/behaviors/*.gherkin`

### feat-answer-explanation @ 2026-12-26

- backlog：`sdlc/backlog/feat-answer-explanation/stories.md#US-01`
- specs：`sdlc/specs/features/desktop-ui/behaviors/choose-answer-explanation.gherkin#SC-58`
<!-- sources-manifest:end -->
