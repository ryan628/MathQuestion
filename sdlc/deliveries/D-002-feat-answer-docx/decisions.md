# Design Decisions: D-002-feat-answer-docx

## Summary
复用现有 `DocxGenerator.generateAnswerDocxPages` 渲染答案卷，在 `Exporter` 新增可选导出答案文档及按年级命名的文件名参数，并在 JavaFX 主界面增加「同时导出答案」复选框。

## 架构决策
- **ADR-001（导出命名与答案开关）**：
  - 在 `Exporter.exportPages` 路径下支持传入 `gradeName`（用于拼接 `{gradeName}_口算题.docx` 与 `{gradeName}_答案.docx`）及 `exportAnswer` 布尔开关。
  - 复用 `DocxGenerator.generateAnswerDocxPages` 生成答案 DOCX，保持深红色 `B22222` 答案文字与无学生信息栏规范。
  - 在 `desktop-ui` 主界面导出区域新增「同时导出答案」`CheckBox`，导出时传入当前所选年级名称与复选框状态。
