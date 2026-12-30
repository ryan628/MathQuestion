---
storyline_test_version: v1
storyline_slug: paper-generation-flow
source_storyline: sdlc/specs/storylines/paper-generation-flow.md
---

# Storyline 测试规格 · 中小学口算试卷出卷与导出主线

> 生成自：`sdlc/specs/storylines/paper-generation-flow.md`
> 规则 SSoT：`${PLUGIN_DIR}/knowledge/test/storyline-coverage-rules.md`（生成时由 Skill 读取，不生成消费仓相对链接）。三维闭集 / 编号 / 铁律 / 边界只看该规则。
> STC 不带 form。本项目是 JavaFX 桌面单机应用，无 HTTP，单个界面场景由 TestFX 承担（决策 ADR-04）：跨页主线的 STC 仍由 Verify 阶段在真机上按步骤走查（TestFX 只覆盖单个界面场景，不覆盖整条主线），不产 api / ui 的 test-procedure 文件。
> 走查入口：项目根目录先 `mvn clean package -DskipTests`，再 `java -jar target/math-question-1.0.0.jar`；走查前把保存目录换成一个空目录，方便核对文件名。

## 知识来源

> **知识来源**
> - `[知识库无对应记录，依赖 storyline + behaviors]`：本项目无独立领域知识库，断言取自 storyline 本身与下列规格。
> - `sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin#SC-50 ~ SC-57` → 年级综合入口、标签、关闭开关、返回 / ESC、预览弹窗标题的可观察结果
> - `sdlc/specs/features/paper-export/behaviors/answer-export.gherkin#SC-23 ~ SC-28` → 导出文件名、主副标题、答案文件的有无
> - `sdlc/specs/features/question-generation/behaviors/grade-mixed-quiz.gherkin#SC-63、SC-64` → 综合出题对照、关闭后恢复单学期单题型出题
> - 交付 fix-grade-mixed-mode 的 `decisions.md#ADR-03、ADR-04` → 关闭 / 返回只回首页不恢复旧选择；界面单点行为由 TestFX 承担，主线靠实机走查
> - 交付 fix-grade-mixed-mode 的 `tasks.md` → 综合模式相关改动点与验证方式
> - 三个分片的 `test/` 目录 → 单点行为已覆盖的内容，本文件只测串起来才暴露的部分

## 信源清单

<!-- sources-manifest:begin -->
### fix-grade-mixed-mode @ 2026-12-18

- specs：`sdlc/specs/storylines/paper-generation-flow.md`（步骤 1~7、Alternative / Exception Flow、Business Rules）
- specs：`sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin#SC-50 ~ SC-57`
- specs：`sdlc/specs/features/paper-export/behaviors/answer-export.gherkin#SC-23 ~ SC-28`
- specs：`sdlc/specs/features/question-generation/behaviors/grade-mixed-quiz.gherkin#SC-63`、`#SC-64`
- specs（仅核对 refs 能解析到真实 Scenario）：`sdlc/specs/features/desktop-ui/behaviors/{select-grade-term,select-question-type,input-count-pages-and-dir,output-directory-preference,generate-result-page,preview-questions}.gherkin`、`sdlc/specs/features/paper-export/behaviors/{export-paper-docx,docx-layout-and-pagination,docx-math-rendering}.gherkin`、`sdlc/specs/features/question-generation/behaviors/{grade-term-catalog,generate-question-by-type,question-type-random-variants}.gherkin`
- 同交付文档（交付 fix-grade-mixed-mode）：`decisions.md`、`tasks.md`
- 分片测试产物（只读，用于对照边界与 TC 编号）：`sdlc/specs/features/desktop-ui/test/grade-mixed-mode/{test-cases,manual-cases}.md`、`sdlc/specs/features/paper-export/test/answer-export/test-cases.md`、`sdlc/specs/features/question-generation/test/grade-mixed-quiz/test-cases.md`
- 规则与模板：`plugins/sdlc/knowledge/test/storyline-coverage-rules.md`、`plugins/sdlc/templates/specs/storylines/test/storyline-cases.md`

### feat-answer-explanation @ 2026-12-29

- specs：`sdlc/specs/storylines/paper-generation-flow.md#步骤`（步骤 3 ~ 6、不带详解的情况、导出产物）
- specs：`sdlc/specs/features/desktop-ui/behaviors/choose-answer-explanation.gherkin#SC-58`（SC-58 ~ SC-67）、`sdlc/specs/features/paper-export/behaviors/answer-explanation-export.gherkin#SC-29`（SC-29 ~ SC-33）
- specs：`sdlc/specs/features/question-generation/behaviors/simplest-form-answers.gherkin#SC-81`、`sdlc/specs/features/question-generation/behaviors/explain-answers-grade5-6.gherkin#SC-65`、`sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin#SC-79`
<!-- sources-manifest:end -->

