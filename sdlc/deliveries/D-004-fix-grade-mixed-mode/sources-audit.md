---
schema_version: 1
phases:
  g1:
    state: todo
    audited_at: null
    evidence: []
  g2:
    state: todo
    audited_at: null
    evidence: []
  g3:
    state: done          # 6 条抽查全部 consistent
    audited_at: "2026-12-18T00:00:00+08:00"
    evidence:
      - artifact: decisions.md
        assertion: "综合模式入口把 selectedGrade 置为上册、selectedType 置为上册首个题型（MainView.java:204-208）"
        source_ref: src/main/java/com/mathquestion/ui/MainView.java:204-208
        excerpt: "this.gradeMixedMode = true; this.selectedGrade = term1; List<QuestionType> t1Types = QuestionType.getByGrade(term1); this.selectedType = t1Types.isEmpty() ? null : t1Types.get(0);"
        verdict: consistent
        note: null
      - artifact: decisions.md
        assertion: "首页每个入口按钮本来就会重新设置 gradeMixedMode 与 selectedGrade（MainView.java:185,195,205）"
        source_ref: src/main/java/com/mathquestion/ui/MainView.java:185-205
        excerpt: "185: this.gradeMixedMode = false; 195: this.gradeMixedMode = false; 205: this.gradeMixedMode = true;（紧随其后各有 selectedGrade = term1/term2/term1）"
        verdict: consistent
        note: "该行号 185/195 不在 decisions.md 信源清单的 MainView 行号列表内（清单只列 204-208 等），但内容属实；建议清单补登，不影响判定"
      - artifact: decisions.md
        assertion: "旧签名的调用点直接调用 6 处；DocxGenerator 旧签名内部委托在 :39/:48，Exporter 在 :50/:57（tasks.md 同口径）"
        source_ref: src/test/java/com/mathquestion/generator/ExporterTest.java:22-43
        excerpt: "测试中对 generateQuestionDocx / generateAnswerDocx / Exporter.export / Exporter.exportPages 的调用恰为 6 处（2+2+2）；DocxGenerator.java:39 generateQuestionDocxPages(...)、:48 generateAnswerDocxPages(...)；Exporter.java:50 return exportPages(...)、:57 return exportPages(..., false)"
        verdict: consistent
        note: null
      - artifact: tasks.md
        assertion: "Grade.java:42-48 构造只存 year/term/displayName/titleName/stageName，无「七年级」；year 字段在 Grade.java:36"
        source_ref: src/main/java/com/mathquestion/model/Grade.java:36-48
        excerpt: "36: private final int year;  42: Grade(int year, int term, String displayName, String titleName, String stageName) { ... this.stageName = stageName; }（枚举常量显示名均为「一年级上册」「七年级第一学期」形式，无「七年级综合」类访问器）"
        verdict: consistent
        note: null
      - artifact: tasks.md
        assertion: "全仓检索 Exporter.exportPages 在 src/main 仅 MainView.executeGenerate（MainView.java:476）一处调用；Exporter.java:79-81 为前缀拼装、:83/:88 为两次生成调用"
        source_ref: src/main/java/com/mathquestion/generator/Exporter.java:79-88
        excerpt: "MainView.java:476 this.lastExportResult = Exporter.exportPages(outputDirectory, selectedGrade, selectedType, lastGeneratedPages, exportAnswer);  src/main 内其余 exportPages 出现处均为 Exporter.java 自身（:50、:56、:57、:71）；Exporter.java:79-81 String prefix = ... grade.getDisplayName() + \"_\"；:83 generateQuestionDocxPages；:88 generateAnswerDocxPages"
        verdict: consistent
        note: null
      - artifact: tasks.md
        assertion: "复用锚点：多页时在副标题后追加「（第 X 页 / 共 N 页）」的现有逻辑（DocxGenerator.java#L143-L145）；mainTitle/baseSubTitle 在 :61-62、答案卷 :79-82"
        source_ref: src/main/java/com/mathquestion/generator/DocxGenerator.java:61-82
        excerpt: "143: String subTitle = baseSubTitle; 144: if (totalPages > 1) { 145: subTitle = baseSubTitle + \"（第 \" + (pIdx + 1) + \" 页 / 共 \" + totalPages + \" 页）\"; }；61: mainTitle = grade.getTitleName() + \"口算题\"; 62: baseSubTitle = type.getName();"
        verdict: consistent
        note: null
  g4:
    state: done          # 3 条抽查全部 consistent
    audited_at: "2026-12-19T16:20:00+08:00"
    evidence:
      - artifact: validation-report-local-20261219-1503.md
        assertion: "42/42 条 TC 通过；全量 54 条用例通过（API 29 + UI 25）"
        source_ref: sdlc/deliveries/D-004-fix-grade-mixed-mode/attachments/test-reports/TEST-com.mathquestion.ui.MainViewMixedModeUiTest.xml
        excerpt: "六份 TEST-*.xml 的 tests 为 2/17/2/7/1/25，加总 54，failures/errors/skipped 均为 0；test-report.md:71 通过 42、失败 0、分母 42"
        verdict: consistent
        note: "只核了两个总数，未逐条核 42 个 TC 的映射"
      - artifact: validation-report-local-20261219-1503.md
        assertion: "SC-57 预览弹窗标题对应 TC-UI-FUNCTIONAL-012，PASS"
        source_ref: src/main/java/com/mathquestion/ui/MainView.java:675
        excerpt: "dialog.setTitle(\"题目与答案实时预览 - \" + (gradeMixedMode ? selectedGrade.getMixedName() : selectedType.getName())); testPreviewTitle 断言综合模式标题为「题目与答案实时预览 - 七年级综合」"
        verdict: consistent
        note: null
      - artifact: validation-report-local-20261219-1503.md
        assertion: "rememberCountAndPages 在关闭/返回/ESC 退出前保存合法题量(1-200)与页数(1-50)，不合法保持原值"
        source_ref: src/main/java/com/mathquestion/ui/MainView.java:499-510
        excerpt: "count >= 1 && count <= 200 && pages >= 1 && pages <= 50 才赋值，catch 内不弹窗；返回键与关闭键先调该方法再 closeGradeMixedMode()"
        verdict: consistent
        note: "题量与页数须同时合法才保存；首轮失败本身无归档日志，只确认了修复代码与规格一致"
  g5:
    state: done          # 3 条抽查全部 consistent
    audited_at: "2026-12-21T17:30:00+08:00"
    evidence:
      - artifact: release-plan.md
        assertion: "试卷主标题「N年级综合口算题」、副标题固定为「全册综合」（release-plan.md:14）"
        source_ref: src/main/java/com/mathquestion/generator/DocxGenerator.java:32,73-74
        excerpt: "32: private static final String MIXED_SUB_TITLE = \"全册综合\"; 73: String mainTitle = gradeMixed ? grade.getMixedName() + \"口算题\" : grade.getTitleName() + \"口算题\"; 74: String baseSubTitle = gradeMixed ? MIXED_SUB_TITLE : type.getName(); Grade.java:62: return YEAR_CN_NAMES[year - 1] + \"年级综合\";"
        verdict: consistent
        note: "只核了题目卷；答案卷同理见 DocxGenerator.java:100-101；文件名「N年级综合」前缀见 Exporter.java:90 未逐字核对完整拼装"
      - artifact: release-plan.md
        assertion: "本机 54 个自动用例全过；54 = JUnit 29 + 界面 25（release-plan.md:6、:92）"
        source_ref: sdlc/deliveries/D-004-fix-grade-mixed-mode/attachments/test-reports/TEST-com.mathquestion.ui.MainViewMixedModeUiTest.xml
        excerpt: "tests=\"2\"（AllFeaturesVerificationTest）、\"17\"（ExporterTest）、\"2\"（GradeMixedQuizTest）、\"7\"（QuestionGeneratorTest）、\"1\"（GradeTest）、\"25\"（MainViewMixedModeUiTest）；2+17+2+7+1=29，+25=54；test-report.md:71「通过 42 · 失败 0 · skip 0 · flaky 0 · 未执行 0（分母 42…）」"
        verdict: consistent
        note: "本次未重新核 failures/errors/skipped 属性（G4 抽查已核为 0）；未逐条核 42 条对账映射"
      - artifact: release-plan.md
        assertion: "另新增 5 个薄包装脚本（tests/api 下 2 个 Python、tests/browser 下 3 个 node）（release-plan.md:17）"
        source_ref: tests/browser/desktop-ui/desktop-ui-mvn.js
        excerpt: "tests/api/question-generation/test_question_generation_mvn.py、tests/api/paper-export/test_paper_export_mvn.py；tests/browser/question-generation/question-generation-mvn.js、tests/browser/paper-export/paper-export-mvn.js、tests/browser/desktop-ui/desktop-ui-mvn.js"
        verdict: consistent
        note: "只核了文件数量与语言类型，未核脚本内容是否确为薄包装"
