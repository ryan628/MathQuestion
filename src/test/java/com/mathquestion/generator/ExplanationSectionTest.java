package com.mathquestion.generator;

import com.mathquestion.model.Explanation;
import com.mathquestion.model.Explanation.Step;
import com.mathquestion.model.Question;
import com.mathquestion.model.QuestionType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import static com.mathquestion.generator.DocxReader.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * 答案表后面的详解段
 */
class ExplanationSectionTest {

    @TempDir
    Path dir;

    static final Question TAN30 = new Question("tan30°＝", "√3/3", new Explanation(
            List.of("锐角三角函数的定义", "30° 角的对边为 1 时，斜边为 2，邻边为 √3"),
            List.of(new Step("30° 角的对边为 1 时，斜边为 2，邻边为 √3，所以 tan30°＝1/√3＝√3/3", "锐角三角函数的定义"))));
    private static final Question THREE_STEPS = new Question("12×3＝", "36", new Explanation(List.of("依据甲", "依据乙"),
            List.of(new Step("第一步", "理由一"), new Step("第二步", "理由二"), new Step("第三步", "理由三"))));

    private Document answer(String name, QuestionType type, List<List<Question>> pages) throws Exception {
        return parse(Exporter.exportPages(dir.resolve(name).toFile(), type.getGrade(), type, pages, true, false, true).answerDocx());
    }

    private static List<List<Question>> pages(QuestionType type, int pageCount, int perPage) {
        QuestionGenerator gen = new QuestionGenerator(37L);
        List<List<Question>> pages = new ArrayList<>();
        for (int i = 0; i < pageCount; i++) pages.add(gen.generateBatch(type, perPage));
        return pages;
    }

    /** covers: SC-29 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-001 答案表在前、详解在后/paper-export/answer-explanation-export")
    void sectionFollowsSpec() throws Exception {
        List<List<Question>> pages = pages(QuestionType.G5T1_2, 2, 8);
        Document doc = answer("order", QuestionType.G5T1_2, pages);
        List<Element> body = body(doc), tables = all(doc.getDocumentElement(), "w:tbl");
        assertEquals(2, tables.size());
        for (int p = 0; p < 2; p++) {
            assertEquals(2, all(tables.get(p), "w:tr").size());
            List<Element> cells = all(tables.get(p), "w:tc");
            assertEquals(8, cells.size());
            for (int i = 0; i < 8; i++) assertTrue(text(cells.get(i)).endsWith(pages.get(p).get(i).getFullEquation()));
        }
        int lastTable = body.indexOf(tables.get(1));
        Element breaker = body.get(lastTable + 1);
        assertEquals("", text(breaker));
        assertEquals("20", attr(breaker, "w:spacing", "w:line"));
        assertEquals("exact", attr(breaker, "w:spacing", "w:lineRule"));
        assertNotNull(first(breaker, "w:sectPr"));
        assertNull(first(breaker, "w:cols"), "第一节是单栏");
        for (int i = 0; i <= lastTable + 1; i++) assertFalse(text(body.get(i)).contains("依据："));
        assertTrue(body.stream().skip(lastTable + 2).anyMatch(e -> text(e).startsWith("依据：")));
        Element end = body.get(body.size() - 1);
        assertEquals("w:sectPr", end.getNodeName());
        assertEquals("nextPage", attr(end, "w:type", "w:val"));
    }

    /** covers: SC-31 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-007 三页时按页分组/paper-export/answer-explanation-export")
    void groupedByPage() throws Exception {
        Document doc = answer("three", QuestionType.G5T1_2, pages(QuestionType.G5T1_2, 3, 20));
        assertEquals(60, details(doc).size());
        assertEquals(List.of("第 1 页，第 1 ~ 20 题", "第 2 页，第 1 ~ 20 题", "第 3 页，第 1 ~ 20 题"), groupTitles(doc));
        for (int p = 1; p <= 3; p++) {
            int page = p;
            assertEquals(20, details(doc).stream().filter(d -> d.page() == page).count());
        }
        List<Element> after = afterTables(doc);
        for (Element e : after) {
            if (text(e).startsWith("第 ")) {
                assertEquals(21, runs(e).get(0).size());
                assertNotNull(first(e, "w:b"));
                assertNotNull(first(e, "w:keepNext"));
            }
            assertNull(first(e, "w:br"), "详解里不能有分页符");
            assertTrue(e == after.get(0) || first(e, "w:sectPr") == null, "详解里不能再分节");
        }
    }

    /** covers: SC-31 */
    @Test
    @DisplayName("TC-API-BOUNDARY-002 只有一页时不写组标题/paper-export/answer-explanation-export")
    void singlePageHasNoGroupTitle() throws Exception {
        Document doc = answer("single", QuestionType.G5T1_2, pages(QuestionType.G5T1_2, 1, 20));
        List<Detail> details = details(doc);
        assertEquals(20, details.size());
        for (int i = 0; i < 20; i++) assertEquals(i + 1, details.get(i).number());
        assertEquals(List.of(), groupTitles(doc));
        assertFalse(text(doc.getDocumentElement()).contains("共 1 页"));
    }

