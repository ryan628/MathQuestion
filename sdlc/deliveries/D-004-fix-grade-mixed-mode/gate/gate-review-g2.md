# G2 审查 — D-004-fix-grade-mixed-mode

> 说人话：选「年级综合」出题导出的卷子，文件名和标题却写成「七年级上册」加上册第一个题型名，名实不符；而且进了综合模式就退不出来。这次把规格改成如实标注「七年级综合」并加一个关闭开关，请确认这套行为规格可以当作后面设计和验收的依据。

## 本次改动

教师或家长选「七年级综合」出题时，会得到一份上下册混合题的卷子，但文件名是 `七年级上册_口算题.docx`、主标题是「七年级第一学期口算题」、副标题是「有理数加法（含负数）」。界面上「您选择的是」也显示「7年级综合」加一个无关的题型名，进入综合模式后也没有关闭的入口。改后规格要求：

- 综合模式导出的文件名为 `七年级综合_口算题.docx`，勾选答案时再多一份 `七年级综合_答案.docx`；主标题「七年级综合口算题」，副标题「全册综合」（多页时追加「第 X 页 / 共 N 页」）。对应场景 SC-25 ~ SC-27
- 综合模式的输入页和结果页只显示「七年级综合」，不再显示题型名。对应 SC-51、SC-52
- 综合模式界面提供「关闭年级综合」开关，关闭后回到学期选择，再选学期和题型就按单学期单题型出题。对应 SC-53、SC-54
- 单学期模式的文件名、标题和界面标签保持不变，作为回归约束。对应 SC-28、SC-55

影响 3 个功能：出题（question-generation）、导出（paper-export）、桌面界面（desktop-ui）。规格改动涉及 3 个行为文件、3 个页面规格、导出契约、业务主线文档和交付范围说明，另有界面原型；本阶段不改产品代码。

## 尚未确认的问题

- **界面原型形态（你已决定：接受手画示意图，保留警告）**：本项目是 JavaFX 桌面应用，框架自带的原型工具要求填写 Vue 页面文件和 T 码等 Web 专属字段，这些无法如实填写，校验钩子因此留有 1 条「原型元信息缺失」警告。手画示意图：改前 `pc-count-input.prototype.html`，改后 `ui/pc-count-input.proposal.html`（5 处改动红框）。
- **「返 回」按钮的行为（你已决定：返回首页并关闭综合模式）**：现状下综合模式点「返 回」或按 ESC，会跳到上册的题型选择页，且综合模式标志没有清除。已补行为场景 SC-56，页面规格与示意图同步；「关闭年级综合」开关位置定为标签正下方。
- **自审结论（已重跑）**：6 个规格对象（3 个行为文件、3 个页面规格）各由独立复核员审过，最多 3 轮；没有阻断项，剩余都是建议级。复核中发现并已改正的实质问题：页面规格和导出契约还停留在单学期命名、综合模式的返回/关闭状态没在三个页面里落地、SC-64 的结果不可观察、契约常量表被我自己插入的说明拆断。节点收口复核（跨文件一致性）最终无阻断。
- **仍留着的建议级问题（不挡放行，请知悉）**：
  - SC-50（首页「年级综合」入口）、SC-56（返回/ESC 退出综合）在 stories 的验收标准里没有逐条写，是你在对话里确认后补进规格的；追溯链靠 `scope.md` 里的「Human 决定」说明闭合。
  - 综合模式勾选「同时导出答案」后，结果页只有「在 Word 中打开试卷」，没有入口打开答案文档——这是原有页面的缺口，本次没扩范围，留给 Design 询问。
  - SC-53 与 SC-64 的触发和结果有重复（一个在界面层、一个在出题层），「原有选择状态」恢复成空选择还是进入前的选择，规格没写死，Design 阶段定。
  - 副标题「全册综合」是本次提出的文案，stories 没指定，G2 通过即视为你认可。
- **中文年级名从哪来**：行为要求显示「七年级综合」，现有代码只能拼出「7年级综合」，取值来源留到 Design 决定，不影响本次 G2。
- **信源抽查**：机械校验已通过；语义抽查（抽 3 条断言比对原文）结果见下方「依据」之后的信源抽查说明，最终以 `sources-audit.md` 为准。

## 影响决定的问题

完整问题、选项、推荐与理由见题集 `gate/questions-g2.json`（终端与正式审核页读取同一份）。

## 依据

- 交付范围：[scope.md — 包含（In Scope）](../scope.md)
- 需求与验收标准：[stories.md — US-01 / US-02 / US-03](../../../backlog/fix-grade-mixed-mode/stories.md)
- 综合模式界面行为：[desktop-ui/behaviors/grade-mixed-mode.gherkin — SC-50 ~ SC-55](../../../specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin)
- 综合模式导出命名：[paper-export/behaviors/answer-export.gherkin — SC-25 ~ SC-28](../../../specs/features/paper-export/behaviors/answer-export.gherkin)
- 综合出题与关闭：[question-generation/behaviors/grade-mixed-quiz.gherkin — SC-63 / SC-64](../../../specs/features/question-generation/behaviors/grade-mixed-quiz.gherkin)
- 页面规格：[pc-count-input.md](../../../specs/features/desktop-ui/ui/views/pc-count-input.md)、[pc-result.md](../../../specs/features/desktop-ui/ui/views/pc-result.md)
- 界面示意：[改前](../../../specs/features/desktop-ui/ui/views/pc-count-input.prototype.html)、[改后](../ui/pc-count-input.proposal.html)

<!-- changes:auto -->