---

## Overview Table

| STC-ID | 维度 | covers | refs (BH) | Title | Priority |
|--------|------|--------|-----------|-------|----------|
| STC-MAIN-001 | MAIN | S1,S2,S3,S4,S5,S6,S7,S5→S6,S6→S7 | question-generation/grade-term-catalog#BH-01, desktop-ui/select-grade-term#BH-01, desktop-ui/select-grade-term#BH-03, question-generation/grade-term-catalog#BH-04, desktop-ui/select-question-type#BH-05, desktop-ui/select-question-type#BH-06, desktop-ui/input-count-pages-and-dir#BH-09, desktop-ui/input-count-pages-and-dir#BH-12, desktop-ui/output-directory-preference#BH-42, question-generation/generate-question-by-type#BH-08, question-generation/generate-question-by-type#BH-10, question-generation/question-type-random-variants#BH-17, paper-export/export-paper-docx#BH-01, paper-export/docx-layout-and-pagination#BH-07, paper-export/docx-layout-and-pagination#BH-12, paper-export/docx-math-rendering#SC-18, desktop-ui/generate-result-page#BH-22, desktop-ui/preview-questions#BH-30, desktop-ui/preview-questions#BH-32, desktop-ui/preview-questions#BH-35, desktop-ui/generate-result-page#BH-25, desktop-ui/grade-mixed-mode#SC-55 | 单学期：选学期→选题型→设参数→生成→导出→预览→打开 Word 全程走通 | P0 |
| STC-MAIN-002 | MAIN | S1,S2,S3,S4,S5,S6,S7,S5→S6,S6→S7 | question-generation/grade-term-catalog#BH-01, desktop-ui/select-grade-term#BH-03, desktop-ui/select-question-type#BH-06, desktop-ui/choose-answer-explanation#SC-58, desktop-ui/choose-answer-explanation#SC-59, question-generation/simplest-form-answers#SC-81, question-generation/explain-answers-grade5-6#SC-65, question-generation/explain-answers-grade7-9#SC-71, paper-export/answer-explanation-export#SC-29, paper-export/answer-explanation-export#SC-30, paper-export/docx-math-rendering#SC-18, desktop-ui/generate-result-page#BH-22, desktop-ui/preview-questions#BH-30, desktop-ui/choose-answer-explanation#SC-67, desktop-ui/generate-result-page#BH-25 | 带详解：六年级和九年级各出一份，试卷、答案表、详解、预览对得上 | P0 |
| STC-ALT-001 | ALT | A1 | desktop-ui/input-count-pages-and-dir#BH-14 | 题量超过 200 弹窗并停留在输入页 | P0 |
| STC-ALT-002 | ALT | A1 | desktop-ui/input-count-pages-and-dir#BH-15 | 页数超过 50 弹窗并停留在输入页 | P0 |
| STC-ALT-003 | ALT | A1 | desktop-ui/input-count-pages-and-dir#BH-16 | 题量或页数输入非数字弹窗并停留在输入页 | P0 |
| STC-ALT-004 | ALT | A2 | paper-export/export-paper-docx#BH-04, desktop-ui/generate-result-page#BH-24 | 导出目录无法创建时弹窗提示导出失败 | P0 |
| STC-ALT-005 | ALT | A3 | desktop-ui/generate-result-page#BH-28 | 结果页「再出一组题」重新生成 | P1 |
| STC-ALT-006 | ALT | A3 | desktop-ui/generate-result-page#BH-29 | 结果页「返回主菜单」回首页 | P1 |
| STC-ALT-007 | ALT | A3 | desktop-ui/select-question-type#BH-07, desktop-ui/select-question-type#BH-08, desktop-ui/input-count-pages-and-dir#BH-18 | 单学期各页返回 / ESC 逐级回上一级 | P1 |
| STC-ALT-008 | ALT | A5,S1,S3,S4,S5,S6,S7 | desktop-ui/grade-mixed-mode#SC-50, desktop-ui/grade-mixed-mode#SC-51, desktop-ui/grade-mixed-mode#SC-52, paper-export/answer-export#SC-25, paper-export/answer-export#SC-26, paper-export/answer-export#SC-27, question-generation/grade-mixed-quiz#SC-63, desktop-ui/grade-mixed-mode#SC-57 | 年级综合变体：跳过题型选择，标签、文件名、标题、预览全程按综合呈现 | P0 |
| STC-ALT-009 | ALT | A5 | desktop-ui/grade-mixed-mode#SC-53, desktop-ui/grade-mixed-mode#SC-54, question-generation/grade-mixed-quiz#SC-64 | 点「关闭年级综合」回首页，之后重选按单学期单题型出题 | P0 |
| STC-ALT-010 | ALT | A5 | desktop-ui/grade-mixed-mode#SC-56 | 综合输入页点「返 回」或按 ESC 回首页并关闭综合 | P0 |
| STC-ALT-011 | ALT | A5 | desktop-ui/grade-mixed-mode#SC-55, paper-export/answer-export#SC-28 | 单学期模式标签、文件名、标题保持原样（综合改动不外溢） | P0 |
| STC-ALT-012 | ALT | A4 | desktop-ui/choose-answer-explanation#SC-60, desktop-ui/choose-answer-explanation#SC-62, desktop-ui/choose-answer-explanation#SC-65, paper-export/answer-explanation-export#SC-33 | 没勾答案或一到四年级时不带详解，文档没有题号 | P0 |
| STC-RULE-001 | RULE | R1 | paper-export/docx-math-rendering#SC-18, desktop-ui/preview-questions#BH-35 | 题面答案无「^」且含分数的算式在试卷与预览中都是上下真分式 | P0 |
| STC-RULE-002 | RULE | R1 | paper-export/docx-layout-and-pagination#BH-07, paper-export/answer-export#SC-26, paper-export/answer-export#SC-27, paper-export/answer-export#SC-28 | 试卷主副标题按模式取值：单学期取学期标题与题型名，综合取「X年级综合口算题」与「全册综合」 | P0 |
| STC-RULE-003 | RULE | R1 | question-generation/generate-question-by-type#BH-10 | 一、二年级题目答案为非负整数 | P1 |
| STC-RULE-004 | RULE | R2 | paper-export/answer-export#SC-23, paper-export/answer-export#SC-24, paper-export/answer-export#SC-27, desktop-ui/preview-questions#BH-30 | 答案文件仅在勾选「同时导出答案」时生成，预览里的参考答案不受影响 | P0 |
| STC-RULE-005 | RULE | R2 | paper-export/answer-explanation-export#SC-29, desktop-ui/choose-answer-explanation#SC-67 | 详解只写进答案文档，不另生成文件，预览不显示题号和详解 | P0 |

