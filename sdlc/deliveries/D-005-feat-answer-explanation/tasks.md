# 答案详解：任务计划

## 任务 DAG

```
capture-baseline
    └── simplify-answers
            └── add-explanation-model
                    ├── explain-grade5-6
                    │       ├── explain-grade7 ──┐
                    │       ├── explain-grade8 ──┤
                    │       └── explain-grade9 ──┤
                    └── number-paper-tables      │
                            └── write-explanation-section
                                                 │
                                    export-with-explanation（等上面两路都完成）
                                            ├── verify-same-questions
                                            ├── export-max-size
                                            └── add-explanation-checkbox
                                                    └── verify-preview
```

---

## 任务列表

### capture-baseline: 保存改动前的题目和文档作对照

- **一句话**：改代码之前先留一份现在的算式和文档内容，后面才能证明「题没变、旧文档没变」
- **层级**：INFRA
- **变更点**：用固定随机种子为 133 种题型各生成一批算式，存成对照文件；用固定题目生成不带详解的试卷和答案，存下 `word/document.xml` 的内容。对照文件放在 `src/test/resources/`
- **落点依据**：
    - 规格来源：`sdlc/specs/features/question-generation/behaviors/simplest-form-answers.gherkin#SC-87`，`sdlc/specs/features/paper-export/behaviors/answer-explanation-export.gherkin#SC-33`
    - 代码落点：`src/test/java/com/mathquestion/generator/BaselineCompareTest.java`（新增）；取数入口 `src/main/java/com/mathquestion/generator/QuestionGenerator.java:21`，`src/main/java/com/mathquestion/generator/DocxGenerator.java:142`
    - 定位方式：question-generation/contracts.md 的 `QuestionGenerator(long seed)` → `QuestionGenerator.java:21` → `generateSingle` `QuestionGenerator.java:69`；paper-export/contracts.md 的 `buildMultiPageDocumentXml` → `DocxGenerator.java:142` ✅追踪闭合
- **覆盖场景**：不适用：只准备对照数据，场景由 verify-same-questions 和 number-paper-tables 覆盖
- **验证**：`BaselineCompareTest.baselineFilesMatchCurrentCode`（在未改动的代码上运行通过）
- **影响范围回归**：无
- **依赖**：无
- **地基验证**：已验证（带种子的构造器和文档内容构建方法都是公开的）
- **复杂度信号**：文件数=2，跨层=否，决策可逆=是，外部澄清=否

---

### simplify-answers: 把 14 种题型的答案化到最简

- **一句话**：所有年级的答案都写成最简形式，例如 `1/2`、`889`、`a`、`2√2`
- **层级**：DOMAIN
- **变更点**：按 algorithms.md ALG-003 增加分数、比、系数、根式、小数的最简写法，并用在 coverage.md 列出的 14 种题型上；不改随机数的取用顺序
- **落点依据**：
    - 规格来源：`sdlc/specs/features/question-generation/behaviors/simplest-form-answers.gherkin#SC-81`，`sdlc/specs/features/question-generation/algorithms.md#alg-003-答案化到最简`
    - 代码落点：`src/main/java/com/mathquestion/generator/QuestionGenerator.java` 第 826、835、840、871、880、1034、1043、1068、1146、1162、1214、1227、1257、1276、1363、1522 行
    - 定位方式：SC-81 ~ SC-85 列出的题型 → question-generation/contracts.md 的 `generateSingle` → `QuestionGenerator.java:69` 按题型分发 → 各生成方法写答案的位置 ✅追踪闭合
- **覆盖场景**：SC-81, SC-82, SC-83, SC-84, SC-85, SC-86, SC-88
- **验证**：`SimplestAnswerTest.allTypesGiveSimplestAnswers`（逐条核对规格示例，并为 133 种题型各随机生成 5000 道题检查）
- **影响范围回归**：`QuestionGeneratorTest`、`GradeMixedQuizTest`、`AllFeaturesVerificationTest`
- **依赖**：capture-baseline
- **地基验证**：已验证（最大公因数方法在 `QuestionGenerator.java:1667`，同类内可直接调用）
- **复杂度信号**：文件数=1，跨层=否，决策可逆=是，外部澄清=否

---

### add-explanation-model: 题目能带上详解内容

