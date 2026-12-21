---
delivery: "D-004-fix-grade-mixed-mode"
created_at: "2026-12-17"
phases_appended: [define, design, implement, verify]
dimensions:
  verify_safety_net: 已填
  spec_gap_test_value: 已填
  flow_blockage: 已填
  experience: 已填
---

# 正向防护网复盘：D-004-fix-grade-mixed-mode

## 维度① 执行 verify 遇到的问题（正向防护网）

**[verify] 正向防护网表现**

**起作用的**：
- 对账脚本（`aggregate-test-report.js`）要求每条 TC 编号在 junit 里有一个对应用例名。首次对账把 42 条全判成「未执行」，逼着补齐了每条 TC 的单编号入口和 11 个缺口用例，使验收证据可逐条对账。该拦是真拦：测试方法名里没带 TC 编号的用例不算证据。
- Verify 阶段补的幂等用例 `TC-UI-IDEMPOTENT-001` 暴露了「关闭综合或返回时没保存题量页数」这个缺陷，Implement 阶段 19 条用例全绿时没发现。需如实说明：这次失败没有归档日志（归档日志里最早的一次是 33 条全绿），失败结论来自当时会话，独立审查时被指出无日志支撑。

**该拦未拦的**：
- Implement 阶段的 `rememberCountAndPages` 缺口：G2 规格和 Human 决定 GAP-001 都写了「保留上次填的值」，G3 任务拆分里没有任何一个任务承接这条，所以 Implement 自检 14/14 场景覆盖也没发现。根因是任务只按 SC 编号找承接，没有按规格里的每句行为逐句找。
- `generate-test-plan.js --help` 被当成帮助执行，脚本不识别该参数而直接落盘了 `test-plan.md`，早于 Human 确认 test-plan 预览。没有任何守卫拦它，已在验收报告「披露」里如实写明。

**误拦的**：无。

**其他**：误无参调用 EnterWorktree 建了一个临时 worktree，已清理，不影响交付。

## 维度② specs 缺失的内容 + test-cases 是否提高 implement 质量

**spec 缺口**（每项可追溯到具体 Feature）：

**[已修复] 综合出题与答案导出两批行为场景缺 SC 编号、behaviors/_index 缺行 → Feature question-generation / paper-export**
- 现象：`[define]` 读 `question-generation/behaviors/grade-mixed-quiz.gherkin` 与 `paper-export/behaviors/answer-export.gherkin`，两文件 Scenario 无 `SC-NN` 编号；两文件均未登记进各自 `behaviors/_index.md` 索引表（Rule 索引与"总计"数字均未含它们）。
- 现状：本交付已补齐编号（grade-mixed-quiz → SC-63/64；answer-export → SC-23..28）并同步两处 `behaviors/_index.md` 与 feature `_index.md` 的 Spec 地图/覆盖表。
- 期望：新增 behaviors 时必须同步编号 + `_index.md` 索引行 + 计数。
- 根因：前两批交付（D-002/D-003）Define 阶段漏了索引同步（既有 133 题型 gherkin 均由 adopt 生成并已编号，新交付的 gherkin 未按同一规范）。
- 插件优化建议：无

**[确认是真问题] paper-export 不变量 INV-001 与答案导出功能矛盾 → Feature paper-export**
- 现象：`[define]` 发现 `paper-export/_index.md` INV-001 写「导出唯一产物为 口算题.docx，不生成 .doc / .htm / 答案文件」，但答案导出功能（SC-23/27）明确可生成答案 docx，两者矛盾。
- 现状：本交付已把 INV-001 改写为「默认仅生成试卷文档；勾选同时导出答案时另生成配套答案文档；不生成 .doc / .htm 废弃格式」。
- 期望：不变量与当前行为一致。
- 根因：答案导出交付未同步更新该不变量表。
- 插件优化建议：无

**[已修复] 预览弹窗标题在综合模式仍显示单题型名，需求与 G2 规格未覆盖 → Feature desktop-ui**
- 现象：`[design]` 读 `MainView.java:622` 发现预览弹窗标题取单题型名，综合模式下显示上册第一个题型，与本次要消除的误导同源；stories 与首次 G2 签收都没写到它。
- 现状：Human 在 Design 阶段确认纳入，G2 受控回退后补 SC-57、SC-55 断言、`pc-preview-dialog.md` 字段映射与 `contracts.md` 预览行，已重新签收。
- 期望：Define 阶段按「综合模式下所有显示年级/题型名的位置」枚举，而不是只看输入页与结果页标签。
- 根因：影响面只按 stories 里点名的页面枚举，没从源码枚举所有读取 `selectedType.getName()` 的位置。
- 插件优化建议：无

**[待确认] SC-53「恢复原有选择状态」措辞含糊 → Feature desktop-ui**
- 现象：`[design]` ADR-03 把它解读为「回首页重新选择」，SC-53 原文写「返回学期选择页」，SC-56 写「返回首页」，两处说法不一致。
- 现状：已作为 G3 题集的确认项，由 Human 裁定。
- 期望：规格里统一一种说法。
- 根因：Define 阶段两条场景分别撰写，未对齐用词。
- 插件优化建议：无

