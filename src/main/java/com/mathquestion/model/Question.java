package com.mathquestion.model;

/**
 * 口算题目对象
 */
public class Question {
    private final String expression; // 如 "3 ＋ 5 ＝"
    private final String answer;     // 如 "8"
    private final Explanation explanation; // 五到九年级才有，没有时为 null

    public Question(String expression, String answer) {
        this(expression, answer, null);
    }

    public Question(String expression, String answer, Explanation explanation) {
        this.expression = expression;
        this.answer = answer;
        this.explanation = explanation;
    }

    public String getExpression() {
        return expression;
    }

    public String getAnswer() {
        return answer;
    }

    /**
     * 详解，没有时返回 null
     */
    public Explanation getExplanation() {
        return explanation;
    }

    /**
     * 完整等式，如 "3 ＋ 5 ＝ 8"
     */
    public String getFullEquation() {
        return expression + answer;
    }

    @Override
    public String toString() {
        return getFullEquation();
    }
}