- **一句话**：一道题除了算式和答案，还能存放依据和步骤；没有详解的题照旧使用
- **层级**：DATA
- **变更点**：新增 `Explanation`（依据列表、步骤列表）；`Question` 增加三参构造器和 `getExplanation()`，原两参构造器保留
- **落点依据**：
    - 规格来源：`sdlc/specs/features/question-generation/contracts.md#详解`，`sdlc/specs/features/question-generation/behaviors/explain-answers-grade5-6.gherkin#SC-66`
    - 代码落点：`src/main/java/com/mathquestion/model/Explanation.java`（新增），`src/main/java/com/mathquestion/model/Question.java:10`
    - 定位方式：contracts.md「详解」的 `Question.getExplanation()` → 题目值对象 `Question.java:6` → 构造器 `Question.java:10` ✅追踪闭合
- **覆盖场景**：不适用：只加数据结构，详解内容由各年级任务覆盖
- **验证**：`ExplanationModelTest.questionKeepsExplanation`
- **影响范围回归**：`QuestionGeneratorTest`、`ExporterTest`
- **依赖**：simplify-answers
- **地基验证**：已验证（`Question` 没有子类，也没有序列化）
- **复杂度信号**：文件数=2，跨层=否，决策可逆=是，外部澄清=否

---

### explain-grade5-6: 五六年级的题都有详解

- **一句话**：五、六年级 24 种题型的每道题都能说明依据和步骤
- **层级**：DOMAIN
- **变更点**：新增 `ExplanationBuilder`，提供拼依据和步骤的公用写法（约分、去 0、两个数相加）；五、六年级各生成方法按 algorithms.md ALG-004 的表构造详解。构造出错时记日志、详解为空，题目照常返回
- **落点依据**：
    - 规格来源：`sdlc/specs/features/question-generation/behaviors/explain-answers-grade5-6.gherkin#SC-68`，`sdlc/specs/features/question-generation/algorithms.md#alg-004-五到九年级题目的详解`
    - 代码落点：`src/main/java/com/mathquestion/generator/ExplanationBuilder.java`（新增），`src/main/java/com/mathquestion/generator/QuestionGenerator.java:1019`（1019 ~ 1324 行的五、六年级生成方法）
    - 定位方式：SC-68 的题型表 → contracts.md 的 `generateSingle` → `QuestionGenerator.java:69` 分发 → `genG5T1_1` `QuestionGenerator.java:1019` 至 `genG6T2_5` `QuestionGenerator.java:1316` ✅追踪闭合
- **覆盖场景**：SC-65, SC-66, SC-67, SC-68, SC-69, SC-70
- **验证**：`ExplainGrade5To6Test.everyQuestionHasCorrectExplanation`（逐条核对规格示例；每种题型随机 5000 道，检查依据符合 SC-68 的题型表、每步依据已列出、步骤成立、最后结果与答案相同；再让 `ExplanationBuilder` 故意出错，检查有日志、详解为空、题目照常返回）
- **影响范围回归**：`SimplestAnswerTest`、`GradeMixedQuizTest`
- **依赖**：add-explanation-model
- **地基验证**：已验证（各生成方法里都有出题用的数字；综合练习转调单项方法，见 `QuestionGenerator.java:1075`）
- **复杂度信号**：文件数=2，跨层=否，决策可逆=是，外部澄清=否

---

### explain-grade7: 七年级的题都有详解

- **一句话**：七年级的有理数、整式、公式和方程题都能说明依据和步骤
- **层级**：DOMAIN
- **变更点**：七年级各生成方法按 algorithms.md ALG-004 的表构造详解
- **落点依据**：
    - 规格来源：`sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin#SC-74`，`sdlc/specs/features/question-generation/algorithms.md#alg-004-五到九年级题目的详解`
    - 代码落点：`src/main/java/com/mathquestion/generator/QuestionGenerator.java:1329`（1329 ~ 1433 行）
    - 定位方式：SC-74 的题型表 → contracts.md 的 `generateSingle` → `QuestionGenerator.java:69` 分发 → `genG7T1_1` `QuestionGenerator.java:1329` 至 `genG7T2_7` `QuestionGenerator.java:1420` ✅追踪闭合
- **覆盖场景**：SC-71, SC-72, SC-73, SC-74, SC-75, SC-76, SC-78
- **验证**：`ExplainGrade7Test.everyQuestionHasCorrectExplanation`（逐条核对规格示例；每种题型随机 5000 道，检查依据符合 SC-74 的题型表、每步依据已列出、步骤成立、最后结果与答案相同）
- **影响范围回归**：`SimplestAnswerTest`
- **依赖**：explain-grade5-6
- **地基验证**：已验证（各生成方法里都有出题用的数字）
- **复杂度信号**：文件数=1，跨层=否，决策可逆=是，外部澄清=否

