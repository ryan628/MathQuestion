---
storyline_test_version: v1
storyline_slug: desktop-paper-flow
source_storyline: sdlc/specs/features/desktop-ui/storylines/desktop-paper-flow.md
---

# Storyline 测试规格 · 桌面出卷流程

> 生成自：`sdlc/specs/features/desktop-ui/storylines/desktop-paper-flow.md`
> 规则：`${PLUGIN_DIR}/knowledge/test/storyline-coverage-rules.md`
> 本文件只看界面从头走到尾是否连得上；文档内容的核对在 `sdlc/specs/storylines/test/paper-generation-flow.md`。桌面单机应用没有 HTTP 和浏览器，不产接口和浏览器脚本文件。

## 知识来源

> **知识来源**
> - `[知识库无对应记录，依赖 storyline + behaviors]`

## 信源清单

<!-- sources-manifest:begin -->
### feat-answer-explanation @ 2026-12-29

- specs：`sdlc/specs/features/desktop-ui/storylines/desktop-paper-flow.md#步骤`（步骤 1 ~ 7、分支和业务规则）
- specs：`sdlc/specs/features/desktop-ui/behaviors/choose-answer-explanation.gherkin#SC-58`（SC-58 ~ SC-67）
<!-- sources-manifest:end -->

---

## Overview Table

| STC-ID | 维度 | covers | refs (BH) | Title | Priority |
|--------|------|--------|-----------|-------|----------|
| STC-MAIN-001 | MAIN | S1,S2,S3,S4,S5,S6,S7 | desktop-ui/select-grade-term#BH-01, desktop-ui/select-grade-term#BH-03, desktop-ui/select-question-type#BH-05, desktop-ui/select-question-type#BH-06, desktop-ui/input-count-pages-and-dir#BH-09, desktop-ui/input-count-pages-and-dir#BH-12, desktop-ui/input-count-pages-and-dir#BH-19, desktop-ui/input-count-pages-and-dir#BH-20, desktop-ui/choose-answer-explanation#SC-58, desktop-ui/choose-answer-explanation#SC-59, desktop-ui/generate-result-page#BH-21, desktop-ui/generate-result-page#BH-22, desktop-ui/generate-result-page#BH-23, desktop-ui/generate-result-page#BH-28, desktop-ui/preview-questions#BH-30, desktop-ui/preview-questions#BH-31, desktop-ui/preview-questions#BH-32, desktop-ui/preview-questions#BH-34, desktop-ui/preview-questions#BH-35, desktop-ui/generate-result-page#BH-25, desktop-ui/generate-result-page#BH-27, desktop-ui/generate-result-page#SC-48, desktop-ui/generate-result-page#SC-49 | 五年级勾选详解，从首页走到打开试卷 | P0 |
| STC-ALT-001 | ALT | A1 | desktop-ui/select-question-type#BH-07, desktop-ui/select-question-type#BH-08, desktop-ui/input-count-pages-and-dir#BH-18, desktop-ui/generate-result-page#BH-29, desktop-ui/choose-answer-explanation#SC-63 | 逐级返回再进入，勾选仍在 | P1 |
| STC-ALT-002 | ALT | A2 | desktop-ui/input-count-pages-and-dir#BH-14, desktop-ui/input-count-pages-and-dir#BH-15, desktop-ui/input-count-pages-and-dir#BH-16 | 输入非法时停在输入页，勾选不丢 | P1 |
| STC-ALT-003 | ALT | A3 | desktop-ui/generate-result-page#BH-24 | 勾选详解时导出失败有提示 | P1 |
| STC-ALT-004 | ALT | A4 | desktop-ui/generate-result-page#BH-26 | 系统不能自动打开时提示手动访问 | P1 |
| STC-RULE-001 | RULE | R1 | desktop-ui/input-count-pages-and-dir#BH-14, desktop-ui/input-count-pages-and-dir#BH-15 | 题量和页数的上限仍然有效 | P1 |
| STC-RULE-002 | RULE | R2 | desktop-ui/choose-answer-explanation#SC-59, desktop-ui/choose-answer-explanation#SC-61, desktop-ui/choose-answer-explanation#SC-67 | 勾选决定导出内容，预览不受影响 | P0 |
| STC-RULE-003 | RULE | R3 | desktop-ui/output-directory-preference#BH-42, desktop-ui/choose-answer-explanation#SC-64 | 重开软件后记住目录，不记住详解 | P1 |
| STC-RULE-004 | RULE | R4 | desktop-ui/preview-questions#BH-32, desktop-ui/preview-questions#BH-35 | 预览的分数上下排，答案为深红色 | P1 |

