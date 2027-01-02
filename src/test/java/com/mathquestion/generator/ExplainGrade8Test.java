package com.mathquestion.generator;

import com.mathquestion.generator.ExplainChecks.TypeSpec;
import com.mathquestion.model.Question;
import com.mathquestion.model.QuestionType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.regex.Pattern;

import static com.mathquestion.generator.ExplainChecks.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * 八年级题目的详解
 */
class ExplainGrade8Test {

    private static final String POWER = "乘方的意义", SQRT = "算术平方根的定义", PRODUCT = "积的算术平方根";

    private static final Map<QuestionType, TypeSpec> SPECS = new EnumMap<>(QuestionType.class);

    private static void spec(QuestionType t, String shape, Function<String, List<String>> must, BiConsumer<String, List<String>> start) {
        SPECS.put(t, new TypeSpec(Pattern.compile(shape), must, List.of(), start));
    }

    static {
        spec(QuestionType.G8T1_1, "√\\d+＝", e -> List.of(SQRT), saidAt(-1));
        spec(QuestionType.G8T1_2, "±√\\d+＝|∛\\d+＝", e -> List.of(e.startsWith("±") ? "平方根的定义" : "立方根的定义"), saidAt(-1));
        spec(QuestionType.G8T1_3, "\\d√3＋\\d√3＝", e -> List.of("乘法分配律"), FROM_PROBLEM);
        spec(QuestionType.G8T1_4, "\\d⁻[¹²³]＝", e -> e.contains("⁻¹") ? List.of("负整数指数幂") : List.of("负整数指数幂", POWER), FROM_PROBLEM);
        spec(QuestionType.G8T1_5, "\\(.+\\)⁰＝|2⁰＋\\d²＝|\\(-5\\)⁰－\\(-\\d\\)＝|3⁰＋\\(-1\\)[³⁴]＝|\\(-\\d\\)⁰＋√4＝", ExplainGrade8Test::zeroPower,
                (e, t) -> (e.endsWith(")⁰＝") ? saidAt(-1) : EVALUATED).accept(e, t));
        spec(QuestionType.G8T2_1, "√\\d+ 化简＝", e -> List.of(PRODUCT, SQRT), (e, t) -> {
            assertEquals(e.replace(" 化简＝", ""), left(t.get(0)));
            linked(t, 1);
        });
        spec(QuestionType.G8T2_2, "√\\d×√\\d＝", ExplainGrade8Test::surdProduct, FROM_PROBLEM);
        spec(QuestionType.G8T2_3, "\\d?√(\\d)[＋－]\\d?√\\1＝", e -> List.of("二次根式加减法则"), FROM_PROBLEM);
        spec(QuestionType.G8T2_4, "\\d+a²b÷\\(\\dab\\)＝|\\d+xy²÷\\(\\dxy\\)＝|\\(a²－ab\\)÷a＝",
                e -> e.startsWith("(") ? List.of("提公因式法", "分式的基本性质") : List.of("分式的基本性质"), saidAt(-1));
        spec(QuestionType.G8T2_5, "\\([^)]+/[^)]+\\)[·÷]\\([^)]+/[^)]+\\)＝",
                e -> e.contains("÷") ? List.of("分式除法法则", "分式乘法法则", "分式的基本性质") : List.of("分式乘法法则", "分式的基本性质"), FROM_PROBLEM);
    }

    private static List<String> zeroPower(String e) {
        List<String> list = new ArrayList<>(List.of("零指数幂"));
        if (e.endsWith(")⁰＝")) return list;
        if (e.matches(".*[²³⁴]＝")) list.add(POWER);
        if (e.contains("√")) list.add(SQRT);
        if (e.contains("－")) list.add("有理数减法法则");
        list.add("有理数加法法则");
        return list;
    }

    private static int product(String e) {
        return (e.charAt(1) - '0') * (e.charAt(4) - '0');
    }

    private static boolean perfect(int n) {
        for (int i = 1; i * i <= n; i++) if (i * i == n) return true;
        return false;
    }

    private static boolean hasSquare(int n) {
        for (int i = 2; i * i <= n; i++) if (n % (i * i) == 0) return true;
        return false;
    }

    private static List<String> surdProduct(String e) {
        int n = product(e);
        if (perfect(n)) return List.of("二次根式的乘法", SQRT);
        return hasSquare(n) ? List.of("二次根式的乘法", PRODUCT, SQRT) : List.of("二次根式的乘法");
    }

