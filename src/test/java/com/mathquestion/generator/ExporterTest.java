package com.mathquestion.generator;

import com.mathquestion.model.Grade;
import com.mathquestion.model.Question;
import com.mathquestion.model.QuestionType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.File;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

import static org.junit.jupiter.api.Assertions.*;

class ExporterTest {

    @Test
    void testExportWithoutAnswerUsesGradeNamedQuestionDocx(@TempDir Path tempDir) throws Exception {
        QuestionGenerator gen = new QuestionGenerator();
        List<Question> questions = gen.generateBatch(QuestionType.G1T1_1, 10);

        Exporter.ExportResult result = Exporter.exportPages(
                tempDir.toFile(),
                Grade.GRADE1_TERM1,
                QuestionType.G1T1_1,
                List.of(questions)
        );

        assertNotNull(result.questionDocx());
        assertEquals("一年级上册_口算题.docx", result.questionDocx().getName());
        assertTrue(result.questionDocx().exists());
        assertTrue(result.questionDocx().length() > 0);
        assertNull(result.answerDocx());
        assertEquals(1, result.totalPages());
        assertEquals(10, result.totalQuestions());
    }

    @Test
    void testExportWithAnswerGeneratesBothGradeNamedDocx(@TempDir Path tempDir) throws Exception {
        QuestionGenerator gen = new QuestionGenerator();
        List<Question> questions = gen.generateBatch(QuestionType.G3T2_1, 12);

        Exporter.ExportResult result = Exporter.exportPages(
                tempDir.toFile(),
                Grade.GRADE3_TERM2,
                QuestionType.G3T2_1,
                List.of(questions),
                true
        );

        assertNotNull(result.questionDocx());
        assertEquals("三年级下册_口算题.docx", result.questionDocx().getName());
        assertTrue(result.questionDocx().exists());
        assertTrue(result.questionDocx().length() > 0);

        assertNotNull(result.answerDocx());
        assertEquals("三年级下册_答案.docx", result.answerDocx().getName());
        assertTrue(result.answerDocx().exists());
        assertTrue(result.answerDocx().length() > 0);

        assertEquals(1, result.totalPages());
        assertEquals(12, result.totalQuestions());
    }

    /**
     * covers: SC-23, SC-24, SC-25, SC-27, SC-28
     * 按 exportAnswer × gradeMixed 4 种组合逐一断言文件名，防两个相邻布尔参数传反（ADR-01）。
     */
    @Test
    void testMixedModeFileNames(@TempDir Path tempDir) throws Exception {
        QuestionGenerator gen = new QuestionGenerator();
        List<List<Question>> g7pages = List.of(gen.generateBatch(QuestionType.G7T1_1, 6));
        List<List<Question>> g3pages = List.of(gen.generateBatch(QuestionType.G3T1_1, 6));

        // 综合 + 勾选答案：type 传 null 证明空值安全
        File d1 = new File(tempDir.toFile(), "mixed_answer");
        Exporter.ExportResult r1 = Exporter.exportPages(d1, Grade.GRADE7_TERM1, null, g7pages, true, true);
        assertEquals("七年级综合_口算题.docx", r1.questionDocx().getName());
        assertNotNull(r1.answerDocx());
        assertEquals("七年级综合_答案.docx", r1.answerDocx().getName());
        assertTrue(r1.questionDocx().exists());
        assertTrue(r1.answerDocx().exists());

        // 综合 + 不勾选答案
        File d2 = new File(tempDir.toFile(), "mixed_noanswer");
        Exporter.ExportResult r2 = Exporter.exportPages(d2, Grade.GRADE7_TERM2, null, g7pages, false, true);
        assertEquals("七年级综合_口算题.docx", r2.questionDocx().getName());
        assertNull(r2.answerDocx());

        // 单学期 + 勾选答案
        File d3 = new File(tempDir.toFile(), "single_answer");
        Exporter.ExportResult r3 = Exporter.exportPages(d3, Grade.GRADE3_TERM1, QuestionType.G3T1_1, g3pages, true, false);
        assertEquals("三年级上册_口算题.docx", r3.questionDocx().getName());
        assertEquals("三年级上册_答案.docx", r3.answerDocx().getName());

        // 单学期 + 不勾选答案
        File d4 = new File(tempDir.toFile(), "single_noanswer");
        Exporter.ExportResult r4 = Exporter.exportPages(d4, Grade.GRADE3_TERM1, QuestionType.G3T1_1, g3pages, false, false);
        assertEquals("三年级上册_口算题.docx", r4.questionDocx().getName());
        assertNull(r4.answerDocx());

        // 旧签名对单学期行为不变
        File d5 = new File(tempDir.toFile(), "legacy");
        Exporter.ExportResult r5 = Exporter.exportPages(d5, Grade.GRADE3_TERM1, QuestionType.G3T1_1, g3pages);
        assertEquals("三年级上册_口算题.docx", r5.questionDocx().getName());
        assertNull(r5.answerDocx());
    }

