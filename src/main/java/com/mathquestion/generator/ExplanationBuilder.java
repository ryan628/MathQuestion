package com.mathquestion.generator;

import com.mathquestion.model.Explanation;
import com.mathquestion.model.Question;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/**
 * 拼一道题的详解：依据按首次用到的顺序自动列出，步骤按书写顺序追加
 */
final class ExplanationBuilder {

    /**
     * 依据
     *
     * @param name 短名，写在步骤后面
     * @param note 说明或公式，只写在依据列表里
     */
    record Basis(String name, String note) {
    }

    // 五、六年级
    static final Basis DECIMAL_ADD = new Basis("小数加法的计算法则", "（小数点对齐，相同数位相加）");
    static final Basis DECIMAL_SUB = new Basis("小数减法的计算法则", "（小数点对齐，相同数位相减）");
    static final Basis DECIMAL_MUL = new Basis("小数乘法的计算法则", "（先按整数乘，再看因数共有几位小数）");
    static final Basis DECIMAL_ZERO = new Basis("小数的性质", "（小数末尾添上 0 或去掉 0，大小不变）");
    static final Basis SAME_QUOTIENT = new Basis("商不变的规律", "（被除数和除数同时乘相同的数，0 除外，商不变）");
    static final Basis DIVIDE_BY_INT = new Basis("除数是整数的除法", "（除数化成整数后按整数除法计算）");
    static final Basis MOVE_POINT = new Basis("小数点位置移动引起小数大小变化的规律", "");
    static final Basis GCD = new Basis("最大公因数的意义", "（两个数公有的因数中最大的一个）");
    static final Basis LCM = new Basis("最小公倍数的意义", "（两个数公有的倍数中最小的一个）");
    static final Basis FRACTION_ADD = new Basis("异分母分数加法的法则", "（先通分，再相加）");
    static final Basis FRACTION_SUB = new Basis("异分母分数减法的法则", "（先通分，再相减）");
    static final Basis FRACTION_PROPERTY = new Basis("分数的基本性质", "");
    static final Basis FRACTION_AS_DIVISION = new Basis("分数与除法的关系", "");
    static final Basis FRACTION_ORDER = new Basis("分数加减混合运算的顺序", "（从左往右）");
    static final Basis SAME_DENOMINATOR = new Basis("同分母分数加减的法则", "（分母不变，分子相加减）");
    static final Basis EQUATION = new Basis("等式的性质", "");
    static final Basis FRACTION_MUL_INT = new Basis("分数乘整数的计算法则", "（分子与整数相乘的积作分子，分母不变）");
    static final Basis FRACTION_MUL_FRACTION = new Basis("分数乘分数的计算法则", "（分子相乘的积作分子，分母相乘的积作分母）");
    static final Basis FRACTION_MUL = new Basis("分数乘法的计算法则", "（分子相乘的积作分子，分母相乘的积作分母）");
    static final Basis FRACTION_DIV = new Basis("分数除法的计算法则", "（除以一个不为 0 的数，等于乘这个数的倒数）");
    static final Basis RECIPROCAL = new Basis("倒数的意义", "（乘积是 1 的两个数互为倒数）");
    static final Basis RATIO = new Basis("比的基本性质", "（前项和后项同时除以相同的不为 0 的数，比值不变）");
    static final Basis PERCENT = new Basis("百分数化小数的方法", "（去掉百分号，小数点向左移动两位）");
    static final Basis PERCENT_OF = new Basis("求一个数的百分之几是多少，用乘法计算", "");
    static final Basis PROPORTION = new Basis("比例的基本性质", "（两个外项的积等于两个内项的积）");
    static final Basis DISTRIBUTIVE = new Basis("乘法分配律", "");
    static final Basis ORDER_LEFT = new Basis("四则混合运算的顺序", "（同级运算从左往右）");
    static final Basis ORDER_BRACKET = new Basis("四则混合运算的顺序", "（先算括号里面的）");
    static final Basis ORDER_MUL_FIRST = new Basis("四则混合运算的顺序", "（先算乘法，再算加法）");

