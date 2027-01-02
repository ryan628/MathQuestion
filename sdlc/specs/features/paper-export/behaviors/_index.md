# 试卷 DOCX 导出（paper-export） — 行为规格索引

> 将分页组织的口算题目导出为规范排版的 Word 试卷 `口算题.docx`（原生 OpenXML）

## Rule 索引

| 文件 | Rule | Scenario 数 | 守护机制 | 状态 |
|------|------|-------------|---------|------|
| [export-paper-docx.gherkin](export-paper-docx.gherkin) | 导出试卷文档 | 7 | 无（单测 QuestionGeneratorTest.testExporter / testMultiPageExporterMiddleSchool） | stable |
| [docx-layout-and-pagination.gherkin](docx-layout-and-pagination.gherkin) | 试卷排版与分页 | 10 | 无（单测 AllFeaturesVerificationTest.testDocxSinglePageStrictConstraint） | stable |
| [docx-math-rendering.gherkin](docx-math-rendering.gherkin) | 分数的数学排版与答案着色 | 5 | 无 | stable |
| [answer-export.gherkin](answer-export.gherkin) | 可选导出答案文档与按年级命名 | 6 | 无（单测 ExporterTest） | stable |
| [answer-explanation-export.gherkin](answer-explanation-export.gherkin) | 带详解的答案文档 | 9 | 无 | draft |

**总计**: 5 Rules, 37 Scenarios

字段说明：
- **守护机制**: 该 Rule 由哪个 hook/guard 实施（便于实现时定位，无则留空）
- **状态**: `draft` | `stable` | `deprecated`

## 信源清单

<!-- sources-manifest:begin -->
### adopt @ 2026-12-15

- code: `src/main/java/com/mathquestion/generator/Exporter.java`, `generator/DocxGenerator.java`
- code tests: `src/test/java/com/mathquestion/generator/QuestionGeneratorTest.java`, `AllFeaturesVerificationTest.java`

### feat-answer-explanation @ 2026-12-26

- backlog：`sdlc/backlog/feat-answer-explanation/stories.md#US-02`
<!-- sources-manifest:end -->
