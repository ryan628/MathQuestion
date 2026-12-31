---
delivery: D-005-feat-answer-explanation
feature: question-generation, paper-export, desktop-ui
env: local
stage: 1
loop_count: 0
loop_history: []
flaky: []
---

# 答案增加详解（D-005）：验收报告

## Summary

**验收结果**：通过。163 条用例编号全部有通过记录，对应 188 条自动测试，本轮没有失败
**执行环境**：local（本机。项目是桌面软件，没有近真实的测试环境；框架把本机这一阶段叫 DF）
**回环轮次**：0
**切片范围**：全量，含补充用例（Extension TC）
**通过率**：163/163，数字以 `test-report.md` 为准
**Flaky quarantine**：0 个
**回归**：三个功能的原有测试全部通过
**没有验证的**：微软 Word；详解好不好懂；非 Windows 系统；一部分原有功能没有对应到测试（见「没有带编号用例的场景」）

---

## 执行台账

| 范围 | 测试线 / 判定 | 门禁? | 执行 | 结果 | 富报告(HTML) | 报告地址 | 备注 / N-A原因 / 放行依据 |
|------|-------------|------|------|------|------|---------|------------------------|
| 基线 | 自动测试（开发阶段） | ✅前置 | ✅ 已执行（Implement） | ✅ 188/188 | — | `_index.md` 的 `implementation.unit_tests` | 验证阶段全部重跑，没有沿用这个结果 |
| 阶段1·DF（本机） | API 线（JUnit：出题、导出、数据模型） | ✅ | ✅ 已执行 | ✅ 103/103 | — | `attachments/test-reports/` 中 generator、model 开头的报告 | 项目没有网络接口，由 JUnit 承担；含 WPS 实测 |
| 阶段1·DF（本机） | UI 线（TestFX，真实鼠标） | ✅ | ✅ 已执行 | ✅ 60/60 | — | `attachments/test-reports/` 中 ui 开头的报告 | 须在连接中的桌面上运行 |
| 阶段1·DF（本机） | 跨 Feature 回归 | ✅ | ✅ 已执行 | ✅ 188/188 | — | 同上 | 项目只有一套测试，回归就是全部重跑 |
| **阶段1·DF** | **是否放行** | — | — | ✅ 放行 | — | — | API、UI 两条线都是 100% |
| 阶段2·TF | API / UI / 回归 | — | ⬜ N/A | N/A | — | — | 项目没有 TF 环境 |
| **阶段2·TF** | **是否放行** | — | — | ⬜ 待用户确认 | — | — | 没有实测；是否按本机单阶段放行，由用户在 G4 单独确认 |

> 上表「103/103」「60/60」是用例编号数。测试方法数另计：不开界面的 110 条，开界面的 78 条，合计 188 条。一个方法可以覆盖几个编号，走完整流程的 28 条界面测试使用 `STC-` 编号，不计入 163。

### 本轮各组运行记录

2026-12-31 22:13 开始，22:44:31 结束。运行时各组退出码都是 0；归档里没有保存退出码，只能从报告文件没有失败来印证。

| 组 | 条数 | 测试类自身用时 | 说明 |
|----|------|---------------|------|
| 不开界面、不用 WPS 的测试 | 103 | 单类最长 71.7 秒 | 分三组同时运行 |
| `MainViewExplanationUiTest` | 25 | 333.5 秒 | 单独运行；其中 2 条导出后用 WPS 测量 |
| `MainViewMixedModeUiTest` | 25 | 223.0 秒 | 单独运行 |
| `StorylineUiTest` | 27 | 298.3 秒 | 共 28 条，普通方式运行时有 1 条按设计跳过 |
| `StorylineUiTest`（无桌面模式） | 1 | 12.4 秒 | 单独补跑上面跳过的那条「系统不能自动打开时提示手动访问」 |
| `MaxSizeExportTest`（WPS、最大题量） | 7 | 485.7 秒 | 单独运行 |

---

## 当前 Feature 验证

用例总数、逐条状态和待豁免清单以 [test-report.md](test-report.md) 为准。待豁免 0 条。

---

## 主追溯矩阵（SC → TC → 实现位置 → 测试运行结果）

由脚本从 `test-plan.md` 和归档报告生成。产品代码位置写在每组标题下，表内是承载该编号的测试类和用例名。

### question-generation/explain-answers-grade5-6

产品代码：`ExplanationBuilder.java`、`QuestionGenerator.java`、`Explanation.java`

| SC | TC | 测试类与用例名 | 测试运行结果 |
|----|----|------------|------------|
| SC-65 | TC-API-FUNCTIONAL-001 | `ExplainGrade5To6Test`：24 种题型各 5000 道的详解 | PASS |
| SC-65 | TC-API-IDEMPOTENT-001 | `ExplainGrade5To6Test`：核对同一种子两次的详解相同 | PASS |
| SC-66 | TC-API-FUNCTIONAL-002 | `ExplainGrade5To6Test`：核对 0.3×0.4 的详解 | PASS |
| SC-66 | TC-API-FUNCTIONAL-003 | `ExplainGrade5To6Test`：24 种题型各 5000 道的详解 | PASS |
| SC-67 | TC-API-FUNCTIONAL-004 | `ExplainGrade5To6Test`：24 种题型各 5000 道的详解 | PASS |
| SC-67 | TC-API-FUNCTIONAL-005 | `ExplainGrade5To6Test`：核对 1/6＋1/3 的详解 | PASS |
| SC-68 | TC-API-FUNCTIONAL-006 | `ExplainGrade5To6Test`：核对 20 种题型固定题目的依据和步骤 | PASS |
| SC-68 | TC-API-FUNCTIONAL-007 | `ExplainGrade5To6Test`：24 种题型各 5000 道的详解 | PASS |
| SC-69 | TC-API-FUNCTIONAL-008 | `ExplainGrade5To6Test`：核对 x＋5＝20 的详解 | PASS |
| SC-69 | TC-API-FUNCTIONAL-009 | `ExplainGrade5To6Test`：24 种题型各 5000 道的详解 | PASS |
| SC-70 | TC-API-BOUNDARY-001 | `ExplainGrade5To6Test`：核对五道特殊数字题 | PASS |
| SC-70 | TC-API-BOUNDARY-002 | `ExplainGrade5To6Test`：24 种题型各 5000 道的详解；检查方法能分出对错 | PASS |
| SC-70 | TC-API-BOUNDARY-003 | `ExplainGrade5To6Test`：核对化简步和去 0 步该有才有 | PASS |

