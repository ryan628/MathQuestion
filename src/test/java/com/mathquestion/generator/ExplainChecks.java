package com.mathquestion.generator;

import com.mathquestion.generator.ExactMath.Frac;
import com.mathquestion.generator.ExactMath.Val;
import com.mathquestion.model.Explanation;
import com.mathquestion.model.Grade;
import com.mathquestion.model.Question;
import com.mathquestion.model.QuestionType;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.*;

/**
 * 详解测试的共用检查。期望内容抄自规格，不从产品代码取。
 */
final class ExplainChecks {

    static final long SEED = 65L;
    static final int BATCH = 5000;
    static final int MAX_TRIES = 200_000;

    private ExplainChecks() {}

    /**
     * 一种单项题型的要求
     *
     * @param shape 算式的样子
     * @param must  按题面算出必须列的依据短名
     * @param may   化简等情况下可以多列的依据短名
     * @param start 步骤是否从本题出发、前后是否相接
     */
    record TypeSpec(Pattern shape, Function<String, List<String>> must, List<String> may, BiConsumer<String, List<String>> start) {
    }

    /** 规格里依据的完整写法 */
    static final Set<String> FULL_BASES = Set.of(
            "一个数同 0 相加仍得这个数", "互为相反数的两个数相加得 0", "同号相加的法则（取相同的符号，并把绝对值相加）",
            "异号相加的法则（取绝对值较大的数的符号，并用较大的绝对值减去较小的绝对值）",
            "小数加法的计算法则（小数点对齐，相同数位相加）", "小数减法的计算法则（小数点对齐，相同数位相减）",
            "小数乘法的计算法则（先按整数乘，再看因数共有几位小数）", "小数的性质（小数末尾添上 0 或去掉 0，大小不变）",
            "商不变的规律（被除数和除数同时乘相同的数，0 除外，商不变）", "除数是整数的除法（除数化成整数后按整数除法计算）",
            "小数点位置移动引起小数大小变化的规律", "最大公因数的意义（两个数公有的因数中最大的一个）",
            "最小公倍数的意义（两个数公有的倍数中最小的一个）", "异分母分数加法的法则（先通分，再相加）",
            "异分母分数减法的法则（先通分，再相减）", "分数的基本性质", "分数与除法的关系",
            "分数加减混合运算的顺序（从左往右）", "同分母分数加减的法则（分母不变，分子相加减）", "等式的性质",
            "分数乘整数的计算法则（分子与整数相乘的积作分子，分母不变）", "分数乘分数的计算法则（分子相乘的积作分子，分母相乘的积作分母）",
            "倒数的意义（乘积是 1 的两个数互为倒数）", "分数除法的计算法则（除以一个不为 0 的数，等于乘这个数的倒数）",
            "分数乘法的计算法则（分子相乘的积作分子，分母相乘的积作分母）",
            "比的基本性质（前项和后项同时除以相同的不为 0 的数，比值不变）", "百分数化小数的方法（去掉百分号，小数点向左移动两位）",
            "求一个数的百分之几是多少，用乘法计算", "比例的基本性质（两个外项的积等于两个内项的积）",
            "四则混合运算的顺序（同级运算从左往右）", "四则混合运算的顺序（先算括号里面的）", "四则混合运算的顺序（先算乘法，再算加法）",
            "乘法分配律");

    // ---------- 取题 ----------

    static List<QuestionType> types(int year) {
        List<QuestionType> list = new ArrayList<>();
        for (Grade g : Grade.getByYear(year)) list.addAll(QuestionType.getByGrade(g));
        return list;
    }

    static QuestionType typeNamed(String name) {
        for (QuestionType t : QuestionType.values()) if (t.getName().equals(name)) return t;
        throw new AssertionError("没有这种题型: " + name);
    }