---

## MAIN — 主流程端到端

### STC-MAIN-001

- **Title**：五年级勾选详解，从首页走到打开试卷
- **covers**：S1, S2, S3, S4, S5, S6, S7
- **refs (BH)**：desktop-ui/select-grade-term#BH-01, desktop-ui/select-grade-term#BH-03, desktop-ui/select-question-type#BH-05, desktop-ui/select-question-type#BH-06, desktop-ui/input-count-pages-and-dir#BH-09, desktop-ui/input-count-pages-and-dir#BH-12, desktop-ui/input-count-pages-and-dir#BH-19, desktop-ui/input-count-pages-and-dir#BH-20, desktop-ui/choose-answer-explanation#SC-58, desktop-ui/choose-answer-explanation#SC-59, desktop-ui/generate-result-page#BH-21, desktop-ui/generate-result-page#BH-22, desktop-ui/generate-result-page#BH-23, desktop-ui/generate-result-page#BH-28, desktop-ui/preview-questions#BH-30, desktop-ui/preview-questions#BH-31, desktop-ui/preview-questions#BH-32, desktop-ui/preview-questions#BH-34, desktop-ui/preview-questions#BH-35, desktop-ui/generate-result-page#BH-25, desktop-ui/generate-result-page#BH-27, desktop-ui/generate-result-page#SC-48, desktop-ui/generate-result-page#SC-49
- **Preconditions**：应用刚启动，没有勾选过「详解」，保存目录是空目录。
- **流程与逐步断言**：
  1. **[S1] 选择学期**：操作 点「五年级」的「下 册」 → 断言 进入五年级第二学期的题型选择页。
  2. **[S2] 选择题型**：操作 点「异分母分数加法口算」 → 断言 进入参数输入页，年级和题型与所选一致。
  3. **[S3] 设置参数**：操作 填 20 题、2 页，勾「同时导出答案」和「详解」 → 断言 汇总显示 40 道题；「详解」在勾答案之前是灰色，之后能勾上。
  4. **[S4] 生成并导出**：操作 点「确 定」 → 断言 没有弹窗报错，进入结果页。**hand-off（user→system）**：保存目录里有一份试卷和一份答案，说明勾选和题量都已生效。
  5. **[S5] 查看结果**：操作 看摘要，再点「再出一组题」 → 断言 摘要显示五年级第二学期、所选题型、每页 20 题 × 共 2 页；重新生成后仍在结果页。**hand-off（system→user）**：显示的文件名与保存目录里的一致。
  6. **[S6] 预览**：操作 打开预览，切换两个页签和页码 → 断言 分数上下排，答案深红色；没有题号和「依据：」。
  7. **[S7] 打开文档**：操作 分别点「在 Word 中打开试卷」和「打开文件所在文件夹」 → 断言 打开的是结果页显示的试卷和目录。**hand-off（user→system）**：打开的是「再出一组题」之后的新试卷，与预览第 1 题相同。
- **端到端最终态断言**：目录里只有一份试卷和一份答案，应用仍可继续操作。

---

## ALT — 异常 / 备选分支

### STC-ALT-001

- **Title**：逐级返回再进入，勾选仍在
- **covers**：A1
- **refs (BH)**：desktop-ui/select-question-type#BH-07, desktop-ui/select-question-type#BH-08, desktop-ui/input-count-pages-and-dir#BH-18, desktop-ui/generate-result-page#BH-29, desktop-ui/choose-answer-explanation#SC-63
- **触发条件**：在五年级输入页勾选答案和详解后，返回题型页，再返回首页；然后进入七年级任一题型；生成后点「返回主菜单」。
- **断言**：每次返回到上一级页面；进入七年级输入页时两个勾选都在；「返回主菜单」回到首页。

