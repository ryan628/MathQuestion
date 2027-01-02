package com.mathquestion.generator;

import com.mathquestion.model.Explanation;
import com.mathquestion.model.Explanation.Step;
import com.mathquestion.model.Grade;
import com.mathquestion.model.Question;
import com.mathquestion.model.QuestionType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static com.mathquestion.generator.DocxReader.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * 导出时选择带详解：文件、题号对应和颜色
 */
class ExportWithExplanationTest {

    @TempDir
    Path dir;

    private static final Question PLAIN = question("3＋5＝", "8", "加法的意义", "3＋5＝8");
    private static final Question FRACTION = question("1/2＋1/4＝", "3/4", "异分母分数加法的法则", "1/2＋1/4＝2/4＋1/4＝3/4");
    private static final Question DECIMAL = question("0.5×4＝", "2", "小数乘法的计算法则", "0.5×4＝1/2×4＝2");

    private static Question question(String expression, String answer, String basis, String step) {
        return new Question(expression, answer, new Explanation(List.of(basis), List.of(new Step(step, basis))));
    }

    private Exporter.ExportResult export(String name, QuestionType type, List<List<Question>> pages, boolean explanation) throws Exception {
        return Exporter.exportPages(dir.resolve(name).toFile(), type.getGrade(), type, pages, true, false, explanation);
    }

