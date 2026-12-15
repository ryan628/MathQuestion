# 桌面出卷界面（desktop-ui） 算法与业务逻辑

> **依据留痕**：每个 ALG 的依据 = `covers` 行为契约追溯（"按 ALG-xxx 规则计算"的 Scenario），确保每条可追溯、不凭空。

## ALG-001: 预览题目与分数的数学渲染

**输入**:
- text: string — 待展示的算式（题面）或完整等式（答案）
- showAnswer: boolean — 是否答案模式（决定文字颜色）

**输出**:
- node: JavaFX Node — 普通文本 Label 或「文本段 + 上下分数块」组合的 HBox

**covers**: [BH-34 预览中不含分数的题目按普通文本显示, BH-35 预览中含分数的题目渲染为上下分数, BH-36 预览分数的分子分母与前后文本分段显示]

**引用**:
- contracts.md → 公共数据结构（界面状态字段 / 预览弹窗文案）
- _index.md → INV-004（预览中分数以分子在上分母在下的结构呈现）

### 逻辑

```
1. 颜色 = showAnswer ? "#C00000"（深红） : "#111111"（黑）
2. IF text 不含 "/":
   2.1 构造单行 Label：字体 Times New Roman / Microsoft YaHei / SimSun，
       字号 15px，文字颜色 = 颜色
   2.2 RETURN Label
3. 构造 HBox（间距 1，左对齐）
4. 用正则 FRACTION_PATTERN = ([\d\w√±²³…⁺⁻]+)/([\d\w²³…⁺⁻]+) 匹配 text 中分数
5. FOR EACH 匹配:
   5.1 IF 匹配前有普通文本: 追加普通文本 Label（15px，颜色）
   5.2 构造分数块 VBox（居中）：
       - 分子 Label（11px，颜色）
       - 分隔线 Region（背景色=颜色，高 1.2px，宽 = max(分子长度, 分母长度) × 8 + 4）
       - 分母 Label（11px，颜色）
   5.3 分数块加入 HBox，更新 lastIdx = 匹配结束位置
6. IF lastIdx < text.length(): 追加尾部普通文本 Label（15px，颜色）
7. RETURN HBox
```

### 公式

- 分数识别正则：`([\d\w√±²³⁴⁵⁶⁷⁸⁹⁺⁻]+)/([\d\w²³⁴⁵⁶⁷⁸⁹⁺⁻]+)`
- 分数块分隔线宽 = `max(分子字符数, 分母字符数) × 8 + 4` px
- 文字颜色：答案 `#C00000` / 题目 `#111111`

### 边界

- 文本不含 `/` → 走普通 Label（不构造 HBox）
- 分数位于文本首/尾 → 不生成对应前缀/后缀 Label
- 无匹配（文本含 `/` 但不匹配合法分数）→ HBox 仅含尾部普通文本 Label
- 多页预览切换 → 由调用方按页重建 GridPane（每行 4 列）

### 示例

```
输入: text = "1/2＋1/4＝", showAnswer = false
步骤: 匹配 "1/2" → VBox(分子 1 / 线 / 分母 2)；追加 "＋" Label；
      匹配 "1/4" → VBox；追加 "＝" Label
输出: HBox[分数块(1/2), Label("＋"), 分数块(1/4), Label("＝")]
```

## 信源清单

<!-- sources-manifest:begin -->
### adopt @ 2026-12-15

- code: `src/main/java/com/mathquestion/ui/MainView.java`（buildMathPreviewNode L662-717、buildPreviewGrid L645-660、FRACTION_PATTERN L643）
<!-- sources-manifest:end -->