### question-generation/explain-answers-grade7-9

产品代码：`ExplanationBuilder.java`、`QuestionGenerator.java`、`Explanation.java`

| SC | TC | 测试类与用例名 | 测试运行结果 |
|----|----|------------|------------|
| SC-71 | TC-API-FUNCTIONAL-001 | `ExplainGrade7Test`、`ExplainGrade8Test`、`ExplainGrade9Test`：七年级 13 种题型各 5000 道的详解；八年级 12 种题型各 5000 道的详解；九年级 8 种题型各 5000 道的详解 | PASS |
| SC-71 | TC-API-IDEMPOTENT-001 | `ExplainGrade7Test`、`ExplainGrade8Test`、`ExplainGrade9Test`：核对同一种子两次的详解相同（七年级）；核对同一种子两次的详解相同（八年级）；核对同一种子两次的详解相同（九年级） | PASS |
| SC-72 | TC-API-FUNCTIONAL-002 | `ExplainGrade7Test`：核对 3－(-5) 的详解 | PASS |
| SC-72 | TC-API-FUNCTIONAL-003 | `ExplainGrade7Test`、`ExplainGrade8Test`、`ExplainGrade9Test`：七年级 13 种题型各 5000 道的详解；八年级 12 种题型各 5000 道的详解；九年级 8 种题型各 5000 道的详解 | PASS |
| SC-73 | TC-API-FUNCTIONAL-004 | `ExplainGrade7Test`、`ExplainGrade8Test`、`ExplainGrade9Test`：七年级 13 种题型各 5000 道的详解；八年级 12 种题型各 5000 道的详解；九年级 8 种题型各 5000 道的详解 | PASS |
| SC-73 | TC-API-FUNCTIONAL-005 | `ExplainGrade8Test`：核对 √2×√4 的详解 | PASS |
| SC-74 | TC-API-FUNCTIONAL-006 | `ExplainGrade7Test`、`ExplainGrade8Test`、`ExplainGrade9Test`：核对七年级固定题目的依据和步骤；核对八年级固定题目的依据和步骤；核对九年级固定题目的依据和步骤 | PASS |
| SC-74 | TC-API-FUNCTIONAL-007 | `ExplainGrade7Test`、`ExplainGrade8Test`、`ExplainGrade9Test`：七年级 13 种题型各 5000 道的详解；八年级 12 种题型各 5000 道的详解；九年级 8 种题型各 5000 道的详解 | PASS |
| SC-75 | TC-API-FUNCTIONAL-008 | `ExplainGrade7Test`：七年级 13 种题型各 5000 道的详解；核对公式题先写公式再代入 | PASS |
| SC-76 | TC-API-FUNCTIONAL-009 | `ExplainGrade7Test`：核对 3x－5＝10 的详解 | PASS |
| SC-76 | TC-API-FUNCTIONAL-010 | `ExplainGrade7Test`：七年级 13 种题型各 5000 道的详解 | PASS |
| SC-77 | TC-API-FUNCTIONAL-011 | `ExplainGrade9Test`：核对九年级固定题目的依据和步骤；九年级 8 种题型各 5000 道的详解 | PASS |
| SC-78 | TC-API-BOUNDARY-001 | `ExplainGrade7Test`：核对四道特殊数字题 | PASS |
| SC-78 | TC-API-BOUNDARY-002 | `ExplainGrade7Test`、`ExplainGrade8Test`、`ExplainGrade9Test`：七年级 13 种题型各 5000 道的详解；检查方法能分出对错（七年级）；八年级 12 种题型各 5000 道的详解；检查方法能分出对错（八年级）；九年级 8 种题型各 5000 道的详解；检查方法能分出对错（九年级） | PASS |
| SC-78 | TC-API-BOUNDARY-003 | `ExplainGrade7Test`、`ExplainGrade8Test`：核对步数与本题情况对应（七年级）；核对步数与本题情况对应（八年级） | PASS |
| SC-79 | TC-API-FUNCTIONAL-012 | `ExplainGrade9Test`：核对八个特殊角函数值的来历 | PASS |
| SC-80 | TC-API-FUNCTIONAL-013 | `ExplainGrade9Test`：核对 2sin30°＋tan45° 的详解 | PASS |
| SC-80 | TC-API-FUNCTIONAL-014 | `ExplainGrade9Test`：核对其他五种混合运算的来历 | PASS |

### question-generation/grade-mixed-quiz

产品代码：`QuestionGenerator.java`（原有功能）

| SC | TC | 测试类与用例名 | 测试运行结果 |
|----|----|------------|------------|
| SC-63 | TC-API-FUNCTIONAL-001 | `GradeMixedQuizTest`：生成三年级综合题目并校验数量与有效性 | PASS |
| SC-63 | TC-API-BOUNDARY-001 | `QuestionGeneratorTest`：年级综合出题数量有效且拒绝非法年级 | PASS |
| SC-64 | TC-API-FUNCTIONAL-002 | `GradeMixedQuizTest`：按单学期单题型批量出题且同种子可复现 | PASS |
| SC-63 | TC-UI-FUNCTIONAL-001 | `MainViewMixedModeUiTest`：首页进入三年级综合并生成 60 题 | PASS |
| SC-64 | TC-UI-FUNCTIONAL-002 | `MainViewMixedModeUiTest`：关闭年级综合回首页 | PASS |
| SC-64 | TC-UI-FUNCTIONAL-003 | `MainViewMixedModeUiTest`：关闭后重选单学期单题型并生成 | PASS |
| SC-64 | TC-UI-FUNCTIONAL-004 | `MainViewMixedModeUiTest`：抽检导出题面属于所选题型 | PASS |