    /** covers: SC-29 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-002 仍是一个答案文件且文件名不变/paper-export/answer-explanation-export")
    void fileNamesStayTheSame() throws Exception {
        List<List<Question>> pages = List.of(new QuestionGenerator(29L).generateBatch(QuestionType.G5T1_2, 20));
        for (boolean explanation : new boolean[]{true, false}) {
            Exporter.ExportResult r = export("names" + explanation, QuestionType.G5T1_2, pages, explanation);
            String[] files = r.questionDocx().getParentFile().list();
            assertEquals(Set.of("五年级上册_口算题.docx", "五年级上册_答案.docx"), new HashSet<>(Arrays.asList(files)));
            assertEquals(2, files.length);
            assertEquals("五年级上册_口算题.docx", r.questionDocx().getName());
            assertEquals("五年级上册_答案.docx", r.answerDocx().getName());
            assertEquals(1, r.totalPages());
            assertEquals(20, r.totalQuestions());
        }
    }

    /** covers: SC-30, SC-31 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-004 005 每页题号从 1 开始，三处都写明第几页/paper-export/answer-explanation-export")
    void exportsPaperAndAnswerWithMatchingNumbers() throws Exception {
        List<Question> cycle = List.of(question("3.82－2.07＝", "1.75", "甲", "一"), question("(x＋5)²＝", "x²＋10x＋25", "甲", "一"),
                question("a²·a³＝", "a⁵", "甲", "一"), question("-3－(-8)＝", "5", "甲", "一"));
        List<List<Question>> three = new ArrayList<>();
        for (int p = 0; p < 3; p++) {
            List<Question> page = new ArrayList<>();
            for (int i = 0; i < 20; i++) page.add(cycle.get(i % 4));
            three.add(page);
        }
        Exporter.ExportResult r = export("three", QuestionType.G5T1_2, three, true);
        checkNumbers(r, three);
        List<String> firstRow = cellsOf(parse(r.questionDocx()), 1).subList(0, 4);
        assertEquals(List.of("1. 3.82－2.07＝", "2.(x＋5)²＝", "3.a²·a³＝", "4.-3－(-8)＝"), firstRow);

        for (File f : List.of(r.questionDocx(), r.answerDocx())) {
            List<String> subtitles = body(parse(f)).stream().map(DocxReader::text).filter(t -> t.startsWith("两位小数加法口算")).toList();
            assertEquals(List.of("两位小数加法口算（第 1 页 / 共 3 页）", "两位小数加法口算（第 2 页 / 共 3 页）", "两位小数加法口算（第 3 页 / 共 3 页）"), subtitles);
        }
        assertEquals(List.of("第 1 页，第 1 ~ 20 题", "第 2 页，第 1 ~ 20 题", "第 3 页，第 1 ~ 20 题"), groupTitles(parse(r.answerDocx())));

        List<Question> one = new ArrayList<>();
        while (one.size() < 76) one.add(question("1＋1＝", "2", "甲", "一"));
        one.addAll(List.of(cycle.get(3), question("(a＋b)²＝", "a²＋2ab＋b²", "甲", "一"), cycle.get(0)));
        Exporter.ExportResult single = export("one", QuestionType.G5T1_2, List.of(one), true);
        checkNumbers(single, List.of(one));
        List<String> cells = cellsOf(parse(single.questionDocx()), 0);
        assertEquals(List.of("77.-3－(-8)＝", "78.(a＋b)²＝", "79. 3.82－2.07＝"), cells.subList(76, 79));
    }

    /** covers: SC-30 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-006 凭页码和题号只能找到一道题/paper-export/answer-explanation-export")
    void pageAndNumberFindOneQuestion() throws Exception {
        List<List<Question>> pages = new ArrayList<>();
        for (int p = 0; p < 3; p++) {
            List<Question> page = new ArrayList<>();
            for (int i = 0; i < 20; i++) {
                int n = p * 20 + i;
                page.add(question((n + 100) + "＋1＝", String.valueOf(n + 101), "依据" + n, "步骤" + n));
            }
            pages.add(page);
        }
        Exporter.ExportResult r = export("unique", QuestionType.G5T1_2, pages, true);
        checkNumbers(r, pages);
        List<Detail> details = details(parse(r.answerDocx()));
        for (int n = 0; n < 60; n++) {
            assertEquals("依据：依据" + n, details.get(n).bases());
            assertEquals(List.of("① 步骤" + n + "（依据" + n + "）"), details.get(n).steps());
        }
    }

    private static List<String> cellsOf(Document doc, int table) {
        return all(all(doc.getDocumentElement(), "w:tbl").get(table), "w:tc").stream().map(DocxReader::text).filter(t -> !t.isEmpty()).toList();
    }

    /** 三处的题号文本相同，去掉题号后就是这道题 */
    private static void checkNumbers(Exporter.ExportResult r, List<List<Question>> pages) throws Exception {
        Document paper = parse(r.questionDocx()), answer = parse(r.answerDocx());
        List<Detail> details = details(answer);
        int k = 0;
        for (int p = 0; p < pages.size(); p++) {
            List<String> a = cellsOf(paper, p), b = cellsOf(answer, p);
            assertEquals(pages.get(p).size(), a.size());
            assertEquals(pages.get(p).size(), b.size());
            for (int i = 0; i < pages.get(p).size(); i++) {
                Question q = pages.get(p).get(i);
                String number = (i + 1) + "." + (Character.isDigit(q.getExpression().charAt(0)) ? " " : "");
                assertEquals(number + q.getExpression(), a.get(i));
                assertEquals(number + q.getFullEquation(), b.get(i));
                assertEquals(p + 1, details.get(k).page());
                assertEquals(number + q.getFullEquation(), details.get(k++).equation());
            }
        }
        assertEquals(k, details.size());
        for (Document doc : List.of(paper, answer)) {
            for (Element t : all(doc.getDocumentElement(), "w:t")) {
                if (t.getTextContent().matches("\\d+\\. .*")) assertEquals("preserve", t.getAttribute("xml:space"));
            }
        }
    }

    /** covers: SC-33 */
    @Test
    @DisplayName("TC-API-BOUNDARY-003 只传详解不导答案时没有题号/paper-export/answer-explanation-export")
    void explanationNeedsAnswerExport() throws Exception {
        List<List<Question>> pages = explained(20, 1);
        String[] xml = new String[2];
        for (int i = 0; i < 2; i++) {
            Exporter.ExportResult r = Exporter.exportPages(dir.resolve("need" + i).toFile(), Grade.GRADE5_TERM1, QuestionType.G5T1_2, pages, false, false, i == 0);
            assertNull(r.answerDocx());
            assertEquals(1, r.questionDocx().getParentFile().list().length);
            xml[i] = BaselineCompareTest.documentXml(r.questionDocx());
            assertEquals(pages.get(0).stream().map(Question::getExpression).toList(), cellTexts(r.questionDocx()));
        }
        assertEquals(xml[1], xml[0]);
    }