> 维度列闭集：MAIN / ALT / RULE（见 SSoT §1；hand-off 折进 MAIN，不单独成维）
> Priority 闭集：P0 / P1

---

## MAIN — 主流程端到端

### STC-MAIN-001

- **Title**：单学期：选学期→选题型→设参数→生成→导出→预览→打开 Word 全程走通
- **covers**：S1, S2, S3, S4, S5, S6, S7（含 hand-off 衔接 S5→S6、S6→S7）
- **refs (BH)**：question-generation/grade-term-catalog#BH-01, desktop-ui/select-grade-term#BH-01, desktop-ui/select-grade-term#BH-03, question-generation/grade-term-catalog#BH-04, desktop-ui/select-question-type#BH-05, desktop-ui/select-question-type#BH-06, desktop-ui/input-count-pages-and-dir#BH-09, desktop-ui/input-count-pages-and-dir#BH-12, desktop-ui/output-directory-preference#BH-42, question-generation/generate-question-by-type#BH-08, question-generation/generate-question-by-type#BH-10, question-generation/question-type-random-variants#BH-17, paper-export/export-paper-docx#BH-01, paper-export/docx-layout-and-pagination#BH-07, paper-export/docx-layout-and-pagination#BH-12, paper-export/docx-math-rendering#SC-18, desktop-ui/generate-result-page#BH-22, desktop-ui/preview-questions#BH-30, desktop-ui/preview-questions#BH-32, desktop-ui/preview-questions#BH-35, desktop-ui/generate-result-page#BH-25, desktop-ui/grade-mixed-mode#SC-55
- **Preconditions**：应用刚启动，位于首页，之前没有使用过「年级综合」；保存目录指向一个空目录；走查用「三年级上册」+ 题型「整十整百数乘一位数」，每页题量 20、页数 2、勾选「同时导出答案」（页数取 2 是为了核对多页页码与预览切页）。
- **流程与逐步断言**（每个 step 一个断言检查点，铁律 §4）：
  1. **[S1] 选择年级学期**：操作 在首页点击「三年级」卡片的「上 册」 → 断言 首页有 9 张年级卡片且卡片显示该年级题型总数；点击后进入题型选择页，页面对应「三年级第一学期」，不是别的学期。
  2. **[S2] 选择题型**：操作 在题型选择页点击「整十整百数乘一位数」 → 断言 题型页按三列列出的都是三年级上册的题型（没有其他学期的题型混入）；点击后进入参数输入页（S1→S2 衔接：S1 选定的学期被题型页正确消费）。
  3. **[S3] 设置题量、页数与保存目录**：操作 查看输入页，把题量改为 20、页数改为 2，勾选「同时导出答案」 → 断言 输入页左侧年级标签为「三年级第一学期」、题型标签为「整十整百数乘一位数」；汇总提示动态显示总题数 40；修改保存目录后，重启应用再进入输入页，目录仍为刚才所选（跨会话偏好保留）。
  4. **[S4] 按题型随机生成题目**：操作 点击「确 定」 → 断言 生成无报错、无中途弹窗，进入结果页；结果页总题数为 40（每页 20 × 2 页），说明按页循环生成的题数与输入一致；预览里的题目都属于「整十整百数乘一位数」这一类（S3→S4 衔接：S3 的题量页数被正确消费）。
  5. **[S5] 排版并导出试卷文档**：操作 到保存目录查看并用 Word 打开 `三年级上册_口算题.docx` → 断言 目录里同时有 `三年级上册_口算题.docx` 与 `三年级上册_答案.docx`；试卷主标题为「三年级第一学期口算题」，副标题带题型名并在多页时追加「（第 X 页 / 共 2 页）」；有学生信息栏，A4 四列无边框表格；答案文档无学生信息栏、文字为深红色。
  6. **[S6] 展示结果与预览题目答案**：操作 在结果页查看摘要，点击「实时预览题目」，切换「试卷题目」「参考答案」两个页签与页码 → 断言 结果页显示选择摘要、出题规格、总题数与导出文件路径；预览弹窗有两个页签，多页可切换，切换页码后题目与答案内容跟着刷新；单学期模式下弹窗标题显示「题目与答案实时预览 - 整十整百数乘一位数」（带题型名，desktop-ui/grade-mixed-mode#SC-55）。**hand-off S5→S6（system→user）**：结果页显示的导出路径与 S5 实际落盘的文件一致（点开即得到 `三年级上册_口算题.docx`）；预览里的题目与 Word 里同页的题目一一对应、答案对得上。
  7. **[S7] 打开试卷文档**：操作 点击「在 Word 中打开试卷」，再回结果页点「打开文件所在文件夹」 → 断言 默认程序打开的就是 `三年级上册_口算题.docx`（不是答案文件，也不是别的目录里的旧文件），文件夹窗口定位到保存目录。**hand-off S6→S7（user→system）**：用户在结果页点按钮后，系统打开的是结果页上显示的那个路径。
