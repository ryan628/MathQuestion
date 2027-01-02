package com.mathquestion.generator;

import com.mathquestion.generator.ExplainChecks.TypeSpec;
import com.mathquestion.model.Question;
import com.mathquestion.model.QuestionType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import static com.mathquestion.generator.ExplainChecks.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * 九年级题目的详解
 */
class ExplainGrade9Test {

    private static final String TRIG = "锐角三角函数的定义", ORDER = "四则混合运算的顺序", SQRT = "算术平方根的定义";
    private static final Pattern FUNCTION = Pattern.compile("(?:sin|cos|tan)\\d\\d°");

    private static final Map<QuestionType, TypeSpec> SPECS = new EnumMap<>(QuestionType.class);

    private static void spec(QuestionType t, String shape, Function<String, List<String>> must, List<String> may, BiConsumer<String, List<String>> start) {
        SPECS.put(t, new TypeSpec(Pattern.compile(shape), must, may, start));
    }

    static {
        spec(QuestionType.G9T1_1, "x²＝\\d+, x＝", e -> List.of("平方根的定义"), List.of(), (e, t) -> {
            int c = Integer.parseInt(e.substring(3, e.indexOf(','))), r = (int) Math.round(Math.sqrt(c));
            assertEquals(List.of("因为 " + r + "²＝" + c + "，(-" + r + ")²＝" + c + "，所以 x＝±" + r), t);
            assertEquals(c, r * r);
        });
        spec(QuestionType.G9T1_2, "x\\(x－\\d\\)＝0, x＝", e -> List.of("如果两个因式的积是 0，那么至少有一个因式是 0", "等式的性质"), List.of(), (e, t) -> {
            char n = e.charAt(4);
            assertEquals(List.of("由 x(x－" + n + ")＝0，得 x＝0 或 x－" + n + "＝0", "由 x－" + n + "＝0 得 x＝" + n + "，所以 x＝0或" + n), t);
        });
        spec(QuestionType.G9T1_3, "(sin|cos|tan)\\d\\d°＝", ExplainGrade9Test::trigBases, null, saidAt(-1));
        spec(QuestionType.G9T2_1, ".*(sin|cos|tan)\\d\\d°.*[＋－×].+＝|.+[＋－×](sin|cos|tan)\\d\\d°＝", ExplainGrade9Test::trigBases, null, EVALUATED);
        spec(QuestionType.G9T2_2, "y＝\\(x－\\d\\)²＋\\d 顶点＝", e -> List.of("顶点式"), List.of(), saidAt(-1));
        spec(QuestionType.G9T2_3, "\\|-\\d\\|＋\\(π-1\\)⁰＝|√\\d+＋\\(-1\\)⁰＝|2⁻¹＋1/2＝|\\(-\\d\\)²－√\\d+＝|\\(√\\d\\)²－2⁰＝|\\|-3\\|－\\(-2\\)＝",
                ExplainGrade9Test::finalReview, List.of(), EVALUATED);
    }

    /** 函数的定义、各函数值的来历，混合运算再加运算顺序 */
    private static List<String> trigBases(String e) {
        List<String> list = new ArrayList<>(List.of(TRIG));
        Matcher m = FUNCTION.matcher(e);
        while (m.find()) list.add(ORIGINS.get(m.group()));
        if (!e.matches("(sin|cos|tan)\\d\\d°＝")) list.add(ORDER);
        if (e.contains("√")) list.addAll(List.of("算术平方根的定义（一个正数的平方等于 a，这个正数就是 a 的算术平方根）", "分数与除法的关系"));
        return list;
    }

    private static List<String> finalReview(String e) {
        List<String> list = new ArrayList<>();
        if (e.contains("|")) list.add("绝对值的意义");
        if (e.contains("⁰")) list.add("零指数幂");
        if (e.contains("⁻¹")) list.add("负整数指数幂");
        if (e.startsWith("(-")) list.add("乘方的意义");
        if (e.contains("√")) list.add(SQRT);
        if (e.contains("－")) list.add("有理数减法法则");
        if (e.contains("＋") || e.contains("－(-")) list.add("有理数加法法则");
        return list;
    }

    /** covers: SC-71, SC-73, SC-74, SC-77 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-001 003 004 007 011 BOUNDARY-002 九年级 8 种题型各 5000 道的详解/question-generation/explain-answers-grade7-9")
    void everyQuestionHasCorrectExplanation() {
        assertEquals(8, types(9).size());
        assertEquals(2, types(9).stream().filter(t -> t.getName().contains("综合练习")).count());
        assertEquals(8 * BATCH, checkRandom(types(9), SPECS));
    }

    /** covers: SC-71 */
    @Test
    @DisplayName("TC-API-IDEMPOTENT-001 核对同一种子两次的详解相同（九年级）/question-generation/explain-answers-grade7-9")
    void sameSeedGivesSameExplanation() {
        checkSameSeed(types(9));
    }