    private static List<List<Question>> explained(int perPage, int count) {
        List<List<Question>> pages = new ArrayList<>();
        for (List<Question> page : BaselineCompareTest.fixedPages(perPage, count)) {
            pages.add(page.stream().map(q -> question(q.getExpression(), q.getAnswer(), "甲", "一")).toList());
        }
        return pages;
    }

    /** covers: SC-33 */
    @Test
    @DisplayName("TC-API-BOUNDARY-004 原签名等价于不带详解/paper-export/answer-explanation-export")
    void oldSignaturesMeanNoExplanation() throws Exception {
        List<List<Question>> pages = explained(20, 2);
        Grade g = Grade.GRADE5_TERM1;
        QuestionType t = QuestionType.G5T1_2;
        Exporter.ExportResult a = Exporter.exportPages(dir.resolve("old").toFile(), g, t, pages, true, false);
        Exporter.ExportResult b = Exporter.exportPages(dir.resolve("new").toFile(), g, t, pages, true, false, false);
        assertEquals(BaselineCompareTest.documentXml(a.questionDocx()), BaselineCompareTest.documentXml(b.questionDocx()));
        assertEquals(BaselineCompareTest.documentXml(a.answerDocx()), BaselineCompareTest.documentXml(b.answerDocx()));

        File x = dir.resolve("x.docx").toFile(), y = dir.resolve("y.docx").toFile();
        DocxGenerator.generateQuestionDocxPages(x, g, t, pages, false);
        DocxGenerator.generateQuestionDocxPages(y, g, t, pages, false, false);
        assertEquals(BaselineCompareTest.documentXml(x), BaselineCompareTest.documentXml(y));
        DocxGenerator.generateAnswerDocxPages(x, g, t, pages, false);
        DocxGenerator.generateAnswerDocxPages(y, g, t, pages, false, false);
        assertEquals(BaselineCompareTest.documentXml(x), BaselineCompareTest.documentXml(y));
    }

    /** covers: (EXT) */
    @Test
    @DisplayName("TC-API-EXCEPTION-002 带详解导出时目录建不了/paper-export/answer-explanation-export")
    void reportsDirectoryFailure() throws Exception {
        File file = dir.resolve("plain.txt").toFile();
        assertTrue(file.createNewFile());
        File target = new File(file, "sub");
        IOException e = assertThrows(IOException.class, () -> Exporter.exportPages(target, Grade.GRADE5_TERM1, QuestionType.G5T1_2, explained(20, 1), true, false, true));
        assertEquals("无法创建输出目录: " + target.getAbsolutePath(), e.getMessage());
        assertArrayEquals(new String[]{"plain.txt"}, dir.toFile().list());
    }

    // ---------- 颜色（docx-math-rendering 分片） ----------

    private Document answer(String name, boolean explanation, Question... questions) throws Exception {
        return parse(export(name, QuestionType.G9T1_3, List.of(List.of(questions)), explanation).answerDocx());
    }

    private static void allRed(Element e) {
        for (Run r : runs(e)) assertEquals("B22222", r.color(), r.text());
    }

    private static void allBlack(Element e) {
        for (Run r : runs(e)) assertTrue(r.black(), r.text());
    }