### question-generation/simplest-form-answers

产品代码：`QuestionGenerator.java`

| SC | TC | 测试类与用例名 | 测试运行结果 |
|----|----|------------|------------|
| SC-81 | TC-API-FUNCTIONAL-001 | `SimplestAnswerTest`：核对化简比示例 | PASS |
| SC-82 | TC-API-FUNCTIONAL-002 | `SimplestAnswerTest`：核对分数示例 | PASS |
| SC-83 | TC-API-FUNCTIONAL-003 | `SimplestAnswerTest`：核对合并同类项示例 | PASS |
| SC-84 | TC-API-FUNCTIONAL-004 | `SimplestAnswerTest`：核对二次根式乘法示例 | PASS |
| SC-85 | TC-API-FUNCTIONAL-005 | `SimplestAnswerTest`：核对小数示例 | PASS |
| SC-81 | TC-API-FUNCTIONAL-006 | `SimplestAnswerTest`：独立验算 14 种题型的随机题 | PASS |
| SC-82 | TC-API-FUNCTIONAL-006 | `SimplestAnswerTest`：独立验算 14 种题型的随机题 | PASS |
| SC-83 | TC-API-FUNCTIONAL-006 | `SimplestAnswerTest`：独立验算 14 种题型的随机题 | PASS |
| SC-84 | TC-API-FUNCTIONAL-006 | `SimplestAnswerTest`：独立验算 14 种题型的随机题 | PASS |
| SC-85 | TC-API-FUNCTIONAL-006 | `SimplestAnswerTest`：独立验算 14 种题型的随机题 | PASS |
| SC-86 | TC-API-FUNCTIONAL-007 | `SimplestAnswerTest`：比较综合出题与单独练习的答案 | PASS |
| SC-86 | TC-API-FUNCTIONAL-008 | `SimplestAnswerTest`：核对答案文档中的等式 | PASS |
| SC-87 | TC-API-FUNCTIONAL-009 | `BaselineCompareTest`：比较算式与修改前的对照 | PASS |
| SC-87 | TC-API-FUNCTIONAL-010 | `BaselineCompareTest`：比较带详解与不带详解的题目 | PASS |
| SC-88 | TC-API-BOUNDARY-001 | `SimplestAnswerTest`：抽查 133 种题型各 5000 道 | PASS |
| SC-82 | TC-API-BOUNDARY-002 | `SimplestAnswerTest`：核对边界结果的写法 | PASS |
| SC-83 | TC-API-BOUNDARY-002 | `SimplestAnswerTest`：核对边界结果的写法 | PASS |
| SC-84 | TC-API-BOUNDARY-002 | `SimplestAnswerTest`：核对边界结果的写法 | PASS |
| SC-85 | TC-API-BOUNDARY-002 | `SimplestAnswerTest`：核对边界结果的写法 | PASS |
| SC-81 | TC-UI-FUNCTIONAL-001 | `MainViewExplanationUiTest`：查看单独练习的预览答案 | PASS |
| SC-82 | TC-UI-FUNCTIONAL-001 | `MainViewExplanationUiTest`：查看单独练习的预览答案 | PASS |
| SC-83 | TC-UI-FUNCTIONAL-001 | `MainViewExplanationUiTest`：查看单独练习的预览答案 | PASS |
| SC-84 | TC-UI-FUNCTIONAL-001 | `MainViewExplanationUiTest`：查看单独练习的预览答案 | PASS |
| SC-85 | TC-UI-FUNCTIONAL-001 | `MainViewExplanationUiTest`：查看单独练习的预览答案 | PASS |
| SC-86 | TC-UI-FUNCTIONAL-002 | `MainViewExplanationUiTest`：查看综合出题的预览答案 | PASS |

### paper-export/answer-explanation-export

产品代码：`DocxGenerator.java`、`Exporter.java`