    // 七年级
    static final Basis RATIONAL_SUB = new Basis("有理数减法法则", "：减去一个数，等于加这个数的相反数");
    static final Basis RATIONAL_MUL = new Basis("有理数乘法法则", "（同号得正，异号得负，并把绝对值相乘）");
    static final Basis RATIONAL_DIV = new Basis("有理数除法法则", "（同号得正，异号得负，并把绝对值相除）");
    static final Basis POWER = new Basis("乘方的意义", "（几个相同因数相乘）");
    static final Basis POWER_SIGN = new Basis("乘方的符号规律", "（负数的奇次幂是负数，负数的偶次幂是正数）");
    static final Basis LIKE_TERMS = new Basis("合并同类项法则", "（系数相加，字母和字母的指数不变）");
    static final Basis POWER_MUL = new Basis("同底数幂的乘法", " aᵐ·aⁿ＝aᵐ⁺ⁿ");
    static final Basis POWER_DIV = new Basis("同底数幂的除法", " aᵐ÷aⁿ＝aᵐ⁻ⁿ（a≠0）");
    static final Basis POWER_OF_POWER = new Basis("幂的乘方", "（底数不变，指数相乘）");
    static final Basis MONOMIAL_MUL = new Basis("单项式乘单项式法则", "（系数、同底数幂分别相乘）");
    static final Basis SQUARE_DIFFERENCE = new Basis("平方差公式", " (a＋b)(a－b)＝a²－b²");
    static final Basis PERFECT_SQUARE = new Basis("完全平方公式", " (a＋b)²＝a²＋2ab＋b²");

    // 八年级
    static final Basis SQRT = new Basis("算术平方根的定义", "（一个正数的平方等于 a，这个正数就是 a 的算术平方根）");
    static final Basis SQUARE_ROOT = new Basis("平方根的定义", "（平方等于 a 的数是 a 的平方根，正数有两个平方根）");
    static final Basis CUBE_ROOT = new Basis("立方根的定义", "（立方等于 a 的数是 a 的立方根）");
    static final Basis SURD_DISTRIBUTIVE = new Basis("乘法分配律", "（被开方数相同的二次根式，系数相加）");
    static final Basis NEGATIVE_POWER = new Basis("负整数指数幂", "（a⁻ⁿ 等于 aⁿ 的倒数，a≠0）");
    static final Basis ZERO_POWER = new Basis("零指数幂", " a⁰＝1（a≠0）");
    static final Basis SQRT_PRODUCT = new Basis("积的算术平方根", " √ab＝√a×√b（a≥0，b≥0）");
    static final Basis SQRT_MUL = new Basis("二次根式的乘法", " √a×√b＝√ab（a≥0，b≥0）");
    static final Basis SURD_ADD = new Basis("二次根式加减法则", "（合并被开方数相同的二次根式）");
    static final Basis FRACTION_REDUCE = new Basis("分式的基本性质", "（分子、分母同时除以不为 0 的公因式）");
    static final Basis COMMON_FACTOR = new Basis("提公因式法", "（把各项的公因式提到括号外）");
    static final Basis ALGEBRAIC_DIV = new Basis("分式除法法则", "（除以一个分式，等于乘它的倒数）");
    static final Basis ALGEBRAIC_MUL = new Basis("分式乘法法则", "（分子相乘的积作分子，分母相乘的积作分母）");

    // 九年级
    static final Basis ZERO_PRODUCT = new Basis("如果两个因式的积是 0，那么至少有一个因式是 0", "");
    static final Basis TRIG = new Basis("锐角三角函数的定义", "");
    static final Basis ORDER = new Basis("四则混合运算的顺序", "");
    static final Basis VERTEX = new Basis("顶点式", " y＝a(x－h)²＋k 的顶点是 (h,k)");
    static final Basis ABSOLUTE = new Basis("绝对值的意义", "（负数的绝对值是它的相反数）");

    private final String problem; // 本题算式，不含末尾的「＝」
    private final List<String> bases = new ArrayList<>();
    private final List<Explanation.Step> steps = new ArrayList<>();
    private String result; // 上一步「＝」右边的内容

    private ExplanationBuilder(String expression) {
        this.problem = expression.substring(0, expression.length() - 1);
        this.result = problem;
    }

    /**
     * 生成带详解的题目；拼详解出错时记日志，题目照常返回、详解为空
     */
    static Question explain(String expression, String answer, Consumer<ExplanationBuilder> content) {
        Explanation explanation = null;
        try {
            ExplanationBuilder b = new ExplanationBuilder(expression);
            content.accept(b);
            explanation = new Explanation(b.bases, b.steps);
        } catch (RuntimeException e) {
            System.err.println("构造详解失败，本题不带详解: " + expression + ", " + e);
        }
        return new Question(expression, answer, explanation);
    }

    /** 只列依据，不写步骤 */
    ExplanationBuilder basis(Basis basis) {
        String full = basis.name() + basis.note();
        if (!bases.contains(full)) bases.add(full);
        return this;
    }

    /** 文字步骤 */
    ExplanationBuilder say(Basis basis, String text) {
        basis(basis);
        steps.add(new Explanation.Step(text, basis.name()));
        return this;
    }

    /** 等式步骤 */
    ExplanationBuilder equal(Basis basis, String left, String right) {
        result = right;
        return say(basis, left + "＝" + right);
    }

    /** 接着往下算：左边是上一步的结果，第一步则是本题算式 */
    ExplanationBuilder then(Basis basis, String right) {
        return equal(basis, result, right);
    }