    /** 读出 docx 里的 word/document.xml 文本 */
    private static String readDocumentXml(File docx) throws Exception {
        try (ZipFile zip = new ZipFile(docx)) {
            ZipEntry entry = zip.getEntry("word/document.xml");
            assertNotNull(entry, "docx 里没有 word/document.xml");
            try (InputStream in = zip.getInputStream(entry)) {
                return new String(in.readAllBytes(), StandardCharsets.UTF_8);
            }
        }
    }

    /**
     * covers: SC-26, SC-27, SC-28
     * 综合模式文档标题如实标注为「X年级综合」，单学期文档标题不变。
     */
    @Test
    void testMixedModeDocxTitles(@TempDir Path tempDir) throws Exception {
        QuestionGenerator gen = new QuestionGenerator();
        List<List<Question>> pages = List.of(
                gen.generateBatch(QuestionType.G7T1_1, 6),
                gen.generateBatch(QuestionType.G7T1_1, 6));

        // 综合模式：type 传 null 证明空值安全
        File mixedQ = new File(tempDir.toFile(), "mixed_q.docx");
        File mixedA = new File(tempDir.toFile(), "mixed_a.docx");
        DocxGenerator.generateQuestionDocxPages(mixedQ, Grade.GRADE7_TERM1, null, pages, true);
        DocxGenerator.generateAnswerDocxPages(mixedA, Grade.GRADE7_TERM1, null, pages, true);

        String mixedQXml = readDocumentXml(mixedQ);
        String mixedAXml = readDocumentXml(mixedA);
        assertTrue(mixedQXml.contains("七年级综合口算题"), "试卷主标题应为七年级综合口算题");
        assertTrue(mixedAXml.contains("七年级综合口算题答案"), "答案主标题应为七年级综合口算题答案");
        for (String xml : List.of(mixedQXml, mixedAXml)) {
            assertTrue(xml.contains("全册综合（第 1 页 / 共 2 页）"), "多页副标题应追加页码");
            assertTrue(xml.contains("全册综合（第 2 页 / 共 2 页）"), "多页副标题应追加页码");
            assertFalse(xml.contains("七年级第一学期"), "综合文档不应出现单学期名称");
        }

        // 单学期正向断言：既有测试不解包标题，这里证明单学期不变（SC-28）
        List<List<Question>> g3pages = List.of(gen.generateBatch(QuestionType.G3T1_1, 6));
        File singleQ = new File(tempDir.toFile(), "single_q.docx");
        File singleA = new File(tempDir.toFile(), "single_a.docx");
        DocxGenerator.generateQuestionDocxPages(singleQ, Grade.GRADE3_TERM1, QuestionType.G3T1_1, g3pages);
        DocxGenerator.generateAnswerDocxPages(singleA, Grade.GRADE3_TERM1, QuestionType.G3T1_1, g3pages);
        String singleQXml = readDocumentXml(singleQ);
        String singleAXml = readDocumentXml(singleA);
        assertTrue(singleQXml.contains("三年级第一学期口算题"));
        assertTrue(singleAXml.contains("三年级第一学期口算题答案"));
        assertTrue(singleQXml.contains(QuestionType.G3T1_1.getName()));
        assertTrue(singleAXml.contains(QuestionType.G3T1_1.getName()));
        assertFalse(singleQXml.contains("全册综合"));
        assertFalse(singleAXml.contains("全册综合"));
    }