    /** covers: SC-74, SC-77 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-006 011 核对九年级固定题目的依据和步骤/question-generation/explain-answers-grade7-9")
    void fixedQuestionsMatchSpec() {
        Set<QuestionType> expected = new HashSet<>(SPECS.keySet());
        expected.removeAll(Set.of(QuestionType.G9T1_3, QuestionType.G9T2_1));
        assertEquals(expected, checkTable(TABLE, Map.of()));
    }

    private static final Map<String, String> TRIG_STEPS = Map.of(
            "sin30°", "直角三角形中，30° 角所对的直角边是斜边的一半，所以 sin30°＝1/2",
            "cos60°", "60° 角的邻边就是 30° 角的对边，是斜边的一半，所以 cos60°＝1/2",
            "tan45°", "等腰直角三角形的两条直角边相等，所以 tan45°＝1",
            "sin45°", "等腰直角三角形两条直角边为 1 时，斜边为 √2，所以 sin45°＝1/√2＝√2/2",
            "cos45°", "等腰直角三角形两条直角边为 1 时，斜边为 √2，所以 cos45°＝1/√2＝√2/2",
            "cos30°", "30° 角的对边为 1 时，斜边为 2，邻边为 √3，所以 cos30°＝√3/2",
            "tan60°", "60° 角的邻边为 1 时，斜边为 2，对边为 √3，所以 tan60°＝√3",
            "tan30°", "30° 角的对边为 1 时，斜边为 2，邻边为 √3，所以 tan30°＝1/√3＝√3/3");

    /** covers: SC-79 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-012 核对八个特殊角函数值的来历/question-generation/explain-answers-grade7-9")
    void specialAngles() {
        TRIG_STEPS.forEach((f, step) -> {
            Question q = find(QuestionType.G9T1_3, f + "＝", SEED);
            assertEquals(List.of(step), texts(q));
            assertEquals(List.of(TRIG), stepBases(q));
            assertEquals(List.of(TRIG, step.substring(0, step.indexOf("，所以 "))), q.getExplanation().bases());
            assertFalse(q.getExplanation().toString().contains("特殊角三角函数值"));
        });
        assertEquals(TRIG_STEPS.keySet().stream().map(f -> f + "＝").collect(Collectors.toSet()), expressions(QuestionType.G9T1_3));
    }

    private static Set<String> expressions(QuestionType type) {
        return new QuestionGenerator(SEED).generateBatch(type, BATCH).stream().map(Question::getExpression).collect(Collectors.toSet());
    }

    /** covers: SC-80 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-013 核对 2sin30°＋tan45° 的详解/question-generation/explain-answers-grade7-9")
    void mixedTrig() {
        Question q = find(QuestionType.G9T2_1, "2sin30°＋tan45°＝", SEED);
        assertEquals(List.of(TRIG_STEPS.get("sin30°"), TRIG_STEPS.get("tan45°"), "2sin30°＋tan45°＝2×1/2＋1", "2×1/2＋1＝2"), texts(q));
        assertEquals(List.of(TRIG, TRIG, ORDER, ORDER), stepBases(q));
        assertEquals(List.of(TRIG, "直角三角形中，30° 角所对的直角边是斜边的一半", "等腰直角三角形的两条直角边相等", ORDER), q.getExplanation().bases());
        assertEquals("2", q.getAnswer());
    }

    /** covers: SC-80 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-014 核对其他五种混合运算的来历/question-generation/explain-answers-grade7-9")
    void otherMixedTrig() {
        mixed("2cos60°－1＝", List.of("cos60°"), List.of(ORDER, ORDER), "2cos60°－1＝2×1/2－1", "2×1/2－1＝0");
        mixed("tan45°＋cos60°＝", List.of("tan45°", "cos60°"), List.of(ORDER, ORDER), "tan45°＋cos60°＝1＋1/2", "1＋1/2＝3/2");
        mixed("4sin30°－tan45°＝", List.of("sin30°", "tan45°"), List.of(ORDER, ORDER), "4sin30°－tan45°＝4×1/2－1", "4×1/2－1＝1");
        mixed("√3tan30°＋1＝", List.of("tan30°"), List.of(ORDER, SQRT, "分数与除法的关系", ORDER),
                "√3tan30°＋1＝√3×√3/3＋1", "√3×√3/3＋1＝3/3＋1", "3/3＋1＝1＋1", "1＋1＝2");
        mixed("2sin30°×tan45°＝", List.of("sin30°", "tan45°"), List.of(ORDER, ORDER), "2sin30°×tan45°＝2×1/2×1", "2×1/2×1＝1");
        assertEquals(Set.of("2sin30°＋tan45°＝", "2cos60°－1＝", "tan45°＋cos60°＝", "4sin30°－tan45°＝", "√3tan30°＋1＝", "2sin30°×tan45°＝"),
                expressions(QuestionType.G9T2_1));
    }

    private static void mixed(String exp, List<String> functions, List<String> bases, String... steps) {
        Question q = find(QuestionType.G9T2_1, exp, SEED);
        List<String> texts = new ArrayList<>(), names = new ArrayList<>();
        for (String f : functions) {
            texts.add(TRIG_STEPS.get(f));
            names.add(TRIG);
        }
        texts.addAll(List.of(steps));
        names.addAll(bases);
        assertEquals(texts, texts(q));
        assertEquals(names, stepBases(q));
    }

    /** covers: SC-78 */
    @Test
    @DisplayName("TC-API-BOUNDARY-002 检查方法能分出对错（九年级）/question-generation/explain-answers-grade7-9")
    void checkerTellsRightFromWrong() {
        String nine = "x²＝9, x＝", curve = "y＝(x－1)²＋3 顶点＝";
        assertFalse(holds("", "cos30°＝1/2"));
        assertTrue(holds("", "cos30°＝√3/2"));
        assertFalse(holds(nine, "因为 3²＝9，所以 x＝3"));
        assertTrue(holds(nine, "因为 3²＝9，(-3)²＝9，所以 x＝±3"));
        assertFalse(holds(curve, "对照顶点式，h 是 3、k 是 1，所以 " + curve + "(3,1)"));
        assertTrue(holds(curve, "对照顶点式，h 是 1、k 是 3，所以 " + curve + "(1,3)"));
        assertFalse(holds("", TRIG_STEPS.get("sin30°").replace("sin30°", "cos60°")));
        TRIG_STEPS.values().forEach(s -> assertTrue(holds("", s), s));
    }

