# D-005-feat-answer-explanation：覆盖范围（Impact Surfaces / Coverage）

> **目的**：枚举「答案写法、题号、详解、详解勾选」涉及的全部位置，逐条核对现状并给出处置。

## 核验方法（fact-boundary）

- **枚举方式**：读源码枚举，不用搜索规格代替。
- **as-is 列**：代码事实，标文件和行号；文件都在 `src/main/java/com/mathquestion/` 下。
- **源码版本**：本仓库提交 `dad6c236b9c44b48fedc58150c2dae12844b6626`（交付分支的分叉点，之后源码没有改动）。
- **目标行为列**：来自本次 behaviors，不从现状抄。

## 覆盖统计

- 进程内 surface：候选 25 个，全部真实；纳入 21 / 零改 4 / 推迟 0；另剔除虚构 2 个
- 前端：候选页面 5 个（分母 = `MainView` 的 4 个 `showXxxPage` 视图 + 1 个预览弹窗）→ 零改 4 / 需改 1；核验 ✅实测 5 / ⏳未实测 0 / ➖N/A 0
- 涉及架构层：出题、导出、界面；涉及 Feature：question-generation、paper-export、desktop-ui；仓库 1 个

## 后端 surface 核验

本项目没有后端服务，下表是进程内的出题和导出位置。

| surface（端点） | 层 | 信源 Feature | 当前行为（grounding file:line） | 目标行为 | 机制 | 处置 |
|---|---|---|---|---|---|---|
| 同分母分数加法答案 | 出题 | question-generation | 和小于分母时直接写 `和/分母`，不约分（`generator/QuestionGenerator.java:826`） | 约成最简，SC-82 | 待 Design | 纳入 |
| 同分母分数减法答案 | 出题 | question-generation | 直接写 `差/分母`，差为 0 或等于分母也不化简（`generator/QuestionGenerator.java:835`、`generator/QuestionGenerator.java:840`） | 约成最简或整数，SC-82 | 待 Design | 纳入 |
| 一位小数加法答案 | 出题 | question-generation | 整数结果带 `.0`（`generator/QuestionGenerator.java:871`） | 去掉末尾的 0，SC-85 | 待 Design | 纳入 |
| 一位小数减法答案 | 出题 | question-generation | 同上（`generator/QuestionGenerator.java:880`） | 去掉末尾的 0，SC-85 | 待 Design | 纳入 |
| 两位小数加法答案 | 出题 | question-generation | 同上（`generator/QuestionGenerator.java:1034`） | 去掉末尾的 0，SC-85 | 待 Design | 纳入 |
| 两位小数减法答案 | 出题 | question-generation | 同上（`generator/QuestionGenerator.java:1043`） | 去掉末尾的 0，SC-85 | 待 Design | 纳入 |
| 小数点移动答案 | 出题 | question-generation | 乘 10 或 100 得到整数时带 `.0`（`generator/QuestionGenerator.java:1068`）；除法分支不会得到整数，没有这个问题 | 去掉末尾的 0，SC-85 | 待 Design | 纳入 |
| 分数加减混合答案 | 出题 | question-generation | 5 种模式里有 2 种不约分（`generator/QuestionGenerator.java:1146`、`generator/QuestionGenerator.java:1162`） | 约成最简或整数，SC-82 | 待 Design | 纳入 |
| 求倒数答案 | 出题 | question-generation | 直接交换分子分母（`generator/QuestionGenerator.java:1214`） | 约成最简或整数，SC-82 | 待 Design | 纳入 |
| 分数除以整数答案 | 出题 | question-generation | 约分后分母为 1 时仍写成 `n/1`（`generator/QuestionGenerator.java:1227`） | 写整数，SC-82 | 待 Design | 纳入 |
| 化简比答案 | 出题 | question-generation | 直接写 `a:b`，两项还有公因数（`generator/QuestionGenerator.java:1257`） | 最简整数比，SC-81 | 待 Design | 纳入 |
| 百分数化小数答案 | 出题 | question-generation | 固定两位小数（`generator/QuestionGenerator.java:1276`） | 去掉末尾的 0，SC-85 | 待 Design | 纳入 |
| 合并同类项答案 | 出题 | question-generation | 系数 1、-1 不省略（`generator/QuestionGenerator.java:1363`） | 写成 `a`、`-a`，SC-83 | 待 Design | 纳入 |
| 二次根式乘法答案 | 出题 | question-generation | 直接写 `√积`（`generator/QuestionGenerator.java:1522`） | 最简二次根式或整数，SC-84 | 待 Design | 纳入 |
| 五到九年级各题型生成方法 | 出题 | question-generation | 只产出算式和答案，没有依据和步骤（`generator/QuestionGenerator.java:1019`~`1656`） | 每题有依据和步骤，出题功能的 SC-65 ~ SC-80 | 待 Design | 纳入 |
| 综合练习与年级综合抽题 | 出题 | question-generation | 转调单项生成方法（`generator/QuestionGenerator.java:47`、`generator/QuestionGenerator.java:1075`） | 自动得到修正后的答案和详解，SC-86 | 转调不变 | 零改 |
| 题目值对象 | 出题 | question-generation | 只有算式和答案（`model/Question.java:19`、`model/Question.java:26`） | 能提供详解内容，SC-66、SC-72 | 待 Design | 纳入 |
| 导出入口与便捷重载 | 导出 | paper-export | 按勾选生成试卷和答案（`generator/Exporter.java:40`、`generator/Exporter.java:80`） | 能区分要不要详解，SC-29、SC-33 | 待 Design | 纳入 |
| 导出文件名 | 导出 | paper-export | `{前缀}_口算题.docx`、`{前缀}_答案.docx`（`generator/Exporter.java:88`） | 文件名不变，SC-29 | 不改 | 零改 |
| 试卷文档生成 | 导出 | paper-export | 单元格只写算式（`generator/DocxGenerator.java:63`、`generator/DocxGenerator.java:275`） | 要详解时带题号，SC-30 | 待 Design | 纳入 |
| 答案文档生成 | 导出 | paper-export | 只有答案表（`generator/DocxGenerator.java:90`） | 答案表后接详解，SC-29、SC-31、SC-37 | 待 Design | 纳入 |
| 表格字号与行高 | 导出 | paper-export | 80 题起用紧凑排版（`generator/DocxGenerator.java:170`、`generator/DocxGenerator.java:178`） | 带题号仍 4 列、不折行、不裁切，SC-35、SC-36 | 待 Design | 纳入 |
| 单元格数学内容渲染 | 导出 | paper-export | 分数转上下分式，上标是现成字符（`generator/DocxGenerator.java:324`） | 详解沿用同样的数学写法，SC-32；深红色只用于完整等式，详解的依据和步骤为黑色，SC-20、SC-21、SC-37 | 待 Design | 纳入 |
| 标题、副标题、学生信息栏 | 导出 | paper-export | 按学期或综合命名（`generator/DocxGenerator.java:180`、`generator/DocxGenerator.java:217`） | 不变 | 不改 | 零改 |
| 导出结果记录 | 导出 | paper-export | 试卷、答案、页数、题数（`generator/Exporter.java:30`） | 仍是一个答案文件，不变 | 不改 | 零改 |