override: null
---

# 信源校验审计（sources audit）

## Summary

G3 信源抽查：decisions.md 3 条、tasks.md 3 条，共 6 条，全部 consistent，mismatch = 0，unattributed = 0。抽查口径：优先数字/行号类、跨文件引用类；比对对象为同工作树 `src/` 源码原文。

## 抽查说明

- decisions.md：入口赋值行号（204-208）、首页入口重置行（185/195/205）、「直接调用 6 处」计数。
- tasks.md：Grade 构造字段（36、42-48）、`Exporter.exportPages` 唯一调用点（MainView:476）、DocxGenerator 副标题分页逻辑（143-145）。
- 轻微观察（不构成不符）：decisions.md ADR-03 引用的 `MainView.java:185,195` 未登记在其信源清单的行号列表中，建议补登。
- 未抽查：规格侧（gherkin / contracts）引用，本轮抽查聚焦源码行号与计数。

---

<!-- 模板版本：v1 -->

## G4 抽查（2026-12-19）

抽查对象：`validation-report-local-20261219-1503.md`，共 3 条，全部一致，不符 = 0。

1. 通过数
   - 断言（报告 :19、:36）：「42/42 条 TC 通过」「✅ 54/54」。
   - 信源：`attachments/test-reports/TEST-*.xml` 六份，`<testsuite>` 的 tests / failures / errors / skipped 为 AllFeaturesVerificationTest 2/0/0/0、ExporterTest 17/0/0/0、GradeMixedQuizTest 2/0/0/0、QuestionGeneratorTest 7/0/0/0、GradeTest 1/0/0/0、MainViewMixedModeUiTest 25/0/0/0。加总 tests = 54，失败、错误、skip 均为 0。`test-report.md:71`：「通过 42 · 失败 0 · skip 0 · flaky 0 · 未执行 0（分母 42…）」。
   - 结论：一致。54 是 JUnit 用例数，42 是 TC 数，两个口径报告里分开写了，没有混用。
   - 限制：未逐条核 42 个 TC 与用例的映射，只核了两个总数。

