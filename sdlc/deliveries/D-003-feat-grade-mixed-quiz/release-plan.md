# Release Plan: D-003-feat-grade-mixed-quiz

## 变更摘要
- `QuestionGenerator.java`：新增 `generateGradeMixedBatch(int gradeNumber, int count)`，合并对应年级上下册全部题型池随机抽题。
- `MainView.java`：学期选择区新增「年级综合」切换按钮与模式联动。
- 单元测试：`QuestionGeneratorTest` + 全量 `mvn test` 9/9 通过。

## 风险与回滚
- 风险：与 `D-002-feat-answer-docx` 同时修改了 `MainView.java`，合入 `main` 时需合并处理。
- 回滚：`git revert -m 1 <merge-commit>` 即可回退本次合入。
