package com.mathquestion.generator;

import com.mathquestion.generator.ExplainChecks.TypeSpec;
import com.mathquestion.model.Question;
import com.mathquestion.model.QuestionType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static com.mathquestion.generator.ExplainChecks.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * 七年级题目的详解
 */
class ExplainGrade7Test {

    private static final String UP = "[⁰¹²³⁴⁵⁶⁷⁸⁹]+";
    private static final String ADD = "有理数加法法则", SUB = "有理数减法法则", POWER = "乘方的意义";

    private static final Map<QuestionType, TypeSpec> SPECS = new EnumMap<>(QuestionType.class);

    private static void spec(QuestionType t, String shape, Function<String, List<String>> must, BiConsumer<String, List<String>> start) {
        SPECS.put(t, new TypeSpec(Pattern.compile(shape), must, List.of(), start));
    }

    static {
        spec(QuestionType.G7T1_1, "\\(-\\d+\\)＋\\d+＝", e -> List.of(ADD), FROM_PROBLEM);
        spec(QuestionType.G7T1_2, "-?\\d+－\\(-\\d+\\)＝", e -> List.of(SUB, ADD), FROM_PROBLEM);
        spec(QuestionType.G7T1_3, "\\(-\\d+\\)×\\d+＝|\\(-\\d+\\)÷\\(-\\d+\\)＝",
                e -> List.of(e.contains("×") ? "有理数乘法法则" : "有理数除法法则"), FROM_PROBLEM);
        spec(QuestionType.G7T1_4, "\\(-\\d\\)[²³⁴]＝", e -> List.of(POWER, "乘方的符号规律"), FROM_PROBLEM);
        spec(QuestionType.G7T1_5, "-?\\da＋-?\\da＝", e -> List.of("合并同类项法则"), FROM_PROBLEM);
        spec(QuestionType.G7T2_1, "a" + UP + "·a" + UP + "＝|x" + UP + "÷x" + UP + "＝",
                e -> List.of(e.contains("·") ? "同底数幂的乘法" : "同底数幂的除法"), FROM_PROBLEM);
        spec(QuestionType.G7T2_2, "\\(a" + UP + "\\)" + UP + "＝", e -> List.of("幂的乘方"), saidAt(-1));
        spec(QuestionType.G7T2_3, "\\dx·\\dx²＝", e -> List.of("单项式乘单项式法则"), FROM_PROBLEM);
        spec(QuestionType.G7T2_4, "\\(x＋(\\d)\\)\\(x－\\1\\)＝", e -> List.of("平方差公式", POWER), ExplainGrade7Test::squareDifference);
        spec(QuestionType.G7T2_5, "\\(x＋\\d\\)²＝", e -> List.of("完全平方公式", POWER), ExplainGrade7Test::perfectSquare);
        spec(QuestionType.G7T2_6, "\\dx－\\d+＝-?\\d+, x＝", e -> List.of("等式的性质"), ExplainGrade7Test::equation);
    }

    private static void squareDifference(String e, List<String> t) {
        int n = e.charAt(3) - '0';
        assertEquals(List.of("公式中的 a 是 x、b 是 " + n + "，得 " + e + "x²－" + n + "²", "x²－" + n + "²＝x²－" + n * n), t);
    }

    private static void perfectSquare(String e, List<String> t) {
        int n = e.charAt(3) - '0';
        String second = "x²＋2·x·" + n + "＋" + n + "²";
        assertEquals(List.of("公式中的 a 是 x、b 是 " + n + "，得 " + e + second, second + "＝x²＋" + 2 * n + "x＋" + n * n), t);
    }

    private static final Pattern EQUATION = Pattern.compile("(\\d)x－(\\d+)＝(-?\\d+), x＝");

    private static int solution(String e) {
        Matcher m = EQUATION.matcher(e);
        assertTrue(m.matches(), "读不出方程: " + e);
        return (Integer.parseInt(m.group(3)) + Integer.parseInt(m.group(2))) / Integer.parseInt(m.group(1));
    }