| SC | TC | 测试类与用例名 | 测试运行结果 |
|----|----|------------|------------|
| SC-29 | TC-API-FUNCTIONAL-001 | `ExplanationSectionTest`：答案表在前、详解在后 | PASS |
| SC-29 | TC-API-FUNCTIONAL-002 | `ExportWithExplanationTest`：仍是一个答案文件且文件名不变 | PASS |
| SC-29 | TC-API-FUNCTIONAL-003 | `MaxSizeExportTest`：WPS 中详解从新的一页开始 | PASS |
| SC-29 | TC-UI-FUNCTIONAL-001 | `MainViewExplanationUiTest`：界面导出三页和一页的详解 | PASS |
| SC-30 | TC-API-FUNCTIONAL-004 | `ExportWithExplanationTest`：每页题号从 1 开始，三处都写明第几页 | PASS |
| SC-30 | TC-API-FUNCTIONAL-005 | `ExportWithExplanationTest`：每页题号从 1 开始，三处都写明第几页 | PASS |
| SC-30 | TC-API-FUNCTIONAL-006 | `ExportWithExplanationTest`：凭页码和题号只能找到一道题 | PASS |
| SC-30 | TC-API-BOUNDARY-001 | `NumberedTableTest`：分数题的题号为正体并靠左 | PASS |
| SC-30 | TC-UI-FUNCTIONAL-002 | `MainViewExplanationUiTest`：界面导出三页和一页的详解 | PASS |
| SC-31 | TC-API-FUNCTIONAL-007 | `ExplanationSectionTest`：三页时按页分组 | PASS |
| SC-31 | TC-API-BOUNDARY-002 | `ExplanationSectionTest`：只有一页时不写组标题 | PASS |
| SC-31 | TC-UI-FUNCTIONAL-003 | `MainViewExplanationUiTest`：界面导出三页和一页的详解 | PASS |
| SC-32 | TC-API-FUNCTIONAL-008 | `ExplanationSectionTest`：详解里的分数上下排 | PASS |
| SC-32 | TC-API-FUNCTIONAL-009 | `ExplanationSectionTest`：详解里的乘方用上标 | PASS |
| SC-32 | TC-UI-FUNCTIONAL-004 | `MainViewExplanationUiTest`：界面导出分数题和乘方题 | PASS |
| SC-33 | TC-API-FUNCTIONAL-010 | `NumberedTableTest`：不带详解时与改动前完全相同 | PASS |
| SC-33 | TC-API-FUNCTIONAL-011 | `NumberedTableTest`：不带详解时与改动前完全相同 | PASS |
| SC-33 | TC-API-BOUNDARY-003 | `ExportWithExplanationTest`：只传详解不导答案时没有题号 | PASS |
| SC-33 | TC-API-BOUNDARY-004 | `ExportWithExplanationTest`：原签名等价于不带详解 | PASS |
| SC-33 | TC-UI-FUNCTIONAL-005 | `MainViewExplanationUiTest`：不勾详解导出 | PASS |
| SC-34 | TC-API-FUNCTIONAL-012 | `MaxSizeExportTest`：一万道详解能生成 | PASS |
| SC-34 | TC-API-FUNCTIONAL-013 | `MaxSizeExportTest`：最大题量的文档能在 WPS 打开 | PASS |
| SC-34 | TC-UI-BOUNDARY-001 | `MainViewExplanationUiTest`：界面按最大题量导出 | PASS |
| SC-35 | TC-API-BOUNDARY-005 | `NumberedTableTest`：顶点坐标题只缩小它所在那一页的答案表 | PASS |
| SC-35 | TC-API-BOUNDARY-006 | `NumberedTableTest`：宽度刚好放得下和刚好放不下 | PASS |
| SC-35 | TC-API-BOUNDARY-007 | `NumberedTableTest`：二百题仍是每行四题 | PASS |
| SC-35 | TC-API-BOUNDARY-008 | `NumberedTableTest`：其他最长的题型不缩小 | PASS |
| SC-35 | TC-API-BOUNDARY-009 | `MaxSizeExportTest`：二百题在 WPS 里不折行不裁切 | PASS |
| SC-35 | TC-API-BOUNDARY-011 | `NumberedTableTest`：顶点坐标题只缩小它所在那一页的答案表 | PASS |
| SC-35 | TC-UI-BOUNDARY-002 | `MainViewExplanationUiTest`：界面导出最长题型 | PASS |
| SC-36 | TC-API-FUNCTIONAL-014 | `NumberedTableTest`：一百题沿用紧凑排版 | PASS |
| SC-36 | TC-API-BOUNDARY-010 | `MaxSizeExportTest`：一百题的试卷正好一页 | PASS |
| SC-36 | TC-UI-BOUNDARY-003 | `MainViewExplanationUiTest`：界面导出一百题 | PASS |
| SC-37 | TC-API-FUNCTIONAL-015 | `ExplanationSectionTest`：等式、依据、步骤依次排列，颜色和段落设置正确 | PASS |
| SC-37 | TC-API-FUNCTIONAL-016 | `ExplanationSectionTest`：等式、依据、步骤依次排列，颜色和段落设置正确 | PASS |
| SC-37 | TC-API-FUNCTIONAL-017 | `ExplanationSectionTest`：详解分两栏 | PASS |
| SC-37 | TC-API-FUNCTIONAL-018 | `ExplanationSectionTest`、`MaxSizeExportTest`：等式、依据、步骤依次排列，颜色和段落设置正确；先左后右，一题不拆开 | PASS |
| SC-37 | TC-UI-FUNCTIONAL-006 | `MainViewExplanationUiTest`：界面导出后查看详解 | PASS |

### paper-export/answer-export

产品代码：`Exporter.java`、`DocxGenerator.java`（原有功能）

| SC | TC | 测试类与用例名 | 测试运行结果 |
|----|----|------------|------------|
| SC-23 | TC-API-FUNCTIONAL-001 | `ExporterTest`：单学期勾选答案生成两份文件 | PASS |
| SC-23 | TC-API-FUNCTIONAL-002 | `ExporterTest`：答案文档深红色且无学生信息栏 | PASS |
| SC-23 | TC-UI-FUNCTIONAL-001 | `MainViewMixedModeUiTest`：界面勾选后导出两份文件 | PASS |
| SC-24 | TC-API-FUNCTIONAL-003 | `ExporterTest`：不勾选仅生成试卷 | PASS |
| SC-24 | TC-UI-FUNCTIONAL-002 | `MainViewMixedModeUiTest`：界面不勾选仅得到试卷 | PASS |
| SC-25 | TC-API-FUNCTIONAL-004 | `ExporterTest`：综合模式试卷文件名 | PASS |
| SC-25 | TC-API-BOUNDARY-001 | `GradeTest`：十八个学期综合名称与上下册一致 | PASS |
| SC-25 | TC-API-BOUNDARY-005 | `ExporterTest`：综合模式题型参数为空时不抛异常 | PASS |
| SC-26 | TC-API-BOUNDARY-005 | `ExporterTest`：综合模式题型参数为空时不抛异常 | PASS |
| SC-27 | TC-API-BOUNDARY-005 | `ExporterTest`：综合模式题型参数为空时不抛异常 | PASS |
| SC-25 | TC-UI-FUNCTIONAL-003 | `MainViewMixedModeUiTest`：界面综合模式结果页文件名 | PASS |
| SC-26 | TC-API-FUNCTIONAL-005 | `ExporterTest`：综合试卷主副标题 | PASS |
| SC-26 | TC-API-BOUNDARY-002 | `ExporterTest`：多页副标题追加页码 | PASS |
| SC-27 | TC-API-BOUNDARY-002 | `ExporterTest`：多页副标题追加页码 | PASS |
| SC-26 | TC-API-BOUNDARY-004 | `ExporterTest`：单页副标题不追加页码 | PASS |
| SC-26 | TC-UI-FUNCTIONAL-004 | `MainViewMixedModeUiTest`：Word 中查看综合试卷标题 | PASS |
| SC-27 | TC-API-FUNCTIONAL-006 | `ExporterTest`：综合加答案的两个文件名 | PASS |
| SC-27 | TC-API-FUNCTIONAL-007 | `ExporterTest`：综合答案文档标题 | PASS |
| SC-27 | TC-UI-FUNCTIONAL-005 | `MainViewMixedModeUiTest`：界面综合模式勾选答案 | PASS |
| SC-28 | TC-API-FUNCTIONAL-008 | `ExporterTest`：单学期标题与文件名回归 | PASS |
| SC-28 | TC-API-BOUNDARY-003 | `ExporterTest`：旧签名等价于 gradeMixed 为 false | PASS |
| SC-28 | TC-UI-FUNCTIONAL-006 | `MainViewMixedModeUiTest`：界面单学期流程回归 | PASS |