---

### explain-grade8: 八年级的题都有详解

- **一句话**：八年级的平方根、指数幂、二次根式和分式题都能说明依据和步骤
- **层级**：DOMAIN
- **变更点**：八年级各生成方法按 algorithms.md ALG-004 的表构造详解
- **落点依据**：
    - 规格来源：`sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin#SC-74`，`sdlc/specs/features/question-generation/algorithms.md#alg-004-五到九年级题目的详解`
    - 代码落点：`src/main/java/com/mathquestion/generator/QuestionGenerator.java:1435`（1435 ~ 1585 行）
    - 定位方式：SC-74 的题型表 → contracts.md 的 `generateSingle` → `QuestionGenerator.java:69` 分发 → `genG8T1_1` `QuestionGenerator.java:1435` 至 `genG8T2_6` `QuestionGenerator.java:1573` ✅追踪闭合
- **覆盖场景**：SC-71, SC-73, SC-74
- **验证**：`ExplainGrade8Test.everyQuestionHasCorrectExplanation`（逐条核对规格示例；每种题型随机 5000 道，检查依据符合 SC-74 的题型表、每步依据已列出、步骤成立、最后结果与答案相同）
- **影响范围回归**：`SimplestAnswerTest`
- **依赖**：explain-grade5-6
- **地基验证**：已验证（各生成方法里都有出题用的数字）
- **复杂度信号**：文件数=1，跨层=否，决策可逆=是，外部澄清=否

---

### explain-grade9: 九年级的题都有详解

- **一句话**：九年级的方程、三角函数、顶点坐标和综合计算题都能说明依据和步骤
- **层级**：DOMAIN
- **变更点**：九年级各生成方法按 algorithms.md ALG-004 的表构造详解；八个特殊角的来历逐字采用 SC-79 的表
- **落点依据**：
    - 规格来源：`sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin#SC-79`，`sdlc/specs/features/question-generation/algorithms.md#alg-004-五到九年级题目的详解`
    - 代码落点：`src/main/java/com/mathquestion/generator/QuestionGenerator.java:1587`（1587 ~ 1665 行）
    - 定位方式：SC-74 的题型表 → contracts.md 的 `generateSingle` → `QuestionGenerator.java:69` 分发 → `genG9T1_1` `QuestionGenerator.java:1587` 至 `genG9T2_4` `QuestionGenerator.java:1658` ✅追踪闭合
- **覆盖场景**：SC-71, SC-73, SC-74, SC-77, SC-79, SC-80
- **验证**：`ExplainGrade9Test.everyQuestionHasCorrectExplanation`（逐条核对规格示例；每种题型随机 5000 道，检查依据符合 SC-74 的题型表、每步依据已列出、步骤成立、最后结果与答案相同）
- **影响范围回归**：`SimplestAnswerTest`
- **依赖**：explain-grade5-6
- **地基验证**：已验证（各生成方法里都有出题用的数字）
- **复杂度信号**：文件数=1，跨层=否，决策可逆=是，外部澄清=否

---

### verify-same-questions: 确认出的题没有变

- **一句话**：同一个随机种子下，改动前后出的算式逐题相同
- **层级**：DOMAIN
- **变更点**：只加检查，不改产品代码；发现不同则回到对应年级的任务修正
- **落点依据**：
    - 规格来源：`sdlc/specs/features/question-generation/behaviors/simplest-form-answers.gherkin#SC-87`
    - 代码落点：`src/test/java/com/mathquestion/generator/BaselineCompareTest.java`（新增）；被查入口 `src/main/java/com/mathquestion/generator/QuestionGenerator.java:69`
    - 定位方式：SC-87 → contracts.md 的 `QuestionGenerator(long seed)` `QuestionGenerator.java:21` → `generateSingle` `QuestionGenerator.java:69` ✅追踪闭合
- **覆盖场景**：SC-87
- **验证**：`BaselineCompareTest.expressionsMatchBaseline`（算式与对照文件逐题相同；出题方法没有「详解」开关，再用同一组题分别按带、不带详解导出，核对两份文档里的算式和答案逐题相同）
- **影响范围回归**：`QuestionGeneratorTest`、`GradeMixedQuizTest`
- **依赖**：export-with-explanation
- **地基验证**：已验证（对照文件由 capture-baseline 产出）
- **复杂度信号**：文件数=1，跨层=否，决策可逆=是，外部澄清=否

