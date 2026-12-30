package com.mathquestion.generator;

import com.mathquestion.model.Question;
import com.mathquestion.model.QuestionType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import javax.xml.stream.XMLInputFactory;
import javax.xml.stream.XMLStreamConstants;
import javax.xml.stream.XMLStreamReader;
import java.io.File;
import java.io.InputStream;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.zip.ZipFile;

import static com.mathquestion.generator.NumberedTableTest.byName;
import static org.junit.jupiter.api.Assertions.*;

/**
 * 最大题量导出，以及在 WPS 里检查真实导出的文件（本机须装有 WPS）
 */
class MaxSizeExportTest {

    private static final List<String> ENTRIES = List.of("[Content_Types].xml", "_rels/.rels", "word/_rels/document.xml.rels",
            "word/document.xml", "word/settings.xml", "word/styles.xml");

    @TempDir
    static Path dir;

    /** 最大题量的文件生成一次，两个用例共用 */
    private static Exporter.ExportResult big;
    /** 最后一页最后一题的题号和算式 */
    private static String lastQuestion;

    private static synchronized Exporter.ExportResult big() throws Exception {
        if (big != null) return big;
        List<QuestionType> types = explained();
        QuestionGenerator gen = new QuestionGenerator(34L);
        List<List<Question>> pages = new ArrayList<>();
        for (int p = 0; p < 50; p++) {
            List<Question> page = new ArrayList<>();
            for (int i = 0; i < 200; i++) page.add(gen.generateSingle(types.get((p * 200 + i) % types.size())));
            pages.add(page);
        }
        Question last = pages.get(49).get(199);
        lastQuestion = NumberedTableTest.number(200, last.getExpression()) + last.getExpression();
        return big = export("big", QuestionType.G9T1_3, pages);
    }

    private static List<QuestionType> explained() {
        List<QuestionType> types = Arrays.stream(QuestionType.values()).filter(t -> t.getGrade().getYear() >= 5).toList();
        assertEquals(57, types.size());
        return types;
    }

    private static Exporter.ExportResult export(String name, QuestionType type, List<List<Question>> pages) throws Exception {
        return Exporter.exportPages(dir.resolve(name).toFile(), type.getGrade(), type, pages, true, false, true);
    }

    private static List<List<Question>> pages(QuestionType type, int count, int perPage) {
        QuestionGenerator gen = new QuestionGenerator(35L);
        List<List<Question>> pages = new ArrayList<>();
        for (int i = 0; i < count; i++) pages.add(gen.generateBatch(type, perPage));
        return pages;
    }

    /** covers: SC-34 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-012 一万道详解能生成/paper-export/answer-explanation-export")
    void tenThousandExplanationsExport() throws Exception {
        Exporter.ExportResult r = big();
        assertEquals(50, r.totalPages());
        assertEquals(10000, r.totalQuestions());
        System.out.println("[最大题量] 试卷 " + r.questionDocx().length() + " 字节，答案 " + r.answerDocx().length() + " 字节");
        assertEquals(10000, scan(r.questionDocx()).cells);
        Scan answer = scan(r.answerDocx());
        assertEquals(10000, answer.cells);
        assertEquals(10000, answer.equations);
        assertEquals(10000, answer.bases);
        assertEquals(50, answer.titles.size());
        assertEquals("第 50 页，第 1 ~ 200 题", answer.titles.get(49));
    }

    private static final class Scan {
        int cells, equations, bases;
        final List<String> titles = new ArrayList<>();
    }

    /** 流式读完全部条目，并把正文 XML 解析到结尾 */
    private static Scan scan(File docx) throws Exception {
        Scan s = new Scan();
        try (ZipFile zip = new ZipFile(docx)) {
            Set<String> names = new TreeSet<>();
            for (var e : Collections.list(zip.entries())) {
                names.add(e.getName());
                try (InputStream in = zip.getInputStream(e)) {
                    in.transferTo(java.io.OutputStream.nullOutputStream());
                }
            }
            assertEquals(new TreeSet<>(ENTRIES), names);
            try (InputStream in = zip.getInputStream(zip.getEntry("word/document.xml"))) {
                XMLStreamReader x = XMLInputFactory.newInstance().createXMLStreamReader(in, "UTF-8");
                StringBuilder text = new StringBuilder();
                boolean inTable = false, inText = false;
                while (x.hasNext()) {
                    int event = x.next();
                    if (event == XMLStreamConstants.CHARACTERS && inText) text.append(x.getText());
                    if (event != XMLStreamConstants.START_ELEMENT && event != XMLStreamConstants.END_ELEMENT) continue;
                    boolean start = event == XMLStreamConstants.START_ELEMENT;
                    switch (x.getLocalName()) {
                        case "tbl" -> inTable = start;
                        case "t" -> inText = start;
                        case "p" -> {
                            if (start) text.setLength(0);
                            else count(s, text.toString(), inTable);
                        }
                        default -> { }
                    }
                }
            }
        }
        return s;
    }

