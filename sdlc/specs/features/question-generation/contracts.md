# 口算题生成（question-generation） 接口契约

> 单机桌面应用：无 HTTP/RPC 外部接口；本 Feature 的契约 = 进程内公开 API 与公共数据结构（由同进程 `desktop-ui` 与测试调用）。

## 契约索引

| 类型 | 名称 | 描述 |
|------|------|------|
| api | QuestionGenerator.generateBatch | 按题型批量生成指定数量题目 |
| api | QuestionGenerator.generateSingle | 按题型生成单道题目（133 题型分发） |
| api | QuestionGenerator.toSuperscript | 数字/文本转规范数学上标字符 |
| api | QuestionGenerator 构造器 | 默认随机源或指定随机种子 |
| api | QuestionType.getByGrade | 按学期查询题型列表 |
| api | Grade.getByStage / getByYear | 按学段 / 年级查询学期列表 |
| model | Question | 题目值对象（算式 + 答案） |
| model | 详解 | 一道题的依据和分步过程（五到九年级） |

## 外部接口契约

无 HTTP / RPC 对外接口（本项目为单机桌面应用，端点数 0）。

## 数据传递契约（被引用的 schema / 内部传参约束 / 跨模块数据形状）

| 类型 | 名称 | 拥有者 | 字段 | 备注 |
|------|------|-------|------|------|
| api | `QuestionGenerator.generateBatch(QuestionType type, int count)` | question-generation | 入参 type=题型、count=数量；返回 `List<Question>`（长度 = count） | count=0 返回空列表；无 count 上限校验（调用方负责）；covers: BH-08, BH-10, BH-16 |
| api | `QuestionGenerator.generateSingle(QuestionType type)` | question-generation | 入参 type=题型；返回 `Question`（算式 + 答案） | 133 题型经 switch 分发生成；type 为 null 时抛 NullPointerException（代码未判空）；covers: BH-09, BH-11 ~ BH-54, SC-60 ~ SC-62 |
| api | `QuestionGenerator.toSuperscript(int n)` / `toSuperscript(String s)` | question-generation | 入参数字或文本；返回上标字符串 | null→空串；`^` 被滤除；其余未映射字符原样保留；covers: BH-55 ~ BH-58 |
| api | `QuestionGenerator()` / `QuestionGenerator(long seed)` | question-generation | 构造器：默认随机源 / 指定种子 | 相同 seed 的两次批量生成结果逐题一致；covers: BH-14 |
| api | `QuestionType.getByGrade(Grade grade)` | question-generation | 入参学期；返回 `List<QuestionType>`（不可变列表，仅含该学期题型） | covers: BH-04, BH-05 |
| api | `Grade.getByStage(String stageName)` / `Grade.getByYear(int year)` | question-generation | 入参学段名 / 年级；返回 `List<Grade>` | 学段：小学低段/小学中段/小学高段/初中阶段；covers: BH-06, BH-07 |
| model | `Question` | question-generation | expression（算式）、answer（答案）；`getFullEquation()` = expression + answer | 不可变值对象；covers: BH-09 |

## 事件契约（本服务发出）

无（单机桌面应用，无消息队列/事件总线）。

## Consumer（本服务消费）

无（无 MQ 消费者）。

## Job 触发契约（本服务定时任务）

无（无定时任务）。

## Fusion 跨域 Seam 声明（本服务触达其他 domain 的 MQ/Job/HTTP seam）

无（无跨域 seam）。

## 模型可调工具（本服务暴露给模型自主调用的工具）

无（无 agent / 模型工具）。

## 公共数据结构

### Question

| 字段 | 类型 | 说明 |
|------|------|------|
| expression | string（final） | 算式文本，如 `3＋5＝`、`(x＋2)(x－2)＝`、含分数/上标/根式等 Unicode 数学字符 |
| answer | string（final） | 答案文本，如 `8`、`x²－4`、`√3/2` |
| getExpression() | string | 读取算式 |
| getAnswer() | string | 读取答案 |
| getFullEquation() | string | 返回 `expression + answer` 直接拼接 |
| toString() | string | 同 getFullEquation() |

### 答案写法约定

| 答案种类 | 写法 | covers |
|---------|------|--------|
| 比 | 最简整数比，如 `1:2` | SC-81 |
| 分数 | 最简分数，能整除时写整数，为 0 时写 `0` | SC-82 |
| 含字母的一次项 | 系数为 1 或 -1 时省略 1，如 `a`、`-a` | SC-83 |
| 二次根式 | 最简二次根式，能开尽时写整数，如 `2√2`、`2` | SC-84 |
| 小数 | 去掉末尾多余的 0，是整数时写整数 | SC-85 |

### 详解