### STC-ALT-002

- **Title**：输入非法时停在输入页，勾选不丢
- **covers**：A2
- **refs (BH)**：desktop-ui/input-count-pages-and-dir#BH-14, desktop-ui/input-count-pages-and-dir#BH-15, desktop-ui/input-count-pages-and-dir#BH-16
- **触发条件**：已勾选答案和详解，分别填 201 题、51 页、`abc`，点「确 定」。
- **断言**：每次都有提示，关闭后仍在输入页，两个勾选不变，没有生成文件；改回合法数字后能带详解导出。

### STC-ALT-003

- **Title**：勾选详解时导出失败有提示
- **covers**：A3
- **refs (BH)**：desktop-ui/generate-result-page#BH-24
- **触发条件**：已勾选答案和详解，保存目录指向无法创建的位置，点「确 定」。
- **断言**：弹窗显示「导出文件失败: {原因}」，仍在输入页，勾选不变，应用没有退出。

### STC-ALT-004

- **Title**：系统不能自动打开时提示手动访问
- **covers**：A4
- **refs (BH)**：desktop-ui/generate-result-page#BH-26
- **触发条件**：在不支持自动打开文件的环境里，从结果页点「在 Word 中打开试卷」。
- **断言**：提示里写出文件路径，关闭后仍在结果页。本机支持自动打开，这条需要换环境才能执行。

---

## RULE — 跨 Feature 业务约束 / 状态门禁

### STC-RULE-001

- **Title**：题量和页数的上限仍然有效
- **covers**：R1
- **refs (BH)**：desktop-ui/input-count-pages-and-dir#BH-14, desktop-ui/input-count-pages-and-dir#BH-15
- **约束**：题量 1 ~ 200，页数 1 ~ 50。
- **断言**：勾选详解时，200 题、1 页可以生成；201 题或 51 页被拦下。

### STC-RULE-002

- **Title**：勾选决定导出内容，预览不受影响
- **covers**：R2
- **refs (BH)**：desktop-ui/choose-answer-explanation#SC-59, desktop-ui/choose-answer-explanation#SC-61, desktop-ui/choose-answer-explanation#SC-67
- **约束**：默认只导出试卷；勾答案才有答案文档；再勾详解才带详解；预览始终可看答案，不显示题号和详解。
- **断言**：依次按「都不勾」「只勾答案」「两个都勾」「取消答案」生成：前两次文档没有题号，第三次有题号和详解，第四次只有没有题号的试卷；四次预览都能看答案，都没有题号和详解。

### STC-RULE-003

- **Title**：重开软件后记住目录，不记住详解
- **covers**：R3
- **refs (BH)**：desktop-ui/output-directory-preference#BH-42, desktop-ui/choose-answer-explanation#SC-64
- **约束**：保存目录跨会话保留；「详解」只在软件运行期间记住。
- **断言**：更改目录并勾选详解后关闭软件，重新打开进入五到九年级输入页：目录是上次选的，「详解」未勾选。

### STC-RULE-004

- **Title**：预览的分数上下排，答案为深红色
- **covers**：R4
- **refs (BH)**：desktop-ui/preview-questions#BH-32, desktop-ui/preview-questions#BH-35
- **约束**：分数分子在上、分母在下；答案文字为深红色 `#C00000`。
- **断言**：异分母分数加法约分后的答案（如 `1/2`）在「参考答案」页签里上下排、深红色。

---

## 完备性自检

- [x] 7 个步骤在 MAIN 都有断言
- [x] 4 条分支都有 ALT（A1 ~ A4）
- [x] 4 条业务规则都有 RULE（R1 ~ R4）
- [x] 三处角色交接（S4、S5、S7）都有衔接断言
- [x] refs (BH) 都能找到对应场景（以脚本核对结果为准）
