package com.mathquestion.generator;

import com.mathquestion.model.Grade;
import com.mathquestion.model.Question;
import com.mathquestion.model.QuestionType;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.File;
import java.nio.file.Path;
import java.util.List;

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
}