---

### number-paper-tables: 试卷和答案表能带题号

- **一句话**：要详解时每题前面有 `1.` 这样的题号，仍是一行 4 题、不折行；不要详解时文档和原来一样
- **层级**：DOMAIN
- **变更点**：文档内容构建增加「是否带详解」参数；为真时按 paper-export/algorithms.md ALG-003 写题号、列宽和字号，为假时走原来的写法
- **落点依据**：
    - 规格来源：`sdlc/specs/features/paper-export/behaviors/answer-explanation-export.gherkin#SC-35`，`sdlc/specs/features/paper-export/algorithms.md#alg-003-带题号表格的字号判断和单元格写法`
    - 代码落点：`src/main/java/com/mathquestion/generator/DocxGenerator.java:142`（表格 239 ~ 307 行），`src/main/java/com/mathquestion/generator/DocxGenerator.java:324`
    - 定位方式：paper-export/contracts.md「带题号的表格」→ `generateQuestionDocxPages` `DocxGenerator.java:72` → `buildMultiPageDocumentXml` `DocxGenerator.java:142` → 单元格 `buildCellMathXml` `DocxGenerator.java:324` ✅追踪闭合
- **覆盖场景**：SC-17, SC-18, SC-19, SC-30, SC-33, SC-35, SC-36
- **验证**：`NumberedTableTest.numberedAndPlainTablesFollowSpec`（带题号的内容、字号按规格；不带详解时与对照内容相同）；折行、裁切和页数在 export-max-size 里用真实导出的文件检查
- **影响范围回归**：`ExporterTest`
- **依赖**：add-explanation-model
- **地基验证**：已验证（6 份样张在 WPS 12.1 中没有折行；微软 Word 不在验收范围）
- **复杂度信号**：文件数=1，跨层=否，决策可逆=是，外部澄清=否

---

### write-explanation-section: 答案表后面写逐题详解

- **一句话**：答案文档在答案表后另起一页，分两栏写出每题的等式、依据和步骤
- **层级**：DOMAIN
- **变更点**：按 paper-export/algorithms.md ALG-004 写详解段：分组标题、等式、依据、步骤、两栏版面、颜色和分数写法
- **落点依据**：
    - 规格来源：`sdlc/specs/features/paper-export/behaviors/answer-explanation-export.gherkin#SC-37`，`sdlc/specs/features/paper-export/algorithms.md#alg-004-详解段`
    - 代码落点：`src/main/java/com/mathquestion/generator/DocxGenerator.java:310`（全部表格之后、文档末尾的页面设置处）
    - 定位方式：paper-export/contracts.md「详解位置」→ `generateAnswerDocxPages` `DocxGenerator.java:99` → `buildMultiPageDocumentXml` `DocxGenerator.java:142` → 页面设置 `DocxGenerator.java:310` ✅追踪闭合
- **覆盖场景**：SC-20, SC-21, SC-29, SC-31, SC-32, SC-37
- **验证**：`ExplanationSectionTest.sectionFollowsSpec`；两栏、分数大小和不拆题在 export-max-size 里用真实导出的文件检查
- **影响范围回归**：`NumberedTableTest`、`ExporterTest`
- **依赖**：number-paper-tables
- **地基验证**：已验证（两栏、分数字号和不拆题的写法已用样张在 WPS 12.1 中看过效果；微软 Word 不在验收范围）
- **复杂度信号**：文件数=1，跨层=否，决策可逆=是，外部澄清=否

---

### export-with-explanation: 导出时可以选择带详解

- **一句话**：导出接口能传「带详解」，仍只生成一个试卷文件和一个答案文件，文件名不变
- **层级**：API
- **变更点**：`Exporter.exportPages` 和两个文档生成方法各增加一个末位带 `withExplanation` 的重载，原方法转调新方法并传 false
- **落点依据**：
    - 规格来源：`sdlc/specs/features/paper-export/contracts.md#题号与详解段`，`sdlc/specs/features/paper-export/behaviors/answer-explanation-export.gherkin#SC-29`
    - 代码落点：`src/main/java/com/mathquestion/generator/Exporter.java:80`，`src/main/java/com/mathquestion/generator/DocxGenerator.java:72`，`src/main/java/com/mathquestion/generator/DocxGenerator.java:99`
    - 定位方式：contracts.md 的 `Exporter.exportPages` → `Exporter.java:80` → `generateQuestionDocxPages` `Exporter.java:97`、`generateAnswerDocxPages` `Exporter.java:102` ✅追踪闭合
