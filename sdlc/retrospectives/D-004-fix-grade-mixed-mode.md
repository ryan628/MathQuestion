---
delivery: "D-004-fix-grade-mixed-mode"
created_at: "2026-12-17"
phases_appended: [define, design]
dimensions:
  verify_safety_net: 待累积
  spec_gap_test_value: 已填
  flow_blockage: 待累积
  experience: 待累积
---

# 正向防护网复盘：D-004-fix-grade-mixed-mode

## 维度① 执行 verify 遇到的问题（正向防护网）

（待 verify 阶段累积）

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

**test-cases 质量贡献**：

- （待 implement 阶段累积）

## 维度③ 正向流程是否阻塞

（待后续阶段累积）

## 维度④ 经验沉淀（对话中需遗留在项目中的）

（待 deliver 收口累积）
