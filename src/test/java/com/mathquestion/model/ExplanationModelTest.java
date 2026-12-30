package com.mathquestion.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * 题目携带详解
 */
class ExplanationModelTest {

    @Test
    @DisplayName("题目能带上详解，没有详解的题照旧使用")
    void questionKeepsExplanation() {
        Explanation e = new Explanation(List.of("等式的性质"), List.of(new Explanation.Step("两边同时减 5，得 x＝15", "等式的性质")));
        Question q = new Question("x＋5＝20, x＝", "15", e);
        assertEquals(e, q.getExplanation());
        assertEquals("x＋5＝20, x＝15", q.getFullEquation());

        Question plain = new Question("3＋5＝", "8");
        assertNull(plain.getExplanation());
        assertEquals("3＋5＝8", plain.getFullEquation());
    }

    /** covers: (EXT) contracts.md「详解」不可变记录 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-010 核对详解内容不能被外部改动/question-generation/explain-answers-grade5-6")
    void explanationCannotBeChangedFromOutside() {
        List<String> bases = new ArrayList<>(List.of("等式的性质"));
        List<Explanation.Step> steps = new ArrayList<>(List.of(new Explanation.Step("两边同时减 5，得 x＝15", "等式的性质")));
        Question q = new Question("x＋5＝20, x＝", "15", new Explanation(bases, steps));

        bases.add("多加的依据");
        steps.add(new Explanation.Step("多加的步骤", "多加的依据"));
        assertThrows(UnsupportedOperationException.class, () -> q.getExplanation().bases().add("多加的依据"));
        assertThrows(UnsupportedOperationException.class, () -> q.getExplanation().steps().clear());

        assertEquals(List.of("等式的性质"), q.getExplanation().bases());
        assertEquals(List.of(new Explanation.Step("两边同时减 5，得 x＝15", "等式的性质")), q.getExplanation().steps());
    }
}