- **覆盖场景**：SC-29, SC-30, SC-31, SC-33
- **验证**：`ExportWithExplanationTest.exportsPaperAndAnswerWithMatchingNumbers`（真实导出文件后解压核对）
- **影响范围回归**：`ExporterTest`
- **依赖**：write-explanation-section, explain-grade7, explain-grade8, explain-grade9
- **地基验证**：已验证（原有重载就是逐层转调，见 `Exporter.java:72`）
- **复杂度信号**：文件数=2，跨层=否，决策可逆=是，外部澄清=否

---

### export-max-size: 最大题量也能导出和打开

- **一句话**：每页 200 题、50 页带详解时，试卷和答案都能生成，并能在 WPS 中打开
- **层级**：DOMAIN
- **变更点**：只加检查；版面不对、内存不够或打不开时回到 number-paper-tables 或 write-explanation-section 修正
- **落点依据**：
    - 规格来源：`sdlc/specs/features/paper-export/behaviors/answer-explanation-export.gherkin#SC-34`，`sdlc/specs/features/paper-export/contracts.md#题号与详解段`
    - 代码落点：`src/test/java/com/mathquestion/generator/MaxSizeExportTest.java`（新增）；被查入口 `src/main/java/com/mathquestion/generator/Exporter.java:80`
    - 定位方式：SC-34 → contracts.md 的 `Exporter.exportPages` → `Exporter.java:80` → `writeDocxZip` `DocxGenerator.java:110` ✅追踪闭合
- **覆盖场景**：SC-34, SC-35, SC-36, SC-37
- **验证**：`MaxSizeExportTest.tenThousandExplanationsExport`；另用脚本在 WPS 中打开真实导出的长题、100 题、200 题和最大题量文档，按测试用例的标准检查折行、裁切、两栏、分数大小和不拆题，每页 100 题的试卷必须正好排在一页；最大题量只记录页数和用时。WPS 测量脚本由本任务编写；勾选框任务的两条界面用例也要用它，若那边先做，就由先做的任务写好
- **影响范围回归**：无
- **依赖**：export-with-explanation
- **地基验证**：已验证（同样题量的样张共 620 页，能在 WPS 12.1 中打开，原始输出见 [样张实测记录](attachments/wps-sample-results.md)；样张的答案表是旧列宽、没有题号，最终代码生成的文档由本任务再验一次。微软 Word 不在验收范围）
- **复杂度信号**：文件数=1，跨层=否，决策可逆=是，外部澄清=否

---

### add-explanation-checkbox: 参数输入页增加「详解」勾选

- **一句话**：五到九年级勾了「同时导出答案」后可以勾「详解」；一到四年级显示为灰色并写明「五年级起支持」
- **层级**：UI
- **变更点**：新增「详解」勾选框、说明文字和 `exportExplanation` 状态；生成时把「五到九年级、勾了答案、勾了详解」传给导出
- **落点依据**：
    - 规格来源：`sdlc/specs/features/desktop-ui/behaviors/choose-answer-explanation.gherkin#SC-58`，`sdlc/specs/features/desktop-ui/ui/views/pc-count-input.md`，`sdlc/deliveries/D-005-feat-answer-explanation/ui/pc-count-input.proposal.html`
    - 代码落点：`src/main/java/com/mathquestion/ui/MainView.java:44`，`src/main/java/com/mathquestion/ui/MainView.java:405`，`src/main/java/com/mathquestion/ui/MainView.java:525`
    - 定位方式：desktop-ui/contracts.md 的 `MainView.executeGenerate()` → `MainView.java:515` → 导出调用 `MainView.java:525`；勾选框在参数输入页 `showCountInputPage` `MainView.java:279` → `MainView.java:405` ✅追踪闭合