- **端到端最终态断言**：整条走完后保存目录里恰有 `三年级上册_口算题.docx` 与 `三年级上册_答案.docx` 两个文件；回到结果页仍显示「三年级第一学期」+「整十整百数乘一位数」；全程没有出现任何「综合」字样。
- **分片参照（只作对照，不复述）**：desktop-ui 手工用例 MTC-UI-006；paper-export 的 TC-UI-FUNCTIONAL-001、006。

### STC-MAIN-002

- **Title**：带详解：六年级和九年级各出一份，试卷、答案表、详解、预览对得上
- **covers**：S1, S2, S3, S4, S5, S6, S7（含 hand-off 衔接 S5→S6、S6→S7）
- **refs (BH)**：question-generation/grade-term-catalog#BH-01, desktop-ui/select-grade-term#BH-03, desktop-ui/select-question-type#BH-06, desktop-ui/choose-answer-explanation#SC-58, desktop-ui/choose-answer-explanation#SC-59, question-generation/simplest-form-answers#SC-81, question-generation/explain-answers-grade5-6#SC-65, question-generation/explain-answers-grade7-9#SC-71, paper-export/answer-explanation-export#SC-29, paper-export/answer-explanation-export#SC-30, paper-export/docx-math-rendering#SC-18, desktop-ui/generate-result-page#BH-22, desktop-ui/preview-questions#BH-30, desktop-ui/choose-answer-explanation#SC-67, desktop-ui/generate-result-page#BH-25
- **Preconditions**：应用刚启动，还没有勾选过「详解」；保存目录是空目录。第一轮用「六年级上册」+「化简比与求比值口算」，第二轮用「九年级上册」+「特殊角三角函数口算」；都是每页 20 题、2 页。
- **流程与逐步断言**：
  1. **[S1] 选择年级学期**：操作 在首页点「六年级」的「上 册」 → 断言 进入六年级第一学期的题型选择页。
  2. **[S2] 选择题型**：操作 点「化简比与求比值口算」 → 断言 进入参数输入页，年级和题型与所选一致。
  3. **[S3] 设置参数**：操作 改为 20 题、2 页，先看「详解」，再勾「同时导出答案」和「详解」 → 断言 「详解」先是灰色未勾选，勾了答案后才能勾选；没有「五年级起支持」。
  4. **[S4] 生成题目**：操作 点「确 定」 → 断言 没有报错，结果页显示共 40 道题。
  5. **[S5] 导出文档**：操作 打开保存目录里的两个文件 → 断言 只有一个试卷文件和一个答案文件，文件名与不勾详解时相同；试卷和答案表每页都从 `1.` 编到 `20.`；答案表后另起一页写详解，分「第 1 页，第 1 ~ 20 题」「第 2 页，第 1 ~ 20 题」两组，共 40 道；第 2 页第 5 题在试卷、答案表、详解三处是同一道题；答案是最简整数比，与详解最后一步相同。
  6. **[S6] 查看结果与预览**：操作 点「实时预览题目」，看两个页签并切到第 2 页 → 断言 没有题号和详解；第 2 页第 5 个算式就是文档里第 2 页第 5 题，答案写法相同。**hand-off S5→S6（system→user）**：结果页显示的路径与实际文件一致。
  7. **[S7] 打开试卷**：操作 点「在 Word 中打开试卷」 → 断言 打开的是本次带题号的试卷。**hand-off S6→S7（user→system）**：打开的就是结果页显示的那个文件。