    private static void equation(String e, List<String> t) {
        Matcher m = EQUATION.matcher(e);
        assertTrue(m.matches(), "读不出方程");
        int right = Integer.parseInt(m.group(3)) + Integer.parseInt(m.group(2));
        assertEquals(List.of("两边同时加 " + m.group(2) + "，得 " + m.group(1) + "x＝" + right,
                "两边同时除以 " + m.group(1) + "，得 x＝" + solution(e)), t);
    }

    /** covers: SC-71, SC-72, SC-73, SC-74, SC-75, SC-76, SC-78 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-001 003 004 007 008 010 BOUNDARY-002 七年级 13 种题型各 5000 道的详解/question-generation/explain-answers-grade7-9")
    void everyQuestionHasCorrectExplanation() {
        assertEquals(13, types(7).size());
        assertEquals(2, types(7).stream().filter(t -> t.getName().contains("综合练习")).count());
        assertEquals(13 * BATCH, checkRandom(types(7), SPECS));
    }

    /** covers: SC-71 */
    @Test
    @DisplayName("TC-API-IDEMPOTENT-001 核对同一种子两次的详解相同（七年级）/question-generation/explain-answers-grade7-9")
    void sameSeedGivesSameExplanation() {
        checkSameSeed(types(7));
    }

    /** covers: SC-72 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-002 核对 3－(-5) 的详解/question-generation/explain-answers-grade7-9")
    void rationalSubtraction() {
        Question q = find(QuestionType.G7T1_2, "3－(-5)＝", SEED);
        assertEquals(List.of("有理数减法法则：减去一个数，等于加这个数的相反数", "有理数加法法则（同号两数相加，取相同的符号，并把绝对值相加）"), q.getExplanation().bases());
        assertEquals(List.of("3－(-5)＝3＋5", "3＋5＝8"), texts(q));
        assertEquals(List.of(SUB, ADD), stepBases(q));
        assertEquals("8", q.getAnswer());
    }

    /** covers: SC-74 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-006 核对七年级固定题目的依据和步骤/question-generation/explain-answers-grade7-9")
    void fixedQuestionsMatchSpec() {
        assertEquals(SPECS.keySet(), checkTable(TABLE, Map.of()));
    }

    /** covers: SC-75 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-008 核对公式题先写公式再代入/question-generation/explain-answers-grade7-9")
    void formulaFirst() {
        Question q = find(QuestionType.G7T2_4, "(x＋3)(x－3)＝", SEED);
        assertEquals("平方差公式 (a＋b)(a－b)＝a²－b²", q.getExplanation().bases().get(0));
        assertEquals(List.of("公式中的 a 是 x、b 是 3，得 (x＋3)(x－3)＝x²－3²", "x²－3²＝x²－9"), texts(q));
        // b 是 1 的情况两种公式都要有
        assertEquals("完全平方公式 (a＋b)²＝a²＋2ab＋b²", find(QuestionType.G7T2_5, "(x＋1)²＝", SEED).getExplanation().bases().get(0));
        assertEquals("x²－1", find(QuestionType.G7T2_4, "(x＋1)(x－1)＝", SEED).getAnswer());
    }

    /** covers: SC-76 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-009 核对 3x－5＝10 的详解/question-generation/explain-answers-grade7-9")
    void twoStepEquation() {
        Question q = find(QuestionType.G7T2_6, "3x－5＝10, x＝", SEED);
        assertEquals(List.of("等式的性质"), q.getExplanation().bases());
        assertEquals(List.of("两边同时加 5，得 3x＝15", "两边同时除以 3，得 x＝5"), texts(q));
        assertEquals(List.of("等式的性质", "等式的性质"), stepBases(q));
        assertEquals("5", q.getAnswer());
        // 解为正数、0、负数都要出现过
        Set<Integer> signs = new TreeSet<>();
        for (Question e : new QuestionGenerator(SEED).generateBatch(QuestionType.G7T2_6, BATCH)) signs.add(Integer.signum(solution(e.getExpression())));
        assertEquals(Set.of(-1, 0, 1), signs);
    }

    /** covers: SC-78 */
    @Test
    @DisplayName("TC-API-BOUNDARY-001 核对四道特殊数字题/question-generation/explain-answers-grade7-9")
    void specialNumbers() {
        special(QuestionType.G7T1_5, "0a＋3a＝", "3a", "合并同类项法则", "0a＋3a＝(0＋3)a", "(0＋3)a＝3a");
        special(QuestionType.G7T1_5, "-2a＋1a＝", "-a", "合并同类项法则", "-2a＋1a＝(-2＋1)a", "(-2＋1)a＝-a");
        special(QuestionType.G7T2_6, "2x－3＝-3, x＝", "0", "等式的性质", "两边同时加 3，得 2x＝0", "两边同时除以 2，得 x＝0");
        special(QuestionType.G7T2_6, "3x－1＝-7, x＝", "-2", "等式的性质", "两边同时加 1，得 3x＝-6", "两边同时除以 3，得 x＝-2");
    }

