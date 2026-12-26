# 试卷 DOCX 导出（paper-export） 算法与业务逻辑

> **依据留痕**：每个 ALG 的依据 = `covers` 行为契约追溯（"按 ALG-xxx 规则计算"的 Scenario），确保每条可追溯、不凭空。

## ALG-001: 多页 DOCX 文档 XML 构建

**输入**:
- mainTitle: string — 主标题（如「一年级第一学期口算题」）
- baseSubTitle: string — 副标题（题型名）
- studentInfo: string 或 null — 学生信息栏文本（答案卷为 null）
- pages: List<List<Question>> — 按页组织的题目集合
- isAnswer: boolean — 是否答案卷

**输出**:
- documentXml: string — 完整的 `word/document.xml`（OpenXML，含 OMML 命名空间）

**covers**: [BH-07 试卷包含主标题与题型副标题, BH-08 试卷包含班级学号姓名成绩信息栏, BH-09 多页导出副标题显示当前页与总页数, BH-10 单页导出副标题仅显示题型名称, BH-11 多页导出在页与页之间插入分页符, BH-12 题目按每行四列排布, BH-13 行末不足四列时补齐空白单元格, BH-14 每页达到八十题时启用紧凑排版, BH-15 试卷页面为 A4 且题目表格无边框, BH-16 答案卷不显示学生信息栏]

**引用**:
- contracts.md → 公共数据结构 `Question`、DOCX 固定文本与版式常量
- _index.md → INV-001（仅生成 口算题.docx）

### 逻辑

```
1. 输出 XML 头 + w:document（声明 w / m / r 命名空间）+ <w:body>
2. FOR EACH 页下标 pIdx（0..totalPages-1）:
   2.1 IF pIdx > 0: 追加只含 <w:br w:type="page"/> 的分页段落
   2.2 subTitle = baseSubTitle；IF totalPages > 1: 追加「（第 X 页 / 共 N 页）」
   2.3 qCount = 本页题目数；isDense = qCount >= 80（80~100 题紧凑排版）
       按 isDense 选择间距参数（titleBefore/titleAfter/subBefore/subAfter/
       infoAfter/trHeight/fontSize）
   2.4 追加主标题段落：居中、黑体 SimHei、加粗、字号 32 半磅
   2.5 IF subTitle 非空: 追加副标题段落：居中、宋体 SimSun、加粗、字号 22 半磅
   2.6 IF studentInfo 非空: 追加学生信息段落（宋体、18 半磅）
       ELSE: 追加空段落（仅间距）
   2.7 追加无边框表格 <w:tbl>（表宽 9026 twip、居中、4 列各 2256 twip）
   2.8 FOR EACH 题目下标 i（0..qCount-1）:
       2.8.1 IF i % 4 == 0: 开启新行（trHeight exact = trHeight）
       2.8.2 追加单元格：tcPr（宽 2256、垂直居中、noWrap）+ 段落
             + buildCellMathXml(单元格文本, fontSize, isAnswer)
             文本 = isAnswer ? getFullEquation() : getExpression()
       2.8.3 IF i 是行尾（i % 4 == 3）或最后一题: 关闭当前行
       2.8.4 IF 最后一题且未到行尾: 补齐空单元格至 4 列后关闭当前行
3. 追加节属性 <w:sectPr>：A4（w=11906, h=16838 twip）；
   页边距 top=800 right=1134 bottom=800 left=1134
4. 关闭 body / document，RETURN documentXml
```

### 公式

- 紧凑排版阈值：`isDense = (qCount >= 80)`
- `isDense = true`：titleBefore=40, titleAfter=30, subBefore=20, subAfter=30, infoAfter=50, trHeight=500, fontSize=19
- `isDense = false`：titleBefore=100, titleAfter=60, subBefore=40, subAfter=80, infoAfter=120, trHeight=540, fontSize=22
- 表格列数 `colCount = 4`；行数 = `ceil(qCount / 4)`

### 边界

- `pages` 为空 → 仅输出空 body + 节属性（无表格行）
- 某页 `qCount = 0` → 该页渲染标题与空表格（无题目行）
- `qCount` 不是 4 的倍数 → 最后一行补齐空单元格
- `studentInfo` 为 null → 不输出信息栏（答案卷）
- `totalPages = 1` → 副标题不附加页码

### 示例

```
输入: mainTitle="一年级第一学期口算题", baseSubTitle="10以内加法",
      studentInfo="班级：…", pages=[20 题], isAnswer=false
步骤: totalPages=1, subTitle="10以内加法", isDense=false（20 < 80）
      表格 20 题 → 5 行 × 4 列
输出: 含 1 个主标题、1 个副标题、1 个信息栏、5 行四列表格的 document.xml
```