- **第二轮**：返回主菜单，按同样步骤选「九年级上册」+「特殊角三角函数口算」，断言进入输入页时「同时导出答案」和「详解」仍勾着；详解里写明函数值的来历，分数上下排。
- **端到端最终态断言**：保存目录里恰有 `六年级上册`、`九年级上册` 各一份试卷和一份答案，没有单独的详解文件。

---

## ALT — 异常 / 备选分支

### STC-ALT-001

- **Title**：题量超过 200 弹窗并停留在输入页
- **covers**：A1
- **refs (BH)**：desktop-ui/input-count-pages-and-dir#BH-14
- **触发条件**：在 S3 输入页，题量填 201，点「确 定」。
- **断言**：弹窗提示题量超范围；关闭弹窗后仍在输入页，年级标签与题型标签不变，保存目录里没有新增 docx（未进入 S4 生成、没有 S5 导出）；把题量改回 200 以内后再点「确 定」可以正常走完 S4~S6（恢复路径可用）。

### STC-ALT-002

- **Title**：页数超过 50 弹窗并停留在输入页
- **covers**：A1
- **refs (BH)**：desktop-ui/input-count-pages-and-dir#BH-15
- **触发条件**：在 S3 输入页，页数填 51，点「确 定」。
- **断言**：弹窗提示页数超范围；关闭后仍在输入页，不生成、不导出，保存目录无新文件；改回 50 以内后可正常生成。

### STC-ALT-003

- **Title**：题量或页数输入非数字弹窗并停留在输入页
- **covers**：A1
- **refs (BH)**：desktop-ui/input-count-pages-and-dir#BH-16
- **触发条件**：在 S3 输入页，题量填「abc」（再换成页数填「abc」各试一次），点「确 定」。
- **断言**：每次都弹出「请输入合法的数字！」一类的提示；关闭后仍在输入页，不生成、不导出；改成合法数字后可正常生成。

### STC-ALT-004

- **Title**：导出目录无法创建时弹窗提示导出失败
- **covers**：A2
- **refs (BH)**：paper-export/export-paper-docx#BH-04, desktop-ui/generate-result-page#BH-24
- **触发条件**：在 S5 导出阶段，保存目录指向无法创建的位置（例如父级是一个普通文件的路径）。
- **断言**：弹窗显示「导出文件失败: {原因}」，原因里能看出目录无法创建；不会闪退，应用还能继续操作（可返回上一级改目录）；该位置没有残留的半成品 docx。（目录不存在但可创建的情况，S5 自动创建，不属于本分支。）

### STC-ALT-005

- **Title**：结果页「再出一组题」重新生成
- **covers**：A3
- **refs (BH)**：desktop-ui/generate-result-page#BH-28
- **触发条件**：在 S6 结果页点击「再出一组题」。
- **断言**：仍停留结果页且数据已刷新（预览里的题目与上一组不同）；年级标签、题型标签、题量页数规格保持不变；导出路径仍在同一目录，同名文件被新内容覆盖或按规格处理（同目录重复导出的语义见待确认项）。

### STC-ALT-006