    /** covers: SC-23（答案文档深红色且无学生信息栏，试卷文档相反） */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-002 答案文档深红色且无学生信息栏/paper-export/answer-export")
    void testAnswerDocxRedAndNoStudentInfo(@TempDir Path tempDir) throws Exception {
        QuestionGenerator gen = new QuestionGenerator();
        List<List<Question>> pages = List.of(gen.generateBatch(QuestionType.G3T1_1, 12));
        Exporter.ExportResult r = Exporter.exportPages(tempDir.toFile(), Grade.GRADE3_TERM1,
                QuestionType.G3T1_1, pages, true);

        String qXml = readDocumentXml(r.questionDocx());
        String aXml = readDocumentXml(r.answerDocx());
        assertTrue(aXml.contains("B22222"), "答案文档应含深红色 B22222");
        for (String s : List.of("班级：", "学号：", "姓名：", "成绩：")) {
            assertFalse(aXml.contains(s), "答案文档不应有学生信息栏「" + s + "」");
            assertTrue(qXml.contains(s), "试卷文档应有学生信息栏「" + s + "」");
        }
        assertFalse(qXml.contains("B22222"), "试卷文档不应含答案深红色");
    }

    /** covers: SC-28（旧签名与 gradeMixed=false 的新重载产物等价） */
    @Test
    @DisplayName("TC-API-BOUNDARY-003 旧签名等价于 gradeMixed 为 false/paper-export/answer-export")
    void testLegacySignatureEqualsGradeMixedFalse(@TempDir Path tempDir) throws Exception {
        QuestionGenerator gen = new QuestionGenerator();
        List<List<Question>> pages = List.of(gen.generateBatch(QuestionType.G3T1_1, 10));

        File dirA = new File(tempDir.toFile(), "legacy");
        File dirB = new File(tempDir.toFile(), "explicit_false");
        Exporter.ExportResult a = Exporter.exportPages(dirA, Grade.GRADE3_TERM1, QuestionType.G3T1_1, pages, true);
        Exporter.ExportResult b = Exporter.exportPages(dirB, Grade.GRADE3_TERM1, QuestionType.G3T1_1, pages, true, false);

        assertEquals(a.questionDocx().getName(), b.questionDocx().getName());
        assertEquals(a.answerDocx().getName(), b.answerDocx().getName());
        assertEquals("三年级上册_口算题.docx", b.questionDocx().getName());
        assertEquals(readDocumentXml(a.questionDocx()), readDocumentXml(b.questionDocx()), "试卷文档内容应一致");
        assertEquals(readDocumentXml(a.answerDocx()), readDocumentXml(b.answerDocx()), "答案文档内容应一致");
    }

    /** covers: SC-26（单页综合副标题不追加页码） */
    @Test
    @DisplayName("TC-API-BOUNDARY-004 单页副标题不追加页码/paper-export/answer-export")
    void testMixedSubtitleSinglePageNoPageNumber(@TempDir Path tempDir) throws Exception {
        QuestionGenerator gen = new QuestionGenerator();
        List<List<Question>> pages = List.of(gen.generateBatch(QuestionType.G7T1_1, 6));
        Exporter.ExportResult r = Exporter.exportPages(tempDir.toFile(), Grade.GRADE7_TERM1, null, pages, false, true);

        String xml = readDocumentXml(r.questionDocx());
        assertTrue(xml.contains("全册综合"));
        assertFalse(xml.contains("（第 1 页 / 共 1 页）"), "单页不应追加页码");
        assertFalse(xml.contains("共 1 页"), "单页不应出现「共 1 页」");
        assertEquals(1, r.totalPages());
    }

    /** covers: （EXT）综合模式导出目录无法创建时抛 IOException，且不留下半成品 */
    @Test
    @DisplayName("TC-API-EXCEPTION-001 综合模式导出目录无法创建时报错/paper-export/answer-export")
    void testMixedExportDirCannotBeCreated(@TempDir Path tempDir) throws Exception {
        File blocker = new File(tempDir.toFile(), "not_a_dir");
        assertTrue(blocker.createNewFile());
        File target = new File(blocker, "sub");

        QuestionGenerator gen = new QuestionGenerator();
        List<List<Question>> pages = List.of(gen.generateBatch(QuestionType.G7T1_1, 10));
        java.io.IOException ex = assertThrows(java.io.IOException.class,
                () -> Exporter.exportPages(target, Grade.GRADE7_TERM1, null, pages, true, true));
        assertTrue(ex.getMessage().startsWith("无法创建输出目录: "), "异常消息: " + ex.getMessage());
        assertTrue(ex.getMessage().contains(target.getAbsolutePath()), "异常消息应含目标路径: " + ex.getMessage());
        assertFalse(new File(tempDir.toFile(), "七年级综合_口算题.docx").exists());
        assertFalse(new File(tempDir.toFile(), "七年级综合_答案.docx").exists());
    }

