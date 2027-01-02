package com.mathquestion.generator;

import com.mathquestion.model.Explanation;
import com.mathquestion.model.Grade;
import com.mathquestion.model.Question;
import com.mathquestion.model.QuestionType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import java.io.File;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static com.mathquestion.generator.DocxReader.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * 带题号的试卷和答案表；不带详解时与改动前相同
 */
class NumberedTableTest {

    private static final double CELL = 118.95;

    @TempDir
    Path dir;

    private Exporter.ExportResult export(String name, QuestionType type, List<List<Question>> pages, boolean explanation) throws Exception {
        return Exporter.exportPages(dir.resolve(name).toFile(), type.getGrade(), type, pages, true, false, explanation);
    }

    private static List<Question> batch(QuestionType type, int count) {
        return new QuestionGenerator(30L).generateBatch(type, count);
    }

    /** covers: SC-33 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-010 011 不带详解时与改动前完全相同/paper-export/answer-explanation-export")
    void numberedAndPlainTablesFollowSpec() throws Exception {
        for (int[] group : BaselineCompareTest.DOC_GROUPS) {
            List<List<Question>> pages = new ArrayList<>();
            for (List<Question> page : BaselineCompareTest.fixedPages(group[0], group[1])) {
                pages.add(page.stream().map(q -> new Question(q.getExpression(), q.getAnswer(),
                        new Explanation(List.of("依据甲"), List.of(new Explanation.Step("第一步", "依据甲"))))).toList());
            }
            File only = dir.resolve("only" + group[0] + "x" + group[1]).toFile();
            Exporter.ExportResult paper = Exporter.exportPages(only, Grade.GRADE5_TERM1, QuestionType.G5T1_2, pages, false, false, false);
            assertNull(paper.answerDocx());
            assertEquals(1, only.list().length);
            assertSameAsBaseline(group, "paper", paper.questionDocx());

            Exporter.ExportResult both = Exporter.exportPages(dir.resolve("both" + group[0] + "x" + group[1]).toFile(),
                    Grade.GRADE5_TERM1, QuestionType.G5T1_2, pages, true, false, false);
            assertSameAsBaseline(group, "paper", both.questionDocx());
            assertSameAsBaseline(group, "answer", both.answerDocx());
            String answer = BaselineCompareTest.documentXml(both.answerDocx());
            assertFalse(answer.contains("依据：") || answer.contains("w:cols"));
        }
    }

    private static void assertSameAsBaseline(int[] group, String kind, File docx) throws Exception {
        assertEquals(BaselineCompareTest.readBaseline(BaselineCompareTest.docFile(group, kind)),
                BaselineCompareTest.documentXml(docx), group[0] + "x" + group[1] + " " + kind);
    }

    /** covers: SC-36 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-014 一百题沿用紧凑排版/paper-export/answer-explanation-export")
    void hundredQuestionsStayCompact() throws Exception {
        List<List<Question>> pages = List.of(batch(QuestionType.G5T1_2, 100));
        Document with = parse(export("with", QuestionType.G5T1_2, pages, true).questionDocx());
        Document without = parse(export("without", QuestionType.G5T1_2, pages, false).questionDocx());
        List<Element> rows = all(with.getDocumentElement(), "w:tr");
        assertEquals(25, rows.size());
        for (Element row : rows) {
            assertEquals("500", attr(row, "w:trHeight", "w:val"));
            assertEquals("exact", attr(row, "w:trHeight", "w:hRule"));
        }
        assertEquals(Set.of(19), sizes(with.getDocumentElement(), 0));
        for (int i = 0; i < 3; i++) assertTrue(body(with).get(i).isEqualNode(body(without).get(i)), "标题或信息栏变了: " + i);
        assertTrue(text(body(with).get(2)).startsWith("班级："));
        assertPaper(all(with.getDocumentElement(), "w:sectPr").get(0));
    }

    static void assertPaper(Element section) {
        assertEquals("11906", attr(section, "w:pgSz", "w:w"));
        assertEquals("16838", attr(section, "w:pgSz", "w:h"));
        for (String side : List.of("top", "bottom")) assertEquals("800", attr(section, "w:pgMar", "w:" + side));
        for (String side : List.of("left", "right")) assertEquals("1134", attr(section, "w:pgMar", "w:" + side));
    }

    /** 第几个表格里普通文字的字号（分子分母除外） */
    private static Set<Integer> sizes(Element root, int table) {
        Set<Integer> set = new HashSet<>();
        for (Run r : runs(all(root, "w:tbl").get(table))) if (!inFraction(r)) set.add(r.size());
        return set;
    }

    static boolean inFraction(Run r) {
        return List.of("m:num", "m:den").contains(r.element().getParentNode().getNodeName());
    }