- **Title**：结果页「返回主菜单」回首页
- **covers**：A3
- **refs (BH)**：desktop-ui/generate-result-page#BH-29
- **触发条件**：在 S6 结果页点击「返回主菜单」。
- **断言**：回到首页（年级卡片页）；再选另一学期与题型进入输入页，标签是新选的学期与题型，没有上一次的残留。

### STC-ALT-007

- **Title**：单学期各页返回 / ESC 逐级回上一级
- **covers**：A3
- **refs (BH)**：desktop-ui/select-question-type#BH-07, desktop-ui/select-question-type#BH-08, desktop-ui/input-count-pages-and-dir#BH-18
- **触发条件**：单学期模式下，在 S2 题型页点「返回」或按 ESC，以及在 S3 输入页按 ESC。
- **断言**：题型页的返回 / ESC 回到首页；单学期输入页的返回 / ESC 回到题型选择页（仍是该学期题型列表，而不是首页）；全程输入页上没有「关闭年级综合」按钮。

### STC-ALT-008

- **Title**：年级综合变体：跳过题型选择，标签、文件名、标题、预览全程按综合呈现
- **covers**：A5（并对照 S1, S3, S4, S5, S6, S7；本变体无 S2）
- **refs (BH)**：desktop-ui/grade-mixed-mode#SC-50, desktop-ui/grade-mixed-mode#SC-51, desktop-ui/grade-mixed-mode#SC-52, paper-export/answer-export#SC-25, paper-export/answer-export#SC-26, paper-export/answer-export#SC-27, question-generation/grade-mixed-quiz#SC-63
- **触发条件**：在 S1 首页，点击「七年级」卡片的「年级综合」按钮。保存目录为空目录；题量 20、页数 2、勾选「同时导出答案」。
- **断言**（按 step 对照）：
  - [S1] 点击后直接进入参数输入页，中间没有题型选择页。
  - [S3] 输入页年级标签严格为「七年级综合」（不是「七年级第一学期」「7年级综合」）；没有题型标签、页面上没有任何具体题型名；年级标签正下方有「关闭年级综合」按钮。
  - [S4] 点「确 定」后生成 40 题，题目来自七年级上下册两个学期的题型池（预览中能看到不止一种题型）。
  - [S5] 保存目录里是 `七年级综合_口算题.docx` 与 `七年级综合_答案.docx`，文件名不含「上册」「下册」；试卷主标题「七年级综合口算题」、副标题「全册综合（第 1 页 / 共 2 页）」「全册综合（第 2 页 / 共 2 页）」；答案文档主标题「七年级综合口算题答案」，副标题同样为「全册综合」加页码；文档里没有「七年级第一学期」，也没有出现某一个具体题型名。
  - [S6] 结果页年级标签「七年级综合」，无题型名，其余摘要正常（每页 20 题 × 共 2 页、共计 40 道）；点「实时预览题目」，弹窗标题为「题目与答案实时预览 - 七年级综合」，标题里不出现七年级上册第一个题型名或任何其他题型名（desktop-ui/grade-mixed-mode#SC-57）；预览两个页签可用。**衔接**：结果页显示的导出路径文件名是 `七年级综合_口算题.docx`，与 S5 落盘一致。
  - [S7] 「在 Word 中打开试卷」打开的是 `七年级综合_口算题.docx`。
  - 首尾年级各抽一次（一年级、九年级）：标签分别为「一年级综合」「九年级综合」，没有阿拉伯数字写法；各自结果页的预览弹窗标题分别为「题目与答案实时预览 - 一年级综合」「题目与答案实时预览 - 九年级综合」。
  - [S3 回填] 结果页点「返回主菜单」后，再次点「七年级」的「年级综合」进入输入页：题量、页数仍是上次填的 20、2（保留上次填的值，不重置为默认的 100、1）。
- **分片参照**：desktop-ui 的 MTC-UI-001、002、003、009；paper-export 的 TC-UI-FUNCTIONAL-003、004、005。

### STC-ALT-009

- **Title**：点「关闭年级综合」回首页，之后重选按单学期单题型出题
- **covers**：A5
- **refs (BH)**：desktop-ui/grade-mixed-mode#SC-53, desktop-ui/grade-mixed-mode#SC-54, question-generation/grade-mixed-quiz#SC-64
- **触发条件**：已在「七年级」综合模式输入页（S3），点击「关闭年级综合」按钮。
- **断言**：
  - 点击后回到首页（年级卡片页），不是题型选择页；综合模式已退出。
  - 再选「三年级」「上 册」+「整十整百数乘一位数」进入输入页：年级标签「三年级第一学期」、题型标签「整十整百数乘一位数」，没有「七年级综合」字样，没有上一次综合模式残留的年级或题型，也没有「关闭年级综合」按钮。
  - 点「确 定」生成：结果页标签同上；保存路径文件名 `三年级上册_口算题.docx`，目录里没有新的「七年级综合」开头文件；预览里的题目都是「整十整百数乘一位数」一类，不混入其他学期或其他题型（流程上下文：综合标志被清掉后，出题与导出都回到单学期口径）。