    // ---------- 一个 TC 一个用例（聚合器按用例名里的 TC 编号一对一对账） ----------

    private static List<List<Question>> pages(QuestionType type, int pageCount, int perPage) {
        QuestionGenerator gen = new QuestionGenerator();
        List<List<Question>> pages = new java.util.ArrayList<>();
        for (int i = 0; i < pageCount; i++) pages.add(gen.generateBatch(type, perPage));
        return pages;
    }

    private static long docxCount(File dir) {
        File[] fs = dir.listFiles((d, n) -> n.endsWith(".docx"));
        return fs == null ? 0 : fs.length;
    }

    /** covers: SC-23 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-001 单学期勾选答案生成两份文件/paper-export/answer-export")
    void tcApiFunctional001(@TempDir Path tempDir) throws Exception {
        Exporter.ExportResult r = Exporter.exportPages(tempDir.toFile(), Grade.GRADE3_TERM1,
                QuestionType.G3T1_1, pages(QuestionType.G3T1_1, 1, 12), true, false);
        assertEquals("三年级上册_口算题.docx", r.questionDocx().getName());
        assertTrue(r.questionDocx().exists() && r.questionDocx().length() > 0);
        assertNotNull(r.answerDocx());
        assertEquals("三年级上册_答案.docx", r.answerDocx().getName());
        assertTrue(r.answerDocx().exists() && r.answerDocx().length() > 0);
        assertEquals(1, r.totalPages());
        assertEquals(12, r.totalQuestions());
        assertEquals(2, docxCount(tempDir.toFile()));
    }

    /** covers: SC-24 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-003 不勾选仅生成试卷/paper-export/answer-export")
    void tcApiFunctional003(@TempDir Path tempDir) throws Exception {
        Exporter.ExportResult r = Exporter.exportPages(tempDir.toFile(), Grade.GRADE3_TERM1,
                QuestionType.G3T1_1, pages(QuestionType.G3T1_1, 1, 10), false, false);
        assertEquals("三年级上册_口算题.docx", r.questionDocx().getName());
        assertTrue(r.questionDocx().exists() && r.questionDocx().length() > 0);
        assertNull(r.answerDocx());
        assertFalse(new File(tempDir.toFile(), "三年级上册_答案.docx").exists());
        assertEquals(1, docxCount(tempDir.toFile()));
    }

    /** covers: SC-25 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-004 综合模式试卷文件名/paper-export/answer-export")
    void tcApiFunctional004(@TempDir Path tempDir) throws Exception {
        Exporter.ExportResult r = Exporter.exportPages(tempDir.toFile(), Grade.GRADE7_TERM1,
                QuestionType.G7T1_1, pages(QuestionType.G7T1_1, 1, 10), false, true);
        assertEquals("七年级综合_口算题.docx", r.questionDocx().getName());
        assertTrue(r.questionDocx().exists() && r.questionDocx().length() > 0);
        assertFalse(r.questionDocx().getName().contains("上册") || r.questionDocx().getName().contains("下册"));
        assertNull(r.answerDocx());
    }

    /** covers: SC-25, SC-26, SC-27（题型传空不抛异常） */
    @Test
    @DisplayName("TC-API-BOUNDARY-005 综合模式题型参数为空时不抛异常/paper-export/answer-export")
    void tcApiBoundary005(@TempDir Path tempDir) throws Exception {
        Exporter.ExportResult r = assertDoesNotThrow(() -> Exporter.exportPages(tempDir.toFile(),
                Grade.GRADE7_TERM1, null, pages(QuestionType.G7T1_1, 1, 10), true, true));
        assertEquals("七年级综合_口算题.docx", r.questionDocx().getName());
        assertEquals("七年级综合_答案.docx", r.answerDocx().getName());
        String q = readDocumentXml(r.questionDocx());
        String a = readDocumentXml(r.answerDocx());
        assertTrue(q.contains("七年级综合口算题") && q.contains("全册综合"));
        assertTrue(a.contains("七年级综合口算题答案") && a.contains("全册综合"));
    }

