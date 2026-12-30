package com.mathquestion.generator;

import com.mathquestion.generator.ExplainChecks.TypeSpec;
import com.mathquestion.model.Question;
import com.mathquestion.model.QuestionType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashSet;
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
 * 五、六年级题目的详解
 */
class ExplainGrade5To6Test {

    private static final String F = "\\d+/\\d+";
    private static final String REDUCE = "分数的基本性质", WHOLE = "分数与除法的关系", ZERO = "小数的性质";
    private static final String ORDER = "四则混合运算的顺序", SAME = "同分母分数加减的法则", BY_INT = "分数乘整数的计算法则";

    private static final Map<QuestionType, TypeSpec> SPECS = new EnumMap<>(QuestionType.class);

    private static void spec(QuestionType t, String shape, Function<String, List<String>> must, List<String> may, BiConsumer<String, List<String>> start) {
        SPECS.put(t, new TypeSpec(Pattern.compile(shape), must, may, start));
    }

    private static void spec(QuestionType t, String shape, List<String> must, List<String> may, BiConsumer<String, List<String>> start) {
        spec(t, shape, e -> must, may, start);
    }

    static {
        spec(QuestionType.G5T1_1, "(\\(-\\d\\)|\\d)＋(\\(-\\d\\)|\\d)＝", ExplainGrade5To6Test::signedSum, List.of(), FROM_PROBLEM);
        spec(QuestionType.G5T1_2, "\\d\\.\\d\\d＋\\d\\.\\d\\d＝", List.of("小数加法的计算法则"), List.of(ZERO), FROM_PROBLEM);
        spec(QuestionType.G5T1_3, "\\d\\.\\d\\d－\\d\\.\\d\\d＝", List.of("小数减法的计算法则"), List.of(ZERO), FROM_PROBLEM);
        spec(QuestionType.G5T1_4, "0\\.\\d×0\\.\\d＝", List.of("小数乘法的计算法则"), List.of(ZERO), saidAt(1));
        spec(QuestionType.G5T1_5, "\\d\\.\\d\\d÷0\\.\\d＝", List.of("商不变的规律", "除数是整数的除法"), List.of(), saidAt(0));
        spec(QuestionType.G5T1_6, "\\d+\\.\\d+[×÷]100?＝", List.of("小数点位置移动引起小数大小变化的规律"), List.of(), saidAt(0));
        spec(QuestionType.G5T2_1, "\\(\\d, \\d\\)最大公因数＝|\\[\\d, \\d\\]最小公倍数＝",
                e -> List.of(e.startsWith("(") ? "最大公因数的意义" : "最小公倍数的意义"), List.of(), saidAt(-1));
        spec(QuestionType.G5T2_2, F + "＋" + F + "＝", List.of("异分母分数加法的法则", REDUCE), List.of(WHOLE), FROM_PROBLEM);
        spec(QuestionType.G5T2_3, F + "－" + F + "＝", List.of("异分母分数减法的法则", REDUCE), List.of(WHOLE), FROM_PROBLEM);
        spec(QuestionType.G5T2_4, "(1|" + F + ")[＋－]" + F + "[＋－]" + F + "＝", ExplainGrade5To6Test::mixedFractions, List.of(REDUCE, WHOLE), FROM_PROBLEM);
        spec(QuestionType.G5T2_5, "x＋\\d+＝\\d+, x＝|\\dx＝\\d+, x＝", List.of("等式的性质"), List.of(), ExplainGrade5To6Test::equation);
        spec(QuestionType.G6T1_1, F + "×\\d+＝", List.of(BY_INT), List.of(REDUCE, WHOLE), FROM_PROBLEM);
        spec(QuestionType.G6T1_2, F + "×" + F + "＝", List.of("分数乘分数的计算法则"), List.of(), FROM_PROBLEM);
        spec(QuestionType.G6T1_3, F + "的倒数＝", List.of("倒数的意义"), List.of(REDUCE, WHOLE), saidAt(0));
        spec(QuestionType.G6T1_4, F + "÷\\d+＝|\\d+÷" + F + "＝|" + F + "÷" + F + "＝", ExplainGrade5To6Test::division, List.of(REDUCE, WHOLE), ExplainGrade5To6Test::divisionStart);
        spec(QuestionType.G6T1_5, "\\d+ : \\d+ 化简＝", List.of("比的基本性质"), List.of(), saidAt(0));
        spec(QuestionType.G6T2_1, "\\d+%化为小数＝", List.of("百分数化小数的方法"), List.of(ZERO), (e, t) -> {
            assertTrue(t.get(0).contains("得 " + e.replace("化为小数", "")));
            linked(t, 1);
        });
        spec(QuestionType.G6T2_2, "\\d+的\\d+%＝", List.of("求一个数的百分之几是多少，用乘法计算"), List.of(), FROM_PROBLEM);
        spec(QuestionType.G6T2_3, "x : \\d+ ＝ \\d+ : \\d+, x＝", List.of("比例的基本性质", "等式的性质"), List.of(), (e, t) -> {
            Matcher m = Pattern.compile("x : (\\d+) ＝ (\\d+) : (\\d+), x＝").matcher(e);
            assertTrue(m.matches());
            int product = Integer.parseInt(m.group(1)) * Integer.parseInt(m.group(2)), d = Integer.parseInt(m.group(3));
            assertEquals(List.of("外项的积等于内项的积，得 " + d + "x＝" + product, "两边同时除以 " + d + "，得 x＝" + product / d), t);
        });
        spec(QuestionType.G6T2_4, "\\d+×\\d+÷\\d＝|(\\d+)×3/4＋\\1×1/4＝|1/2＋\\d×1/2＝|\\(1/2＋1/4\\)×\\d+＝", e ->
                e.contains("÷") ? List.of(ORDER)
                        : e.contains("3/4") ? List.of(ORDER, "乘法分配律", SAME, WHOLE)
                        : e.startsWith("1/2") ? List.of(ORDER, BY_INT, SAME)
                        : List.of(ORDER, REDUCE, "异分母分数加法的法则", BY_INT), List.of(WHOLE), ExplainGrade5To6Test::review);
    }

