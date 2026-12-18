package com.mathquestion.generator;

import com.mathquestion.model.Grade;
import com.mathquestion.model.Question;
import com.mathquestion.model.QuestionType;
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
}