### paper-export/docx-math-rendering

产品代码：`DocxGenerator.java`

| SC | TC | 测试类与用例名 | 测试运行结果 |
|----|----|------------|------------|
| SC-17 | TC-API-FUNCTIONAL-001 | `ExportWithExplanationTest`：普通算式为文本，分数为上下分式，顺序不变 | PASS |
| SC-17 | TC-UI-FUNCTIONAL-001 | `MainViewExplanationUiTest`：界面导出普通题型和分数题型 | PASS |
| SC-18 | TC-API-FUNCTIONAL-002 | `ExportWithExplanationTest`：普通算式为文本，分数为上下分式，顺序不变 | PASS |
| SC-18 | TC-API-BOUNDARY-001 | `ExportWithExplanationTest`：紧凑排版下一题两个分数 | PASS |
| SC-18 | TC-UI-FUNCTIONAL-002 | `MainViewExplanationUiTest`：界面导出普通题型和分数题型 | PASS |
| SC-19 | TC-API-FUNCTIONAL-003 | `ExportWithExplanationTest`：普通算式为文本，分数为上下分式，顺序不变 | PASS |
| SC-19 | TC-UI-FUNCTIONAL-003 | `MainViewExplanationUiTest`：界面导出普通题型和分数题型 | PASS |
| SC-20 | TC-API-FUNCTIONAL-004 | `ExportWithExplanationTest`：普通等式深红，依据和步骤黑色 | PASS |
| SC-20 | TC-API-FUNCTIONAL-005 | `ExportWithExplanationTest`：普通等式深红，依据和步骤黑色 | PASS |
| SC-20 | TC-UI-FUNCTIONAL-004 | `MainViewExplanationUiTest`：界面勾选详解后的颜色 | PASS |
| SC-21 | TC-API-FUNCTIONAL-006 | `ExportWithExplanationTest`：分子分母的颜色，混排时互不影响 | PASS |
| SC-21 | TC-API-FUNCTIONAL-007 | `ExportWithExplanationTest`：分子分母的颜色，混排时互不影响 | PASS |
| SC-20 | TC-API-BOUNDARY-002 | `ExportWithExplanationTest`：分子分母的颜色，混排时互不影响 | PASS |
| SC-21 | TC-API-BOUNDARY-002 | `ExportWithExplanationTest`：分子分母的颜色，混排时互不影响 | PASS |
| SC-21 | TC-UI-FUNCTIONAL-005 | `MainViewExplanationUiTest`：界面勾选详解后的颜色 | PASS |

### desktop-ui/choose-answer-explanation

产品代码：`MainView.java`

| SC | TC | 测试类与用例名 | 测试运行结果 |
|----|----|------------|------------|
| SC-58 | TC-UI-FUNCTIONAL-001 | `MainViewExplanationUiTest`：首次未勾选，勾选后答案文档带详解 | PASS |
| SC-59 | TC-UI-FUNCTIONAL-002 | `MainViewExplanationUiTest`：首次未勾选，勾选后答案文档带详解 | PASS |
| SC-59 | TC-UI-FUNCTIONAL-003 | `MainViewExplanationUiTest`：九年级综合勾选详解后答案文档带详解 | PASS |
| SC-61 | TC-UI-FUNCTIONAL-004 | `MainViewExplanationUiTest`：取消答案后详解变灰且只生成试卷 | PASS |
| SC-61 | TC-UI-FUNCTIONAL-005 | `MainViewExplanationUiTest`：重新勾选答案后详解仍未勾选，反复操作结果相同 | PASS |
| SC-63 | TC-UI-FUNCTIONAL-006 | `MainViewExplanationUiTest`：换题型、换年级仍记住勾选 | PASS |
| SC-63 | TC-UI-FUNCTIONAL-007 | `MainViewExplanationUiTest`：换题型、换年级仍记住勾选 | PASS |
| SC-64 | TC-UI-FUNCTIONAL-008 | `MainViewExplanationUiTest`：重新构造界面后详解未勾选 | PASS |
| SC-65 | TC-UI-FUNCTIONAL-009 | `MainViewExplanationUiTest`：改选四年级不带详解，改回后恢复 | PASS |
| SC-65 | TC-UI-FUNCTIONAL-010 | `MainViewExplanationUiTest`：改选四年级不带详解，改回后恢复 | PASS |
| SC-67 | TC-UI-FUNCTIONAL-011 | `MainViewExplanationUiTest`：预览只显示完整等式和最简答案 | PASS |
| SC-60 | TC-UI-BOUNDARY-001 | `MainViewExplanationUiTest`：未勾选答案时点详解没有反应 | PASS |
| SC-62 | TC-UI-BOUNDARY-002 | `MainViewExplanationUiTest`：四年级始终不能勾选详解 | PASS |
| SC-59 | TC-UI-BOUNDARY-003 | `MainViewExplanationUiTest`：一到九年级综合逐个核对能否勾选 | PASS |
| SC-62 | TC-UI-BOUNDARY-003 | `MainViewExplanationUiTest`：一到九年级综合逐个核对能否勾选 | PASS |
| SC-66 | TC-UI-BOUNDARY-004 | `MainViewExplanationUiTest`：在四年级取消答案会清除详解勾选 | PASS |
| SC-61 | TC-UI-IDEMPOTENT-001 | `MainViewExplanationUiTest`：重新勾选答案后详解仍未勾选，反复操作结果相同 | PASS |