    /** 0.25＋0.35 这类题平均 16 万道才出现一次，选用能在上限内取到的种子 */
    private static final Map<QuestionType, Long> SEEDS = Map.of(QuestionType.G5T1_2, 1L, QuestionType.G5T1_3, 1L, QuestionType.G5T1_6, 1L);

    private static List<QuestionType> types() {
        List<QuestionType> list = new ArrayList<>(ExplainChecks.types(5));
        list.addAll(ExplainChecks.types(6));
        return list;
    }

    // ---------- 各题型的依据和衔接 ----------

    private static List<String> signedSum(String e) {
        String[] s = body(e).replaceAll("[()]", "").split("＋");
        int a = Integer.parseInt(s[0]), b = Integer.parseInt(s[1]);
        if (a == 0 || b == 0) return List.of("一个数同 0 相加仍得这个数");
        if (a + b == 0) return List.of("互为相反数的两个数相加得 0");
        return List.of(a > 0 == b > 0 ? "同号相加的法则" : "异号相加的法则");
    }

    private static List<String> mixedFractions(String e) {
        List<String> list = new ArrayList<>(List.of("分数加减混合运算的顺序", SAME));
        Set<String> denominators = new HashSet<>();
        Matcher m = Pattern.compile("/(\\d+)").matcher(e);
        while (m.find()) denominators.add(m.group(1));
        if (denominators.size() > 1) list.add(REDUCE);
        if (e.startsWith("1－")) list.add(WHOLE);
        return list;
    }

    /** 除数换成倒数：分子是 1 时写整数，其他只交换分子分母 */
    private static String timesReciprocal(String e) {
        String[] s = body(e).split("÷");
        String[] d = s[1].split("/");
        return s[0] + "×" + (d.length == 1 ? "1/" + d[0] : d[0].equals("1") ? d[1] : d[1] + "/" + d[0]);
    }

    private static List<String> division(String e) {
        String product = timesReciprocal(e);
        String[] s = product.split("×");
        List<String> list = new ArrayList<>(List.of("分数除法的计算法则"));
        if (s[0].contains("/") && s[1].contains("/")) list.add("分数乘法的计算法则");
        else if (product.contains("/")) list.add(BY_INT);
        return list;
    }

    private static void divisionStart(String e, List<String> t) {
        FROM_PROBLEM.accept(e, t);
        assertEquals(timesReciprocal(e), right(t.get(0)), "没有写成乘除数的倒数");
    }