    static Question find(QuestionType type, String expression, long seed) {
        QuestionGenerator gen = new QuestionGenerator(seed);
        for (int i = 0; i < MAX_TRIES; i++) {
            Question q = gen.generateSingle(type);
            if (q.getExpression().equals(expression)) return q;
        }
        throw new AssertionError(type + " 没有出现 " + expression);
    }

    static List<String> texts(Question q) {
        return q.getExplanation().steps().stream().map(Explanation.Step::text).toList();
    }

    static List<String> stepBases(Question q) {
        return q.getExplanation().steps().stream().map(Explanation.Step::basis).toList();
    }

    // ---------- 整体检查 ----------

    /** 每种题型 5000 道，逐题逐步检查；返回检查过的题数 */
    static int checkRandom(List<QuestionType> types, Map<QuestionType, TypeSpec> specs) {
        int total = 0;
        for (QuestionType type : types) {
            List<QuestionType> members = specs.containsKey(type) ? List.of(type)
                    : QuestionType.getByGrade(type.getGrade()).stream().filter(specs::containsKey).toList();
            Set<QuestionType> seen = EnumSet.noneOf(QuestionType.class);
            List<Question> questions = new QuestionGenerator(SEED).generateBatch(type, BATCH);
            assertEquals(BATCH, questions.size());
            for (Question q : questions) {
                List<QuestionType> hit = members.stream().filter(t -> specs.get(t).shape().matcher(q.getExpression()).matches()).toList();
                assertEquals(1, hit.size(), type + " 认不出题型或同时符合两种: " + q);
                seen.add(hit.get(0));
                try {
                    checkQuestion(q, specs.get(hit.get(0)));
                } catch (AssertionError | RuntimeException e) {
                    throw new AssertionError(type + " 种子 " + SEED + " " + q + "\n详解: " + q.getExplanation() + "\n" + e, e);
                }
                total++;
            }
            assertEquals(members.size(), seen.size(), type + " 有题型没抽到");
        }
        return total;
    }

    static void checkQuestion(Question q, TypeSpec spec) {
        Explanation e = q.getExplanation();
        assertNotNull(e, "没有详解");
        assertFalse(e.bases().isEmpty(), "没有依据");
        assertFalse(e.steps().isEmpty(), "没有步骤");
        List<String> all = new ArrayList<>(e.bases());
        e.steps().forEach(s -> { all.add(s.text()); all.add(s.basis()); });
        for (String s : all) {
            assertFalse(s.isBlank(), "有空白内容");
            assertFalse(s.contains("^") || s.contains("同上"), s);
        }

        String exp = q.getExpression();
        for (Explanation.Step s : e.steps()) {
            assertTrue(holds(exp, s.text()), "步骤不成立: " + s.text());
            String[] sides = formula(s.text()).split("＝");
            for (int i = 1; i < sides.length; i++) assertNotEquals(sides[i - 1], sides[i], "左右两边一样: " + s.text());
        }

        String last = e.steps().get(e.steps().size() - 1).text();
        assertEquals(q.getAnswer(), last.substring(last.lastIndexOf('＝') + 1), "最后一步与答案不同");
        assertTrue(resultRight(exp, q.getAnswer()), "答案算错: " + q);

        checkBases(exp, e, spec);
        spec.start().accept(exp, texts(q));
    }

    private static void checkBases(String exp, Explanation e, TypeSpec spec) {
        List<String> used = new ArrayList<>(new LinkedHashSet<>(e.steps().stream().map(Explanation.Step::basis).toList()));
        assertEquals(used.size(), e.bases().size(), "依据列表与步骤用到的依据数量不同");
        for (int i = 0; i < used.size(); i++) assertTrue(matches(e.bases().get(i), used.get(i)), "依据对不上: " + e.bases().get(i));
        for (String b : e.bases()) assertTrue(FULL_BASES.contains(b), "依据写法与规格不同: " + b);
        List<String> must = spec.must().apply(exp);
        assertTrue(used.containsAll(must), "缺依据，应有 " + must);
        for (String b : used) assertTrue(must.contains(b) || spec.may().contains(b), "多出依据: " + b);
    }

