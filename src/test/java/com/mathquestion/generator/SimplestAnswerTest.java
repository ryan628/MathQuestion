package com.mathquestion.generator;

import com.mathquestion.model.Grade;
import com.mathquestion.model.Question;
import com.mathquestion.model.QuestionType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.math.BigDecimal;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.*;

/**
 * 答案化到最简。验算只看算式、自己计算，不调用产品里的化简方法。
 */
public class SimplestAnswerTest {

    private static final long SEED = 81L;
    private static final int BATCH = 5000;
    private static final int MAX_TRIES = 5_000_000;
    /** 找齐后仍至少抽这么多道，同一算式可能由不同的数得来 */
    private static final int MIN_TRIES = 20_000;

    /** 修正答案写法的 14 种题型，以及各自算式的样子 */
    private static final Map<QuestionType, Pattern> TYPES = new LinkedHashMap<>();

    static {
        TYPES.put(QuestionType.G3T1_5, Pattern.compile("\\d+/(\\d+)＋\\d+/\\1＝"));
        TYPES.put(QuestionType.G3T1_6, Pattern.compile("1－\\d+/\\d+＝|\\d+/(\\d+)－\\d+/\\1＝"));
        TYPES.put(QuestionType.G3T2_2, Pattern.compile("\\d+\\.\\d＋\\d+\\.\\d＝"));
        TYPES.put(QuestionType.G3T2_3, Pattern.compile("\\d+\\.\\d－\\d+\\.\\d＝"));
        TYPES.put(QuestionType.G5T1_2, Pattern.compile("\\d+\\.\\d\\d＋\\d+\\.\\d\\d＝"));
        TYPES.put(QuestionType.G5T1_3, Pattern.compile("\\d+\\.\\d\\d－\\d+\\.\\d\\d＝"));
        TYPES.put(QuestionType.G5T1_6, Pattern.compile("\\d+\\.\\d+[×÷]100?＝"));
        TYPES.put(QuestionType.G5T2_4, Pattern.compile("(1|\\d+/\\d+)[＋－]\\d+/\\d+[＋－]\\d+/\\d+＝"));
        TYPES.put(QuestionType.G6T1_3, Pattern.compile("\\d+/\\d+的倒数＝"));
        TYPES.put(QuestionType.G6T1_4, Pattern.compile("\\d+(/\\d+)?÷\\d+(/\\d+)?＝"));
        TYPES.put(QuestionType.G6T1_5, Pattern.compile("\\d+ : \\d+ 化简＝"));
        TYPES.put(QuestionType.G6T2_1, Pattern.compile("\\d+%化为小数＝"));
        TYPES.put(QuestionType.G7T1_5, Pattern.compile("-?\\d+a＋-?\\d+a＝"));
        TYPES.put(QuestionType.G8T2_2, Pattern.compile("√\\d+×√\\d+＝"));
    }

    private static final Map<String, String> RATIO = Map.of("4 : 8 化简＝", "1:2");
    private static final Map<QuestionType, Map<String, String>> FRACTION = Map.of(
            QuestionType.G3T1_5, Map.of("1/4＋1/4＝", "1/2", "5/10＋5/10＝", "1"),
            QuestionType.G3T1_6, Map.of("3/6－3/6＝", "0", "7/8－3/8＝", "1/2"),
            QuestionType.G5T2_4, Map.of("1－1/6－2/6＝", "1/2", "3/5＋3/5－1/5＝", "1"),
            QuestionType.G6T1_4, Map.of("2/2÷2＝", "1/2", "6/3÷2＝", "1"),
            QuestionType.G6T1_3, Map.of("2/6的倒数＝", "3", "4/6的倒数＝", "3/2"));
    private static final Map<String, String> LIKE_TERMS = Map.of("3a＋-2a＝", "a", "2a＋-3a＝", "-a");
    private static final Map<String, String> RADICAL = Map.of("√2×√2＝", "2", "√2×√4＝", "2√2", "√2×√3＝", "√6");
    private static final Map<QuestionType, Map<String, String>> DECIMAL = Map.of(
            QuestionType.G3T2_2, Map.of("3.5＋3.5＝", "7"),
            QuestionType.G3T2_3, Map.of("5.2－3.2＝", "2"),
            QuestionType.G5T1_2, Map.of("0.25＋0.35＝", "0.6"),
            QuestionType.G5T1_3, Map.of("1.75－0.75＝", "1"),
            QuestionType.G5T1_6, Map.of("8.89×100＝", "889"),
            QuestionType.G6T2_1, Map.of("10%化为小数＝", "0.1"));