    /** covers: SC-30, SC-18, SC-19 */
    @Test
    @DisplayName("TC-API-BOUNDARY-001 分数题的题号为正体并靠左/paper-export/answer-explanation-export")
    void fractionCellsKeepUprightNumber() throws Exception {
        QuestionType type = QuestionType.G5T2_2;
        assertEquals("异分母分数加法口算", type.getName());
        List<Question> page = new ArrayList<>(batch(type, 19));
        page.add(new Question("(1/2＋1/4)×8＝", "6"));
        Exporter.ExportResult r = export("fraction", type, List.of(page), true);
        for (File f : List.of(r.questionDocx(), r.answerDocx())) {
            boolean answer = f.equals(r.answerDocx());
            List<Element> cells = all(all(parse(f).getDocumentElement(), "w:tbl").get(0), "w:tc");
            assertEquals(20, cells.size());
            for (int i = 0; i < 20; i++) {
                Element cell = cells.get(i);
                assertEquals(1, all(cell, "m:oMathPara").size());
                assertEquals(1, all(cell, "m:oMath").size());
                assertEquals("left", attr(first(cell, "m:oMathParaPr"), "m:jc", "m:val"));
                Run number = runs(cell).get(0);
                assertEquals((i + 1) + (i < 19 ? ". " : "."), number.text());
                assertTrue(number.nor());
                if (i < 19) assertEquals("preserve", first(number.element(), "m:t").getAttribute("xml:space"));
                assertFalse(all(cell, "m:f").isEmpty());
                for (Run run : runs(cell)) {
                    assertEquals(inFraction(run) ? 21 : 22, run.size());
                    assertEquals(answer ? "B22222" : "", run.color());
                    assertFalse(run.text().contains("/"));
                }
                Question q = page.get(i);
                assertEquals(number.text() + (answer ? q.getFullEquation() : q.getExpression()), text(cell));
            }
        }
    }

    /** covers: SC-35 */
    @Test
    @DisplayName("TC-API-BOUNDARY-005 011 顶点坐标题只缩小它所在那一页的答案表/paper-export/answer-explanation-export")
    void onlyWidePagesShrink() throws Exception {
        QuestionType vertexType = byName("二次函数顶点坐标口算"), squareType = byName("完全平方公式口算展开");
        List<Question> vertex = batch(vertexType, 200), square = batch(squareType, 200);
        assertEquals(105.26, widest(vertex, false), 0.01);
        assertEquals(123.88, widest(vertex, true), 0.01);
        assertEquals(117.36, widest(vertex, true) / 9.5 * 9, 0.01);

        Exporter.ExportResult one = export("one", vertexType, List.of(vertex), true);
        assertEquals(Set.of(19), sizes(parse(one.questionDocx()).getDocumentElement(), 0));
        assertEquals(Set.of(18), sizes(parse(one.answerDocx()).getDocumentElement(), 0));

        Exporter.ExportResult two = export("two", vertexType, List.of(vertex, square), true);
        Element paper = parse(two.questionDocx()).getDocumentElement(), answer = parse(two.answerDocx()).getDocumentElement();
        assertEquals(Set.of(19), sizes(paper, 0));
        assertEquals(Set.of(19), sizes(paper, 1));
        assertEquals(Set.of(18), sizes(answer, 0));
        assertEquals(Set.of(19), sizes(answer, 1));
    }

    static QuestionType byName(String name) {
        for (QuestionType t : QuestionType.values()) if (t.getName().equals(name)) return t;
        throw new AssertionError("没有这个题型: " + name);
    }

    /** covers: SC-35 */
    @Test
    @DisplayName("TC-API-BOUNDARY-006 宽度刚好放得下和刚好放不下/paper-export/answer-explanation-export")
    void widthLimitIsExact() throws Exception {
        String fits = "12.5＋(128＋375)＋2468＝", over = "12.5×24＋36×125＋2468＝";
        assertEquals(12.52, width("1. " + fits), 0.0001);
        assertEquals(12.54, width("1. " + over), 0.0001);
        assertTrue(12.52 * 9.5 <= CELL && 12.54 * 9.5 > CELL);
        assertEquals(Set.of(19), sizes(parse(export("fits", QuestionType.G5T1_2, List.of(filled(fits)), true).questionDocx()).getDocumentElement(), 0));
        assertEquals(Set.of(18), sizes(parse(export("over", QuestionType.G5T1_2, List.of(filled(over)), true).questionDocx()).getDocumentElement(), 0));
    }

    private static List<Question> filled(String first) {
        List<Question> list = new ArrayList<>(List.of(new Question(first, "0")));
        while (list.size() < 80) list.add(new Question("1＋1＝", "2"));
        return list;
    }