    /** 步骤里的短名与依据列表的一条对得上 */
    static boolean matches(String full, String name) {
        return full.equals(name) || (full.startsWith(name) && "（： ".indexOf(full.charAt(name.length())) >= 0);
    }

    /** 与规格的固定题目对照表逐字比较。每行：题型 ## 题目 ## `步骤` — 依据；`步骤` — 依据 */
    static Set<QuestionType> checkTable(String table, Map<QuestionType, Long> seeds) {
        Set<QuestionType> covered = new HashSet<>();
        for (String row : table.strip().split("\n")) {
            String[] cols = row.split(" ## ");
            QuestionType type = typeNamed(cols[0]);
            covered.add(type);
            Question q = find(type, cols[1], seeds.getOrDefault(type, SEED));
            List<Explanation.Step> expected = new ArrayList<>();
            Matcher m = Pattern.compile("`([^`]+)` — ([^；]+)").matcher(cols[2]);
            while (m.find()) expected.add(new Explanation.Step(m.group(1), m.group(2).strip()));
            assertEquals(cols[2].split("；").length, expected.size(), "对照表读错: " + row);
            assertNotNull(q.getExplanation(), row);
            assertEquals(expected, q.getExplanation().steps(), row);
            for (String b : q.getExplanation().bases()) assertTrue(FULL_BASES.contains(b), row + " 依据写法与规格不同: " + b);
        }
        return covered;
    }

    static void checkSameSeed(List<QuestionType> types) {
        QuestionGenerator a = new QuestionGenerator(SEED), b = new QuestionGenerator(SEED);
        for (QuestionType type : types) {
            List<Question> qa = a.generateBatch(type, 200), qb = b.generateBatch(type, 200);
            for (int i = 0; i < 200; i++) {
                assertEquals(qa.get(i).getFullEquation(), qb.get(i).getFullEquation());
                assertNotNull(qa.get(i).getExplanation());
                assertEquals(qa.get(i).getExplanation(), qb.get(i).getExplanation());
                assertEquals(qa.get(i).getExplanation(), qa.get(i).getExplanation());
            }
        }
    }

    // ---------- 步骤的衔接 ----------

    /** 文字引出的式子取「得 」「所以 」后面的部分 */
    static String formula(String text) {
        int at = Math.max(text.lastIndexOf("得 "), text.lastIndexOf("所以 "));
        return at < 0 ? text : text.substring(text.indexOf(' ', at) + 1);
    }

    static String left(String text) {
        String f = formula(text);
        return f.substring(0, f.indexOf('＝'));
    }

    static String right(String text) {
        String f = formula(text);
        return f.substring(f.lastIndexOf('＝') + 1);
    }

    static String body(String exp) {
        return exp.substring(0, exp.length() - 1);
    }

    static void linked(List<String> texts, int from) {
        for (int i = from; i < texts.size(); i++) assertEquals(right(texts.get(i - 1)), left(texts.get(i)), "前后两步没有相接");
    }

    /** 第一步左边就是本题算式，后面步步相接 */
    static final BiConsumer<String, List<String>> FROM_PROBLEM = (exp, texts) -> {
        assertEquals(body(exp), left(texts.get(0)), "第一步不是从本题出发");
        linked(texts, 1);
    };

    /** 指定的一步里，「得 」或「所以 」后面紧跟本题算式，再往后相接 */
    static BiConsumer<String, List<String>> saidAt(int index) {
        return (exp, texts) -> {
            int i = index < 0 ? texts.size() - 1 : index;
            assertTrue(texts.get(i).contains("得 " + exp) || texts.get(i).contains("所以 " + exp), "没有写出本题算式");
            linked(texts, i + 1);
        };
    }

    // ---------- 独立验算 ----------

    private static Matcher match(String regex, String s) {
        Matcher m = Pattern.compile(regex).matcher(s);
        return m.matches() ? m : null;
    }