### STC-ALT-010

- **Title**：综合输入页点「返 回」或按 ESC 回首页并关闭综合
- **covers**：A5
- **refs (BH)**：desktop-ui/grade-mixed-mode#SC-56
- **触发条件**：已在「七年级」综合模式输入页（S3），分别执行 ① 点底部「返 回」；② 先点页面空白处取消输入框焦点，再按 ESC。
- **断言**：两种方式都回到首页（不是题型页，这是对单学期「返回上一级」的例外）；综合模式已关闭：之后选「三年级」「上 册」+「整十整百数乘一位数」进入输入页，标签是「三年级第一学期」+ 题型名，没有「关闭年级综合」按钮；导出同样按单学期命名。另：在综合输入页先把题量改为 30、页数改为 3，再点「返 回」回首页，重新点「七年级」「年级综合」进入输入页，题量、页数仍为 30、3（保留上次填的值）。

### STC-ALT-011

- **Title**：单学期模式标签、文件名、标题保持原样（综合改动不外溢）
- **covers**：A5
- **refs (BH)**：desktop-ui/grade-mixed-mode#SC-55, paper-export/answer-export#SC-28
- **触发条件**：在做过一轮年级综合并关闭之后，再走一遍单学期「三年级上册」+「整十整百数乘一位数」并生成。
- **断言**：输入页与结果页标签仍为「三年级第一学期」与「整十整百数乘一位数」；保存路径文件名 `三年级上册_口算题.docx`；Word 中主标题「三年级第一学期口算题」、副标题「整十整百数乘一位数」；文档与界面都没有「全册综合」「三年级综合」；结果页预览弹窗标题为「题目与答案实时预览 - 整十整百数乘一位数」，不是「…- 三年级综合」之类的综合写法（desktop-ui/grade-mixed-mode#SC-55）。

### STC-ALT-012

- **Title**：没勾答案或一到四年级时不带详解，文档没有题号
- **covers**：A4
- **refs (BH)**：desktop-ui/choose-answer-explanation#SC-60, desktop-ui/choose-answer-explanation#SC-62, desktop-ui/choose-answer-explanation#SC-65, paper-export/answer-explanation-export#SC-33
- **触发条件**：① 在五到九年级输入页（S3）不勾「同时导出答案」，点「详解」；② 在五到九年级勾了答案和详解之后，改选三年级题型并生成。
- **断言**：① 「详解」保持灰色、未勾选，点「确 定」只生成没有题号的试卷；② 三年级输入页的「详解」是灰色、未勾选，旁边写「五年级起支持」，生成的试卷和答案都没有题号和详解；再改回五到九年级，「详解」恢复为勾选。

---

## RULE — 跨 Feature 业务约束 / 状态门禁

### STC-RULE-001

- **Title**：题面答案无「^」且含分数的算式在试卷与预览中都是上下真分式
- **covers**：R1
- **refs (BH)**：paper-export/docx-math-rendering#SC-18, desktop-ui/preview-questions#BH-35
- **约束**：题面与答案使用规范 Unicode 数学符号，不含 `^`（CI-002）；含分数的算式在试卷与预览中均以上下真分式呈现（CI-005）。
- **断言**：选一个含分数、含乘方的题型（例如六年级或初中的分数运算与乘方类题型）生成后：预览弹窗与 Word 试卷里，分数都是分子在上、分母在下，不是「1/2」斜杠写法；题面与答案里搜不到「^」字符，乘方显示为上标等规范符号；答案文档里同样如此。

### STC-RULE-002

- **Title**：试卷主副标题按模式取值：单学期取学期标题与题型名，综合取「X年级综合口算题」与「全册综合」
- **covers**：R1
- **refs (BH)**：paper-export/docx-layout-and-pagination#BH-07, paper-export/answer-export#SC-26, paper-export/answer-export#SC-27, paper-export/answer-export#SC-28
- **约束**：试卷主标题取学期 `titleName`、副标题取题型名（CI-003）；年级综合模式：主标题「{X}年级综合口算题」、副标题「全册综合」。
- **断言**：同一应用内先后各出一份：单学期（三年级上册 + 整十整百数乘一位数）的试卷主标题「三年级第一学期口算题」、副标题「整十整百数乘一位数」；综合（七年级）的试卷主标题「七年级综合口算题」、答案卷主标题「七年级综合口算题答案」、副标题均为「全册综合」。两种模式切换（综合→关闭→单学期、单学期→综合）后，标题都跟随当前模式，不会串用上一次的模式。