### desktop-ui/grade-mixed-mode

产品代码：`MainView.java`（原有功能）

| SC | TC | 测试类与用例名 | 测试运行结果 |
|----|----|------------|------------|
| SC-50 | TC-UI-FUNCTIONAL-001 | `MainViewMixedModeUiTest`：点击七年级年级综合直达输入页 | PASS |
| SC-51 | TC-UI-FUNCTIONAL-002 | `MainViewMixedModeUiTest`：综合模式输入页只显示七年级综合 | PASS |
| SC-52 | TC-UI-FUNCTIONAL-003 | `MainViewMixedModeUiTest`：综合模式结果页只显示七年级综合 | PASS |
| SC-53 | TC-UI-FUNCTIONAL-004 | `MainViewMixedModeUiTest`：关闭年级综合回首页并退出综合模式 | PASS |
| SC-54 | TC-UI-FUNCTIONAL-005 | `MainViewMixedModeUiTest`：关闭综合后按三年级上册单题型出题 | PASS |
| SC-55 | TC-UI-FUNCTIONAL-006 | `MainViewMixedModeUiTest`：单学期输入页与结果页标签不变 | PASS |
| SC-56 | TC-UI-FUNCTIONAL-007 | `MainViewMixedModeUiTest`：综合模式点返回回首页并关闭综合 | PASS |
| SC-56 | TC-UI-FUNCTIONAL-008 | `MainViewMixedModeUiTest`：综合模式按 ESC 回首页并关闭综合 | PASS |
| SC-57 | TC-UI-FUNCTIONAL-012 | `MainViewMixedModeUiTest`：综合模式预览弹窗标题只显示七年级综合 | PASS |
| SC-51 | TC-UI-BOUNDARY-001 | `MainViewMixedModeUiTest`：一年级与九年级综合标签 | PASS |
| SC-52 | TC-UI-BOUNDARY-001 | `MainViewMixedModeUiTest`：一年级与九年级综合标签 | PASS |
| SC-50 | TC-UI-IDEMPOTENT-001 | `MainViewMixedModeUiTest`：两轮进入关闭综合模式表现一致且回填上次题量页数 | PASS |
| SC-53 | TC-UI-IDEMPOTENT-001 | `MainViewMixedModeUiTest`：两轮进入关闭综合模式表现一致且回填上次题量页数 | PASS |


## Extension TC 矩阵

| TC | 测试类与用例名 | 测试运行结果 |
|----|------------|------------|
| question-generation/explain-answers-grade5-6 TC-API-BOUNDARY-004 | `ExplainGrade5To6Test`：核对一到四年级题目没有详解 | PASS |
| question-generation/explain-answers-grade5-6 TC-API-FUNCTIONAL-010 | `ExplanationModelTest`：核对详解内容不能被外部改动 | PASS |
| paper-export/answer-explanation-export TC-API-BOUNDARY-012 | `MaxSizeExportTest`：不到 80 题时原字号也不折行 | PASS |
| paper-export/answer-explanation-export TC-API-EXCEPTION-001 | `ExplanationSectionTest`：某道题没有详解时仍能导出 | PASS |
| paper-export/answer-explanation-export TC-API-EXCEPTION-002 | `ExportWithExplanationTest`：带详解导出时目录建不了 | PASS |
| paper-export/answer-export TC-API-EXCEPTION-001 | `ExporterTest`：综合模式导出目录无法创建时报错 | PASS |
| desktop-ui/choose-answer-explanation TC-UI-FUNCTIONAL-012 | `MainViewExplanationUiTest`：再出一组题仍带详解 | PASS |
| desktop-ui/choose-answer-explanation TC-UI-FUNCTIONAL-013 | `MainViewExplanationUiTest`：只勾答案时没有题号和详解 | PASS |
| desktop-ui/choose-answer-explanation TC-UI-EXCEPTION-001 | `MainViewExplanationUiTest`：题量填错后两项勾选不变 | PASS |
| desktop-ui/grade-mixed-mode TC-UI-FUNCTIONAL-009 | `MainViewMixedModeUiTest`：单学期输入页无关闭开关且返回仍回题型页 | PASS |
| desktop-ui/grade-mixed-mode TC-UI-FUNCTIONAL-010 | `MainViewMixedModeUiTest`：综合结果页再出一组题保持综合 | PASS |
| desktop-ui/grade-mixed-mode TC-UI-FUNCTIONAL-011 | `MainViewMixedModeUiTest`：综合结果页返回主菜单后改选单学期 | PASS |
| desktop-ui/grade-mixed-mode TC-UI-EXCEPTION-001 | `MainViewMixedModeUiTest`：综合输入页非法题量不破坏综合状态 | PASS |

---

## 没有带编号用例的场景

三个功能的行为规格共有 192 条场景：

| 编号 | 条数 | 情况 |
|------|------|------|
| `SC-` | 70 | 64 条有带编号的用例，全部通过；6 条没有，见下表 |
| `BH-`（最早整理规格时的原有场景） | 122 | 都没有带编号的用例。一部分由不带编号的测试或完整流程测试覆盖，**没有逐条对应，不知道具体有多少条没测** |

**`SC-` 里没有带编号用例的 6 条，都是原有场景：**

| 场景 | 内容 | 实际有没有测 |
|------|------|-----------|
| paper-export SC-22 | 非 Windows 系统的默认导出目录 | **没有测**，本机是 Windows |
| desktop-ui SC-48 | macOS 下打开试卷 | **没有测**，本机是 Windows |
| desktop-ui SC-49 | 打开文件出错时提示打开失败 | 有测，没挂编号：`StorylineUiTest` 移走文件后点打开，核对提示和手动访问路径 |
| question-generation SC-60、SC-61、SC-62 | 七年级下、八年级上、八年级下的综合练习随机抽题型 | 有测，没挂编号：`ExplainGrade7Test`、`ExplainGrade8Test` 各出 5000 道，核对每种子题型都抽到 |