    private static void equation(String e, List<String> t) {
        Matcher m = Pattern.compile("x＋(\\d+)＝(\\d+), x＝").matcher(e);
        if (m.matches()) {
            int x = Integer.parseInt(m.group(2)) - Integer.parseInt(m.group(1));
            assertEquals(List.of("两边同时减 " + m.group(1) + "，得 x＝" + x), t);
            return;
        }
        m = Pattern.compile("(\\d+)x＝(\\d+), x＝").matcher(e);
        assertTrue(m.matches(), "读不出方程");
        int x = Integer.parseInt(m.group(2)) / Integer.parseInt(m.group(1));
        assertEquals(List.of("两边同时除以 " + m.group(1) + "，得 x＝" + x), t);
    }

    private static void review(String e, List<String> t) {
        if (e.contains("÷")) {
            FROM_PROBLEM.accept(e, t);
        } else if (e.contains("3/4")) {
            assertEquals(body(e), left(t.get(0)));
            assertTrue(right(t.get(0)).endsWith("×(" + left(t.get(1)) + ")"));
            linked(t.subList(1, 3), 1);
            assertEquals(right(t.get(0)), left(t.get(3)));
            linked(t, 4);
        } else if (e.startsWith("1/2")) {
            assertEquals(body(e), left(t.get(1)));
            assertEquals("1/2＋" + left(t.get(0)), left(t.get(1)));
            assertEquals("1/2＋" + right(t.get(0)), right(t.get(1)));
            linked(t, 2);
        } else {
            assertEquals("1/2＋1/4", left(t.get(0)));
            linked(t.subList(0, 2), 1);
            assertEquals(body(e), left(t.get(2)));
            assertEquals(right(t.get(1)) + e.substring(e.indexOf('×'), e.length() - 1), right(t.get(2)));
            linked(t, 3);
        }
    }

    // ---------- 用例 ----------

    /** covers: SC-65, SC-66, SC-67, SC-68, SC-69, SC-70 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-001 003 004 007 009 BOUNDARY-002 24 种题型各 5000 道的详解/question-generation/explain-answers-grade5-6")
    void everyQuestionHasCorrectExplanation() {
        assertEquals(24, types().size());
        assertEquals(4, types().stream().filter(t -> t.getName().contains("综合练习")).count());
        assertEquals(20, SPECS.size());
        assertEquals(24 * BATCH, checkRandom(types(), SPECS));
    }

    /** covers: SC-65 */
    @Test
    @DisplayName("TC-API-IDEMPOTENT-001 核对同一种子两次的详解相同/question-generation/explain-answers-grade5-6")
    void sameSeedGivesSameExplanation() {
        checkSameSeed(types());
    }