    /** covers: SC-81 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-001 核对化简比示例/question-generation/simplest-form-answers")
    void ratioExample() {
        Question q = findExamples(QuestionType.G6T1_5, RATIO).get("4 : 8 化简＝");
        assertEquals("4 : 8 化简＝1:2", q.getFullEquation());
    }

    /** covers: SC-82 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-002 核对分数示例/question-generation/simplest-form-answers")
    void fractionExamples() {
        FRACTION.forEach(SimplestAnswerTest::findExamples);
    }

    /** covers: SC-83 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-003 核对合并同类项示例/question-generation/simplest-form-answers")
    void likeTermExamples() {
        findExamples(QuestionType.G7T1_5, LIKE_TERMS);
    }

    /** covers: SC-84 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-004 核对二次根式乘法示例/question-generation/simplest-form-answers")
    void radicalExamples() {
        findExamples(QuestionType.G8T2_2, RADICAL);
    }

    /** covers: SC-85 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-005 核对小数示例/question-generation/simplest-form-answers")
    void decimalExamples() {
        DECIMAL.forEach(SimplestAnswerTest::findExamples);
    }

    /** covers: SC-81, SC-82, SC-83, SC-84, SC-85 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-006 独立验算 14 种题型的随机题/question-generation/simplest-form-answers")
    void randomQuestionsMatchIndependentResult() {
        // 先确认验算方法本身算得对
        Map<String, String> examples = new HashMap<>(RATIO);
        examples.putAll(LIKE_TERMS);
        examples.putAll(RADICAL);
        FRACTION.values().forEach(examples::putAll);
        DECIMAL.values().forEach(examples::putAll);
        assertEquals(22, examples.size(), "规格示例应为 22 道");
        examples.forEach((exp, ans) -> assertEquals(ans, solve(exp), "验算方法算错: " + exp));

        assertEquals(14, TYPES.size());
        for (QuestionType type : TYPES.keySet()) {
            List<Question> questions = new QuestionGenerator(SEED).generateBatch(type, BATCH);
            assertEquals(BATCH, questions.size());
            for (Question q : questions) {
                String expected = solve(q.getExpression());
                assertNotNull(expected, type + " 的算式无法验算: " + q.getExpression());
                assertEquals(expected, q.getAnswer(), type + " " + q.getExpression());
            }
        }
    }

    /** covers: SC-86 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-007 比较综合出题与单独练习的答案/question-generation/simplest-form-answers")
    void mixedPracticeUsesSameAnswers() {
        Map<String, String> single = new HashMap<>();
        for (QuestionType type : TYPES.keySet()) {
            for (Question q : new QuestionGenerator(SEED).generateBatch(type, BATCH)) single.put(q.getExpression(), q.getAnswer());
        }

        QuestionType[] mixed = {QuestionType.G3T1_7, QuestionType.G3T2_6, QuestionType.G5T1_7, QuestionType.G5T2_6,
                QuestionType.G6T1_6, QuestionType.G6T2_5, QuestionType.G7T1_6, QuestionType.G8T2_6};
        for (QuestionType type : mixed) {
            List<QuestionType> members = TYPES.keySet().stream().filter(t -> t.getGrade() == type.getGrade()).toList();
            checkMixed(type.name(), new QuestionGenerator(SEED).generateBatch(type, BATCH), members, single);
        }
        for (int year : new int[]{3, 5, 6, 7, 8}) {
            List<QuestionType> members = TYPES.keySet().stream().filter(t -> t.getGrade().getYear() == year).toList();
            checkMixed(year + "年级综合", new QuestionGenerator(SEED).generateGradeMixedBatch(year, BATCH), members, single);
        }
    }

    /** covers: SC-86 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-008 核对答案文档中的等式/question-generation/simplest-form-answers")
    void answerDocumentShowsSimplestAnswers(@TempDir Path tempDir) throws Exception {
        QuestionGenerator gen = new QuestionGenerator(SEED);
        checkDocument(tempDir.resolve("a"), Grade.GRADE6_TERM1, QuestionType.G6T1_5, gen.generateBatch(QuestionType.G6T1_5, 100), false, "六年级上册_答案.docx");
        checkDocument(tempDir.resolve("b"), Grade.GRADE6_TERM1, QuestionType.G6T1_6, gen.generateBatch(QuestionType.G6T1_6, 100), false, "六年级上册_答案.docx");
        checkDocument(tempDir.resolve("c"), Grade.GRADE8_TERM1, null, gen.generateGradeMixedBatch(8, 100), true, "八年级综合_答案.docx");
    }

    /** covers: SC-88 */
    @Test
    @DisplayName("TC-API-BOUNDARY-001 抽查 133 种题型各 5000 道/question-generation/simplest-form-answers")
    void allTypesGiveSimplestAnswers() {
        // 先确认检查规则本身：该放行的放行，该拦的拦
        String[] good = {"10", "-10a", "10a", "11a", "x＝10", "√3/2", "√2/2", "√3/3", "0.05", "1.05", "1/10", "1/64",
                "2√2", "10√3", "1:2", "±11", "0或1", "(1,3)", "x²＋10x＋25", "a⁷", "a－b", "m/p"};
        String[] bad = {"2/4", "6/6", "0/6", "3/1", "4:8", "√8", "√4", "√1", "2√2/2", "1a", "-1a", "1√2", "0.60", "889.0", "7.00", "1.0E-4"};
        assertEquals(22, good.length);
        assertEquals(16, bad.length);
        for (String s : good) assertEquals("", notSimplest(s), "合格的写法被误判: " + s);
        for (String s : bad) assertNotEquals("", notSimplest(s), "不合格的写法没查出来: " + s);

        int total = 0;
        List<String> problems = new ArrayList<>();
        for (QuestionType type : QuestionType.values()) {
            for (Question q : new QuestionGenerator(SEED).generateBatch(type, BATCH)) {
                total++;
                assertFalse(q.getAnswer().isBlank(), "答案为空: " + type);
                String kind = notSimplest(q.getAnswer());
                if (!kind.isEmpty() && problems.size() < 30) problems.add(type + " " + q.getFullEquation() + " 类别 " + kind);
            }
        }
        assertEquals(133, QuestionType.values().length);
        assertEquals(665000, total);
        assertEquals(List.of(), problems);
    }

