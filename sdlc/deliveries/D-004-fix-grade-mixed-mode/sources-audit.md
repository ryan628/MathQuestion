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
        source_ref: src/main/java/com/mathquestion/ui/MainView.java:185,195,205
        excerpt: "185: this.gradeMixedMode = false; 195: this.gradeMixedMode = false; 205: this.gradeMixedMode = true;（紧随其后各有 selectedGrade = term1/term2/term1）"
        verdict: consistent
        note: "该行号 185/195 不在 decisions.md 信源清单的 MainView 行号列表内（清单只列 204-208 等），但内容属实；建议清单补登，不影响判定"
      - artifact: decisions.md
        assertion: "旧签名的调用点直接调用 6 处；DocxGenerator 旧签名内部委托在 :39/:48，Exporter 在 :50/:57（tasks.md 同口径）"
        source_ref: src/test/java/com/mathquestion/generator/AllFeaturesVerificationTest.java:69,75；ExporterTest.java:22,43；QuestionGeneratorTest.java:78,123
        excerpt: "测试中对 generateQuestionDocx / generateAnswerDocx / Exporter.export / Exporter.exportPages 的调用恰为 6 处（2+2+2）；DocxGenerator.java:39 generateQuestionDocxPages(...)、:48 generateAnswerDocxPages(...)；Exporter.java:50 return exportPages(...)、:57 return exportPages(..., false)"
        verdict: consistent
        note: null
      - artifact: tasks.md
        assertion: "Grade.java:42-48 构造只存 year/term/displayName/titleName/stageName，无「七年级」；year 字段在 Grade.java:36"
        source_ref: src/main/java/com/mathquestion/model/Grade.java:36,42-48
        excerpt: "36: private final int year;  42: Grade(int year, int term, String displayName, String titleName, String stageName) { ... this.stageName = stageName; }（枚举常量显示名均为「一年级上册」「七年级第一学期」形式，无「七年级综合」类访问器）"
        verdict: consistent
        note: null
      - artifact: tasks.md
        assertion: "全仓检索 Exporter.exportPages 在 src/main 仅 MainView.executeGenerate（MainView.java:476）一处调用；Exporter.java:79-81 为前缀拼装、:83/:88 为两次生成调用"
        source_ref: src/main/java/com/mathquestion/ui/MainView.java:476；src/main/java/com/mathquestion/generator/Exporter.java:79-88
        excerpt: "MainView.java:476 this.lastExportResult = Exporter.exportPages(outputDirectory, selectedGrade, selectedType, lastGeneratedPages, exportAnswer);  src/main 内其余 exportPages 出现处均为 Exporter.java 自身（:50、:56、:57、:71）；Exporter.java:79-81 String prefix = ... grade.getDisplayName() + \"_\"；:83 generateQuestionDocxPages；:88 generateAnswerDocxPages"
        verdict: consistent
        note: null
      - artifact: tasks.md
        assertion: "复用锚点：多页时在副标题后追加「（第 X 页 / 共 N 页）」的现有逻辑（DocxGenerator.java#L143-L145）；mainTitle/baseSubTitle 在 :61-62、答案卷 :79-82"
        source_ref: src/main/java/com/mathquestion/generator/DocxGenerator.java:61-62,79-82,143-145
        excerpt: "143: String subTitle = baseSubTitle; 144: if (totalPages > 1) { 145: subTitle = baseSubTitle + \"（第 \" + (pIdx + 1) + \" 页 / 共 \" + totalPages + \" 页）\"; }；61: mainTitle = grade.getTitleName() + \"口算题\"; 62: baseSubTitle = type.getName();"
        verdict: consistent
        note: null
  g4:
    state: todo
    audited_at: null
    evidence: []
  g5:
    state: todo
    audited_at: null
    evidence: []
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