    /** covers: SC-66 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-002 核对 0.3×0.4 的详解/question-generation/explain-answers-grade5-6")
    void decimalMultiplication() {
        Question q = find(QuestionType.G5T1_4, "0.3×0.4＝", SEED);
        assertEquals(List.of("小数乘法的计算法则（先按整数乘，再看因数共有几位小数）"), q.getExplanation().bases());
        assertEquals(List.of("先按整数乘，3×4＝12", "因数共有 2 位小数，得 0.3×0.4＝0.12"), texts(q));
        assertEquals(List.of("小数乘法的计算法则", "小数乘法的计算法则"), stepBases(q));
        assertEquals("0.12", q.getAnswer());
    }

    /** covers: SC-67 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-005 核对 1/6＋1/3 的详解/question-generation/explain-answers-grade5-6")
    void fractionAddition() {
        Question q = find(QuestionType.G5T2_2, "1/6＋1/3＝", SEED);
        assertEquals(List.of("1/6＋1/3＝1/6＋2/6", "1/6＋2/6＝3/6", "3/6＝1/2"), texts(q));
        assertEquals("1/2", q.getAnswer());
    }

    /** covers: SC-68 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-006 核对 20 种题型固定题目的依据和步骤/question-generation/explain-answers-grade5-6")
    void fixedQuestionsMatchSpec() {
        assertEquals(SPECS.keySet(), checkTable(TABLE, SEEDS));
    }

    /** covers: SC-69 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-008 核对 x＋5＝20 的详解/question-generation/explain-answers-grade5-6")
    void oneStepEquation() {
        Question q = find(QuestionType.G5T2_5, "x＋5＝20, x＝", SEED);
        assertEquals(List.of("等式的性质"), q.getExplanation().bases());
        assertEquals(List.of("两边同时减 5，得 x＝15"), texts(q));
        assertEquals(List.of("等式的性质"), stepBases(q));
        assertEquals("15", q.getAnswer());

        // 两种方程都要出现过
        List<Question> batch = new QuestionGenerator(SEED).generateBatch(QuestionType.G5T2_5, BATCH);
        assertTrue(batch.stream().anyMatch(e -> e.getExpression().startsWith("x＋")));
        assertTrue(batch.stream().anyMatch(e -> !e.getExpression().startsWith("x＋")));
    }

    /** covers: SC-70 */
    @Test
    @DisplayName("TC-API-BOUNDARY-001 核对五道特殊数字题/question-generation/explain-answers-grade5-6")
    void specialNumbers() {
        special(QuestionType.G5T1_1, "0＋(-3)＝", "-3", List.of("一个数同 0 相加仍得这个数"), "0＋(-3)＝-3");
        special(QuestionType.G5T1_1, "(-4)＋4＝", "0", List.of("互为相反数的两个数相加得 0"), "(-4)＋4＝0");
        special(QuestionType.G5T2_1, "[3, 6]最小公倍数＝", "6", List.of("最小公倍数的意义（两个数公有的倍数中最小的一个）"),
                "6 的倍数有 6", "其中最先是 3 的倍数的是 6，所以 [3, 6]最小公倍数＝6");
        special(QuestionType.G5T2_1, "[4, 4]最小公倍数＝", "4", List.of("最小公倍数的意义（两个数公有的倍数中最小的一个）"),
                "4 的倍数有 4", "其中最先是 4 的倍数的是 4，所以 [4, 4]最小公倍数＝4");
        special(QuestionType.G6T1_3, "2/6的倒数＝", "3", List.of("倒数的意义（乘积是 1 的两个数互为倒数）", "分数与除法的关系"),
                "交换 2/6 的分子和分母，得 2/6的倒数＝6/2", "6/2＝3");
    }

    private static void special(QuestionType type, String exp, String result, List<String> bases, String... steps) {
        Question q = find(type, exp, SEED);
        assertEquals(result, q.getAnswer());
        assertEquals(bases, q.getExplanation().bases());
        assertEquals(List.of(steps), texts(q));
        assertEquals(result, right(steps[steps.length - 1]));
    }

    /** covers: SC-70 */
    @Test
    @DisplayName("TC-API-BOUNDARY-002 检查方法能分出对错/question-generation/explain-answers-grade5-6")
    void checkerTellsRightFromWrong() {
        String[][] pairs = {
                {"1/2＋1/3＝", "1/2＋1/3＝2/5", "1/2＋1/3＝5/6"}, {"(-7)＋3＝", "-(7－3)＝4", "-(7－3)＝-4"},
                {"0.25＋0.35＝", "0.60＝0.06", "0.60＝0.6"}, {"4÷1/3＝", "4÷1/3＝4/3", "4÷1/3＝12"},
                {"(4, 6)最大公因数＝", "4 的因数有 1、4", "4 的因数有 1、2、4"}, {"[9, 2]最小公倍数＝", "9 的倍数有 9、19", "9 的倍数有 9、18"},
                {"4 : 8 化简＝", "4 : 8 化简＝2:4", "4 : 8 化简＝1:2"}};
        for (String[] p : pairs) {
            assertFalse(holds(p[0], p[1]), "写错的步骤没查出来: " + p[1]);
            assertTrue(holds(p[0], p[2]), "正确的步骤被误判: " + p[2]);
        }
        assertFalse(holds("1＋1＝", "看不懂的写法"));
    }