    /** covers: SC-20 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-004 005 普通等式深红，依据和步骤黑色/paper-export/docx-math-rendering")
    void plainEquationColors() throws Exception {
        for (boolean explanation : new boolean[]{false, true}) {
            Document doc = answer("plain" + explanation, explanation, PLAIN);
            Element cell = first(doc.getDocumentElement(), "w:tc");
            assertEquals((explanation ? "1. " : "") + "3＋5＝8", text(cell));
            allRed(cell);
            if (!explanation) continue;
            Detail d = details(doc).get(0);
            assertTrue(d.equation().endsWith("3＋5＝8"));
            allRed(d.paragraphs().get(0));
            assertTrue(d.bases().contains("加法的意义"));
            assertTrue(d.steps().get(0).contains("3＋5＝8"));
            allBlack(d.paragraphs().get(1));
            allBlack(d.paragraphs().get(2));
        }
    }

    /** covers: SC-21 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-006 007 BOUNDARY-002 分子分母的颜色，混排时互不影响/paper-export/docx-math-rendering")
    void fractionColors() throws Exception {
        for (boolean explanation : new boolean[]{false, true}) {
            Element cell = first(answer("fraction" + explanation, explanation, FRACTION).getDocumentElement(), "w:tc");
            assertEquals(List.of("1/2", "1/4", "3/4"), all(cell, "m:f").stream().map(DocxReader::text).toList());
            allRed(cell);
        }
        Document doc = answer("mixed", true, ExplanationSectionTest.TAN30, DECIMAL);
        all(doc.getDocumentElement(), "w:tc").forEach(ExportWithExplanationTest::allRed);
        List<Detail> details = details(doc);
        assertEquals(List.of("√3/3"), all(details.get(0).paragraphs().get(0), "m:f").stream().map(DocxReader::text).toList());
        assertEquals(List.of("1/√3", "√3/3"), all(details.get(0).paragraphs().get(2), "m:f").stream().map(DocxReader::text).toList());
        assertEquals(List.of("1/2"), all(details.get(1).paragraphs().get(2), "m:f").stream().map(DocxReader::text).toList());
        for (Detail d : details) {
            allRed(d.paragraphs().get(0));
            d.paragraphs().stream().skip(1).forEach(ExportWithExplanationTest::allBlack);
        }
    }

    // ---------- 试卷里的普通算式和分数（docx-math-rendering 分片） ----------

    private Element paperCell(String name, Question q) throws Exception {
        return first(parse(Exporter.exportPages(dir.resolve(name).toFile(), Grade.GRADE9_TERM1, QuestionType.G9T1_3,
                List.of(List.of(q)), false, false, false).questionDocx()).getDocumentElement(), "w:tc");
    }

    /** covers: SC-17, SC-18, SC-19 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-001 002 003 普通算式为文本，分数为上下分式，顺序不变/paper-export/docx-math-rendering")
    void paperMath() throws Exception {
        Element plain = paperCell("p1", PLAIN);
        assertEquals("3＋5＝", text(plain));
        assertEquals(0, all(plain, "m:oMath").size());
        assertEquals("Times New Roman", attr(plain, "w:rFonts", "w:ascii"));
        assertEquals("SimSun", attr(plain, "w:rFonts", "w:eastAsia"));
        assertEquals(22, runs(plain).get(0).size());
        assertEquals("", runs(plain).get(0).color());

        Element fraction = paperCell("p2", FRACTION);
        assertEquals(1, all(fraction, "m:oMath").size());
        assertEquals(List.of("1/2", "1/4"), all(fraction, "m:f").stream().map(DocxReader::text).toList());
        for (Element f : all(fraction, "m:f")) assertEquals("bar", attr(f, "m:type", "m:val"));
        for (Run r : runs(fraction)) {
            assertEquals(NumberedTableTest.inFraction(r) ? 21 : 22, r.size());
            assertFalse(r.text().contains("/"));
        }

        Element mixed = paperCell("p3", new Question("2＋1/2×3＝", "7/2"));
        assertEquals(List.of("2＋", "1", "2", "×3＝"), runs(mixed).stream().map(Run::text).toList());
    }

    /** covers: SC-18 */
    @Test
    @DisplayName("TC-API-BOUNDARY-001 紧凑排版下一题两个分数/paper-export/docx-math-rendering")
    void compactFractions() throws Exception {
        Document doc = parse(Exporter.exportPages(dir.resolve("80").toFile(), Grade.GRADE9_TERM1, QuestionType.G9T1_3,
                List.of(java.util.Collections.nCopies(80, FRACTION)), false, false, false).questionDocx());
        assertEquals(160, all(doc.getDocumentElement(), "m:f").size());
        for (Element cell : all(doc.getDocumentElement(), "w:tc")) {
            assertEquals(List.of("1", "2", "＋", "1", "4", "＝"), runs(cell).stream().map(Run::text).toList());
            for (Run r : runs(cell)) assertEquals(NumberedTableTest.inFraction(r) ? 18 : 19, r.size());
        }
    }
}