    private static void special(QuestionType type, String exp, String result, String basis, String... steps) {
        Question q = find(type, exp, SEED);
        assertEquals(result, q.getAnswer());
        assertEquals(List.of(steps), texts(q));
        assertEquals(List.of(basis, basis), stepBases(q));
    }

    /** covers: SC-78 */
    @Test
    @DisplayName("TC-API-BOUNDARY-002 检查方法能分出对错（七年级）/question-generation/explain-answers-grade7-9")
    void checkerTellsRightFromWrong() {
        for (String wrong : List.of("(-7)＋3＝7－3", "-(4×5)＝20", "(-3)×(-3)＝-9", "(3＋(-2))a＝5a", "a³·a⁴＝a¹²",
                "x²－3²＝x²－6", "x²＋2·x·5＋5²＝x²＋25", "x²－3²＝x²－9y")) assertFalse(holds("", wrong), wrong);
        for (String right : List.of("(-7)＋3＝-(7－3)", "-(4×5)＝-20", "(-3)×(-3)＝9", "(3＋(-2))a＝a", "a³·a⁴＝a³⁺⁴",
                "x²－3²＝x²－9", "x²＋2·x·5＋5²＝x²＋10x＋25")) assertTrue(holds("", right), right);
    }

    /** covers: SC-78 */
    @Test
    @DisplayName("TC-API-BOUNDARY-003 核对步数与本题情况对应（七年级）/question-generation/explain-answers-grade7-9")
    void stepCountFollowsNumbers() {
        Set<String> seen = new TreeSet<>();
        for (Question q : new QuestionGenerator(SEED).generateBatch(QuestionType.G7T1_1, BATCH)) {
            boolean opposite = q.getAnswer().equals("0");
            seen.add("加法 " + opposite);
            assertEquals(opposite ? 1 : 2, texts(q).size(), q.toString());
        }
        for (Question q : new QuestionGenerator(SEED).generateBatch(QuestionType.G7T1_2, BATCH)) {
            boolean three = q.getExpression().startsWith("-") && !q.getAnswer().equals("0");
            seen.add(three ? "减法 异号" : q.getAnswer().equals("0") ? "减法 相反数" : q.getExpression().startsWith("0") ? "减法 有 0" : "减法 都是正数");
            assertEquals(three ? 3 : 2, texts(q).size(), q.toString());
        }
        assertEquals(6, seen.size(), seen.toString());
    }