    /** covers: SC-70 */
    @Test
    @DisplayName("TC-API-BOUNDARY-003 核对化简步和去 0 步该有才有/question-generation/explain-answers-grade5-6")
    void simplifyStepsOnlyWhenNeeded() {
        Set<String> seen = new TreeSet<>();
        Map<QuestionType, Integer> decimals = Map.of(QuestionType.G5T1_2, 0, QuestionType.G5T1_3, 0, QuestionType.G5T1_4, 1, QuestionType.G6T2_1, 0);
        decimals.forEach((type, index) -> {
            for (Question q : new QuestionGenerator(SEED).generateBatch(type, BATCH)) {
                List<String> t = texts(q);
                String v = right(t.get(index));
                boolean extra = v.contains(".") && v.endsWith("0");
                assertEquals(index + (extra ? 2 : 1), t.size(), q + " " + t);
                if (extra) {
                    assertEquals(ZERO, stepBases(q).get(index + 1));
                    assertEquals(v + "＝" + v.replaceAll("0+$", "").replaceAll("\\.$", ""), t.get(index + 1));
                }
                seen.add(extra ? "去 0" : "末尾没有 0");
            }
        });
        for (QuestionType type : List.of(QuestionType.G5T2_2, QuestionType.G5T2_3, QuestionType.G5T2_4, QuestionType.G6T1_1,
                QuestionType.G6T1_3, QuestionType.G6T1_4, QuestionType.G6T2_4)) {
            for (Question q : new QuestionGenerator(SEED).generateBatch(type, BATCH)) {
                List<String> t = texts(q);
                int index = 0;
                if (type == QuestionType.G6T2_4) {
                    if (q.getExpression().contains("÷") || q.getExpression().contains("3/4")) continue;
                    index = q.getExpression().startsWith("1/2") ? 2 : 3;
                }
                while (index < t.size() && !right(t.get(index)).matches(F)) index++;
                if (index == t.size()) {
                    assertEquals(QuestionType.G6T1_4, type, "没有写出单个分数: " + q + t);
                    assertTrue(right(t.get(0)).matches("\\d+×\\d+"), q + " " + t);
                    continue;
                }
                String[] s = right(t.get(index)).split("/");
                long n = Long.parseLong(s[0]), d = Long.parseLong(s[1]), g = divisor(n, d);
                if (n % d == 0) {
                    seen.add("整数");
                    assertEquals(List.of(n + "/" + d + "＝" + n / d), t.subList(index + 1, t.size()), q.toString());
                    assertEquals(WHOLE, stepBases(q).get(index + 1));
                } else if (g > 1) {
                    seen.add("约分");
                    assertEquals(List.of(n + "/" + d + "＝" + n / g + "/" + d / g), t.subList(index + 1, t.size()), q.toString());
                    assertEquals(REDUCE, stepBases(q).get(index + 1));
                } else {
                    seen.add("已最简");
                    assertEquals(index + 1, t.size(), q + " " + t);
                }
            }
        }
        assertEquals(new TreeSet<>(Set.of("去 0", "末尾没有 0", "整数", "约分", "已最简")), seen);
    }

    /** covers: (EXT) contracts.md「详解」、ALG-004 规则 6 */
    @Test
    @DisplayName("TC-API-BOUNDARY-004 核对一到四年级题目没有详解/question-generation/explain-answers-grade5-6")
    void lowerGradesHaveNoExplanation() {
        QuestionGenerator gen = new QuestionGenerator(SEED);
        for (int year = 1; year <= 4; year++) {
            for (QuestionType type : ExplainChecks.types(year)) {
                for (Question q : gen.generateBatch(type, 200)) assertNull(q.getExplanation(), type + " " + q);
            }
        }
    }

    /** 构造详解出错：有日志、详解为空、题目照常返回（ALG-004 规则 7） */
    @Test
    @DisplayName("构造详解出错时题目照常返回")
    void brokenExplanationDoesNotStopQuestion() {
        PrintStream old = System.err;
        ByteArrayOutputStream log = new ByteArrayOutputStream();
        Question q;
        try {
            System.setErr(new PrintStream(log, true, StandardCharsets.UTF_8));
            q = ExplanationBuilder.explain("3＋5＝", "8", b -> {
                throw new IllegalStateException("故意出错");
            });
        } finally {
            System.setErr(old);
        }
        assertEquals("3＋5＝8", q.getFullEquation());
        assertNull(q.getExplanation());
        String text = log.toString(StandardCharsets.UTF_8);
        assertTrue(text.contains("3＋5＝") && text.contains("故意出错"), text);
    }

