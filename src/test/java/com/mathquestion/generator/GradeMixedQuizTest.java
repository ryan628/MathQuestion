package com.mathquestion.generator;

import com.mathquestion.model.Grade;
import com.mathquestion.model.Question;
import com.mathquestion.model.QuestionType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * 年级综合出题与单学期单题型出题（question-generation / grade-mixed-quiz）。
 * covers: SC-63、SC-64
 */
class GradeMixedQuizTest {

    /** covers: SC-63（数量 60、算式与答案非空、不含上标符号 ^、全式 = 算式 + 答案） */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-001 生成三年级综合题目并校验数量与有效性/question-generation/grade-mixed-quiz")
    void testGradeMixedBatchValid() {
        List<Question> list = new QuestionGenerator().generateGradeMixedBatch(3, 60);
        assertEquals(60, list.size());
        for (Question q : list) {
            assertNotNull(q.getExpression());
            assertNotNull(q.getAnswer());
            assertFalse(q.getExpression().trim().isEmpty(), "算式不应为空");
            assertFalse(q.getAnswer().trim().isEmpty(), "答案不应为空");
            assertFalse(q.getExpression().contains("^"), "算式不应含 ^: " + q.getExpression());
            assertFalse(q.getAnswer().contains("^"), "答案不应含 ^: " + q.getAnswer());
            assertEquals(q.getExpression() + q.getAnswer(), q.getFullEquation());
        }
    }

    /** covers: SC-64（单学期单题型批量出题，同种子逐题一致，题面都属该题型的形态） */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-002 按单学期单题型批量出题且同种子可复现/question-generation/grade-mixed-quiz")
    void testSingleTypeBatchReproducible() {
        QuestionType type = QuestionType.getByGrade(Grade.GRADE3_TERM1).stream()
                .filter(t -> "整十整百数乘一位数".equals(t.getName()))
                .findFirst().orElseThrow();

        List<Question> a = new QuestionGenerator(20261219L).generateBatch(type, 20);
        List<Question> b = new QuestionGenerator(20261219L).generateBatch(type, 20);

        assertEquals(20, a.size());
        assertEquals(20, b.size());
        for (int i = 0; i < 20; i++) {
            assertFalse(a.get(i).getExpression().trim().isEmpty());
            assertFalse(a.get(i).getAnswer().trim().isEmpty());
            assertEquals(a.get(i).getFullEquation(), b.get(i).getFullEquation(), "第 " + (i + 1) + " 题同种子应一致");
            // 整十整百数 × 一位数：被乘数以 0 结尾，乘数为一位数
            assertTrue(a.get(i).getExpression().matches("\\d+0×\\d＝"), "题面形态不符: " + a.get(i).getExpression());
        }
    }
}