## 虚构剔除（❌ 不写入任何实施清单）

| 候选 surface（来源） | 核验 | 处置 |
|---|---|---|
| 单独的详解文档导出（影响分析联想） | ❌ 代码没有，stories 明确不做 | 剔除；对应「答案文档生成」 |
| 勾选状态写入用户偏好（影响分析联想） | ❌ 代码只保存输出目录 | 剔除；勾选只在软件运行期间记住 |

## 前端展示面（组件/页面级 — FE 视角）

| 组件/页面 | 平台/仓 | 组件文件（grounding file:line） | 渲染绑定（字段/位置） | 数据来源（端点 → 响应字段） | 交互态 | 处置 | 核验 |
|---|---|---|---|---|---|---|---|
| 首页 | JavaFX 桌面 | `ui/MainView.java:204` | 年级卡片 | 学期字典 | 选择 | 零改 | ✅实测 |
| 题型选择页 | JavaFX 桌面 | `ui/MainView.java` 的 `showTypeSelectionPage` | 题型按钮 | 题型字典 | 选择 | 零改 | ✅实测 |
| 参数输入页 | JavaFX 桌面 | `ui/MainView.java:405`、`ui/MainView.java:525` | 「同时导出答案」勾选框，默认不勾，软件不关就保留 | 界面状态 `exportAnswer` | 编辑 | 需改:新增「详解」勾选和「五年级起支持」说明 | ✅实测 |
| 生成结果页 | JavaFX 桌面 | `ui/MainView.java:535` | 文件名、题数 | 导出结果 | 展示 | 零改 | ✅实测 |
| 预览弹窗 | JavaFX 桌面 | `ui/MainView.java:754` | 算式或完整等式 | 题目的算式和答案 | 展示 | 零改（答案写法随出题修正；不显示题号和详解，桌面界面的 SC-67） | ✅实测 |

**实测方式**：2026-12-26 在本机真实窗口运行现有界面用例 `MainViewMixedModeUiTest`，25 个用例全部通过。它只证明改动前的现状，不能当作本次改动的验收证据。

## 归属结论

- **纳入本交付**：14 种单项题型的答案写法（出题功能 SC-81 ~ SC-88）、详解内容（出题功能 SC-65 ~ SC-80）、题号与详解段（导出功能 SC-29 ~ SC-37，并限定原有 SC-20、SC-21 的着色范围）、「详解」勾选（桌面界面 SC-58 ~ SC-67）。场景编号在各功能内独立
- **推迟**：无
- **剔除**：单独的详解文档、勾选状态写入偏好

## 信源清单

<!-- sources-manifest:begin -->
### D-005-feat-answer-explanation @ 2026-12-26

- code：`src/main/java/com/mathquestion/generator/QuestionGenerator.java:826`（答案写法各处，行号见上表）
- code：`src/main/java/com/mathquestion/generator/Exporter.java:80`
- code：`src/main/java/com/mathquestion/generator/DocxGenerator.java:275`
- code：`src/main/java/com/mathquestion/model/Question.java:26`
- code：`src/main/java/com/mathquestion/ui/MainView.java:405`
- specs：`sdlc/backlog/feat-answer-explanation/stories.md#US-05`

实证：2026-12-26 运行 `mvn -q -o test -Dtest=MainViewMixedModeUiTest`，25 通过 0 失败
<!-- sources-manifest:end -->