**`BH-` 里已知没有测试的：** 软件启动时的窗口标题和尺寸等（BH-43 ~ BH-47）、按回车提交（BH-17）、「更改目录」的系统选择框（BH-19）、成功打开试卷（BH-25）和打开所在文件夹（BH-27）。这不是完整清单。

**`test-report.md` 只列出了前 3 条 `SC-`，也不含 `BH-`。** 场景编号在不同功能之间有重复：SC-60 ~ SC-67 在界面和出题两个功能里各有一条，对账脚本只看编号，所以漏报。上表按「功能 + 编号」重新核对得出。用例对账本身按分组区分，不受影响。

---

## 反向追溯

### 轴一 · 测试覆盖存在性

**结论**：没有发现超出规格的功能。依据是下面轴二的源码核对：每处产品代码改动都找到了对应的场景、契约或算法记录。其中「构造详解出错时题目照常返回」没有对应的场景编号，由 `ExplainGrade5To6Test` 里一条不带编号的测试覆盖。

### 轴二 · 改动 ↔ 规格同步核对（advisory，不阻断门禁）

**只核对了一部分**：由会话里另派的独立子代理逐条核对全部 7 个产品源码文件，方法是读代码和手算。其余 167 个改动文件（规格文档、测试、交付记录等）没有逐条核对，所以不能据此说整个交付没有不一致。

已核对部分共 87 条判定：已同步 84 / 漂移 0 / 无需同步 2 / 规格缺失 1。改判 0 条，本次无改判。总体闭合：未判定。枚举对账：未闭合，共 174 个改动文件，未覆盖 167 个。

| 改动位置 | 桶 / 归桶依据 | 对应规格元素 | 判定 | 建议 | 处置 |
|---|---|---|---|---|---|
| `src/main/java/com/mathquestion/generator/ExplanationBuilder.java:105` | product-source / 出题的生产代码 | 场景和契约里都没有；算法记录 `algorithms.md` 写了「构造详解出错时记录日志，题目照常返回、详解为空」 | 规格缺失 | 在 `question-generation/contracts.md` 的「详解」段补一句 | 未处置：软件行为与算法记录一致；改契约须重新做方案审核，由用户在 G4 决定 |

逐条判定、依据、查找方法和未覆盖文件清单见 [spec-sync-audit.json](attachments/spec-sync-audit.json)。

**判定范围之外发现的文档问题**（算法、界面、概念、架构文档不计入上面的条数）：

- `sdlc/specs/concepts/paper.md` 原写「答案卷文字为深红色」，与已批准的「依据和步骤为黑色」不符，也没提最小字号。**已在本阶段改正**，没有改软件。
- `question-generation/contracts.md` 的 Question 字段表没有列详解字段，同文件「详解」段有完整说明。没有改。
- `architecture/system.md` 的界面状态列表没有列「详解」勾选，原有的几个勾选也没列。没有改。
- `pc-count-input.prototype.html` 是改动前的界面底稿，标题写明「现状」，不含「详解」勾选。没有改。

---

## 跨 Feature 回归

| Feature | 本次之前就有的测试 | 结果 |
|---------|-----------|------|
| question-generation | `QuestionGeneratorTest` 7 条、`GradeMixedQuizTest` 2 条、`AllFeaturesVerificationTest` 2 条 | ✅ 全通过 |
| paper-export | `ExporterTest` 17 条、`GradeTest` 1 条 | ✅ 全通过 |
| desktop-ui | `MainViewMixedModeUiTest` 25 条 | ✅ 全通过 |

另有两项专门防止改坏旧功能的对照，都通过：

- 不勾「详解」时，用固定题目导出的 6 份文档正文与改动前保存的样本完全相同（`BaselineCompareTest`、`NumberedTableTest`）。比较的是文档正文，不含样式和设置文件；样本用 20 道写死的题，都按五年级上册导出。
- 同一随机种子下，133 种题型各 200 道算式与改动前逐题相同（`BaselineCompareTest`）。只用了一个种子，不含年级综合出题。这项只比算式；答案由 `SimplestAnswerTest` 另外验算，没有逐题与旧答案比较。

---

## Bug 4 类分类（失败 TC 分流）

本轮没有失败，没有需要分类的问题。

开发阶段有过三类失败，都没有改产品代码，重跑后通过：

| 失败 | 原因 |
|---|---|
| `MainViewExplanationUiTest` 和另外两组测试同时运行时，10 条失败 | 推断是争抢电脑资源使点击没有生效，没有做对照实验 |
| 12-30 有几次 WPS 启动超时 | WPS 没能在规定时间内启动；测量脚本带重试，仍有几次超时 |
| 界面加 WPS 的用例有一次没跑成 | 远程桌面断开，真实鼠标用不了 |

所以这些测试的结果会受 WPS 启动和桌面连接影响。本轮界面测试和 WPS 测试都是单独运行，没有失败；脚本不保留 WPS 启动重试的记录，看不出本轮有没有重试过。

## Flaky 处置

本轮没有标记不稳定的用例。上面开发阶段的失败没有计入，在此写明。

## 回环计数

| 计数字段 | 本次值 |
|---------|-------|
| `loop_count` | 0 |
| `self_heal_attempts_total` | 0 |
| `self_heal_scripts_healed` | 0 |
| `self_heal_scripts_escalated` | 0 |

## UI 自修复 Summary

N/A。没有触发，不生成附件。

---

## 本地 UI 决策（Step 3.7）

- **AI 询问时间**：2026-12-31 22:07 左右
- **决策上下文呈现**：界面规格有；没有 TF 环境；本机已有 TestFX；框架自带的网页界面测试不适用于桌面软件
- **用户决策**：跳过
- **决策依据**：用户选择「跳过 (Recommended)」
- **替代方案**：TestFX 用真实鼠标操作软件，60 条界面用例编号全部通过

同一次提问里，用户选择了「现在开始」全部重跑。提问说明了范围、时长和影响，没有把 163 条用例逐条列给用户看。

---

## Real-world 同类问题前置检查