    /** covers: SC-32, SC-37, SC-21 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-008 详解里的分数上下排/paper-export/answer-explanation-export")
    void fractionsAreStacked() throws Exception {
        Detail d = details(answer("tan", QuestionType.G9T1_3, List.of(List.of(TAN30)))).get(0);
        assertEquals(List.of("√3/3"), fractions(d.paragraphs().get(0)));
        assertEquals(List.of(), fractions(d.paragraphs().get(1)));
        assertEquals(List.of("1/√3", "√3/3"), fractions(d.paragraphs().get(2)));
        for (Element p : d.paragraphs()) {
            assertEquals(0, all(p, "m:oMathPara").size());
            assertEquals(all(p, "m:f").size(), all(p, "m:oMath").size(), "每个分数单独一个公式");
            for (Run r : runs(p)) {
                if (r.math()) {
                    assertEquals(24, r.size());
                    assertTrue(r.nor());
                    assertFalse(r.text().matches(".*[\\u4e00-\\u9fa5].*"));
                } else {
                    assertFalse(r.text().contains("/"));
                }
            }
        }
    }

    private static List<String> fractions(Element p) {
        return all(p, "m:f").stream().map(DocxReader::text).toList();
    }

    /** covers: SC-32 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-009 详解里的乘方用上标/paper-export/answer-explanation-export")
    void powersUseSuperscript() throws Exception {
        Question q = new Question("(-2)³＝", "-8", new Explanation(List.of("乘方的意义"), List.of(new Step("(-2)³＝(-2)×(-2)×(-2)＝-8", "乘方的意义"))));
        Document doc = answer("power", QuestionType.G7T1_4, List.of(List.of(q)));
        assertTrue(text(first(doc.getDocumentElement(), "w:tbl")).contains("(-2)³"));
        Detail d = details(doc).get(0);
        assertTrue(d.equation().contains("(-2)³"));
        assertTrue(d.steps().get(0).contains("(-2)³"));
        for (Element p : d.paragraphs()) assertFalse(text(p).contains("^") || text(p).contains("(-2)3"));
    }

    /** covers: SC-37, SC-20 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-015 016 018 等式、依据、步骤依次排列，颜色和段落设置正确/paper-export/answer-explanation-export")
    void questionLayout() throws Exception {
        Document doc = answer("layout", QuestionType.G5T1_2, List.of(List.of(THREE_STEPS, TAN30)));
        List<Detail> details = details(doc);
        assertEquals(2, details.size());
        assertEquals(List.of("1. 12×3＝36", "依据：依据甲；依据乙", "① 第一步（理由一）", "② 第二步（理由二）", "③ 第三步（理由三）"),
                details.get(0).paragraphs().stream().map(DocxReader::text).toList());
        assertEquals("2.tan30°＝√3/3", details.get(1).equation());
        for (Detail d : details) {
            for (int i = 0; i < d.paragraphs().size(); i++) {
                Element p = d.paragraphs().get(i);
                boolean last = i == d.paragraphs().size() - 1;
                assertEquals(!last, first(p, "w:keepNext") != null, "与下段同页: " + text(p));
                assertNotNull(first(p, "w:keepLines"));
                for (Run r : runs(p)) {
                    if (i == 0) assertEquals("B22222", r.color());
                    else assertTrue(r.black(), r.text());
                    if (!r.math()) assertEquals(i == 0 ? 19 : 18, r.size());
                }
                if (i == 0) {
                    assertEquals("60", attr(p, "w:spacing", "w:before"));
                    assertEquals(List.of("w:keepNext", "w:keepLines", "w:spacing"), NumberedTableTest.children(first(p, "w:pPr")));
                } else {
                    assertEquals("200", attr(p, "w:ind", "w:left"));
                    List<String> order = new ArrayList<>(List.of("w:keepNext", "w:keepLines", "w:spacing", "w:ind"));
                    order.retainAll(NumberedTableTest.children(first(p, "w:pPr")));
                    assertEquals(order, NumberedTableTest.children(first(p, "w:pPr")));
                }
            }
        }
    }

    /** covers: SC-37 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-017 详解分两栏/paper-export/answer-explanation-export")
    void twoColumns() throws Exception {
        Document doc = answer("cols", QuestionType.G5T1_2, pages(QuestionType.G5T1_2, 1, 20));
        List<Element> sections = all(doc.getDocumentElement(), "w:sectPr");
        assertEquals(2, sections.size());
        sections.forEach(NumberedTableTest::assertPaper);
        assertNull(first(sections.get(0), "w:cols"));
        assertEquals("2", attr(sections.get(1), "w:cols", "w:num"));
        assertEquals("400", attr(sections.get(1), "w:cols", "w:space"));
        assertEquals("1", attr(sections.get(1), "w:cols", "w:sep"));
        assertEquals(List.of("w:type", "w:pgSz", "w:pgMar", "w:cols"), NumberedTableTest.children(sections.get(1)));
    }

    /** covers: (EXT) */
    @Test
    @DisplayName("TC-API-EXCEPTION-001 某道题没有详解时仍能导出/paper-export/answer-explanation-export")
    void questionWithoutExplanationKeepsEquation() throws Exception {
        PrintStream old = System.err;
        ByteArrayOutputStream log = new ByteArrayOutputStream();
        Document doc, paper;
        try {
            System.setErr(new PrintStream(log, true, StandardCharsets.UTF_8));
            Exporter.ExportResult r = Exporter.exportPages(dir.resolve("none").toFile(), QuestionType.G5T1_2.getGrade(), QuestionType.G5T1_2,
                    List.of(List.of(THREE_STEPS, new Question("3＋5＝", "8"), THREE_STEPS)), true, false, true);
            doc = parse(r.answerDocx());
            paper = parse(r.questionDocx());
        } finally {
            System.setErr(old);
        }
        List<Detail> details = details(doc);
        assertEquals(List.of("1. 12×3＝36", "2. 3＋5＝8", "3. 12×3＝36"), details.stream().map(Detail::equation).toList());
        assertEquals(List.of(5, 1, 5), details.stream().map(d -> d.paragraphs().size()).toList());
        assertNull(first(details.get(1).paragraphs().get(0), "w:keepNext"));
        for (Document d : List.of(paper, doc)) {
            List<Element> cells = all(first(d.getDocumentElement(), "w:tbl"), "w:tc");
            for (int i = 0; i < 3; i++) assertTrue(text(cells.get(i)).startsWith((i + 1) + ". "));
        }
        assertTrue(log.toString(StandardCharsets.UTF_8).contains("3＋5＝"));
    }
}
