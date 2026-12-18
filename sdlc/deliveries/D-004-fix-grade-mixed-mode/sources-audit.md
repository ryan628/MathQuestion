---
schema_version: 1
phases:
  g1:
    state: todo
    audited_at: null
    evidence: []
  g2:
    state: done
    audited_at: "2026-12-18T07:40:00Z"
    evidence:
      - artifact: scope.md
        assertion: "code：Exporter.java:79-83（文件名前缀拼装）"
        source_ref: "src/main/java/com/mathquestion/generator/Exporter.java:79-83"
        excerpt: "String prefix = (grade != null && grade.getDisplayName() != null && !grade.getDisplayName().isEmpty())"
        verdict: consistent
        note: "初查时清单写的是 82-84，抽查员判 mismatch（前缀赋值实际在 79-81 行）；已把 scope.md 与 design-digest.md 的行号改为 79-83，主 agent 逐行复核源文件后一致。"
      - artifact: scope.md
        assertion: "现状：综合模式入口将所选学期与题型置为「该年级上册 + 上册第一个题型」（MainView.java:204）"
        source_ref: "src/main/java/com/mathquestion/ui/MainView.java:206-208"
        excerpt: "this.selectedGrade = term1;"
        verdict: consistent
        note: "行号 204 是 setOnAction 起点，赋值在 206、208 行，属宽松引用，语义一致；主 agent 复核源文件一致。"
      - artifact: scope.md
        assertion: "现状：导出文件名 七年级上册_口算题.docx、主标题「七年级第一学期口算题」、副标题「有理数加法（含负数）」"
        source_ref: "sdlc/backlog/fix-grade-mixed-mode/_index.md:117"
        excerpt: "缺陷实锤：2026-12-17 用户桌面截图 `七年级上册_口算题.docx` / `七年级上册_答案.docx`，解包确认标题\"七年级第一学期口算题\"、副标题\"有理数加法（含负数）\""
        verdict: consistent
        note: "初查时清单只指向 stories.md 的「实证：桌面 docx 解包」标签，取值出处写错位置，抽查员判 unattributed；已在 scope.md 信源清单补引 backlog _index.md 第 117 行，主 agent 复核该行原文一致。"
override: null
---

# 信源校验审计（sources audit）

## Summary

G2 信源校验：机械校验（`sources-manifest.js check --gate g2`）通过，应读集 13/13 覆盖、清单条目格式无缺失；语义抽查 3 条断言，初查 1 条 mismatch、1 条 unattributed、1 条 consistent，两处问题已在 scope.md 修正并由主 agent 复核源文件后改判 consistent。