2. SC-57 预览弹窗标题
   - 断言（报告 :81）：`SC-57 | TC-UI-FUNCTIONAL-012 | 预览弹窗标题 | PASS`。
   - 信源：
     - `MainView.java:675`：`dialog.setTitle("题目与答案实时预览 - " + (gradeMixedMode ? selectedGrade.getMixedName() : selectedType.getName()));`
     - `Grade.java:62`：`return YEAR_CN_NAMES[year - 1] + "年级综合";`
     - `MainViewMixedModeUiTest.java:474-488`：`testPreviewTitle` 断言综合模式标题为 "题目与答案实时预览 - 七年级综合"，单学期为 "…- 整十整百数乘一位数"。
     - `MainViewMixedModeUiTest.java:789-791`：`@DisplayName("TC-UI-FUNCTIONAL-012 …")` 调用 `testPreviewTitle`。
     - `grade-mixed-mode.gherkin:62-67`：SC-57 的 Then 为「预览弹窗标题显示 "题目与答案实时预览 - 七年级综合"」，且不含上册第一个题型名。
   - 结论：一致。实现、测试、规格三处文案相同，TC 编号对应正确。

3. 首轮失败 TC-UI-IDEMPOTENT-001 与修复点
   - 断言（报告 :137）：`rememberCountAndPages` 在关闭年级综合、返回、ESC 退出前，保存合法题量（1–200）与页数（1–50），不合法保持原值，不弹提示。
   - 信源：
     - `MainView.java:499-510`：解析两个输入框，`count >= 1 && count <= 200 && pages >= 1 && pages <= 50` 才赋给 `questionsPerPage` 和 `pageCount`；`catch` 里什么都不做，不弹窗。
     - `MainView.java:454-467`：返回按钮和「关闭年级综合」按钮都先调 `rememberCountAndPages` 再调 `closeGradeMixedMode()`。
     - `MainView.java:481-482`：ESC 触发 `backBtn.fire()`。
     - 回填要求：`sdlc/specs/features/desktop-ui/test/grade-mixed-mode/review-report.md:77`「Human 已决定『保留上次填的值』」；`sdlc/specs/features/desktop-ui/test/grade-mixed-mode/test-cases.md:288` 期望第二次进入题量框 50、页数框 2；`sdlc/specs/features/desktop-ui/ui/views/pc-count-input.md:51-52` 写 questionsPerPage、pageCount「原值回填」。
   - 结论：一致。
   - 观察一：题量与页数要同时合法才保存；只有一个合法时两个都不保存。报告写「不合法就保持原值」，没说这一点，不算不符。
   - 观察二：`grade-mixed-mode.gherkin` 的 SC-50、SC-53 正文没写「回填」，回填要求只在 review-report、test-cases、test-points 和 pc-count-input 里。报告把它挂在 SC-50 / SC-53 下，追溯链靠 test-cases 衔接。
   - 观察三：「首轮失败」这件事本身，`test-run-log.jsonl` 有 6 处 fail / IDEMPOTENT 关键词命中，未逐行核对首轮失败记录，该点只确认了修复代码和规格一致。