    /** covers: SC-71, SC-73, SC-74 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-001 003 004 007 BOUNDARY-002 八年级 12 种题型各 5000 道的详解/question-generation/explain-answers-grade7-9")
    void everyQuestionHasCorrectExplanation() {
        assertEquals(12, types(8).size());
        assertEquals(2, types(8).stream().filter(t -> t.getName().contains("综合练习")).count());
        assertEquals(12 * BATCH, checkRandom(types(8), SPECS));
    }

    /** covers: SC-71 */
    @Test
    @DisplayName("TC-API-IDEMPOTENT-001 核对同一种子两次的详解相同（八年级）/question-generation/explain-answers-grade7-9")
    void sameSeedGivesSameExplanation() {
        checkSameSeed(types(8));
    }

    /** covers: SC-73 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-005 核对 √2×√4 的详解/question-generation/explain-answers-grade7-9")
    void surdMultiplication() {
        Question q = find(QuestionType.G8T2_2, "√2×√4＝", SEED);
        assertEquals(List.of("√2×√4＝√8", "√8＝√4×√2", "√4×√2＝2√2"), texts(q));
        assertEquals("2√2", q.getAnswer());
        assertTrue(q.getExplanation().bases().stream().anyMatch(b -> matches(b, PRODUCT)));
        assertTrue(q.getExplanation().bases().stream().anyMatch(b -> matches(b, SQRT)));
    }

    /** covers: SC-74 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-006 核对八年级固定题目的依据和步骤/question-generation/explain-answers-grade7-9")
    void fixedQuestionsMatchSpec() {
        assertEquals(SPECS.keySet(), checkTable(TABLE, Map.of()));
    }

    /** covers: SC-78 */
    @Test
    @DisplayName("TC-API-BOUNDARY-002 检查方法能分出对错（八年级）/question-generation/explain-answers-grade7-9")
    void checkerTellsRightFromWrong() {
        for (String wrong : List.of("1/4³＝1/12", "√8＝√4×√3", "√4×√2＝4√2", "a²b/ab＝b", "因为 3²＝9，所以 √9＝-3",
                "底数 -5 不等于 0，所以 (-4)⁰＝1", "分子、分母同时除以 ab，得 6a²b÷(3ab)＝2a")) assertFalse(holds("", wrong), wrong);
        for (String right : List.of("1/4³＝1/64", "√8＝√4×√2", "√4×√2＝2√2", "a²b/ab＝a", "因为 3²＝9，所以 √9＝3",
                "底数 -5 不等于 0，所以 (-5)⁰＝1", "分子、分母同时除以 3ab，得 6a²b÷(3ab)＝2a")) assertTrue(holds("", right), right);
    }

    /** covers: SC-78 */
    @Test
    @DisplayName("TC-API-BOUNDARY-003 核对步数与本题情况对应（八年级）/question-generation/explain-answers-grade7-9")
    void stepCountFollowsNumbers() {
        Set<String> seen = new TreeSet<>();
        for (Question q : new QuestionGenerator(SEED).generateBatch(QuestionType.G8T1_4, BATCH)) {
            count(seen, q, q.getExpression().contains("⁻¹") ? 1 : 2, "负指数");
        }
        for (Question q : new QuestionGenerator(SEED).generateBatch(QuestionType.G8T2_2, BATCH)) {
            int n = product(q.getExpression());
            count(seen, q, perfect(n) ? 2 : hasSquare(n) ? 3 : 1, "根式乘法");
        }
        for (Question q : new QuestionGenerator(SEED).generateBatch(QuestionType.G8T2_4, BATCH)) {
            count(seen, q, q.getExpression().startsWith("(") ? 2 : 1, "约分");
        }
        for (Question q : new QuestionGenerator(SEED).generateBatch(QuestionType.G8T2_5, BATCH)) {
            count(seen, q, q.getExpression().contains("÷") ? 3 : 2, "分式乘除");
        }
        assertEquals(9, seen.size(), seen.toString());
    }

    private static void count(Set<String> seen, Question q, int expected, String name) {
        seen.add(name + expected);
        assertEquals(expected, texts(q).size(), q.toString());
    }