    private static long n(Matcher m, int i) {
        return Long.parseLong(m.group(i));
    }

    static long divisor(long a, long b) {
        for (long i = Math.min(Math.abs(a), Math.abs(b)); i > 1; i--) if (a % i == 0 && b % i == 0) return i;
        return 1;
    }

    /** 只含 x 的一次方程或比例，求出 x */
    static Frac solve(String exp) {
        Matcher m = match("x : (\\d+) ＝ (\\d+) : (\\d+), x＝", exp);
        if (m != null) return Frac.of(n(m, 1) * n(m, 2), n(m, 3));
        m = match("(.+)＝(.+), x＝", exp);
        if (m == null) throw new IllegalArgumentException("不是方程: " + exp);
        Val f0 = side(m, 0), f1 = side(m, 1);
        return f0.negate().over(f1.plus(f0.negate())).rational();
    }

    private static Val side(Matcher m, long x) {
        Map<Character, Frac> v = Map.of('x', Frac.of(x, 1));
        return ExactMath.eval(m.group(1), v).plus(ExactMath.eval(m.group(2), v).negate());
    }

    static boolean trueFor(String equation, Frac x) {
        String[] s = equation.split("＝");
        Map<Character, Frac> v = Map.of('x', x);
        return s.length == 2 && ExactMath.eval(s[0], v).equals(ExactMath.eval(s[1], v));
    }

    /** 按题面独立算出结果，与答案比较 */
    static boolean resultRight(String exp, String answer) {
        Matcher m;
        if ((m = match("[(\\[](\\d+), (\\d+)[)\\]]最(大公因|小公倍)数＝", exp)) != null) {
            long g = divisor(n(m, 1), n(m, 2));
            return answer.equals("" + (exp.startsWith("(") ? g : n(m, 1) * n(m, 2) / g));
        }
        if ((m = match("(\\d+/\\d+)的倒数＝", exp)) != null) {
            return ExactMath.eval(m.group(1) + "×" + answer).equals(Val.of(1));
        }
        if (exp.endsWith(" 化简＝") && exp.contains(" : ")) return ratioRight(body(exp), answer);
        if (exp.endsWith("%化为小数＝")) return ExactMath.same(exp.replace("化为小数＝", ""), answer);
        if (exp.endsWith(", x＝")) return solve(exp).equals(ExactMath.eval(answer).rational());
        return ExactMath.same(body(exp), answer);
    }

    private static boolean ratioRight(String problem, String answer) {
        Matcher p = match("(\\d+) : (\\d+) 化简", problem), a = match("(\\d+):(\\d+)", answer);
        return p != null && a != null && divisor(n(a, 1), n(a, 2)) == 1 && n(p, 1) * n(a, 2) == n(p, 2) * n(a, 1);
    }

    /** 核对一步是否成立；认不出的写法算不成立 */
    static boolean holds(String exp, String text) {
        try {
            return check(exp, text);
        } catch (RuntimeException e) {
            return false;
        }
    }