    /** covers: SC-82, SC-83, SC-84, SC-85 */
    @Test
    @DisplayName("TC-API-BOUNDARY-002 核对边界结果的写法/question-generation/simplest-form-answers")
    void boundaryResults() {
        findExamples(QuestionType.G3T1_6, Map.of("3/3－3/3＝", "0"));
        findExamples(QuestionType.G3T1_5, Map.of("1/3＋2/3＝", "1"));
        findExamples(QuestionType.G7T1_5, Map.of("3a＋7a＝", "10a", "-3a＋-7a＝", "-10a"));
        findExamples(QuestionType.G8T2_2, Map.of("√4×√4＝", "4", "√3×√4＝", "2√3"));
        findExamples(QuestionType.G5T1_4, Map.of("0.1×0.5＝", "0.05"));
        findExamples(QuestionType.G5T1_6, Map.of("0.1÷100＝", "0.001"));
    }

    // ---------- 公用做法 ----------

    /** 反复出题直到示例全部出现；同一算式每次出现，答案都要对 */
    static Map<String, Question> findExamples(QuestionType type, Map<String, String> expected) {
        QuestionGenerator gen = new QuestionGenerator(SEED);
        Map<String, Question> found = new HashMap<>();
        for (int i = 0; i < MAX_TRIES && (i < MIN_TRIES || found.size() < expected.size()); i++) {
            Question q = gen.generateSingle(type);
            String ans = expected.get(q.getExpression());
            if (ans == null) continue;
            assertEquals(ans, q.getAnswer(), type + " " + q.getExpression());
            found.put(q.getExpression(), q);
        }
        TreeSet<String> missing = new TreeSet<>(expected.keySet());
        missing.removeAll(found.keySet());
        assertTrue(missing.isEmpty(), type + " 没有出现示例: " + missing);
        return found;
    }

