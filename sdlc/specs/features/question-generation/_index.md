---
schema_version: 1
name: "question-generation"
lifecycle: stable
spec_level: L3
artifacts:
  behavior_spec:
    path: behaviors/
    role: 行为契约（Gherkin GWT，覆盖基准）
  contracts:
    path: contracts.md
    role: 进程内接口契约（公开 API + 公共数据结构）
  algorithms:
    path: algorithms.md
    role: 算法与业务逻辑
  ui_views:
    path: ui/views/_index.md
    role: 页面规格索引（本 Feature 无独立前端页面 — 占位声明）
  conditional: []
---

# 口算题生成（question-generation）

## 概述

让用户能够按苏教版 1-9 年级的学期与 133 种题型随机生成口算/代数速算题目（算式 + 答案，五到九年级另有详解），以便为出卷提供题源。核心能力包括：18 学期 + 133 题型业务字典、按题型随机生成单题/批量题目、Unicode 数学上标符号转换。不包括：试卷 DOCX 排版与导出（见 paper-export）、JavaFX 桌面界面（见 desktop-ui）。

## Spec 地图

| 文件 | 摘要 |
|------|------|
| [behaviors/_index.md](behaviors/_index.md) | 12 Rules, 88 Scenarios（学期与题型字典 / 按题型生成 / 混合题型随机变式 / 一至九年级随机变式 / 上标符号规范 / 年级综合出题 / 五到九年级详解 / 答案化到最简） |
| [contracts.md](contracts.md) | 7 条进程内公开 API 契约 + 4 个公共数据结构（Question / 详解 / QuestionType / Grade） |
| [algorithms.md](algorithms.md) | 4 算法: 题型分发生成（ALG-001）、数学上标字符转换（ALG-002）、答案化到最简（ALG-003）、五到九年级详解（ALG-004） |
| [ui/views/_index.md](ui/views/_index.md) | 本 Feature 无独立前端页面（占位声明） |

## Spec Coverage（行为覆盖）

| Scenario（behaviors.gherkin） | 实现位置 |
|------------------------------|---------|
| BH-01 ~ BH-07 学期与题型字典（7） | `contracts.md#公共数据结构`（Grade / QuestionType）+ `model/Grade.java`、`model/QuestionType.java` |
| BH-08 ~ BH-16 按题型生成题目（9） | `contracts.md#数据传递契约` + `algorithms.md#ALG-001`、`ALG-002` + `generator/QuestionGenerator.java` |
| BH-17 ~ BH-24 混合题型随机变式（8） | `contracts.md#数据传递契约` + `algorithms.md#ALG-001` |
| BH-25 ~ BH-31 一年级口算随机变式（7） | `algorithms.md#ALG-001`（`generator/QuestionGenerator.java` 的 `gen10*`、`gen20*`、`gen100*`、`genG1T1Comprehensive`、`genG1T2Comprehensive`） |
| BH-32 ~ BH-39 二年级乘除与整百加减随机变式（8） | `algorithms.md#ALG-001`（`generator/QuestionGenerator.java` 的 `genTable*`、`gen*Mul*`、`gen*Div*`、`genHundreds*`、`genTens*`） |
| BH-40 ~ BH-49 小学中高段分数小数运算随机变式（10） | `algorithms.md#ALG-001`（`generator/QuestionGenerator.java` 的 `genG3T1_1` ~ `genG6T2_5`） |
| BH-50 ~ BH-54 初中代数运算随机变式（5） | `algorithms.md#ALG-001`（`generator/QuestionGenerator.java` 的 `genG7T1_1` ~ `genG9T2_4`） |
| SC-60 ~ SC-62 初中综合练习随机抽子题型（3） | `algorithms.md#ALG-001`（`generator/QuestionGenerator.java` 的 `genG7T1_6`、`genG7T2_7`、`genG8T1_6`、`genG8T2_6`、`genG9T1_4`、`genG9T2_4`） |
| BH-55 ~ BH-59 数学上标符号规范（5） | `algorithms.md#ALG-002` + `contracts.md#上标字符映射` |
| SC-63 ~ SC-64 年级综合出题（2） | `generator/QuestionGenerator.java`（generateGradeMixedBatch） |
| SC-65 ~ SC-80 五到九年级详解（16） | `contracts.md#详解` + `algorithms.md#ALG-004` + `generator/ExplanationBuilder.java`、`generator/QuestionGenerator.java` |
| SC-81 ~ SC-88 答案化到最简（8） | `contracts.md#答案写法约定` + `algorithms.md#ALG-003` + `generator/QuestionGenerator.java` |

## 不变量

| ID | 规则 | 来源 | 说明 |
|----|------|------|------|
| INV-001 | 题面与答案使用规范 Unicode 数学符号，不出现程序员字符 `^` | technical | `toSuperscript` 滤除 `^`；单测 `testNoCaretInExponentsAndSuperscriptFormat` 守护 |
| INV-002 | 题型字典共 133 个常量、名称互不重复，每学期 ≥ 3 种题型 | business | `QuestionType` 枚举；单测 `testEveryGradeHasQuestionTypes` 守护 |
| INV-003 | 一、二年级口算题答案均为非负整数 | business | 单测 `testOriginalGrade1And2TypesAnswerNonNegative` 守护 |
| INV-004 | 题型枚举与生成分发一一对应（133 个 switch 分支覆盖全部枚举值） | technical | `generateSingle` switch 表达式覆盖全部 133 常量（无 default 分支） |
| INV-005 | `Question` 不可变；`getFullEquation` = expression + answer 直接拼接 | technical | `Question.java` final 字段 |
| INV-006 | 所有题型的答案都化到最简，写法见 `contracts.md#答案写法约定` | business | SC-81 ~ SC-88 |
| INV-007 | 五到九年级每道题都有详解，且最后一步结果与答案写法相同 | business | SC-65 ~ SC-80 |

## 依赖的其他功能

无

## 边界声明

### owns（本功能拥有的资源）

| 类别 | 资源 | 业务概念 | 说明 |
|------|------|---------|------|
| 模型 | `Grade`（18 学期枚举） | 学期（年级 + 上下册 + 学段） | `com.mathquestion.model.Grade` |
| 模型 | `QuestionType`（133 题型枚举） | 题型（按学期分组） | `com.mathquestion.model.QuestionType` |
| 模型 | `Question`（算式 + 答案） | 题目 | `com.mathquestion.model.Question` |
| 模型 | 详解（依据 + 步骤，五到九年级） | 详解 | `Explanation`，由 `Question.getExplanation()` 取得，见 contracts.md「详解」 |
| API | `QuestionGenerator.generateBatch` / `generateSingle` / `toSuperscript` | 按题型出题 / 上标转换 | 进程内公开方法，契约见 contracts.md |

### uses（本功能依赖的资源）

无（本功能为底层能力，不依赖其他 Feature）

### 外部服务依赖

| 服务 | 用途 | 调用接口 | 失败策略 | 必需 |
|------|------|---------|---------|------|
| 无 | — | — | — | — |

## 信源清单

<!-- sources-manifest:begin -->
### adopt @ 2026-12-15

- code: `src/main/java/com/mathquestion/model/Grade.java`, `model/QuestionType.java`, `model/Question.java`, `generator/QuestionGenerator.java`
- code tests: `src/test/java/com/mathquestion/generator/QuestionGeneratorTest.java`, `AllFeaturesVerificationTest.java`

### feat-answer-explanation @ 2026-12-26

- backlog：`sdlc/backlog/feat-answer-explanation/stories.md#US-03`（US-03 ~ US-05）
<!-- sources-manifest:end -->