一道五到九年级题目的说明，与题目的算式和答案对应。一到四年级题目没有详解。

- 取得方式：`Question.getExplanation()` 返回 `Explanation`；没有详解时返回 null。
- 类型：`Explanation(List<String> bases, List<Step> steps)`，`Explanation.Step(String text, String basis)`，都是不可变记录，与 `Question` 同在 `com.mathquestion.model`。
- 构造：`Question(String expression, String answer, Explanation explanation)`；原两参构造器保留，等价于没有详解。
- 内容规则见 [algorithms.md](algorithms.md) 的 ALG-004。

| 内容 | 类型 | 说明 |
|------|------|------|
| 依据 | string[] | 至少一条；所用的公式、定理、法则或性质，各题型对应关系见 SC-68、SC-74 |
| 步骤 | 步骤[] | 至少一步，按书写顺序排列 |
| 步骤.算式 | string | 这一步的算式或结论，数字来自本题；数学写法与答案相同（分数 `a/b`、乘方上标） |
| 步骤.依据 | string | 这一步为什么成立，不能为空 |

约束：最后一步的结果与该题答案的写法相同（SC-67、SC-73）；是否需要详解不影响出题结果（SC-87）。covers: SC-65 ~ SC-80

### QuestionType（enum，133 个常量）

| 字段 | 类型 | 说明 |
|------|------|------|
| grade | Grade | 所属学期（18 学期之一） |
| name | string | 题型显示名称（133 个常量名称互不相同） |
| getGrade() / getName() | — | 读取属性 |
| getByGrade(Grade) | List<QuestionType> | 返回该学期的不可变题型列表 |
| toString() | string | 返回 name |

各学期题型数量（133 题型 = 17+15+12+7+7+6+6+6+7+6+6+5+6+7+6+6+4+4）：
一年级上册 17、一年级下册 15、二年级上册 12、二年级下册 7、三年级上册 7、三年级下册 6、四年级上册 6、四年级下册 6、五年级上册 7、五年级下册 6、六年级上册 6、六年级下册 5、七年级上册 6、七年级下册 7、八年级上册 6、八年级下册 6、九年级上册 4、九年级下册 4。

### Grade（enum，18 个常量）

| 字段 | 类型 | 说明 |
|------|------|------|
| year | int | 年级（1~9） |
| term | int | 学期（1 = 上册，2 = 下册） |
| displayName | string | 如「一年级上册」 |
| titleName | string | 如「一年级第一学期」（试卷主标题用） |
| stageName | string | 学段：小学低段 / 小学中段 / 小学高段 / 初中阶段 |
| getByStage(String) | List<Grade> | 按学段查学期（小学低段/中段/高段各 4 个，初中阶段 6 个） |
| getByYear(int) | List<Grade> | 按年级查学期（上册 + 下册） |
| toString() | string | 返回 displayName |

### 上标字符映射（toSuperscript）

| 输入字符 | 输出字符 | 输入字符 | 输出字符 |
|---------|---------|---------|---------|
| 0~9 | ⁰~⁹ | + | ⁺ |
| - | ⁻ | ( | ⁽ |
| ) | ⁾ | m | ᵐ |
| n | ⁿ | x | ˣ |
| y | ʸ | ^ | （滤除，输出空） |
| 其他字符 | 原样保留 | null 入参 | 空字符串 |

## 错误码

无统一错误码体系（单机进程内 API，不抛业务异常；非法入参行为见数据传递契约备注与 behaviors 边界 Scenario）。

## 类型约定

| 写法 | 含义 |
|------|------|
| `string`, `integer`, `long`, `boolean`, `decimal`, `datetime`, `uuid` | 基础类型 |
| `string[]`, `TypeName[]` | 数组 |
| `enum(V1, V2, V3)` | 枚举 |
| `type?` | 可选字段 |
| `TypeName` | 引用公共数据结构或 entities.md 实体 |
| `PagingList<T>` | 分页响应 |
| `CommonList<T>` | 通用列表 |

## 信源清单

<!-- sources-manifest:begin -->
### adopt @ 2026-12-15

- code: `src/main/java/com/mathquestion/model/Grade.java`, `model/QuestionType.java`, `model/Question.java`, `generator/QuestionGenerator.java`
- code tests: `src/test/java/com/mathquestion/generator/QuestionGeneratorTest.java`, `AllFeaturesVerificationTest.java`

### feat-answer-explanation @ 2026-12-26

- backlog：`sdlc/backlog/feat-answer-explanation/stories.md#US-03`（US-03 ~ US-05）
- specs：`sdlc/specs/features/question-generation/behaviors/explain-answers-grade5-6.gherkin#SC-68`
<!-- sources-manifest:end -->