    private static void checkMixed(String name, List<Question> questions, List<QuestionType> members, Map<String, String> single) {
        assertEquals(BATCH, questions.size());
        assertFalse(members.isEmpty(), name + " 应包含修正写法的题型");
        int same = 0;
        for (Question q : questions) {
            String alone = single.get(q.getExpression());
            if (alone != null) {
                same++;
                assertEquals(alone, q.getAnswer(), name + " 与单独练习的答案不同: " + q.getExpression());
            }
            String expected = solve(q.getExpression());
            if (expected != null) assertEquals(expected, q.getAnswer(), name + " " + q.getExpression());
        }
        assertTrue(same > 0, name + " 没有与单独练习相同的算式");
        for (QuestionType t : members) {
            assertTrue(questions.stream().anyMatch(q -> TYPES.get(t).matcher(q.getExpression()).matches()), name + " 没有抽到 " + t);
        }
    }

    private static void checkDocument(Path dir, Grade grade, QuestionType type, List<Question> questions, boolean gradeMixed, String fileName) throws Exception {
        Exporter.ExportResult r = Exporter.exportPages(dir.toFile(), grade, type, List.of(questions), true, gradeMixed);
        assertEquals(fileName, r.answerDocx().getName());
        List<String> cells = DocxReader.cellTexts(r.answerDocx());
        assertEquals(100, cells.size());
        for (int i = 0; i < 100; i++) {
            String cell = cells.get(i);
            assertEquals(questions.get(i).getFullEquation(), cell);
            String expected = solve(questions.get(i).getExpression());
            if (expected != null) assertEquals(questions.get(i).getExpression() + expected, cell);
        }
    }

    // ---------- 独立验算 ----------

    private static final Pattern RECIPROCAL = Pattern.compile("(\\d+)/(\\d+)的倒数＝");
    private static final Pattern RATIO_EXP = Pattern.compile("(\\d+) : (\\d+) 化简＝");
    private static final Pattern LIKE = Pattern.compile("(-?\\d+)a＋(-?\\d+)a＝");
    private static final Pattern ROOTS = Pattern.compile("√(\\d+)×√(\\d+)＝");
    private static final Pattern PERCENT = Pattern.compile("(\\d+)%化为小数＝");
    private static final Pattern DECIMALS = Pattern.compile("(\\d+(?:\\.\\d+)?)([＋－×÷])(\\d+(?:\\.\\d+)?)＝");
    private static final Pattern FRACTIONS = Pattern.compile("\\d+(?:/\\d+)?(?:[＋－×÷]\\d+(?:/\\d+)?)+＝");
    private static final Pattern TERM = Pattern.compile("([＋－×÷]?)(\\d+)(?:/(\\d+))?");