    private static void count(Scan s, String text, boolean inTable) {
        boolean numbered = text.matches("\\d+\\..*");
        if (inTable) {
            if (numbered) s.cells++;
        } else if (numbered) {
            s.equations++;
        } else if (text.startsWith("依据：")) {
            s.bases++;
        } else if (text.matches("第 \\d+ 页，第 1 ~ \\d+ 题")) {
            s.titles.add(text);
        }
    }

    /** covers: SC-34；只记录页数和用时，不判定 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-013 最大题量的文档能在 WPS 打开/paper-export/answer-explanation-export")
    void maxSizeDocumentsOpenInWps() throws Exception {
        Exporter.ExportResult r = big();
        String paper = WpsMeasure.rows(WpsMeasure.run(r.questionDocx(), "open", 40), "tail").get(0)[1];
        // WPS 读公式时不带分数线
        String expected = lastQuestion.replace("/", "").replace(" ", "");
        String end = WpsMeasure.plainLetters(paper).replace(" ", "");
        assertTrue(end.endsWith(expected), "试卷最后一题应是 " + expected + "，实际结尾 " + end.substring(Math.max(0, end.length() - 60)));
        String answer = WpsMeasure.rows(WpsMeasure.run(r.answerDocx(), "open", 40), "tail").get(0)[1];
        int title = answer.lastIndexOf("第 50 页，第 1 ~ 200 题");
        assertTrue(title >= 0, "读不到第 50 组的标题");
        assertTrue(answer.indexOf("200.", title) > title, "读不到第 50 组的第 200 题");
    }

    /** covers: SC-29 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-003 WPS 中详解从新的一页开始/paper-export/answer-explanation-export")
    void explanationStartsOnNewPageInWps() throws Exception {
        for (int count : new int[]{1, 3}) {
            List<String[]> all = WpsMeasure.run(export("new-page" + count, QuestionType.G5T1_2, pages(QuestionType.G5T1_2, count, 20)).answerDocx(), "details", 15);
            int tableEnd = Integer.parseInt(WpsMeasure.rows(all, "tableEnd").get(0)[1]);
            assertEquals(tableEnd + 1, Integer.parseInt(WpsMeasure.rows(all, "para").get(0)[1]), count + " 页");
        }
    }

    /** covers: SC-37 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-018 先左后右，一题不拆开/paper-export/answer-explanation-export")
    void questionsStayInOneColumnInWps() throws Exception {
        List<String[]> all = WpsMeasure.run(export("columns", QuestionType.G9T1_3, pages(QuestionType.G9T1_3, 1, 100)).answerDocx(), "details", 15);
        // 每题：题号、页、栏、首段纵向位置
        List<double[]> questions = new ArrayList<>();
        String[] first = null, last = null;
        for (String[] p : WpsMeasure.rows(all, "para")) {
            if (p[7].matches("\\d+\\..*")) {
                if (first != null) questions.add(position(first, last));
                first = p;
            }
            last = p;
        }
        questions.add(position(first, last));
        assertEquals(100, questions.size());
        for (int i = 1; i < 100; i++) {
            double[] a = questions.get(i - 1), b = questions.get(i);
            assertEquals(a[0] + 1, b[0]);
            boolean below = a[1] == b[1] && a[2] == b[2] && b[3] > a[3];
            boolean nextColumn = a[1] == b[1] && a[2] == 0 && b[2] == 1;
            boolean nextPage = b[1] == a[1] + 1 && b[2] == 0;
            assertTrue(below || nextColumn || nextPage, "第 " + (int) b[0] + " 题的位置不对: " + Arrays.toString(a) + " " + Arrays.toString(b));
        }
        assertTrue(questions.stream().anyMatch(q -> q[2] == 1), "右栏应该有题");
    }

    private static double[] position(String[] first, String[] last) {
        String name = first[7];
        assertEquals(first[1], last[4], "跨页了: " + name);
        int column = column(first[2]);
        assertEquals(column, column(last[5]), "跨栏了: " + name);
        assertTrue(Double.parseDouble(last[6]) > Double.parseDouble(first[3]), "末段应在下方: " + name);
        return new double[]{Integer.parseInt(name.substring(0, name.indexOf('.'))), Integer.parseInt(first[1]), column, Double.parseDouble(first[3])};
    }

    /** 纸张正中间是 297.6 磅，左边是左栏 */
    private static int column(String x) {
        return Double.parseDouble(x) < 297.6 ? 0 : 1;
    }