    /** 抄自规格的固定题目对照表 */
    private static final String TABLE = """
            有理数加法（含负数） ## (-7)＋3＝ ## `(-7)＋3＝-(7－3)` — 有理数加法法则；`-(7－3)＝-4` — 有理数加法法则
            有理数加法（含负数） ## (-3)＋7＝ ## `(-3)＋7＝7－3` — 有理数加法法则；`7－3＝4` — 有理数加法法则
            有理数加法（含负数） ## (-4)＋4＝ ## `(-4)＋4＝0` — 有理数加法法则
            有理数减法（含负数） ## 3－(-5)＝ ## `3－(-5)＝3＋5` — 有理数减法法则；`3＋5＝8` — 有理数加法法则
            有理数减法（含负数） ## -7－(-3)＝ ## `-7－(-3)＝-7＋3` — 有理数减法法则；`-7＋3＝-(7－3)` — 有理数加法法则；`-(7－3)＝-4` — 有理数加法法则
            有理数减法（含负数） ## -3－(-7)＝ ## `-3－(-7)＝-3＋7` — 有理数减法法则；`-3＋7＝7－3` — 有理数加法法则；`7－3＝4` — 有理数加法法则
            有理数减法（含负数） ## -5－(-5)＝ ## `-5－(-5)＝-5＋5` — 有理数减法法则；`-5＋5＝0` — 有理数加法法则
            有理数减法（含负数） ## 0－(-3)＝ ## `0－(-3)＝0＋3` — 有理数减法法则；`0＋3＝3` — 有理数加法法则
            有理数乘法与除法口算 ## (-4)×5＝ ## `(-4)×5＝-(4×5)` — 有理数乘法法则；`-(4×5)＝-20` — 有理数乘法法则
            有理数乘法与除法口算 ## (-20)÷(-4)＝ ## `(-20)÷(-4)＝20÷4` — 有理数除法法则；`20÷4＝5` — 有理数除法法则
            有理数乘方口算 ## (-2)³＝ ## `(-2)³＝(-2)×(-2)×(-2)` — 乘方的意义；`(-2)×(-2)×(-2)＝-8` — 乘方的符号规律
            有理数乘方口算 ## (-3)²＝ ## `(-3)²＝(-3)×(-3)` — 乘方的意义；`(-3)×(-3)＝9` — 乘方的符号规律
            合并同类项口算 ## 3a＋-2a＝ ## `3a＋-2a＝(3＋(-2))a` — 合并同类项法则；`(3＋(-2))a＝a` — 合并同类项法则
            合并同类项口算 ## 2a＋3a＝ ## `2a＋3a＝(2＋3)a` — 合并同类项法则；`(2＋3)a＝5a` — 合并同类项法则
            合并同类项口算 ## -3a＋-2a＝ ## `-3a＋-2a＝(-3＋(-2))a` — 合并同类项法则；`(-3＋(-2))a＝-5a` — 合并同类项法则
            同底数幂乘除口算 ## a³·a⁴＝ ## `a³·a⁴＝a³⁺⁴` — 同底数幂的乘法；`a³⁺⁴＝a⁷` — 同底数幂的乘法
            同底数幂乘除口算 ## x⁷÷x³＝ ## `x⁷÷x³＝x⁷⁻³` — 同底数幂的除法；`x⁷⁻³＝x⁴` — 同底数幂的除法
            幂的乘方与积的乘方 ## (a²)³＝ ## `底数 a 不变，指数是 2×3，得 (a²)³＝a⁶` — 幂的乘方
            单项式乘除整式口算 ## 3x·4x²＝ ## `3x·4x²＝(3×4)·(x·x²)` — 单项式乘单项式法则；`(3×4)·(x·x²)＝12x³` — 单项式乘单项式法则
            平方差公式口算展开 ## (x＋3)(x－3)＝ ## `公式中的 a 是 x、b 是 3，得 (x＋3)(x－3)＝x²－3²` — 平方差公式；`x²－3²＝x²－9` — 乘方的意义
            完全平方公式口算展开 ## (x＋5)²＝ ## `公式中的 a 是 x、b 是 5，得 (x＋5)²＝x²＋2·x·5＋5²` — 完全平方公式；`x²＋2·x·5＋5²＝x²＋10x＋25` — 乘方的意义
            一元一次方程口算求解 ## 3x－5＝10, x＝ ## `两边同时加 5，得 3x＝15` — 等式的性质；`两边同时除以 3，得 x＝5` — 等式的性质
            """;
}