    /** 按算式算出最简写法；认不出的算式返回 null */
    public static String solve(String exp) {
        Matcher m;
        if ((m = RECIPROCAL.matcher(exp)).matches()) return fraction(num(m, 2), num(m, 1));
        if ((m = RATIO_EXP.matcher(exp)).matches()) {
            long g = divisor(num(m, 1), num(m, 2));
            return num(m, 1) / g + ":" + num(m, 2) / g;
        }
        if ((m = LIKE.matcher(exp)).matches()) {
            long k = num(m, 1) + num(m, 2);
            return k == 1 ? "a" : k == -1 ? "-a" : k + "a";
        }
        if ((m = ROOTS.matcher(exp)).matches()) {
            long n = num(m, 1) * num(m, 2), out = 1;
            for (long s = 2; s * s <= n; s++) if (n % (s * s) == 0) out = s;
            long in = n / (out * out);
            return in == 1 ? "" + out : (out == 1 ? "" : "" + out) + "√" + in;
        }
        if ((m = PERCENT.matcher(exp)).matches()) return plain(new BigDecimal(m.group(1)).movePointLeft(2));
        if (exp.contains(".") && (m = DECIMALS.matcher(exp)).matches()) {
            BigDecimal a = new BigDecimal(m.group(1)), b = new BigDecimal(m.group(3));
            return plain(switch (m.group(2)) {
                case "＋" -> a.add(b);
                case "－" -> a.subtract(b);
                case "×" -> a.multiply(b);
                default -> a.divide(b);
            });
        }
        if (exp.contains("/") && FRACTIONS.matcher(exp).matches()) {
            // sum 为已加完的部分，term 为正在连乘除的一项
            long sn = 0, sd = 1, tn = 0, td = 1;
            m = TERM.matcher(exp);
            while (m.find()) {
                long n = num(m, 2), d = m.group(3) == null ? 1 : num(m, 3);
                switch (m.group(1)) {
                    case "×" -> { tn *= n; td *= d; }
                    case "÷" -> { tn *= d; td *= n; }
                    default -> {
                        sn = sn * td + tn * sd;
                        sd *= td;
                        tn = "－".equals(m.group(1)) ? -n : n;
                        td = d;
                    }
                }
            }
            return fraction(sn * td + tn * sd, sd * td);
        }
        return null;
    }

    private static long num(Matcher m, int group) {
        return Long.parseLong(m.group(group));
    }

    private static String fraction(long n, long d) {
        if (n == 0) return "0";
        long g = divisor(n, d);
        return d / g == 1 ? "" + n / g : n / g + "/" + d / g;
    }

    private static long divisor(long a, long b) {
        for (long i = Math.min(Math.abs(a), Math.abs(b)); i > 1; i--) if (a % i == 0 && b % i == 0) return i;
        return 1;
    }

    private static String plain(BigDecimal v) {
        String s = v.toPlainString();
        return s.contains(".") ? s.replaceAll("0+$", "").replaceAll("\\.$", "") : s;
    }

    // ---------- 最简写法检查 ----------

    private static final Pattern A1 = Pattern.compile("(?<![0-9√.])([0-9]+)/([0-9]+)");
    private static final Pattern A2 = Pattern.compile("([0-9]+)√[0-9]+/([0-9]+)");
    private static final Pattern B = Pattern.compile("/1(?![0-9])");
    private static final Pattern C = Pattern.compile("([0-9]+):([0-9]+)");
    private static final Pattern D = Pattern.compile("√([0-9]+)");
    private static final Pattern E = Pattern.compile("(?<![0-9.])1(?=[a-zA-Z√])");
    private static final Pattern F = Pattern.compile("[0-9]+\\.[0-9]*0(?![0-9])|[0-9]+\\.(?![0-9])");
    private static final Pattern G = Pattern.compile("[0-9][eE][+-]?[0-9]");

    /** 返回命中的问题类别，没有问题返回空串 */
    public static String notSimplest(String ans) {
        StringBuilder sb = new StringBuilder();
        if (hasCommonFactor(A1, ans) || hasCommonFactor(A2, ans)) sb.append('A');
        if (B.matcher(ans).find()) sb.append('B');
        if (hasCommonFactor(C, ans)) sb.append('C');
        Matcher m = D.matcher(ans);
        while (m.find()) {
            long n = num(m, 1);
            boolean bad = n < 2;
            for (long s = 2; s * s <= n; s++) if (n % (s * s) == 0) bad = true;
            if (bad) sb.append('D');
        }
        if (E.matcher(ans).find()) sb.append('E');
        if (F.matcher(ans).find()) sb.append('F');
        if (G.matcher(ans).find()) sb.append('G');
        return sb.toString();
    }

    private static boolean hasCommonFactor(Pattern p, String s) {
        Matcher m = p.matcher(s);
        while (m.find()) {
            long a = num(m, 1), b = num(m, 2);
            if (a == 0 || divisor(a, b) > 1) return true;
        }
        return false;
    }
}