    private static boolean check(String exp, String text) {
        Matcher m;
        if ((m = match("先按整数乘，(\\d+)×(\\d+)＝(\\d+)", text)) != null) {
            String[] f = body(exp).split("×");
            return n(m, 1) == Long.parseLong(f[0].replace(".", "")) && n(m, 2) == Long.parseLong(f[1].replace(".", ""))
                    && n(m, 1) * n(m, 2) == n(m, 3);
        }
        if ((m = match("因数共有 (\\d+) 位小数，得 (.+)×(.+)＝(.+)", text)) != null) {
            long places = decimals(m.group(2)) + decimals(m.group(3));
            return n(m, 1) == places && decimals(m.group(4)) == places && chain(formula(text));
        }
        if ((m = match("被除数和除数同时乘 10，得 (.+)÷(.+)＝(.+)÷(.+)", text)) != null) {
            return ExactMath.same(m.group(1) + "×10", m.group(3)) && ExactMath.same(m.group(2) + "×10", m.group(4));
        }
        if ((m = match("把 (.+) 的小数点向([左右])移动 (\\d) 位，得 (.+)([×÷])(10+)＝.+", text)) != null) {
            return m.group(1).equals(m.group(4)) && "右左".indexOf(m.group(2)) == "×÷".indexOf(m.group(5))
                    && n(m, 3) == m.group(6).length() - 1 && chain(formula(text));
        }
        if ((m = match("(\\d+) 的因数有 ([\\d、]+)(?:，(\\d+) 的因数有 ([\\d、]+))?", text)) != null) {
            return m.group(2).equals(factors(n(m, 1))) && (m.group(3) == null || m.group(4).equals(factors(n(m, 3))));
        }
        if ((m = match("公有的因数中最大的是 (\\d+)，所以 \\((\\d+), (\\d+)\\)最大公因数＝(\\d+)", text)) != null) {
            return n(m, 1) == divisor(n(m, 2), n(m, 3)) && n(m, 1) == n(m, 4);
        }
        if ((m = match("(\\d+) 的倍数有 ([\\d、]+)", text)) != null) {
            Matcher p = match("\\[(\\d+), (\\d+)\\]最小公倍数＝", exp);
            long big = Math.max(n(p, 1), n(p, 2)), small = Math.min(n(p, 1), n(p, 2));
            StringBuilder list = new StringBuilder("" + big);
            for (long v = big; v % small != 0; ) list.append("、").append(v += big);
            return n(m, 1) == big && m.group(2).contentEquals(list);
        }
        if ((m = match("其中最先是 (\\d+) 的倍数的是 (\\d+)，所以 \\[(\\d+), (\\d+)\\]最小公倍数＝(\\d+)", text)) != null) {
            long a = n(m, 3), b = n(m, 4);
            return n(m, 1) == Math.min(a, b) && n(m, 2) == a * b / divisor(a, b) && n(m, 2) == n(m, 5);
        }
        if ((m = match("两边同时(加|减|除以) (-?\\d+)，得 (.+)", text)) != null) return trueFor(m.group(3), solve(exp));
        if ((m = match("外项的积等于内项的积，得 (.+)", text)) != null) return trueFor(m.group(1), solve(exp));
        if ((m = match("交换 (\\d+/\\d+) 的分子和分母，得 (\\d+/\\d+)的倒数＝(\\d+/\\d+)", text)) != null) {
            return m.group(1).equals(m.group(2)) && ExactMath.eval(m.group(1) + "×" + m.group(3)).equals(Val.of(1));
        }
        if ((m = match("(?:前项和后项同时除以 (\\d+)，得 )?((\\d+) : (\\d+) 化简)＝(.+)", text)) != null) {
            return (m.group(1) == null || n(m, 1) == divisor(n(m, 3), n(m, 4))) && ratioRight(m.group(2), m.group(5));
        }
        if ((m = match("去掉 (\\d+)% 的百分号，把 (\\d+) 的小数点向左移动两位，得 (\\d+)%＝(.+)", text)) != null) {
            return m.group(1).equals(m.group(2)) && m.group(1).equals(m.group(3)) && chain(formula(text));
        }
        return chain(text);
    }

    /** 连写的等式每一段都相等 */
    static boolean chain(String equation) {
        String[] s = equation.split("＝");
        if (s.length < 2) return false;
        for (int i = 1; i < s.length; i++) if (!ExactMath.same(s[i - 1], s[i])) return false;
        return true;
    }

    private static int decimals(String s) {
        return s.contains(".") ? s.length() - s.indexOf('.') - 1 : 0;
    }

    private static String factors(long v) {
        List<String> list = new ArrayList<>();
        for (long i = 1; i <= v; i++) if (v % i == 0) list.add("" + i);
        return String.join("、", list);
    }
}
