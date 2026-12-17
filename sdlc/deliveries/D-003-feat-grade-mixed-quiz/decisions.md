# Design Decisions: D-003-feat-grade-mixed-quiz

## Summary
在 `QuestionGenerator` 新增按年级（合并该年级上册与下册 `QuestionType` 列表）随机生成综合题目的方法，并在 JavaFX 主界面学期选择区新增「年级综合」`ToggleButton`/`CheckBox` 控制模式切换。

## 架构决策
- **ADR-001（年级综合题型池合并）**：
  - 在 `QuestionGenerator` 新增 `generateGradeMixedBatch(int gradeNumber, int count)`，收集该年级上、下册对应的全部 `QuestionType`，随机抽取并调用 `generateSingle` 生成题目。
  - 在 `desktop-ui` 学期选择区新增「年级综合」模式切换按钮；启用时禁用单题型选择并调用 `generateGradeMixedBatch`，关闭时恢复原有单学期单题型选择。
