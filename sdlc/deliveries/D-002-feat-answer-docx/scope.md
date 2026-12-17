# Scope: D-002-feat-answer-docx（新增答案.docx）

## Summary
在桌面界面增加「同时导出答案」复选框，支持导出试卷时一并生成答案 Word 文档，并将试卷与答案文件名改为包含当前选择的年级（如 `{年级}_口算题.docx` 与 `{年级}_答案.docx`）。

## 涉及 Feature
- `paper-export`：放宽 `INV-001`（支持按年级命名与可选导出答案文档），复用 `DocxGenerator.generateAnswerDocxPages`（`INV-003`）。
- `desktop-ui`：在主界面增加「同时导出答案」复选框，并将当前选择的年级传入导出文件名。

## 排除范围
- 不修改题目生成逻辑（`question-generation`）。
- 不新增独立预览答案弹窗。