    /** covers: SC-35 */
    @Test
    @DisplayName("TC-API-BOUNDARY-007 二百题仍是每行四题/paper-export/answer-explanation-export")
    void twoHundredQuestionsKeepFourColumns() throws Exception {
        QuestionType type = byName("完全平方公式口算展开");
        Exporter.ExportResult r = export("200", type, List.of(batch(type, 200)), true);
        for (File f : List.of(r.questionDocx(), r.answerDocx())) {
            List<Element> tables = all(parse(f).getDocumentElement(), "w:tbl");
            assertEquals(1, tables.size());
            Element table = tables.get(0);
            List<Element> rows = all(table, "w:tr");
            assertEquals(50, rows.size());
            for (Element row : rows) {
                assertEquals("500", attr(row, "w:trHeight", "w:val"));
                assertEquals("exact", attr(row, "w:trHeight", "w:hRule"));
                assertEquals(4, all(row, "w:tc").size());
            }
            assertEquals("9636", attr(table, "w:tblW", "w:w"));
            assertEquals("fixed", attr(table, "w:tblLayout", "w:type"));
            assertEquals(List.of("2409", "2409", "2409", "2409"), all(table, "w:gridCol").stream().map(e -> e.getAttribute("w:w")).toList());
            Element margins = first(table, "w:tblCellMar");
            assertEquals("30", attr(margins, "w:left", "w:w"));
            assertEquals("0", attr(margins, "w:right", "w:w"));
            List<Element> cells = all(table, "w:tc");
            for (Element cell : cells) {
                assertEquals("2409", attr(cell, "w:tcW", "w:w"));
                assertNotNull(first(cell, "w:noWrap"));
                assertFalse(text(cell).isEmpty());
            }
            assertTrue(text(cells.get(199)).startsWith("200."));
        }
    }

    /** 元素先后顺序按 ALG-003 */
    @Test
    @DisplayName("带题号表格的元素顺序符合规格")
    void elementOrderFollowsSpec() throws Exception {
        File answer = export("order", QuestionType.G5T1_2, List.of(batch(QuestionType.G5T1_2, 5)), true).answerDocx();
        Element table = first(parse(answer).getDocumentElement(), "w:tbl");
        assertEquals(List.of("w:tblW", "w:jc", "w:tblBorders", "w:tblLayout", "w:tblCellMar"), children(first(table, "w:tblPr")));
        assertEquals(List.of("w:tcW", "w:noWrap", "w:vAlign"), children(first(table, "w:tcPr")));
        assertEquals(List.of("w:rFonts", "w:color", "w:sz", "w:szCs"), children(first(table, "w:rPr")));
        assertEquals(8, all(table, "w:tc").size(), "最后一行要补齐四格");
    }

    static List<String> children(Element e) {
        List<String> list = new ArrayList<>();
        for (var c = e.getFirstChild(); c != null; c = c.getNextSibling()) if (c instanceof Element x) list.add(x.getNodeName());
        return list;
    }

    /** covers: SC-35 */
    @Test
    @DisplayName("TC-API-BOUNDARY-008 其他最长的题型不缩小/paper-export/answer-explanation-export")
    void otherLongQuestionsKeepSize() throws Exception {
        List<Question> page = new ArrayList<>();
        for (int i = 0; i < 100; i++) {
            page.add(new Question("24×3/4＋24×1/4＝", "24"));
            page.add(new Question("(x＋5)²＝", "x²＋10x＋25"));
        }
        assertEquals(106.97, width("199. 24×3/4＋24×1/4＝24") * 9.5, 0.01);
        assertEquals(105.83, width("200.(x＋5)²＝x²＋10x＋25") * 9.5, 0.01);
        Exporter.ExportResult r = export("long", QuestionType.G5T1_2, List.of(page), true);
        for (File f : List.of(r.questionDocx(), r.answerDocx())) assertEquals(Set.of(19), sizes(parse(f).getDocumentElement(), 0));
    }

    // ---------- 按规格的字宽表估算宽度，不调用产品代码 ----------

    static double widest(List<Question> page, boolean answer) {
        double max = 0;
        for (int i = 0; i < page.size(); i++) {
            Question q = page.get(i);
            max = Math.max(max, width(number(i + 1, q.getExpression()) + (answer ? q.getFullEquation() : q.getExpression())));
        }
        return max * 9.5;
    }

    static String number(int n, String expression) {
        return n + "." + (Character.isDigit(expression.charAt(0)) ? " " : "");
    }

    static double width(String text) {
        Matcher m = Pattern.compile("([\\w√±²³⁴⁵⁶⁷⁸⁹⁺⁻]+)/([\\w²³⁴⁵⁶⁷⁸⁹⁺⁻]+)").matcher(text);
        double sum = 0;
        int last = 0;
        while (m.find()) {
            sum += plain(text.substring(last, m.start())) + Math.max(plain(m.group(1)), plain(m.group(2)));
            last = m.end();
        }
        sum += plain(text.substring(last));
        if (text.contains("/")) for (char c : text.toCharArray()) if ("＋－×÷＝·".indexOf(c) >= 0) sum += 0.5;
        return sum;
    }

    private static double plain(String s) {
        double sum = 0;
        for (char c : s.toCharArray()) {
            if (c >= 0x2E80) sum += 1;
            else if (" .,:|it".indexOf(c) >= 0) sum += 0.28;
            else if ("()[]s⁰¹²³⁴⁵⁶⁷⁸⁹⁺⁻⁽⁾ᵐⁿˣʸ".indexOf(c) >= 0) sum += 0.34;
            else if ("×÷±√∛·°".indexOf(c) >= 0) sum += 0.6;
            else if (c == 'm' || c == '%') sum += 0.84;
            else sum += 0.5;
        }
        return sum;
    }
}
