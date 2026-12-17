# 业务概念地图

## 关系概览

```
年级学期 (Grade, 18 个)
   │ 1:N
   ▼
题型 (QuestionType, 133 个)
   │ 1:N （每个题型一种生成算法）
   ▼
题目 (Question: expression + answer)
   │ 1:N （按页组织 List<List<Question>>）
   ▼
口算试卷 (Paper: 口算题.docx，A4 四列无边框表格)
```

## 核心业务流程

### 出卷一页口算题（主链路）
年级学期 → 题型 → 题目（按题型批量生成，每页题量可配）→ 口算试卷（导出 `口算题.docx`）→ 预览/打开

## 级联影响矩阵

> 遍历各概念"删除 / 移除 / 关闭"等转换对其他概念的影响（外键级联、异步事件、缓存失效）。来源：各 Feature entities.md 删除策略 + behaviors 级联步骤。

| 源转换 | 受影响概念 | 影响方式 | 依据 |
|--------|-----------|---------|------|
| 年级学期 枚举增删 | 题型 | 学期下的题型清单需同步调整（每学期 ≥ 3 题型）；主标题 `titleName` 随之变化 | [question-generation](../features/question-generation/) INV-002 |
| 题型 枚举增删 | 题目、口算试卷 | 需同步 `generateSingle` 分发分支（枚举与分发一一对应）；试卷副标题与界面按钮文案取题型名 | [question-generation](../features/question-generation/) INV-004 |
| 题目 文本格式变更（expression/answer） | 口算试卷、预览渲染 | 分数正则识别与 OMML/预览分数块渲染依赖文本格式；答案卷取 fullEquation | [paper-export](../features/paper-export/) INV-002 / [desktop-ui](../features/desktop-ui/) ALG-001 |

## 跨概念不变量

> 涉及多个概念的铁律，统一编号 CI-NNN。从各 concept.md 不变量章节中筛选"跨概念"条目汇总（单概念内不变量留在该 concept.md，不上提）。

| ID | 不变量 | 涉及概念 | 保证机制 | 依据 |
|----|--------|---------|---------|------|
| CI-001 | 题型的学期归属与「按学期查询题型」结果一致（题型只属于其 grade 对应学期） | 年级学期 · 题型 | `QuestionType.getByGrade` 过滤 + 枚举构造绑定 | [question-generation](../features/question-generation/) INV-002 |
| CI-002 | 题面与答案以规范 Unicode 数学符号表达，不含 `^`（贯穿生成、试卷排版与预览） | 题目 · 口算试卷 | `toSuperscript` 滤除 `^` + 单测 `testNoCaretInExponentsAndSuperscriptFormat` | [question-generation](../features/question-generation/) INV-001 |
| CI-003 | 试卷主标题取学期 titleName、副标题取题型 name（年级综合模式：主标题「{X}年级综合口算题」、副标题「全册综合」） | 年级学期 · 题型 · 口算试卷 | `DocxGenerator.generateQuestionDocxPages` 组装标题 | [paper-export](../features/paper-export/) INV-004 |
| CI-004 | 一、二年级口算题答案均为非负整数 | 年级学期 · 题目 | `QuestionGenerator` 生成范围约束 + 单测 `testOriginalGrade1And2TypesAnswerNonNegative` | [question-generation](../features/question-generation/) INV-003 |
| CI-005 | 含分数的算式在试卷（OMML 真分式）与预览（上下分数块）均以上下真分式呈现 | 题目 · 口算试卷 | `buildCellMathXml`（OMML）+ `buildMathPreviewNode`（JavaFX 分数块） | [paper-export](../features/paper-export/) INV-002 / [desktop-ui](../features/desktop-ui/) INV-004 |

> 一致性检查：未发现冲突。检查范围：concepts/*.md 全部不变量与各 Feature _index.md 不变量、behaviors 边界 Scenario 交叉比对。

## 概念索引

| 概念 | 一句话定义 |
|------|-----------|
| [年级学期（Grade）](grade-term.md) | 苏教版 1-9 年级上下册共 18 个学期及四学段分组 |
| [题型（QuestionType）](question-type.md) | 按学期归类的 133 种口算/速算题型业务字典 |
| [题目（Question）](question.md) | 算式 + 答案组成的不可变值对象 |
| [口算试卷（Paper）](paper.md) | `口算题.docx` 试卷文档（标题/学生信息栏/四列题目表格） |
