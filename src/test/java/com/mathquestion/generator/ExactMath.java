package com.mathquestion.generator;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/**
 * 测试用的独立计算器：只看算式文字，精确计算，不调用产品代码。
 * 数表示成「有理数 × √无平方因数的整数」之和。遇到不认识的写法抛异常。
 */
final class ExactMath {

    record Frac(BigInteger n, BigInteger d) {
        static final Frac ONE = of(1, 1);

        static Frac of(long n, long d) {
            return make(BigInteger.valueOf(n), BigInteger.valueOf(d));
        }

        static Frac make(BigInteger n, BigInteger d) {
            if (d.signum() == 0) throw new ArithmeticException("分母为 0");
            BigInteger g = n.gcd(d);
            if (d.signum() < 0) g = g.negate();
            return new Frac(n.divide(g), d.divide(g));
        }

        Frac plus(Frac o) {
            return make(n.multiply(o.d).add(o.n.multiply(d)), d.multiply(o.d));
        }

        Frac times(Frac o) {
            return make(n.multiply(o.n), d.multiply(o.d));
        }
    }

    /** 根号里的数 → 系数 */
    static final class Val {
        final TreeMap<Long, Frac> terms = new TreeMap<>();

        static Val of(Frac f) {
            return new Val().add(1, f);
        }

        static Val of(long n) {
            return of(Frac.of(n, 1));
        }

        private Val add(long root, Frac f) {
            Frac sum = terms.containsKey(root) ? terms.get(root).plus(f) : f;
            if (sum.n().signum() == 0) terms.remove(root);
            else terms.put(root, sum);
            return this;
        }

        Val plus(Val o) {
            Val r = new Val();
            terms.forEach(r::add);
            o.terms.forEach(r::add);
            return r;
        }

        Val times(Val o) {
            Val r = new Val();
            terms.forEach((ra, a) -> o.terms.forEach((rb, b) -> {
                Val root = sqrt(ra * rb);
                root.terms.forEach((k, v) -> r.add(k, v.times(a).times(b)));
            }));
            return r;
        }

        Val negate() {
            return times(of(-1));
        }

        Val over(Val o) {
            if (o.terms.isEmpty()) throw new ArithmeticException("除以 0");
            if (o.terms.size() > 1) throw new IllegalArgumentException("除数有两项");
            long root = o.terms.firstKey();
            Frac f = o.terms.get(root);
            // 1/(f√r) = √r/(f·r)
            Val inverse = new Val().add(root, Frac.make(f.d(), f.n().multiply(BigInteger.valueOf(root))));
            return times(inverse);
        }

        boolean isZero() {
            return terms.isEmpty();
        }

        Frac rational() {
            if (terms.isEmpty()) return Frac.of(0, 1);
            if (terms.size() > 1 || terms.firstKey() != 1) throw new IllegalArgumentException("不是有理数");
            return terms.get(1L);
        }

        long integer() {
            Frac f = rational();
            if (!f.d().equals(BigInteger.ONE)) throw new IllegalArgumentException("不是整数");
            return f.n().longValueExact();
        }

        @Override
        public boolean equals(Object o) {
            return o instanceof Val v && v.terms.equals(terms);
        }

        @Override
        public int hashCode() {
            return terms.hashCode();
        }

        @Override
        public String toString() {
            return terms.toString();
        }
    }

    static Val sqrt(long n) {
        if (n < 0) throw new IllegalArgumentException("负数没有平方根");
        if (n == 0) return new Val();
        long out = 1;
        for (long s = 2; s * s <= n; s++) if (n % (s * s) == 0) out = s;
        return new Val().add(n / (out * out), Frac.of(out, 1));
    }

    static Val eval(String text) {
        return eval(text, Map.of());
    }

    static Val eval(String text, Map<Character, Frac> letters) {
        Parser p = new Parser(text, letters);
        Val v = p.sum();
        if (p.pos != text.length()) throw new IllegalArgumentException("不认识的写法: " + text + " 位置 " + p.pos);
        return v;
    }

    private static final long[][] SAMPLES = {{2, 1}, {3, 1}, {-2, 1}, {5, 1}, {1, 2}, {-3, 1}, {7, 1}, {4, 3}, {-5, 2}, {6, 1}, {11, 1}, {-7, 3}};

    /** 两个式子恒等；含字母时代入 5 组不同的数 */
    static boolean same(String left, String right) {
        TreeSet<Character> names = new TreeSet<>();
        String plain = (left + " " + right).replaceAll("sin|cos|tan", "");
        for (char c : plain.toCharArray()) if (c >= 'a' && c <= 'z') names.add(c);
        if (names.isEmpty()) return eval(left).equals(eval(right));
        int good = 0;
        for (int i = 0; i < SAMPLES.length && good < 5; i++) {
            Map<Character, Frac> letters = new HashMap<>();
            int k = i;
            for (char c : names) {
                long[] s = SAMPLES[k++ % SAMPLES.length];
                letters.put(c, Frac.of(s[0], s[1]));
            }
            Val l, r;
            try {
                l = eval(left, letters);
                r = eval(right, letters);
            } catch (ArithmeticException e) {
                continue; // 分母为 0，换一组
            }
            if (!l.equals(r)) return false;
            good++;
        }
        if (good < 5) throw new IllegalArgumentException("找不到足够的取值: " + left);
        return true;
    }

