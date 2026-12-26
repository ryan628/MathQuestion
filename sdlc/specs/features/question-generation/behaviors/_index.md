# 口算题生成（question-generation） — 行为规格索引

> 按苏教版 1-9 年级的学期与 133 种题型随机生成口算/代数速算题目（算式 + 答案）

## Rule 索引

| 文件 | Rule | Scenario 数 | 守护机制 | 状态 |
|------|------|-------------|---------|------|
| [grade-term-catalog.gherkin](grade-term-catalog.gherkin) | 学期与题型字典 | 7 | 无（单测 QuestionGeneratorTest / AllFeaturesVerificationTest） | stable |
| [generate-question-by-type.gherkin](generate-question-by-type.gherkin) | 按题型生成题目 | 9 | 无（单测 QuestionGeneratorTest / AllFeaturesVerificationTest） | stable |
| [question-type-random-variants.gherkin](question-type-random-variants.gherkin) | 混合题型随机变式 | 8 | 无 | stable |
| [grade1-random-variants.gherkin](grade1-random-variants.gherkin) | 一年级口算随机变式 | 7 | 无 | stable |
| [grade2-random-variants.gherkin](grade2-random-variants.gherkin) | 二年级乘除与整百加减随机变式 | 8 | 无 | stable |
| [grade3-6-random-variants.gherkin](grade3-6-random-variants.gherkin) | 小学中高段分数小数运算随机变式 | 10 | 无 | stable |
| [junior-high-random-variants.gherkin](junior-high-random-variants.gherkin) | 初中代数运算随机变式 | 8 | 无 | stable |
| [superscript-symbols.gherkin](superscript-symbols.gherkin) | 数学上标符号规范 | 5 | 无（单测 testNoCaretInExponentsAndSuperscriptFormat） | stable |
| [grade-mixed-quiz.gherkin](grade-mixed-quiz.gherkin) | 年级综合出题 | 2 | 无（单测 QuestionGeneratorTest） | stable |
| [explain-answers-grade5-6.gherkin](explain-answers-grade5-6.gherkin) | 五六年级题目的详解 | 6 | 无 | draft |
| [explain-answers-grade7-9.gherkin](explain-answers-grade7-9.gherkin) | 七到九年级题目的详解 | 10 | 无 | draft |
| [simplest-form-answers.gherkin](simplest-form-answers.gherkin) | 答案化到最简 | 8 | 无 | draft |

**总计**: 12 Rules, 88 Scenarios

字段说明：
- **守护机制**: 该 Rule 由哪个 hook/guard 实施（便于实现时定位，无则留空）
- **状态**: `draft` | `stable` | `deprecated`

---

## 拆分原则速查

**每个 .gherkin 文件 = 一个 Rule = 一个用户任务**（行为拆分规范见 SDLC 框架 knowledge/behavior-splitting-principles.md）。

Rule 粒度指引：
- 单个 Rule 的 Scenario 数：3-10（< 3 考虑合并，> 10 考虑再拆）
- 单个 .gherkin 文件行数：50-150（> 200 行强烈建议拆分）
- 单个 Feature 的 Rule 文件数：3-8

## 信源清单

<!-- sources-manifest:begin -->
### adopt @ 2026-12-15

- code: `src/main/java/com/mathquestion/model/Grade.java`, `model/QuestionType.java`, `model/Question.java`, `generator/QuestionGenerator.java`
- code tests: `src/test/java/com/mathquestion/generator/QuestionGeneratorTest.java`, `AllFeaturesVerificationTest.java`

### feat-answer-explanation @ 2026-12-26

- backlog：`sdlc/backlog/feat-answer-explanation/stories.md#US-03`（US-03 ~ US-05）
- code：`src/main/java/com/mathquestion/generator/QuestionGenerator.java:1019`（只用于核对例题在现有数字范围内）
<!-- sources-manifest:end -->