    /** 抄自规格的固定题目对照表 */
    private static final String TABLE = """
            正负数与相反数口算 ## 0＋(-3)＝ ## `0＋(-3)＝-3` — 一个数同 0 相加仍得这个数
            正负数与相反数口算 ## (-4)＋4＝ ## `(-4)＋4＝0` — 互为相反数的两个数相加得 0
            正负数与相反数口算 ## 3＋5＝ ## `3＋5＝8` — 同号相加的法则
            正负数与相反数口算 ## (-3)＋(-5)＝ ## `(-3)＋(-5)＝-(3＋5)` — 同号相加的法则；`-(3＋5)＝-8` — 同号相加的法则
            正负数与相反数口算 ## 7＋(-3)＝ ## `7＋(-3)＝7－3` — 异号相加的法则；`7－3＝4` — 异号相加的法则
            正负数与相反数口算 ## (-7)＋3＝ ## `(-7)＋3＝-(7－3)` — 异号相加的法则；`-(7－3)＝-4` — 异号相加的法则
            两位小数加法口算 ## 0.25＋0.35＝ ## `0.25＋0.35＝0.60` — 小数加法的计算法则；`0.60＝0.6` — 小数的性质
            两位小数减法口算 ## 1.75－0.75＝ ## `1.75－0.75＝1.00` — 小数减法的计算法则；`1.00＝1` — 小数的性质
            小数乘整数与小数口算 ## 0.5×0.4＝ ## `先按整数乘，5×4＝20` — 小数乘法的计算法则；`因数共有 2 位小数，得 0.5×0.4＝0.20` — 小数乘法的计算法则；`0.20＝0.2` — 小数的性质
            小数除以整数与小数口算 ## 4.50÷0.5＝ ## `被除数和除数同时乘 10，得 4.50÷0.5＝45÷5` — 商不变的规律；`45÷5＝9` — 除数是整数的除法
            小数移动小数点乘除法 ## 8.89×100＝ ## `把 8.89 的小数点向右移动 2 位，得 8.89×100＝889` — 小数点位置移动引起小数大小变化的规律
            小数移动小数点乘除法 ## 8.89÷10＝ ## `把 8.89 的小数点向左移动 1 位，得 8.89÷10＝0.889` — 小数点位置移动引起小数大小变化的规律
            最大公因数与最小公倍数 ## (4, 6)最大公因数＝ ## `4 的因数有 1、2、4，6 的因数有 1、2、3、6` — 最大公因数的意义；`公有的因数中最大的是 2，所以 (4, 6)最大公因数＝2` — 最大公因数的意义
            最大公因数与最小公倍数 ## [9, 2]最小公倍数＝ ## `9 的倍数有 9、18` — 最小公倍数的意义；`其中最先是 2 的倍数的是 18，所以 [9, 2]最小公倍数＝18` — 最小公倍数的意义
            异分母分数加法口算 ## 1/6＋1/3＝ ## `1/6＋1/3＝1/6＋2/6` — 分数的基本性质；`1/6＋2/6＝3/6` — 异分母分数加法的法则；`3/6＝1/2` — 分数的基本性质
            异分母分数减法口算 ## 1/2－1/6＝ ## `1/2－1/6＝3/6－1/6` — 分数的基本性质；`3/6－1/6＝2/6` — 异分母分数减法的法则；`2/6＝1/3` — 分数的基本性质
            异分母分数减法口算 ## 1/2－2/4＝ ## `1/2－2/4＝2/4－2/4` — 分数的基本性质；`2/4－2/4＝0/4` — 异分母分数减法的法则；`0/4＝0` — 分数与除法的关系
            分数加减混合运算口算 ## 1－1/6－2/6＝ ## `1－1/6－2/6＝6/6－1/6－2/6` — 分数与除法的关系；`6/6－1/6－2/6＝5/6－2/6` — 分数加减混合运算的顺序；`5/6－2/6＝3/6` — 同分母分数加减的法则；`3/6＝1/2` — 分数的基本性质
            分数加减混合运算口算 ## 3/5＋3/5－1/5＝ ## `3/5＋3/5－1/5＝6/5－1/5` — 分数加减混合运算的顺序；`6/5－1/5＝5/5` — 同分母分数加减的法则；`5/5＝1` — 分数与除法的关系
            分数加减混合运算口算 ## 3/4＋1/2－1/4＝ ## `3/4＋1/2－1/4＝3/4＋2/4－1/4` — 分数的基本性质；`3/4＋2/4－1/4＝5/4－1/4` — 分数加减混合运算的顺序；`5/4－1/4＝4/4` — 同分母分数加减的法则；`4/4＝1` — 分数与除法的关系
            一步简易方程求解口算 ## x＋5＝20, x＝ ## `两边同时减 5，得 x＝15` — 等式的性质
            一步简易方程求解口算 ## 4x＝24, x＝ ## `两边同时除以 4，得 x＝6` — 等式的性质
            分数乘整数口算 ## 3/4×12＝ ## `3/4×12＝36/4` — 分数乘整数的计算法则；`36/4＝9` — 分数与除法的关系
            分数乘分数口算 ## 1/2×1/3＝ ## `1/2×1/3＝1/6` — 分数乘分数的计算法则
            求一个数的倒数口算 ## 2/6的倒数＝ ## `交换 2/6 的分子和分母，得 2/6的倒数＝6/2` — 倒数的意义；`6/2＝3` — 分数与除法的关系
            求一个数的倒数口算 ## 4/6的倒数＝ ## `交换 4/6 的分子和分母，得 4/6的倒数＝6/4` — 倒数的意义；`6/4＝3/2` — 分数的基本性质
            分数除法口算 ## 6/3÷2＝ ## `6/3÷2＝6/3×1/2` — 分数除法的计算法则；`6/3×1/2＝6/6` — 分数乘法的计算法则；`6/6＝1` — 分数与除法的关系
            分数除法口算 ## 4÷1/3＝ ## `4÷1/3＝4×3` — 分数除法的计算法则；`4×3＝12` — 分数除法的计算法则
            化简比与求比值口算 ## 4 : 8 化简＝ ## `前项和后项同时除以 4，得 4 : 8 化简＝1:2` — 比的基本性质
            百分数与小数分数互化 ## 10%化为小数＝ ## `去掉 10% 的百分号，把 10 的小数点向左移动两位，得 10%＝0.10` — 百分数化小数的方法；`0.10＝0.1` — 小数的性质
            百分数与小数分数互化 ## 25%化为小数＝ ## `去掉 25% 的百分号，把 25 的小数点向左移动两位，得 25%＝0.25` — 百分数化小数的方法
            求一个数的百分之几口算 ## 200的50%＝ ## `200的50%＝200×50/100` — 求一个数的百分之几是多少，用乘法计算；`200×50/100＝100` — 求一个数的百分之几是多少，用乘法计算
            解比例口算 ## x : 5 ＝ 6 : 10, x＝ ## `外项的积等于内项的积，得 10x＝30` — 比例的基本性质；`两边同时除以 10，得 x＝3` — 等式的性质
            小学总复习数与代数计算 ## 15×8÷4＝ ## `15×8÷4＝120÷4` — 四则混合运算的顺序；`120÷4＝30` — 四则混合运算的顺序
            小学总复习数与代数计算 ## 15×3/4＋15×1/4＝ ## `15×3/4＋15×1/4＝15×(3/4＋1/4)` — 乘法分配律；`3/4＋1/4＝4/4` — 同分母分数加减的法则；`4/4＝1` — 分数与除法的关系；`15×(3/4＋1/4)＝15×1` — 四则混合运算的顺序；`15×1＝15` — 四则混合运算的顺序
            小学总复习数与代数计算 ## 1/2＋3×1/2＝ ## `3×1/2＝3/2` — 分数乘整数的计算法则；`1/2＋3×1/2＝1/2＋3/2` — 四则混合运算的顺序；`1/2＋3/2＝4/2` — 同分母分数加减的法则；`4/2＝2` — 分数与除法的关系
            小学总复习数与代数计算 ## (1/2＋1/4)×12＝ ## `1/2＋1/4＝2/4＋1/4` — 分数的基本性质；`2/4＋1/4＝3/4` — 异分母分数加法的法则；`(1/2＋1/4)×12＝3/4×12` — 四则混合运算的顺序；`3/4×12＝36/4` — 分数乘整数的计算法则；`36/4＝9` — 分数与除法的关系
            """;
}