- **覆盖场景**：SC-58, SC-59, SC-60, SC-61, SC-62, SC-63, SC-64, SC-65, SC-66
- **验证**：`MainViewExplanationUiTest.explanationCheckboxFollowsRules`（TestFX 真实窗口操作）
- **影响范围回归**：`MainViewMixedModeUiTest`
- **依赖**：export-with-explanation
- **地基验证**：已验证（现有界面用例 25 个能在本机真实窗口运行）
- **复杂度信号**：文件数=1，跨层=否，决策可逆=是，外部澄清=否

---

### verify-preview: 确认预览弹窗只变答案写法

- **一句话**：勾了详解后，预览弹窗仍没有题号和详解，答案显示最简写法
- **层级**：UI
- **变更点**：只加检查，不改产品代码
- **落点依据**：
    - 规格来源：`sdlc/specs/features/desktop-ui/behaviors/choose-answer-explanation.gherkin#SC-67`，`sdlc/specs/features/desktop-ui/ui/views/pc-preview-dialog.md`
    - 代码落点：`src/test/java/com/mathquestion/ui/MainViewExplanationUiTest.java`（新增）；被查入口 `src/main/java/com/mathquestion/ui/MainView.java:671`
    - 定位方式：SC-67 → desktop-ui/contracts.md 预览弹窗 → `showPreviewDialog` `MainView.java:671` → `buildPreviewGrid` `MainView.java:744` ✅追踪闭合
- **覆盖场景**：SC-67, SC-86
- **验证**：`MainViewExplanationUiTest.previewHasNoNumberOrExplanation`
- **影响范围回归**：`MainViewMixedModeUiTest`
- **依赖**：add-explanation-checkbox
- **地基验证**：已验证（弹窗直接显示算式和完整等式，见 `MainView.java:754`）
- **复杂度信号**：文件数=1，跨层=否，决策可逆=是，外部澄清=否

---

## 完备性核对

- **场景**：SC-65 ~ SC-88、SC-29 ~ SC-37、SC-58 ~ SC-67 共 43 条都有任务；着色范围改动的 SC-17 ~ SC-21 由两个文档任务回归。
- **层级**：数据结构、出题、导出、界面都有任务。没有数据库、缓存、消息和开关，不适用。
- **主流程**：勾选「详解」（add-explanation-checkbox）→ 出题并带详解（各年级任务）→ 写试卷和答案（number-paper-tables、write-explanation-section）→ 存成文件（export-with-explanation），没有断点。
- **其他**：没有登录、权限和审计；出错处理在 explain-grade5-6 中，导出失败仍用现有提示。
- **同类做法**：`exportAnswer` 勾选框和 `gradeMixed` 重载是本次的参照，详解的勾选与参数照它们的写法加。

## 总览

| 指标 | 值 |
|------|-----|
| 任务总数 | 14 |
| 中途需人确认的点 | 0 |
| 关键路径 | capture-baseline → simplify-answers → add-explanation-model → explain-grade5-6 → explain-grade7 → export-with-explanation → add-explanation-checkbox → verify-preview |

## 信源清单

<!-- sources-manifest:begin -->
### D-005-feat-answer-explanation @ 2026-12-29

- specs：`sdlc/specs/features/question-generation/algorithms.md#ALG-003`、`sdlc/specs/features/question-generation/algorithms.md#ALG-004`、`sdlc/specs/features/question-generation/contracts.md#详解`
- specs：`sdlc/specs/features/paper-export/algorithms.md#ALG-003`、`sdlc/specs/features/paper-export/algorithms.md#ALG-004`、`sdlc/specs/features/paper-export/contracts.md#题号与详解段`
- specs：`sdlc/specs/features/desktop-ui/contracts.md#公共数据结构`、`sdlc/specs/features/desktop-ui/behaviors/choose-answer-explanation.gherkin#SC-58`、`sdlc/specs/features/desktop-ui/algorithms.md#ALG-001`
- specs：`sdlc/specs/features/desktop-ui/ui/views/_index.md`、`sdlc/specs/features/desktop-ui/storylines/_index.md`、`sdlc/specs/features/question-generation/ui/views/_index.md`、`sdlc/specs/features/paper-export/ui/views/_index.md`（后两份写明该功能没有页面）
- code：`src/main/java/com/mathquestion/generator/QuestionGenerator.java:69`、`src/main/java/com/mathquestion/generator/DocxGenerator.java:142`、`src/main/java/com/mathquestion/generator/Exporter.java:80`、`src/main/java/com/mathquestion/ui/MainView.java:405`、`src/main/java/com/mathquestion/model/Question.java:10`
<!-- sources-manifest:end -->
