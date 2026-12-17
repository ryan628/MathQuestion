# Release Plan: D-002-feat-answer-docx

## 变更摘要
- `Exporter.java`：支持按年级命名（`{年级}_口算题.docx`、`{年级}_答案.docx`）及 `exportAnswer` 开关。
- `MainView.java`：参数设置页新增「同时导出答案」复选框，结果页展示实际文件名与答案文件打开入口。
- 单元测试：`ExporterTest` + 全量 `mvn test` 10/10 通过。

## 风险与回滚
- 风险：与 `D-003-feat-grade-mixed-quiz` 同时修改了 `MainView.java`，合入 `main` 时需合并处理。
- 回滚：`git revert -m 1 <merge-commit>` 即可回退本次合入。