    /** covers: SC-35 */
    @Test
    @DisplayName("TC-API-BOUNDARY-009 二百题在 WPS 里不折行不裁切/paper-export/answer-explanation-export")
    void numberedCellsStayOnOneLineInWps() throws Exception {
        // 先确认脚本真的能查出折行
        List<Question> wide = new ArrayList<>(pages(QuestionType.G5T1_2, 1, 6).get(0));
        wide.add(new Question("123456789＋123456789＋123456789＋123456789＝", "493827156"));
        wide.add(new Question("1/2＋1/3＋1/4＋1/5＋1/6＋1/7＋1/8＋1/9＋1/10＝", "2/3"));
        List<String> bad = WpsMeasure.badCells(WpsMeasure.run(export("wide", QuestionType.G5T1_2, List.of(wide)).answerDocx(), "cells", 15));
        assertEquals(2, bad.size(), "只应报出两道超长的题: " + bad);
        for (String s : bad) assertTrue(s.contains("折行"), s);

        checkFit("review", byName("小学总复习数与代数计算"), pages(byName("小学总复习数与代数计算"), 1, 200).get(0));
        checkFit("vertex", byName("二次函数顶点坐标口算"), pages(byName("二次函数顶点坐标口算"), 1, 200).get(0));

        List<Question> longest = new ArrayList<>();
        for (QuestionType type : explained()) {
            new QuestionGenerator(35L).generateBatch(type, 2000).stream()
                    .filter(q -> !q.getFullEquation().contains("顶点"))
                    .max(Comparator.comparingDouble(q -> NumberedTableTest.width(NumberedTableTest.number(200, q.getExpression()) + q.getFullEquation())))
                    .ifPresent(longest::add);
        }
        List<Question> mixed = new ArrayList<>();
        for (int i = 0; i < 200; i++) mixed.add(longest.get(i % longest.size()));
        checkFit("mixed", QuestionType.G9T1_3, mixed);
    }

    private static void checkFit(String name, QuestionType type, List<Question> page) throws Exception {
        Exporter.ExportResult r = export(name, type, List.of(page));
        WpsMeasure.assertCellsFit(r.questionDocx(), page, false);
        WpsMeasure.assertCellsFit(r.answerDocx(), page, true);
    }

    /** covers: SC-36 */
    @Test
    @DisplayName("TC-API-BOUNDARY-010 一百题的试卷正好一页/paper-export/answer-explanation-export")
    void hundredQuestionsFitOnePageInWps() throws Exception {
        for (String name : List.of("完全平方公式口算展开", "异分母分数加法口算", "二次函数顶点坐标口算")) {
            QuestionType type = byName(name);
            WpsMeasure.assertOnePageEach(export("hundred-" + type.name(), type, pages(type, 3, 100)).questionDocx(), 3, type.getGrade().getTitleName() + "口算题");
        }
    }

    /** covers: (EXT) */
    @Test
    @DisplayName("TC-API-BOUNDARY-012 不到 80 题时原字号也不折行/paper-export/answer-explanation-export")
    void smallPagesKeepBaseSizeInWps() throws Exception {
        List<Question> longOnes = new ArrayList<>();
        for (int i = 0; i < 79; i++) {
            longOnes.add(i % 2 == 0 ? new Question("24×3/4＋24×1/4＝", "24") : new Question("(x＋5)²＝", "x²＋10x＋25"));
        }
        List<Question> vertex = pages(byName("二次函数顶点坐标口算"), 1, 79).get(0);
        checkSize("79-long", longOnes, 22, 22);
        checkSize("79-vertex", vertex, 22, 18);
    }

    private static void checkSize(String name, List<Question> page, int paperSize, int answerSize) throws Exception {
        Exporter.ExportResult r = export(name, QuestionType.G9T2_2, List.of(page));
        assertTableSize(r.questionDocx(), page.size(), paperSize);
        assertTableSize(r.answerDocx(), page.size(), answerSize);
        WpsMeasure.assertCellsFit(r.questionDocx(), page, false);
        WpsMeasure.assertCellsFit(r.answerDocx(), page, true);
    }

    /** 整张表的字号都是 size 半磅，分数的分子分母小半磅 */
    private static void assertTableSize(File docx, int count, int size) throws Exception {
        List<DocxReader.Run> runs = DocxReader.runs(DocxReader.first(DocxReader.parse(docx).getDocumentElement(), "w:tbl"));
        assertTrue(runs.size() >= count, docx.getName());
        for (DocxReader.Run r : runs) assertEquals(NumberedTableTest.inFraction(r) ? size - 1 : size, r.size(), r.text());
    }
}
