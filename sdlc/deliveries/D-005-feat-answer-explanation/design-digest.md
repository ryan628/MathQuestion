<!-- design-digest · 交付级设计摘要（正式审核页的方案概要输入）· define 首产时实例化，各阶段填 owner 段 -->
<!-- 就绪信号：填完本段内容后【删除对应 placeholder 注释】——write-guard 按 Gate 校验 owner 段 marker 已清且非空白 -->
<!-- 内容纪律：只派生自本交付既有产物（scope/coverage/decisions/tasks/validation-report/release-plan），不新增事实、不做新代码调查 -->
<!-- review-section 是稳定的显示标记，必须保留；只删除已填段的 placeholder。默认内容分工与引用写法见 ${PLUGIN_DIR}/templates/gate-review/inline-digest.md。 -->

# 设计摘要 · 答案详解

> 本文提供方案概要，正式审核将其与 Gate 正文、题集、依据冻结在同一页；正式决策以该固定版本为准。

- 类型：桌面软件功能，涉及出题、导出和参数输入页；没有数据表，也没有网络接口
- 段落 owner：`[define]` → `[design]` → `[verify]` → `[deliver]`（各阶段填自己的段，填完删该段 placeholder 注释）

## 1. 需求摘要 `[define]`
<!-- review-section: requirements -->

- **现在的问题**：答案文档只有结果。家长和老师批改五到九年级的题时，看不出用了哪条公式、怎么一步步算出来。
- **改后**：五到九年级勾选「同时导出答案」和「详解」后，答案表后面另起一页，按题号写出每题的依据和步骤；试卷、答案表、详解的题号一致，每页都从 1 开始，出多页时靠页码区分；题目以数字开头时题号后空一格。
- **顺带修正**：部分答案没有化到最简，例如 `2/4`、`889.0`、`1a`、`√4`。改后所有年级都写成最简形式，不勾详解也生效。
- **不勾详解时**：除答案写法修正外，文档和现在一样。
- **怎么算能打开**：每页 200 题、50 页的文档能在 WPS 中打开；微软 Word 不在本次验收范围，交付时写明没有验证。

<!-- 锚点纪律：行内代码里的文件路径按仓内存在性校验；引用待建文件 / 运行期产物时紧随标注（待建）/（运行期）/（新增），如 `x/new.test.js`（待建） -->
## 2. 已核实的现有情况 `[define]`
<!-- review-section: current-facts -->

影响面逐项核对见 [coverage.md](coverage.md)。

| 核查对象 | 已确认的情况 | 依据 |
|---|---|---|
| 题目数据 | 只有算式和答案，没有依据和步骤 | [题目值对象](../../../src/main/java/com/mathquestion/model/Question.java) |
| 答案写法 | 14 种单项题型会写出没化到最简的答案 | [出题代码](../../../src/main/java/com/mathquestion/generator/QuestionGenerator.java)，行号见 [coverage.md](coverage.md) |
| 试卷和答案表 | 每行 4 题、不折行，没有题号；每页 80 题起改用更小的字号 | [文档生成代码](../../../src/main/java/com/mathquestion/generator/DocxGenerator.java) |
| 答案勾选 | 「同时导出答案」默认不勾，软件不关就记住 | [界面代码](../../../src/main/java/com/mathquestion/ui/MainView.java) |
| 预览弹窗 | 直接显示算式加答案，答案修正后会一起变 | [界面代码](../../../src/main/java/com/mathquestion/ui/MainView.java) |

## 3. 核心改法 `[design]`
<!-- review-section: approach -->

<!-- placeholder:design — 按用户操作或执行步骤讲做法、理由、谁得到收益和谁承担代价、依赖是否可用及怎样验证，派生自 decisions.md + tasks.md。必要的 SQL/API/字段名说明与本次选择的关系；具体待选项只在 Gate 题集中维护 -->

## 4. 修改位置与任务 `[design]`
<!-- review-section: implementation -->

<!-- placeholder:design — 仅在详情阅读。填写涉及部分 / 文件 / 修改内容 / 对应任务；派生自 tasks.md。文件和任务用具名链接，默认核心改法须已说清步骤和影响，不让审核人靠表格拼出方案 -->

| 涉及部分 | 文件 | 修改内容 | 对应任务 |
|---|---|---|---|

## 5. 实施前需确认的事 `[design]`
<!-- review-section: open-items -->

<!-- placeholder:design — 还缺什么证据、可能影响什么、谁如何补齐；影响当前决定的项同时写入 Gate 正文的可见风险段，不藏在详情 -->

## 6. 本次不做 `[define 初版 → design 定稿]`
<!-- review-section: scope -->

- 一到四年级的详解
- 预览弹窗里显示题号或详解
- 单独的详解文档
- 改变出题方式或数字范围

## 7. 验证结论 `[verify]`
<!-- review-section: verification -->

<!-- placeholder:verify — 对照约定写实际结果、实测环境与证据链接、失败项及未验证范围会影响什么，派生自 validation-report；历史结果不算本轮执行 -->

## 8. 发布要点 `[deliver]`
<!-- review-section: release -->

<!-- placeholder:deliver — 发布什么、谁受影响、先满足哪些条件、失败后怎样恢复及恢复的代价，派生自 release-plan；未满足条件保持可见 -->

---

> 内容派生自本交付既有产物，不新增事实；按需展开的依据与概要使用同一审核版本。