    private static final class Parser {
        private static final String UP = "⁰¹²³⁴⁵⁶⁷⁸⁹";
        private final String s;
        private final Map<Character, Frac> letters;
        private int pos;

        Parser(String s, Map<Character, Frac> letters) {
            this.s = s;
            this.letters = letters;
        }

        private char peek() {
            return pos < s.length() ? s.charAt(pos) : 0;
        }

        private boolean eat(char c) {
            if (peek() != c) return false;
            pos++;
            return true;
        }

        private void need(char c) {
            if (!eat(c)) throw new IllegalArgumentException("缺少 " + c + ": " + s);
        }

        Val sum() {
            Val v = term();
            while (true) {
                if (eat('＋')) v = v.plus(term());
                else if (eat('－') || eat('-')) v = v.plus(term().negate());
                else return v;
            }
        }

        private Val term() {
            Val v = quotient();
            while (true) {
                if (eat('×') || eat('·') || eat('的')) v = v.times(quotient());
                else if (eat('÷')) v = v.over(quotient());
                else return v;
            }
        }

        /** a/b 当作一个数先结合，省略乘号的式子先结合 */
        private Val quotient() {
            boolean minus = eat('-');
            Val v = product();
            if (eat('/')) v = v.over(product());
            return minus ? v.negate() : v;
        }

        private Val product() {
            Val v = power();
            while (true) {
                char c = peek();
                if (c == '(' || c == '√' || c == '∛' || (c >= 'a' && c <= 'z')) v = v.times(power());
                else return v;
            }
        }

        private Val power() {
            Val base = atom();
            int e = 0, sign = 1, start = pos;
            while (true) {
                char c = peek();
                if (c == '⁺' || c == '⁻') {
                    sign = c == '⁺' ? 1 : -1;
                    pos++;
                    if (UP.indexOf(peek()) < 0) throw new IllegalArgumentException("指数写错: " + s);
                } else if (UP.indexOf(c) >= 0 && c != 0) {
                    int n = 0;
                    while (peek() != 0 && UP.indexOf(peek()) >= 0) n = n * 10 + UP.indexOf(s.charAt(pos++));
                    e += sign * n;
                    sign = 1;
                } else {
                    break;
                }
            }
            if (pos == start) return base;
            if (e <= 0 && base.isZero()) throw new ArithmeticException("0 的 0 次幂或负指数幂");
            Val v = Val.of(1);
            for (int i = 0; i < Math.abs(e); i++) v = v.times(base);
            return e < 0 ? Val.of(1).over(v) : v;
        }

        private Val atom() {
            char c = peek();
            if (c >= '0' && c <= '9') {
                int from = pos;
                while ((peek() >= '0' && peek() <= '9') || peek() == '.') pos++;
                BigDecimal d = new BigDecimal(s.substring(from, pos));
                Frac f = Frac.make(d.unscaledValue(), BigInteger.TEN.pow(d.scale()));
                return Val.of(eat('%') ? f.times(Frac.of(1, 100)) : f);
            }
            if (eat('(')) {
                Val v = sum();
                need(')');
                return v;
            }
            if (eat('|')) {
                Val v = sum();
                need('|');
                return v.rational().n().signum() < 0 ? v.negate() : v;
            }
            if (eat('√')) return sqrt(atom().integer());
            if (eat('∛')) {
                long n = atom().integer();
                for (long r = 0; r * r * r <= n; r++) if (r * r * r == n) return Val.of(r);
                throw new IllegalArgumentException("开不尽的立方根: " + s);
            }
            if (eat('π')) return Val.of(Frac.of(355, 113)); // 只用来判断底数不为 0
            for (String f : new String[]{"sin", "cos", "tan"}) {
                if (s.startsWith(f, pos)) {
                    pos += 3;
                    int angle = Integer.parseInt(s.substring(pos, pos + 2));
                    pos += 2;
                    need('°');
                    return trig(f, angle);
                }
            }
            if (letters.containsKey(c)) {
                pos++;
                return Val.of(letters.get(c));
            }
            throw new IllegalArgumentException("不认识的写法: " + s + " 位置 " + pos);
        }

        /** 由边长 1、1、√2 和 1、√3、2 的直角三角形算出 */
        private Val trig(String f, int angle) {
            Val opposite, adjacent, hypotenuse;
            switch (angle) {
                case 30 -> { opposite = Val.of(1); adjacent = sqrt(3); hypotenuse = Val.of(2); }
                case 45 -> { opposite = Val.of(1); adjacent = Val.of(1); hypotenuse = sqrt(2); }
                case 60 -> { opposite = sqrt(3); adjacent = Val.of(1); hypotenuse = Val.of(2); }
                default -> throw new IllegalArgumentException("不认识的角: " + angle);
            }
            return switch (f) {
                case "sin" -> opposite.over(hypotenuse);
                case "cos" -> adjacent.over(hypotenuse);
                default -> opposite.over(adjacent);
            };
        }
    }
}