## G5 抽查（2026-12-21）

抽查对象：`release-plan.md`，共 3 条，全部一致，不符 = 0。

1. 综合模式标题文案
   - 断言（:14）：试卷主标题「N年级综合口算题」、副标题固定为「全册综合」。
   - 信源：`DocxGenerator.java:32` `MIXED_SUB_TITLE = "全册综合"`；`:73` 综合时主标题 = `grade.getMixedName() + "口算题"`；`:74` 综合时副标题 = `MIXED_SUB_TITLE`；`Grade.java:62` `getMixedName()` 返回 `YEAR_CN_NAMES[year - 1] + "年级综合"`。
   - 结论：一致。
   - 限制：只核了题目卷；文件名前缀与页码命名未逐字核对。

2. 用例数
   - 断言（:6、:92）：54 个自动用例，JUnit 29 + 界面 25；42 条对账。
   - 信源：六份 `TEST-*.xml` 的 tests 为 2/17/2/7/1/25，前五份合计 29，加界面 25 = 54；`test-report.md:71` 通过 42、分母 42。
   - 结论：一致。
   - 限制：本次未重核 failures/errors/skipped（G4 已核为 0）；未逐条核 42 条对账映射；「新增 35 条」未核。

3. 薄包装脚本数量
   - 断言（:17）：5 个薄包装脚本，`tests/api` 下 2 个 Python、`tests/browser` 下 3 个 node。
   - 信源：`tests/` 实际文件 5 个，api 下 2 个 `.py`，browser 下 3 个 `.js`。
   - 结论：一致。
   - 限制：未读脚本内容，不确认确为「薄包装」。

未抽查：回滚方案、风险等级判断、`pom.xml` 改动描述。原定的「旧签名保留」在 release-plan 中并无该断言，故改抽第 3 条。