---

## ALG-002: 单元格数学内容渲染

**输入**:
- sb: StringBuilder — 输出缓冲（追加 XML 片段）
- text: string — 单元格文本（题面算式或完整等式）
- fontSize: integer — 字号（半磅）
- isAnswer: boolean — 是否按答案颜色显示（答案表和详解中的完整等式为 true；详解的依据和步骤为 false）

**输出**:
- 无返回值；向 sb 追加单元格 XML（普通 `<w:r>` 或 `<m:oMath>`）

**covers**: [SC-17 不含分数的算式按普通数学文本渲染, SC-18 含分数的算式渲染为上下真分式, SC-19 分数前后的算式文本原样保留, SC-20 答案卷的普通算式文字显示为深红色, SC-21 答案卷真分式的分子与分母显示为深红色]

**引用**:
- contracts.md → DOCX 固定文本与版式常量（字号、答案着色 `B22222`）
- _index.md → INV-002（分数以 OMML 真分式排版）

### 逻辑

```
1. IF text 不含 "/":
   1.1 追加普通 run <w:r>：rFonts ascii=Times New Roman / eastAsia=SimSun，
       sz = fontSize；IF isAnswer: color = B22222
   1.2 文本经 XML 转义写入 <w:t>
2. ELSE（含分数）:
   2.1 追加 <m:oMath>
   2.2 用正则 FRACTION_PATTERN = ([数字/字母/√±²³…⁺⁻]+)/([数字/字母/²³…⁺⁻]+)
       依次匹配文本中的分数
   2.3 FOR EACH 匹配:
       2.3.1 IF 匹配前有普通文本: appendOmmlRun(前缀文本, fontSize)
       2.3.2 追加 <m:f>（type=bar）：<m:num> 分子 </m:num> + <m:den> 分母 </m:den>
             分子分母字号 = fontSize - 1，经 appendOmmlRun 输出
       2.3.3 记录匹配结束位置 lastIdx
   2.4 IF lastIdx 之后仍有文本: appendOmmlRun(剩余文本, fontSize)
   2.5 关闭 </m:oMath>
3. appendOmmlRun(sb, text, size, isAnswer):
   追加 <m:r>：rFonts Times New Roman / SimSun，sz = size；
   IF isAnswer: color = B22222；文本经转义写入 <m:t>
```

### 公式

- 分数识别正则：`([\d\w√±²³⁴⁵⁶⁷⁸⁹⁺⁻]+)/([\d\w²³⁴⁵⁶⁷⁸⁹⁺⁻]+)`
- 真分式分子/分母字号：`fontSize - 1`
- 答案颜色：`B22222`

### 边界

- 不含 `/` → 普通 run 路径（不进入 OMML）
- 含多个分数 → 每个分数各自生成一个 `<m:f>`，其间普通文本原样输出
- 分数位于文本首尾 → 无前缀/后缀文本时跳过对应 appendOmmlRun
- `text` 为 null → 在 `contains("/")` 处抛 NullPointerException（代码未判空）

### 示例

```
输入: text = "1/2＋1/4＝", fontSize = 19, isAnswer = false
步骤: 匹配 "1/2" → m:f(1,2)；中间文本 "＋" → m:r；匹配 "1/4" → m:f(1,4)；
      尾部 "＝" → m:r
输出: <m:oMath> 内两个 m:f 真分式与普通文本相间
```

## 信源清单

<!-- sources-manifest:begin -->
### adopt @ 2026-12-15

- code: `src/main/java/com/mathquestion/generator/DocxGenerator.java`（buildMultiPageDocumentXml L121-298、buildCellMathXml L303-346、appendOmmlRun L348-360、writeDocxZip L89-109）、`generator/Exporter.java`（export L31-35、exportPages L47-66）
- code tests: `src/test/java/com/mathquestion/generator/AllFeaturesVerificationTest.java`（testDocxSinglePageStrictConstraint）、`QuestionGeneratorTest.java`（testExporter / testMultiPageExporterMiddleSchool）

### feat-answer-explanation @ 2026-12-26

- specs：`sdlc/specs/features/paper-export/behaviors/docx-math-rendering.gherkin#SC-20`（着色范围，SC-20、SC-21）
- specs：`sdlc/specs/features/paper-export/behaviors/answer-explanation-export.gherkin#SC-37`（依据和步骤用黑色）
<!-- sources-manifest:end -->