**[已确认不处理] question-generation 契约缺 generateGradeMixedBatch 条目，SC-63/64 无承载元素 → Feature question-generation**
- 现象：`[design]` 契约表没有综合出题方法，SC-63/64 在 covers 闭合检查里无承载。
- 现状：Human 选择不新增契约，SC-63 用 decisions.md 豁免，SC-64 在 Verify 人工抽查。
- 期望：后续若再改综合出题逻辑，先补契约再改。
- 根因：综合出题随前批交付落地时只写了行为、没补契约。
- 插件优化建议：无

**[已修复] 任务文档里的偏好设置时机在 TestFX 下行不通 → Feature desktop-ui**
- 现象：`[implement]` `tasks.md` 的 `ui-test-infra` 写「`@BeforeEach` 先改偏好设置，再构造 `MainView`」。实际 TestFX 的 `ApplicationExtension` 在 `@BeforeEach` 之前就已执行 `@Start`，按文档写会先构造界面、后改偏好，隔离失效。
- 现状：实现改为在 `@Start` 里、构造 `MainView` 之前改偏好；`tasks.md` 属交付产物已冻结，文字未改。
- 期望：设计阶段写测试底座步骤时，先确认测试框架的回调顺序。
- 根因：G3 临时工程只验证了「能启动、能点击、能断言」，没验证偏好设置的时序。
- 插件优化建议：无

**[待确认] 原型按钮写「✕ 关闭年级综合」，规格与任务写「关闭年级综合」 → Feature desktop-ui**
- 现象：`[implement]` `ui/pc-count-input.proposal.html` 的按钮文字带装饰符 ✕，而 G2 通过的行为规格、`pc-count-input.md`、任务验证都用「关闭年级综合」。
- 现状：实现取规格文字，未加 ✕；需 Human 在 G4 看实机截图时确认是否接受。
- 期望：原型与规格文字一致。
- 根因：原型是手画示意图，装饰符没有同步进规格。
- 插件优化建议：无

**[待确认] 界面自动化用例需要交互式桌面，G3 代价清单未写 → Feature desktop-ui**
- 现象：`[implement]` TestFX 用例靠真实鼠标点击，本机能跑；无桌面环境（服务器 CI）预期跑不了（未实测）。整套 `mvn test` 从十几秒变成 160 秒。
- 现状：已记入 `code-review-report.md` CR-001，交 G4 由 Human 裁定。
- 期望：选界面自动化时把「需要桌面」和「耗时」列进代价。
- 根因：G3 评估代价时只看了依赖和任务数。
- 插件优化建议：无

**test-cases 质量贡献**：

- `[implement]` 测试设计里的「`exportAnswer × gradeMixed` 共 4 种组合」被采纳，写成 `testMixedModeFileNames`，直接防住两个相邻布尔参数传反；本次实现没有出现传反，价值是预防性的。
- `[implement]` 界面用例 5 个红灯全部命中真实缺陷且原因与要修的问题一致：年级标签显示「7年级综合」、综合模式多出题型标签、缺「关闭年级综合」按钮、磁盘文件名仍是「七年级上册_…」、预览标题显示上册首个题型名。说明界面自动化能拦住这类名实不符的问题。
- `[implement]` 本次没有任何一个用例拦住实现期才产生的缺陷（先写红、后实现，实现一次变绿），存疑点：综合模式下「返 回」的返回目标、ESC 在文本框聚焦时是否被吞，用例只覆盖了先点预设按钮再按 ESC 的路径。

## 维度③ 正向流程是否阻塞

**[verify]** 有一次返工：首轮验证发现 1 个代码缺陷（关闭综合时没保存题量页数），Human 选「回 Implement 修代码」，修复后重跑全绿，共 1 轮回环。没有阻塞：测试环境是本机，没有等外部环境或凭据。

## 维度④ 经验沉淀（对话中需遗留在项目中的）

**[deliver] 验收报告里写完整的 TC 编号，不要写「001 / 005」式简写**：G5 前检查脚本只认完整编号，简写会被当成「没有记录」。本交付 G4 签完才发现，改报告导致 G4 指纹失效，只能走受控重入（账本记回退、补编号、重冻审核页、Human 把同样的 5 题又答了两次）。以后 verify 产报告时，用 `parseTcResults`（`hooks/lib/test-verification.js`）先自查一遍，再送 G4。

**[deliver] 回退账本的「作废重做产物」列要写可识别的路径或待办编号**：写成「验收报告；G4 检查指纹」这类文字，守卫认不出它和共享待办无关，会保守判成「把共享待办在该门的结算也作废了」，只能重新登记结算、再冻结一次审核页。账本只增不改，写错无法回头订正，所以落笔前先想清楚列的写法。

**[deliver] 追加签收块要紧跟上一个块，中间不能多空行**：多出的空行会被当成正文改动，算出的审核输入与冻结版本不一致，写 gate 通过时被拦。
