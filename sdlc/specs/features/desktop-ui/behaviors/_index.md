# 桌面出卷界面（desktop-ui） — 行为规格索引

> JavaFX 桌面出卷流程：选学期 → 选题型 → 设题量页数与保存目录 → 生成结果 → 预览弹窗 → 打开文件

## Rule 索引

| 文件 | Rule | Scenario 数 | 守护机制 | 状态 |
|------|------|-------------|---------|------|
| [select-grade-term.gherkin](select-grade-term.gherkin) | 首页按学段选择年级学期 | 4 | 无 | stable |
| [select-question-type.gherkin](select-question-type.gherkin) | 题型选择页选择题型 | 4 | 无 | stable |
| [input-count-pages-and-dir.gherkin](input-count-pages-and-dir.gherkin) | 题量页数输入与保存目录选择 | 12 | 无 | stable |
| [generate-result-page.gherkin](generate-result-page.gherkin) | 生成并展示结果页 | 11 | 无 | stable |
| [preview-questions.gherkin](preview-questions.gherkin) | 预览题目与参考答案 | 8 | 无 | stable |
| [output-directory-preference.gherkin](output-directory-preference.gherkin) | 输出目录偏好记忆 | 5 | 无 | stable |
| [app-startup.gherkin](app-startup.gherkin) | 应用启动与窗口初始化 | 5 | 无 | stable |
| [grade-mixed-mode.gherkin](grade-mixed-mode.gherkin) | 年级综合模式界面 | 8 | 无 | stable |
| [choose-answer-explanation.gherkin](choose-answer-explanation.gherkin) | 选择答案是否带详解 | 10 | 无 | draft |

**总计**: 9 Rules, 67 Scenarios

字段说明：
- **守护机制**: 该 Rule 由哪个 hook/guard 实施（便于实现时定位，无则留空）
- **状态**: `draft` | `stable` | `deprecated`

## 信源清单

<!-- sources-manifest:begin -->
### adopt @ 2026-12-15

- code: `src/main/java/com/mathquestion/ui/MainView.java`, `App.java`, `Launcher.java`, `src/main/resources/css/style.css`

### feat-answer-explanation @ 2026-12-26

- backlog：`sdlc/backlog/feat-answer-explanation/stories.md#US-01`
<!-- sources-manifest:end -->