| 真实路径 | 怎么测的 | 结果 |
|---|---|---|
| WPS 打开最大题量文档（每页 200 题、50 页，带详解） | `mvn -o surefire:test '-Dtest=MaxSizeExportTest'`，由程序启动 WPS 12.1.0.30321 打开并读取页数 | 退出码 0。试卷 100 页，5 秒打开；答案 597 页，23 秒打开 |
| WPS 里的版面：不折行、不裁切，100 题占一页，详解另起一页、先左后右 | 同上，由 WPS 逐格测量 | 7 条全部通过 |
| 从界面点选、导出，再用 WPS 测量 | `mvn -o surefire:test '-Dtest=MainViewExplanationUiTest'` | 退出码 0，25 条通过，其中 2 条含 WPS 测量 |
| 文件写入磁盘、导出目录建不了 | 导出和界面测试写入真实临时目录 | 通过 |
| 偏好设置（上次导出目录） | `StorylineUiTest` 写入后重开界面读取 | 通过 |
| 真实窗口、鼠标、ESC 键 | TestFX | 通过；回车键没有测 |
| 微软 Word | **没有测**：本机没有安装。用户已确定只用 WPS 验收 | — |

---

## 自动化脚本存在性

163 条用例由 JUnit 和 TestFX 执行。框架要求的 `tests/api`、`tests/browser` 脚本只是调用这些 Java 测试的外壳，不含另外的检查。`tests/api` 下的 Python 脚本**没有执行过**，因为本机没有 Python。

## 披露

1. **归档里有「展开副本」。** 有些测试方法同时覆盖几个编号，对账脚本只认一个。`tests/reports/split-tc-cases.js` 把结果按编号逐条展开，结果照搬，存为 `TEST-split-*.xml`。它们与原报告是同一次运行，不是又跑了一遍。`test-run-log.jsonl` 里 `split-` 开头的行同理，不能与原行相加。
2. **覆盖率没有测量**，项目没有接覆盖率工具。
3. **界面上几处没有直接测到**：按回车提交；「更改目录」的系统选择框，用直接改设置代替；页数的快捷选项；「打开试卷」和「打开所在文件夹」只核对了打不开时的提示和路径，没有验证真的能打开。题量和页数由测试直接填入，预览弹窗和提示框由测试直接操作，都不是真实的键盘鼠标。
4. **详解好不好懂没有人工看过。** 自动测试核对了依据、步骤和结果的正确性，但孩子能不能看懂需要人判断。手工用例没有执行。
5. **一处原有的文字差异**：「确 定」「返 回」按钮在软件里是两个空格，规格写一个。不是本次引入，没有改。
6. **样张与最终文件不同**：方案阶段的样张是 620 页、打开 258 秒，当时电脑很忙。本轮最终文件是 597 页、23 秒，以本轮为准。
7. **代码审查是开发者自审**，不是独立审查，见 `code-review-report.md`。本报告和源码核对由会话里另派的独立子代理检查过；报告初稿把场景总数错写成 70，并把 4 条有测试的场景写成没有测试，经检查指出后改正。
8. **方案审核（G3）之后改过 5 份规格文档的说明文字。** 开发阶段改了 4 份：`architecture/system.md`、`concepts/question.md`、出题和导出两个功能的 `_index.md`，补上 `Explanation` 类、算法编号和代码位置；验收阶段改了 `concepts/paper.md`。行为场景、契约、算法和任务计划都没有改，但方案审核时记录的指纹因此与现在不同。

## 结论

自动测试全部通过，没有待豁免的用例，等待用户做 G4 审查。本机没有近真实环境，这一阶段是否放行需要用户单独确认。

## 缺凭据归因

### 缺凭据归因固定段（机械产出——生成器 credential-fixed-section，勿手改）

- 数据源指纹：8b3dce724e340acb29f258fe0285f4c47e83d6fd104471b421e9c06f51943a0e

- 归因条目：无（本轮无缺凭据未执行项）

- declared-gap：无

---

## 信源清单

<!-- sources-manifest:begin -->
### D-005-feat-answer-explanation @ 2026-12-31

- specs：`sdlc/specs/features/question-generation/behaviors/explain-answers-grade5-6.gherkin#SC-65`、`sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin#SC-71`、`sdlc/specs/features/question-generation/behaviors/simplest-form-answers.gherkin#SC-81`、`sdlc/specs/features/question-generation/behaviors/junior-high-random-variants.gherkin#SC-60`
- specs：`sdlc/specs/features/paper-export/behaviors/answer-explanation-export.gherkin#SC-29`、`sdlc/specs/features/paper-export/behaviors/docx-math-rendering.gherkin#SC-20`、`sdlc/specs/features/paper-export/behaviors/export-paper-docx.gherkin#SC-22`
- specs：`sdlc/specs/features/desktop-ui/behaviors/choose-answer-explanation.gherkin#SC-58`、`sdlc/specs/features/desktop-ui/behaviors/generate-result-page.gherkin#SC-48`、`sdlc/specs/features/desktop-ui/ui/views/pc-count-input.md#路由与字段映射`
- specs：`sdlc/specs/features/question-generation/contracts.md#详解`、`sdlc/specs/features/paper-export/contracts.md#DOCX-固定文本与版式常量`
- code：`src/main/java/com/mathquestion/generator/ExplanationBuilder.java`、`src/main/java/com/mathquestion/generator/DocxGenerator.java`、`src/main/java/com/mathquestion/generator/Exporter.java`、`src/main/java/com/mathquestion/generator/QuestionGenerator.java`、`src/main/java/com/mathquestion/model/Explanation.java`、`src/main/java/com/mathquestion/model/Question.java`、`src/main/java/com/mathquestion/ui/MainView.java:446`
- 其他：九个分组的 `test-cases.md`、`test-plan.md`、`test-report.md`、`attachments/test-reports/`
<!-- sources-manifest:end -->

---

<!-- Delivery ID：D-005-feat-answer-explanation | 执行环境：local | 验收执行于：2026-12-31 22:13 ~ 22:44 -->
