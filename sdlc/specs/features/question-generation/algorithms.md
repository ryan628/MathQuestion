# 口算题生成（question-generation） 算法与业务逻辑

> **依据留痕**：每个 ALG 的依据 = `covers` 行为契约追溯（"按 ALG-xxx 规则计算"的 Scenario），确保每条可追溯、不凭空。

## ALG-001: 题型分发生成

**输入**:
- type: QuestionType — 待生成的题型（133 种之一）
- 可选 count: integer — 批量生成数量（仅在批量入口使用）

**输出**:
- result: Question — 由「算式 expression」与「答案 answer」组成的题目

**covers**: [BH-08 批量生成数量与请求一致且题目非空, BH-10 全部一百三十三种题型均可生成题目, BH-11 一二年级题型答案均为非负整数, BH-12 综合练习题型随机抽取本学期子题型, BH-17 ~ BH-54 各题型随机变式, SC-60 ~ SC-62 初中综合练习随机抽子题型]

**引用**:
- contracts.md → 公共数据结构 `Question`、`QuestionType`、`Grade`
- _index.md → INV-001（答案以规范 Unicode 数学符号表达，不含 `^`）

### 逻辑

```
1. 按 type（QuestionType 枚举）在 133 个分支中精确分派到对应生成方法
2. 每个生成方法：
   2.1 用随机源取满足该题型取值范围约束的随机数（范围与进位/退位/整除/分母等约束见各题型注释）
   2.2 计算表达式字符串（用全角运算符 ＋ － × ÷ ＝ 拼接）与答案字符串
   2.3 涉及幂次时用 toSuperscript（ALG-002）转上标字符
   2.4 返回 Question(expression, answer)
3. 综合练习类题型（如一年级第一学期综合练习）：
   3.1 从本学期若干子题型中随机抽取一个，再调用对应生成方法
4. 批量入口 generateBatch(type, count)：
   4.1 重复调用 generateSingle(type) count 次，收集为列表返回；count = 0 时返回空列表
5. RETURN Question
```

### 公式

- 10 以内加法：`a + b ≤ 10`（a、b 取 0~10）
- 10 以内连加：`a + b + c ≤ 10`；连减：`a - b - c ≥ 0`
- 20 以内进位加法：`a, b ∈ 2..9` 且 `a + b ≥ 11`；退位减法：`a - b` 的个位不够减（a ∈ 11..18）
- 表内除法：`a = b × 商`，商 ∈ 1..9；表内乘法：两因数 ∈ 1..9
- 同分母分数加减、分数加减混合、求倒数：结果约分为最简分数，分子能被分母整除时答案写整数（结果为 0 时写 `0`）
- 异分母分数加减：通分后约分（最大公约数 `gcd`），分子能被分母整除时答案写整数
- 分数除法：结果约分为最简分数，分子能被分母整除时答案写整数
- 化简比：前项和后项同时除以最大公约数
- 合并同类项：系数为 1 或 -1 时省略 1
- 二次根式乘法：把被开方数中的完全平方因数开出来，能开尽时写整数
- 小数结果：去掉末尾多余的 0，结果是整数时写整数
- 幂表达式：指数一律转上标（`x²`、`aⁿ`、`2⁻¹`），不出现 `^`

### 边界

- `type` 为 null → 抛出 NullPointerException（switch 分发前未判空，代码现状）
- `count` 为 0 → 返回空列表；`count` 为负 → 返回空列表（循环不执行）
- 随机生成遇到需重试的约束（如退位减法、连除、倒数、化简比）→ while 循环重试直到满足约束
- 连续乘除综合找不到一位数因子组合 → 回退固定题 `4×6÷3＝`（答案 `8`）

### 示例

```
输入: type = 10以内加法, count = 3
步骤 1: generateSingle(G1T1_1) → a=3, b=5 → Question("3＋5＝", "8")
步骤 2: 重复 3 次得到 3 道题
输出: 3 道题目（每题算式与答案为非空字符串）
```

---

## ALG-002: 数学上标字符转换

**输入**:
- s: string 或 integer — 待转换的数字/表达式文本（含 `^`、字母、括号、正负号）

**输出**:
- result: string — 以上标 Unicode 字符表达的文本

**covers**: [BH-55 数字转换为规范数学上标字符, BH-56 符号与字母转换为上标字符, BH-57 脱字符在转换时被滤除, BH-58 空值转换为上标得到空串, BH-59 幂运算题型的题面与答案不含脱字符]

**引用**:
- contracts.md → 上标字符映射表
- _index.md → INV-001

### 逻辑

```
1. IF s 为 null: RETURN ""
2. 逐字符查映射表替换：
   0..9 → ⁰..⁹；+ → ⁺；- → ⁻；( → ⁽；) → ⁾；
   m → ᵐ；n → ⁿ；x → ˣ；y → ʸ；^ → 丢弃（输出空）
   未在映射表中的字符 → 原样保留
3. RETURN 拼接后的字符串
```

### 边界

- null / 空字符串 → 返回空字符串
- 脱字符 `^` → 被丢弃（保证题面与答案不含程序员符号）
- 未映射字符（中文、运算符全角符号等）→ 原样保留

### 示例

```
输入: "x^2" → 输出: "x²"
输入: "(-1)^3" → 输出: "⁽⁻¹⁾³"
输入: null → 输出: ""
```

## 信源清单

<!-- sources-manifest:begin -->
### adopt @ 2026-12-15

- code: `src/main/java/com/mathquestion/generator/QuestionGenerator.java`（generateSingle L43-213、toSuperscript L1616-1648、各题型生成方法 L220-1602）
- code tests: `src/test/java/com/mathquestion/generator/AllFeaturesVerificationTest.java`（testAll18GradesDiversityAndUniqueness）、`QuestionGeneratorTest.java`

### feat-answer-explanation @ 2026-12-26

- backlog：`sdlc/backlog/feat-answer-explanation/stories.md#US-05`（AC-1 ~ AC-5）
- specs：`sdlc/specs/features/question-generation/behaviors/simplest-form-answers.gherkin#SC-81`（SC-81 ~ SC-85）
<!-- sources-manifest:end -->
