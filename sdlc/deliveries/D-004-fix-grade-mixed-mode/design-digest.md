<!-- design-digest · 交付级设计摘要（正式审核页的方案概要输入）· define 首产时实例化，各阶段填 owner 段 -->
<!-- 就绪信号：填完本段内容后【删除对应 placeholder 注释】——write-guard 按 Gate 校验 owner 段 marker 已清且非空白 -->
<!-- 内容纪律：只派生自本交付既有产物（scope/coverage/decisions/tasks/validation-report/release-plan），不新增事实、不做新代码调查 -->
<!-- review-section 是稳定的显示标记，必须保留；只删除已填段的 placeholder。默认内容分工与引用写法见 ${PLUGIN_DIR}/templates/gate-review/inline-digest.md。 -->

# 设计摘要 · 年级综合模式命名与关闭开关（D-004-fix-grade-mixed-mode）

> 本文提供方案概要，正式审核将其与 Gate 正文、题集、依据冻结在同一页；正式决策以该固定版本为准。

- 类型：桌面端（JavaFX）修复；改界面标签、导出命名与文档标题，新增一个界面开关；无新表、无新接口、无架构变更
- 段落 owner：`[define]` → `[design]` → `[verify]` → `[deliver]`（各阶段填自己的段，填完删该段 placeholder 注释）

## 1. 需求摘要 `[define]`
<!-- review-section: requirements -->

教师或家长选「年级综合」出题时，导出的卷子文件名是「七年级上册_口算题.docx」，主标题是「七年级第一学期口算题」，副标题还是上册第一个题型名「有理数加法（含负数）」，但内容其实是上下册混合题。界面上的「您选择的是」也同样显示单学期值，进入综合模式后又没有关闭开关，只能退回重选。

改后：综合模式导出的文件名、主标题、副标题和界面标签都如实写成「七年级综合」，综合模式界面有「关闭年级综合」开关，关闭后回到单学期单题型选择。结果页打开的「实时预览题目」弹窗标题同样显示「七年级综合」，不再带上册第一个题型名（设计阶段经 Human 确认纳入）。单学期模式的命名和界面保持不变。

## 2. 已核实的现有情况 `[define]`
<!-- review-section: current-facts -->

| 核查对象 | 已确认的情况 | 依据 |
|---|---|---|
| 综合模式入口 | 点「年级综合」后把所选学期置为该年级上册、题型置为上册第一个题型，再进入参数输入页 | [MainView.java:204](../../../src/main/java/com/mathquestion/ui/MainView.java) |
| 界面标签 | 输入页和结果页的年级标签用 `getYear()` 拼成「7年级综合」（数字而非中文），题型标签仍显示单题型名 | [MainView.java:297-305](../../../src/main/java/com/mathquestion/ui/MainView.java) |
| 导出文件名与标题 | 文件名前缀和主/副标题都取所选学期与题型，没有综合模式分支 | [Exporter.java:79-83](../../../src/main/java/com/mathquestion/generator/Exporter.java)、[DocxGenerator.java:61-62](../../../src/main/java/com/mathquestion/generator/DocxGenerator.java) |
| 关闭开关 | 界面没有关闭综合模式的控件；「返 回」跳到上册题型选择页，且代码里没有清除综合模式标志 | [MainView.java:440-444](../../../src/main/java/com/mathquestion/ui/MainView.java) |
| 预览弹窗标题 | 弹窗标题取所选题型名，综合模式下会显示上册第一个题型名 | [MainView.java:622](../../../src/main/java/com/mathquestion/ui/MainView.java) |
| 中文年级名 | `Grade` 没有现成的「七年级」访问器，取值来源留 Design 决定 | [scope.md 约束](scope.md) |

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

- 混合抽题逻辑本身（已验证正确，不改）
- 单学期模式的命名、界面与出题行为（回归不变）
- 综合题池空池防御（低概率防御项，不在本交付范围）

## 7. 验证结论 `[verify]`
<!-- review-section: verification -->

<!-- placeholder:verify — 对照约定写实际结果、实测环境与证据链接、失败项及未验证范围会影响什么，派生自 validation-report；历史结果不算本轮执行 -->

## 8. 发布要点 `[deliver]`
<!-- review-section: release -->

<!-- placeholder:deliver — 发布什么、谁受影响、先满足哪些条件、失败后怎样恢复及恢复的代价，派生自 release-plan；未满足条件保持可见 -->

---

> 内容派生自本交付既有产物，不新增事实；按需展开的依据与概要使用同一审核版本。