    /** 先用文字说明做法，再写本题算式的结果 */
    ExplanationBuilder problem(Basis basis, String lead, String right) {
        result = right;
        return say(basis, lead + problem + "＝" + right);
    }

    /** 整道题算成 n/d 后化简：能写成整数就写整数，否则约分，已最简不加步骤 */
    ExplanationBuilder simplify(int n, int d) {
        int g = QuestionGenerator.gcd(Math.abs(n), d);
        if (g == d) return equal(FRACTION_AS_DIVISION, n + "/" + d, String.valueOf(n / d));
        return g == 1 ? this : equal(FRACTION_PROPERTY, n + "/" + d, (n / g) + "/" + (d / g));
    }

    /** 小数结果末尾有 0 时去掉 */
    ExplanationBuilder dropZero(BigDecimal value) {
        String full = value.toPlainString();
        String plain = value.stripTrailingZeros().toPlainString();
        return full.equals(plain) ? this : equal(DECIMAL_ZERO, full, plain);
    }

    /** 五六年级的正负数相加 */
    ExplanationBuilder signedSum(int a, int b) {
        return sum(a, b, new Basis("一个数同 0 相加仍得这个数", ""), new Basis("互为相反数的两个数相加得 0", ""),
                new Basis("同号相加的法则", "（取相同的符号，并把绝对值相加）"),
                new Basis("异号相加的法则", "（取绝对值较大的数的符号，并用较大的绝对值减去较小的绝对值）"));
    }

    /** 七到九年级的有理数相加 */
    ExplanationBuilder rationalSum(int a, int b) {
        Basis basis = rationalAdd(a, b);
        return sum(a, b, basis, basis, basis, basis);
    }

    /** 有理数加法法则，括号里写本题情况 */
    static Basis rationalAdd(int a, int b) {
        String note;
        if (a == 0 || b == 0) note = "（一个数同 0 相加仍得这个数）";
        else if (a + b == 0) note = "（互为相反数的两个数相加得 0）";
        else if (a > 0 == b > 0) note = "（同号两数相加，取相同的符号，并把绝对值相加）";
        else note = "（异号两数相加，取绝对值较大的数的符号，并用较大的绝对值减去较小的绝对值）";
        return new Basis("有理数加法法则", note);
    }

    private ExplanationBuilder sum(int a, int b, Basis zero, Basis opposite, Basis same, Basis different) {
        int x = Math.abs(a), y = Math.abs(b);
        String total = String.valueOf(a + b);
        if (a == 0 || b == 0) return then(zero, total);
        if (a + b == 0) return then(opposite, total);
        if (a > 0 && b > 0) return then(same, total);
        if (a < 0 && b < 0) return then(same, "-(" + x + "＋" + y + ")").then(same, total);
        String minus = Math.max(x, y) + "－" + Math.min(x, y);
        return then(different, a + b > 0 ? minus : "-(" + minus + ")").then(different, total);
    }

    /** 各项已求出值：先代入本题算式，再算出结果 */
    ExplanationBuilder substitute(Basis basis, String values, String total) {
        return problem(basis, "", values).then(basis, total);
    }

    /** 特殊角函数值一步：写明来历，来历也列入依据 */
    ExplanationBuilder trig(String function) {
        String right = "等腰直角三角形两条直角边为 1 时，斜边为 √2";
        String half = "30° 角的对边为 1 时，斜边为 2，邻边为 √3";
        return switch (function) {
            case "sin30°" -> trig(function, "直角三角形中，30° 角所对的直角边是斜边的一半", "1/2");
            case "cos60°" -> trig(function, "60° 角的邻边就是 30° 角的对边，是斜边的一半", "1/2");
            case "tan45°" -> trig(function, "等腰直角三角形的两条直角边相等", "1");
            case "sin45°", "cos45°" -> trig(function, right, "1/√2＝√2/2");
            case "cos30°" -> trig(function, half, "√3/2");
            case "tan60°" -> trig(function, "60° 角的邻边为 1 时，斜边为 2，对边为 √3", "√3");
            case "tan30°" -> trig(function, half, "1/√3＝√3/3");
            default -> throw new IllegalArgumentException("没有这个特殊角: " + function);
        };
    }

    private ExplanationBuilder trig(String function, String origin, String value) {
        return equal(TRIG, origin + "，所以 " + function, value).basis(new Basis(origin, ""));
    }

    /** 从小到大列出因数，如 "1、2、4" */
    static String factors(int n) {
        List<String> list = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            if (n % i == 0) list.add(String.valueOf(i));
        }
        return String.join("、", list);
    }

    /** 从小到大列出倍数，到 last 为止，如 "9、18" */
    static String multiples(int n, int last) {
        List<String> list = new ArrayList<>();
        for (int i = n; i <= last; i += n) list.add(String.valueOf(i));
        return String.join("、", list);
    }
}