    /** 抄自规格的固定题目对照表 */
    private static final String TABLE = """
            算术平方根口算 ## √196＝ ## `因为 14²＝196，所以 √196＝14` — 算术平方根的定义
            平方根与立方根口算 ## ±√121＝ ## `因为 11²＝121，(-11)²＝121，所以 ±√121＝±11` — 平方根的定义
            平方根与立方根口算 ## ∛27＝ ## `因为 3³＝27，所以 ∛27＝3` — 立方根的定义
            实数简单加减口算 ## 4√3＋6√3＝ ## `4√3＋6√3＝(4＋6)√3` — 乘法分配律；`(4＋6)√3＝10√3` — 乘法分配律
            负整数指数幂口算 ## 4⁻³＝ ## `4⁻³＝1/4³` — 负整数指数幂；`1/4³＝1/64` — 乘方的意义
            负整数指数幂口算 ## 2⁻¹＝ ## `2⁻¹＝1/2` — 负整数指数幂
            零指数幂与乘方综合 ## (-5)⁰＝ ## `底数 -5 不等于 0，所以 (-5)⁰＝1` — 零指数幂
            零指数幂与乘方综合 ## (π－3.14)⁰＝ ## `底数 π－3.14 不等于 0，所以 (π－3.14)⁰＝1` — 零指数幂
            零指数幂与乘方综合 ## 2⁰＋3²＝ ## `2⁰＝1` — 零指数幂；`3²＝9` — 乘方的意义；`2⁰＋3²＝1＋9` — 有理数加法法则；`1＋9＝10` — 有理数加法法则
            零指数幂与乘方综合 ## (-5)⁰－(-3)＝ ## `(-5)⁰＝1` — 零指数幂；`(-5)⁰－(-3)＝1＋3` — 有理数减法法则；`1＋3＝4` — 有理数加法法则
            零指数幂与乘方综合 ## 3⁰＋(-1)³＝ ## `3⁰＝1` — 零指数幂；`(-1)³＝-1` — 乘方的意义；`3⁰＋(-1)³＝1＋(-1)` — 有理数加法法则；`1＋(-1)＝0` — 有理数加法法则
            零指数幂与乘方综合 ## 3⁰＋(-1)⁴＝ ## `3⁰＝1` — 零指数幂；`(-1)⁴＝1` — 乘方的意义；`3⁰＋(-1)⁴＝1＋1` — 有理数加法法则；`1＋1＝2` — 有理数加法法则
            零指数幂与乘方综合 ## (-3)⁰＋√4＝ ## `(-3)⁰＝1` — 零指数幂；`√4＝2` — 算术平方根的定义；`(-3)⁰＋√4＝1＋2` — 有理数加法法则；`1＋2＝3` — 有理数加法法则
            二次根式化简口算 ## √12 化简＝ ## `√12＝√4×√3` — 积的算术平方根；`√4×√3＝2√3` — 算术平方根的定义
            二次根式乘除法口算 ## √2×√4＝ ## `√2×√4＝√8` — 二次根式的乘法；`√8＝√4×√2` — 积的算术平方根；`√4×√2＝2√2` — 算术平方根的定义
            二次根式乘除法口算 ## √2×√2＝ ## `√2×√2＝√4` — 二次根式的乘法；`√4＝2` — 算术平方根的定义
            二次根式乘除法口算 ## √2×√3＝ ## `√2×√3＝√6` — 二次根式的乘法
            二次根式加减混合口算 ## 4√2－3√2＝ ## `4√2－3√2＝(4－3)√2` — 二次根式加减法则；`(4－3)√2＝√2` — 二次根式加减法则
            二次根式加减混合口算 ## √2＋3√2＝ ## `√2＋3√2＝(1＋3)√2` — 二次根式加减法则；`(1＋3)√2＝4√2` — 二次根式加减法则
            分式约分口算 ## 6a²b÷(3ab)＝ ## `分子、分母同时除以 3ab，得 6a²b÷(3ab)＝2a` — 分式的基本性质
            分式约分口算 ## 6xy²÷(2xy)＝ ## `分子、分母同时除以 2xy，得 6xy²÷(2xy)＝3y` — 分式的基本性质
            分式约分口算 ## (a²－ab)÷a＝ ## `a²－ab＝a(a－b)` — 提公因式法；`分子、分母同时除以 a，得 (a²－ab)÷a＝a－b` — 分式的基本性质
            分式乘除法口算 ## (a/b)·(2b/a)＝ ## `(a/b)·(2b/a)＝2ab/ab` — 分式乘法法则；`2ab/ab＝2` — 分式的基本性质
            分式乘除法口算 ## (x/y)·(y²/x)＝ ## `(x/y)·(y²/x)＝xy²/xy` — 分式乘法法则；`xy²/xy＝y` — 分式的基本性质
            分式乘除法口算 ## (a²/b)÷(a/b)＝ ## `(a²/b)÷(a/b)＝(a²/b)·(b/a)` — 分式除法法则；`(a²/b)·(b/a)＝a²b/ab` — 分式乘法法则；`a²b/ab＝a` — 分式的基本性质
            分式乘除法口算 ## (2x/y)÷(x/y)＝ ## `(2x/y)÷(x/y)＝(2x/y)·(y/x)` — 分式除法法则；`(2x/y)·(y/x)＝2xy/xy` — 分式乘法法则；`2xy/xy＝2` — 分式的基本性质
            分式乘除法口算 ## (m/n)·(n/p)＝ ## `(m/n)·(n/p)＝mn/np` — 分式乘法法则；`mn/np＝m/p` — 分式的基本性质
            二次根式乘除法口算 ## √4×√3＝ ## `√4×√3＝√12` — 二次根式的乘法；`√12＝√(2²)×√3` — 积的算术平方根；`√(2²)×√3＝2√3` — 算术平方根的定义
            """;
}