    /** covers: SC-26 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-005 综合试卷主副标题/paper-export/answer-export")
    void tcApiFunctional005(@TempDir Path tempDir) throws Exception {
        QuestionType type = QuestionType.G7T1_1;
        Exporter.ExportResult r = Exporter.exportPages(tempDir.toFile(), Grade.GRADE7_TERM1,
                type, pages(type, 2, 6), false, true);
        String xml = readDocumentXml(r.questionDocx());
        assertTrue(xml.contains("七年级综合口算题"));
        assertTrue(xml.contains("全册综合"));
        assertFalse(xml.contains("七年级第一学期"));
        assertFalse(xml.contains(type.getName()), "综合试卷不应出现传入题型名");
    }

    /** covers: SC-26, SC-27 */
    @Test
    @DisplayName("TC-API-BOUNDARY-002 多页副标题追加页码/paper-export/answer-export")
    void tcApiBoundary002(@TempDir Path tempDir) throws Exception {
        Exporter.ExportResult r = Exporter.exportPages(tempDir.toFile(), Grade.GRADE7_TERM1,
                QuestionType.G7T1_1, pages(QuestionType.G7T1_1, 2, 6), true, true);
        assertEquals(2, r.totalPages());
        for (File f : List.of(r.questionDocx(), r.answerDocx())) {
            String xml = readDocumentXml(f);
            assertTrue(xml.contains("全册综合（第 1 页 / 共 2 页）"), f.getName());
            assertTrue(xml.contains("全册综合（第 2 页 / 共 2 页）"), f.getName());
        }
    }

    /** covers: SC-27 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-006 综合加答案的两个文件名/paper-export/answer-export")
    void tcApiFunctional006(@TempDir Path tempDir) throws Exception {
        Exporter.ExportResult r = Exporter.exportPages(tempDir.toFile(), Grade.GRADE7_TERM1,
                QuestionType.G7T1_1, pages(QuestionType.G7T1_1, 1, 10), true, true);
        assertEquals("七年级综合_口算题.docx", r.questionDocx().getName());
        assertTrue(r.questionDocx().exists() && r.questionDocx().length() > 0);
        assertNotNull(r.answerDocx());
        assertEquals("七年级综合_答案.docx", r.answerDocx().getName());
        assertTrue(r.answerDocx().exists() && r.answerDocx().length() > 0);
        assertEquals(2, docxCount(tempDir.toFile()));
    }

    /** covers: SC-27 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-007 综合答案文档标题/paper-export/answer-export")
    void tcApiFunctional007(@TempDir Path tempDir) throws Exception {
        Exporter.ExportResult r = Exporter.exportPages(tempDir.toFile(), Grade.GRADE7_TERM1,
                QuestionType.G7T1_1, pages(QuestionType.G7T1_1, 2, 6), true, true);
        String xml = readDocumentXml(r.answerDocx());
        assertTrue(xml.contains("七年级综合口算题答案"));
        assertTrue(xml.contains("全册综合"));
        assertFalse(xml.contains("七年级第一学期"));
        assertTrue(xml.contains("B22222"));
        assertFalse(xml.contains("班级："));
    }

    /** covers: SC-28 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-008 单学期标题与文件名回归/paper-export/answer-export")
    void tcApiFunctional008(@TempDir Path tempDir) throws Exception {
        QuestionType type = QuestionType.getByGrade(Grade.GRADE3_TERM1).stream()
                .filter(t -> "整十整百数乘一位数".equals(t.getName())).findFirst().orElseThrow();
        Exporter.ExportResult r = Exporter.exportPages(tempDir.toFile(), Grade.GRADE3_TERM1,
                type, pages(type, 1, 10), false, false);
        assertEquals("三年级上册_口算题.docx", r.questionDocx().getName());
        String xml = readDocumentXml(r.questionDocx());
        assertTrue(xml.contains("三年级第一学期口算题"));
        assertTrue(xml.contains("整十整百数乘一位数"));
        assertFalse(xml.contains("全册综合"));
        assertFalse(xml.contains("三年级综合"));
    }
}