    /** 抄自规格的固定题目对照表 */
    private static final String TABLE = """
            一元二次方程直接开平方 ## x²＝9, x＝ ## `因为 3²＝9，(-3)²＝9，所以 x＝±3` — 平方根的定义
            一元二次方程因式分解求根 ## x(x－4)＝0, x＝ ## `由 x(x－4)＝0，得 x＝0 或 x－4＝0` — 如果两个因式的积是 0，那么至少有一个因式是 0；`由 x－4＝0 得 x＝4，所以 x＝0或4` — 等式的性质
            二次函数顶点坐标口算 ## y＝(x－1)²＋3 顶点＝ ## `对照顶点式，h 是 1、k 是 3，所以 y＝(x－1)²＋3 顶点＝(1,3)` — 顶点式
            中考代数式计算综合冲刺 ## |-3|＋(π-1)⁰＝ ## `|-3|＝3` — 绝对值的意义；`(π-1)⁰＝1` — 零指数幂；`|-3|＋(π-1)⁰＝3＋1` — 有理数加法法则；`3＋1＝4` — 有理数加法法则
            中考代数式计算综合冲刺 ## √9＋(-1)⁰＝ ## `√9＝3` — 算术平方根的定义；`(-1)⁰＝1` — 零指数幂；`√9＋(-1)⁰＝3＋1` — 有理数加法法则；`3＋1＝4` — 有理数加法法则
            中考代数式计算综合冲刺 ## 2⁻¹＋1/2＝ ## `2⁻¹＝1/2` — 负整数指数幂；`2⁻¹＋1/2＝1/2＋1/2` — 有理数加法法则；`1/2＋1/2＝1` — 有理数加法法则
            中考代数式计算综合冲刺 ## (-3)²－√9＝ ## `(-3)²＝9` — 乘方的意义；`√9＝3` — 算术平方根的定义；`(-3)²－√9＝9－3` — 有理数减法法则；`9－3＝6` — 有理数减法法则
            中考代数式计算综合冲刺 ## (√5)²－2⁰＝ ## `(√5)²＝5` — 算术平方根的定义；`2⁰＝1` — 零指数幂；`(√5)²－2⁰＝5－1` — 有理数减法法则；`5－1＝4` — 有理数减法法则
            中考代数式计算综合冲刺 ## |-3|－(-2)＝ ## `|-3|＝3` — 绝对值的意义；`|-3|－(-2)＝3＋2` — 有理数减法法则；`3＋2＝5` — 有理数加法法则
            """;
}