### STC-RULE-003

- **Title**：一、二年级题目答案为非负整数
- **covers**：R1
- **refs (BH)**：question-generation/generate-question-by-type#BH-10
- **约束**：一、二年级答案非负整数（CI-004）。
- **断言**：在一年级、二年级的减法类、综合类题型（含年级综合模式，分别用一年级综合、二年级综合各出一组）生成后，在预览「参考答案」页签与答案文档里逐题看：没有负数、小数、分数答案。（本条的 refs 取「全部题型均可生成」，该 Scenario 不直接断言答案非负，约束原文来自 storyline 的 CI-004，见待确认项。）

### STC-RULE-004

- **Title**：答案文件仅在勾选「同时导出答案」时生成，预览里的参考答案不受影响
- **covers**：R2
- **refs (BH)**：paper-export/answer-export#SC-23, paper-export/answer-export#SC-24, paper-export/answer-export#SC-27, desktop-ui/preview-questions#BH-30
- **约束**：始终生成 `{前缀}_口算题.docx`；仅勾选「同时导出答案」时另生成 `{前缀}_答案.docx`；预览中的参考答案不受此影响。
- **断言**：对单学期（三年级上册）与综合（七年级）各走一遍「勾选」「不勾选」：勾选时目录里是两个文件（`三年级上册_口算题.docx` + `三年级上册_答案.docx`；`七年级综合_口算题.docx` + `七年级综合_答案.docx`）；不勾选时只有 `{前缀}_口算题.docx`，没有答案文件；两种情况下点「实时预览题目」，「参考答案」页签都有内容。

### STC-RULE-005

- **Title**：详解只写进答案文档，不另生成文件，预览不显示题号和详解
- **covers**：R2
- **refs (BH)**：paper-export/answer-explanation-export#SC-29, desktop-ui/choose-answer-explanation#SC-67
- **约束**：详解写在答案文档内，不另生成文件；预览弹窗的参考答案不显示题号和详解。
- **断言**：八年级综合勾选答案和详解后生成：目录里只有 `八年级综合_口算题.docx` 和 `八年级综合_答案.docx`；答案文档里有详解；预览两个页签都没有题号，也找不到「依据：」。

> hand-off 衔接断言**写在 MAIN 内**（S5→S6、S6→S7），不单独成段。

---

## 完备性自检（落盘前逐项过 — 详 SSoT §4，本段仅勾选不复述铁律）

- [x] 每个 storyline step 在 MAIN 有独立断言（S1~S7 共 7 步，无哑步骤；MAIN-002 走带详解的同一主线）
- [x] 每条 Alt Flow 分支有 ≥1 ALT（A1→ALT-001~003、A2→ALT-004、A3→ALT-005~007、A4→ALT-012、A5→ALT-008~011）
- [x] 每条 Business Rule 有 ≥1 RULE（R1→RULE-001~003、R2→RULE-004、005）
- [x] 每个 actor hand-off 在 MAIN 内有衔接断言点（S5→S6、S6→S7 共 2 处；S6 的 `system → user` 与 S7 的 `user → system`）
- [x] 每条 STC 的 refs (BH) 全部解析到真实 Scenario（已逐条核对 BH-NN / SC-NN 标题；STC-RULE-003 的 CI-004 约束没有对应的单一 Scenario，已列待确认项）
- [x] 预览弹窗标题分流：单学期带题型名（MAIN-001 S6、ALT-011，SC-55），综合为「X年级综合」且不含题型名（ALT-008 S6，SC-57）
- [x] storyline-api-test-procedure：无 API 可验 step（桌面单机应用，无 HTTP），不产
- [x] storyline-ui-test-procedure：无 BROWSER 可验 step（无浏览器；界面单点由 TestFX 承担，ADR-04），不产；界面观察点由 Verify 实机走查承接

---

## 待确认项

- **4（已解决）综合输入页题量 / 页数是否回填上次值**：Human 已决定「保留上次填的值」。断言落在 STC-ALT-008（生成后返回首页再进综合输入页仍为 20、2）与 STC-ALT-010（改值后点「返 回」再进综合输入页仍为 30、3）。
- 仍待确认（正文已引用）：① 同目录重复导出同名文件的语义（STC-ALT-005）；② CI-004「一、二年级答案非负」无单一对应 Scenario（STC-RULE-003）。
