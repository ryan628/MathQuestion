package com.mathquestion.model;

import java.util.List;

/**
 * 一道题的详解：先列依据，再逐步写算式
 *
 * @param bases 依据，按首次用到的顺序
 * @param steps 步骤，按书写顺序
 */
public record Explanation(List<String> bases, List<Step> steps) {

    public Explanation {
        bases = List.copyOf(bases);
        steps = List.copyOf(steps);
    }

    /**
     * 一个步骤
     *
     * @param text  算式或结论，如 "两边同时减 5，得 x＝15"
     * @param basis 这一步的依据（短名）
     */
    public record Step(String text, String basis) {
    }
}
