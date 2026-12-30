---
schema_version: 1
# 派生条件：Gate 前信源校验编排首次执行时创建（任一 Gate 均可首发）。
# 5 Gate 状态机：每 Gate 由 Gate 前派的抽查 sub-agent 写证据 + main agent 复核卫后更新 state。
# state ≠ done 且本文件存在 → 对应 Gate 硬阻断。
# 文件不存在 → 不因此阻断（未启用信源抽查的裁剪交付 / 存量交付）。
phases:
  g1:
    state: todo          # todo | done（done 前提：抽查全 consistent 或不符项已由 Human 处置留痕）
    audited_at: null     # ISO8601；sub-agent 完成抽查的时间戳
    evidence: []         # 抽查证据条目，schema 见下方「evidence 条目 schema」
  g2:
    state: done
    audited_at: "2026-12-29T15:14:11+08:00"
    evidence:
      - artifact: "scope.md"
        assertion: "旧答案化到最简，涉及 14 种单项题型及包含它们的综合练习"
        source_ref: sdlc/backlog/feat-answer-explanation/stories.md:141
        excerpt: "共 14 种题型的答案没化到最简或小数末尾多 0（清单见 US-05）"
        verdict: "consistent"
        note: "US-05 的 AC-1 ~ AC-5 逐个点名的题型为 1＋5＋1＋1＋6＝14 种，与断言一致"
      - artifact: "scope.md"
        assertion: "主线 `specs/storylines/paper-generation-flow.md` 步骤 3、4、5 同步更新"
        source_ref: sdlc/backlog/feat-answer-explanation/stories.md:17
        excerpt: "本条目落在主线 `paper-generation-flow` 的步骤 3（设置参数）、步骤 4（生成题目）、步骤 5（排版导出）；步骤 6 的预览弹窗不改。"
        verdict: "consistent"
        note: "已核对主线文件的未提交差异：「步骤」段内只改了步骤 3、4、5"
      - artifact: "scope.md"
        assertion: "**数据约束**：不联网，不保存「详解」勾选到磁盘。"
        source_ref: sdlc/backlog/feat-answer-explanation/stories.md:36
        excerpt: "关闭软件后重新打开恢复为未勾选"
        verdict: "consistent"
        note: "摘录支撑「不保存勾选」；「不联网」的依据在 sdlc/specs/storylines/paper-generation-flow.md:23（无网络与账号），首轮时清单锚点没有覆盖该行；scope.md 信源清单已补 #Context 锚点，复查确认第 23 行在「Context（可选）」段内，已覆盖"
      - artifact: "coverage.md"
        assertion: "乘 10 或 100 得到整数时带 `.0`（`generator/QuestionGenerator.java:1068`）；除法分支不会得到整数，没有这个问题"
        source_ref: src/main/java/com/mathquestion/generator/QuestionGenerator.java:1068
        excerpt: 'return new Question(val + "×" + factor + "＝", String.valueOf(res));'
        verdict: "consistent"
        note: "首轮不符（除法不会出现 .0），已修正后复查。乘法结果是 double，整数时 String.valueOf 输出带 .0；除法（1070 ~ 1071 行）的被除数为 0.10 ~ 8.99，除以 10 或 100 后最大 0.899，穷举 1780 种组合没有整数结果"
      - artifact: "coverage.md"
        assertion: "5 种模式里有 2 种不约分（`generator/QuestionGenerator.java:1146`、`generator/QuestionGenerator.java:1162`）"
        source_ref: src/main/java/com/mathquestion/generator/QuestionGenerator.java:1162
        excerpt: 'return new Question(m1 + "/" + d + "＋" + m2 + "/" + d + "－" + m3 + "/" + d + "＝", num + "/" + d);'
        verdict: "consistent"
        note: "1140 行 random.nextInt(5) 共 5 种模式；1146 行同样直接写 rem/d；其余 3 种的答案已是最简"
      - artifact: "coverage.md"
        assertion: "14 种单项题型的答案写法（出题功能 SC-81 ~ SC-88）"
        source_ref: sdlc/specs/features/question-generation/behaviors/simplest-form-answers.gherkin:4
        excerpt: "# 需求追溯: US-05（SC-81 ~ SC-88）"
        verdict: "consistent"
        note: "该文件实有 SC-81 ~ SC-88 共 8 个场景，编号连续"
      - artifact: "scope.md"
        assertion: "**容量约束**：每页 200 题、50 页勾选「详解」能生成，且 WPS 能打开；微软 Word 不在本次验收范围，交付时写明没有验证。"
        source_ref: sdlc/backlog/feat-answer-explanation/stories.md:54
        excerpt: "AC-6: 按允许的最大题量（每页 200 题、50 页）勾选「详解」导出，能正常生成且 WPS 能打开；是否能用微软 Word 打开不在本次验收范围，交付时写明没有验证"
        verdict: "consistent"
        note: "题量、页数、WPS 和微软 Word 的说法逐项一致；信源清单第 140 行记有 2026-12-29 用户选择「只用 WPS 验收」。answer-explanation-export.gherkin 的 SC-34 也只要求 WPS 能打开，与此一致"
      - artifact: "scope.md"
        assertion: "题号写成 `1.`，算式以数字开头时题号后空一格"
        source_ref: sdlc/backlog/feat-answer-explanation/stories.md:118
        excerpt: "详解的字号、间距、分栏等版式细节，以及题号的具体样式（Define / Design 阶段定）"
        verdict: "consistent"
        note: "依据边界：stories.md 只把题号具体样式留给 Define / Design 定，没有写「空一格」，本条一致仅指不冲突且在授权范围内。空格的选择出自 2026-12-29 用户在终端的答复，scope.md 已标日期，抽查员没有看到原始对话；交付账本 gate-events.md:24 记有「选定算式以数字开头时题号后空一格」，属事后转记。answer-explanation-export.gherkin 的 SC-30 新增句与此一致"
  g3:
    state: done
    audited_at: "2026-12-30T11:02:49+08:00"
    evidence:
      - artifact: "decisions.md"
        assertion: '最大题量（每页 200 题、50 页）的样张共 620 页，WPS 能打开，用了 258 秒；当时电脑很忙，空闲时没有测。样张的答案表是旧列宽、没有题号，最终代码要重测。'
        source_ref: sdlc/deliveries/D-005-feat-answer-explanation/attachments/wps-sample-results.md:57
        excerpt: "finalbig pages=620 open=258s"
        verdict: "consistent"
        note: "首轮无法追溯：样张目录没有留运行输出。复查时直接读主会话记录，2026-12-29T06:21:44.566Z 的工具输出与摘录逐字相同。「电脑很忙」的依据是同一会话 06:22:41Z 的当时记述（满载时用了 258 秒），测量期间没有记下处理器占用率，附件已写明。旧列宽、没有题号已从 finalbig.docx 核实"
      - artifact: "decisions.md"
        assertion: 'WPS 会自动缩小行内分数，按 9 磅写只显示成 6.5 磅，设 12 磅后显示为 8.5 磅，才看得清。'
        source_ref: sdlc/deliveries/D-005-feat-answer-explanation/attachments/wps-sample-results.md:71
        excerpt: "| 9 磅 | 6.5 磅 |"
        verdict: "consistent"
        note: "首轮不符：原文写按 9 磅显示成约 6 磅，而显示 6 磅的那行写的是 8.5 磅。改后与我从 frac.pdf 内容流读到的一致：8.5 磅→120÷20＝6，9 磅→130÷20＝6.5，12 磅→170÷20＝8.5；12 磅的依据在附件 72 行"
      - artifact: "decisions.md"
        assertion: '原列宽加上题号后，WPS 实测 200 题的答案有 6 处折行'
        source_ref: sdlc/deliveries/D-005-feat-answer-explanation/attachments/wps-sample-results.md:41
        excerpt: "a200 pages=2 open=38s cells=200 wrapped=6"
        verdict: "consistent"
        note: "原先引用临时样张 a200.pdf，入库后改引附件里的原始输出，复查时已与会话记录逐字核对。另外提取了 PDF 全部 2 页文字：6 道顶点坐标题的「顶点＝」都在行末，坐标 (1,3) 或 (3,5) 落到下一行，共 6 处。a200.docx 有 200 个单元格，表宽 9026，是原列宽"
      - artifact: "tasks.md"
        assertion: '已验证（同样题量的样张共 620 页，能在 WPS 12.1 中打开，原始输出见 [样张实测记录](attachments/wps-sample-results.md)；样张的答案表是旧列宽、没有题号，最终代码生成的文档由本任务再验一次。'
        source_ref: sdlc/deliveries/D-005-feat-answer-explanation/attachments/wps-sample-results.md:57
        excerpt: "finalbig pages=620 open=258s"
        verdict: "consistent"
        note: "首轮无法追溯，原因同 decisions.md 的 620 页。复查时与主会话记录 2026-12-29T06:21:44.566Z 的输出逐字相同；同一段输出写明程序路径为 WPS Office 12.1.0.30321（附件 9 行）"
      - artifact: "tasks.md"
        assertion: '已验证（6 份样张在 WPS 12.1 中没有折行；'
        source_ref: sdlc/deliveries/D-005-feat-answer-explanation/attachments/wps-sample-results.md:29
        excerpt: "gap-79-vertex pages=1 open=0s cells=12 wrapped=0"
        verdict: "consistent"
        note: "原先引用临时样张 gap-79-vertex.pdf，入库后改引附件里的原始输出（6 份在附件 26 到 31 行），复查时已与会话记录逐字核对。另外看了 PDF：gap-*.pdf 共 6 份，逐份提取文字：都是 1 页，没有算式断到下一行。版本号的依据是本机现装 WPS Office 12.1.0.30321，PDF 里没有写明生成软件"
      - artifact: "tasks.md"
        assertion: 'SC-65 ~ SC-88、SC-29 ~ SC-37、SC-58 ~ SC-67 共 43 条都有任务'
        source_ref: sdlc/specs/features/paper-export/behaviors/answer-explanation-export.gherkin:4
        excerpt: "# 需求追溯: US-02（SC-29 ~ SC-37）"
        verdict: "consistent"
        note: "24＋9＋10＝43；用脚本数五个 gherkin 的场景为 6＋10＋8＋9＋10＝43；各任务「覆盖场景」合起来包含这 43 个编号，没有缺漏"
      - artifact: "design-digest.md"
        assertion: '620 页的样张用了 258 秒，当时电脑很忙，空闲时没有测；样张和最终版式不完全相同，见 [样张实测记录](attachments/wps-sample-results.md)。'
        source_ref: sdlc/deliveries/D-005-feat-answer-explanation/attachments/wps-sample-results.md:57
        excerpt: "finalbig pages=620 open=258s"
        verdict: "consistent"
        note: "首轮无法追溯，原因同 decisions.md 的 620 页。复查时与主会话记录 2026-12-29T06:21:44.566Z 的输出逐字相同；「电脑很忙」的依据和局限见 decisions.md 那一条"
      - artifact: "design-digest.md"
        assertion: '不到 80 题时，小学总复习的长题离放不下只差约 0.6 磅'
        source_ref: sdlc/specs/features/paper-export/algorithms.md:158
        excerpt: "3. 可用宽度 = (2409 - 30) / 20 = 118.95 磅"
        verdict: "consistent"
        note: "最宽的 79. 24×3/4＋24×1/4＝24 在 11 磅下估算 118.36 磅，118.95－118.36＝0.59；重跑样张程序 Gap.java 得到的最宽值为 118.4，与此相符"
      - artifact: "design-digest.md"
        assertion: '每页 80 题起改用更小的字号'
        source_ref: src/main/java/com/mathquestion/generator/DocxGenerator.java:178
        excerpt: "int fontSize = isDense ? 19 : 22;"
        verdict: "consistent"
        note: "isDense 在 170 行定义为 qCount >= 80；19 和 22 是半磅值，即 9.5 磅和 11 磅"
      - artifact: "flow-diagrams.md"
        assertion: '80 题起：9.5 磅'
        source_ref: src/main/java/com/mathquestion/generator/DocxGenerator.java:178
        excerpt: "int fontSize = isDense ? 19 : 22;"
        verdict: "consistent"
        note: "19÷2＝9.5；同图「不到 80 题：11 磅」为 22÷2＝11"
      - artifact: "flow-diagrams.md"
        assertion: '试卷按算式算，答案表按完整等式算'
        source_ref: src/main/java/com/mathquestion/generator/DocxGenerator.java:275
        excerpt: "String text = isAnswer ? q.getFullEquation() : q.getExpression();"
        verdict: "consistent"
        note: "试卷写算式、答案表写完整等式，估算宽度用的文字与实际写入的一致"
      - artifact: "flow-diagrams.md"
        assertion: '提示「导出文件失败」'
        source_ref: src/main/java/com/mathquestion/ui/MainView.java:528
        excerpt: 'showAlert("导出文件失败: " + ex.getMessage());'
        verdict: "consistent"
        note: null
      - artifact: "test-coverage-map.md"
        assertion: '| 1 | 后端表 L24 | 同分母分数加法答案 | `generator/QuestionGenerator.java:826` | 纳入 | simplest-form-answers：TC-API-FUNCTIONAL-002, TC-API-FUNCTIONAL-006, TC-UI-FUNCTIONAL-001 |'
        source_ref: sdlc/deliveries/D-005-feat-answer-explanation/coverage.md:24
        excerpt: "和小于分母时直接写 `和/分母`，不约分（`generator/QuestionGenerator.java:826`）"
        verdict: "consistent"
        note: "行号、名称、代码位置一致。用脚本核对整张表挂的 102 处用例编号，在对应 test-cases.md 主表里都存在；全表 30 行＝coverage.md 的进程内 25 个＋前端 5 个"
      - artifact: "sdlc/specs/features/question-generation/algorithms.md"
        assertion: '`src/main/java/com/mathquestion/generator/QuestionGenerator.java:1019`（1019 ~ 1656，各题型的算式形式，只用来核对会出现哪些情况）'
        source_ref: src/main/java/com/mathquestion/generator/QuestionGenerator.java:1019
        excerpt: "private Question genG5T1_1() { // 正负数与相反数口算"
        verdict: "consistent"
        note: "1019 行是五年级第一个题型的方法，1656 行是九年级最后一个单项题型方法的结尾"
      - artifact: "sdlc/specs/features/question-generation/algorithms.md"
        assertion: '`被除数和除数同时乘 10，得 4.50÷0.5＝45÷5`；`45÷5＝9`'
        source_ref: src/main/java/com/mathquestion/generator/QuestionGenerator.java:1060
        excerpt: 'return new Question(String.format("%.2f÷%.1f＝", d1, d2), String.valueOf(q));'
        verdict: "consistent"
        note: "算式形式是两位小数除以一位小数；4.50×10＝45，0.5×10＝5，45÷5＝9"
      - artifact: "sdlc/specs/features/question-generation/contracts.md"
        assertion: '一到四年级题目没有详解。'
        source_ref: sdlc/backlog/feat-answer-explanation/stories.md:114
        excerpt: "- 一到四年级的详解"
        verdict: "consistent"
        note: "该行在需求的「不在范围」清单里"
      - artifact: "sdlc/specs/features/desktop-ui/contracts.md"
        assertion: '详解不支持说明 | 五年级起支持（仅一到四年级显示，covers: SC-62）'
        source_ref: sdlc/specs/features/desktop-ui/behaviors/choose-answer-explanation.gherkin:45
        excerpt: "And 旁边写明「五年级起支持」"
        verdict: "consistent"
        note: null
      - artifact: "sdlc/specs/architecture/system.md"
        assertion: '`Grade`、`QuestionType`、`Question`、`Explanation`'
        source_ref: sdlc/deliveries/D-005-feat-answer-explanation/decisions.md:6
        excerpt: "新增 `Explanation`（详解内容）和 `ExplanationBuilder`（拼详解的工具类），模块划分不变"
        verdict: "consistent"
        note: "sdlc/specs/architecture/system.md:55 的出题引擎一行也加了 ExplanationBuilder，与决策一致"
      - artifact: "sdlc/specs/features/question-generation/test/simplest-form-answers/test-cases.md"
        assertion: '先用 SC-81 ~ SC-85 的 22 道示例检查验算方法本身'
        source_ref: sdlc/specs/features/question-generation/behaviors/simplest-form-answers.gherkin:4
        excerpt: "# 需求追溯: US-05（SC-81 ~ SC-88）"
        verdict: "consistent"
        note: "逐个数该文件 SC-81 ~ SC-85 的示例：1＋10＋2＋3＋6＝22"
      - artifact: "sdlc/specs/features/question-generation/test/explain-answers-grade5-6/test-cases.md"
        assertion: '题型合计 24 种，其中名称含「综合练习」的 4 种'
        source_ref: sdlc/specs/features/question-generation/behaviors/explain-answers-grade5-6.gherkin:12
        excerpt: "Given 五、六年级共 24 种题型，含各学期综合练习"
        verdict: "consistent"
        note: "同文件 34 行写除综合练习外 20 种，24－20＝4"
      - artifact: "sdlc/specs/features/question-generation/test/explain-answers-grade7-9/test-cases.md"
        assertion: '正好是除综合练习和两种三角函数题型外的 25 种'
        source_ref: sdlc/specs/features/question-generation/behaviors/explain-answers-grade7-9.gherkin:34
        excerpt: "Given 七到九年级除综合练习外的 27 种题型"
        verdict: "consistent"
        note: "27－2＝25"
      - artifact: "sdlc/specs/features/paper-export/test/answer-explanation-export/test-cases.md"
        assertion: '第 100 ~ 200 题在 9.5 磅下估算 123.88 磅，超过 118.95；在 9 磅下为 117.36 磅'
        source_ref: sdlc/specs/features/paper-export/algorithms.md:158
        excerpt: "3. 可用宽度 = (2409 - 30) / 20 = 118.95 磅"
        verdict: "consistent"
        note: "按同文件的字宽表，该题字宽 13.04：13.04×9.5＝123.88，13.04×9＝117.36；(2409－30)÷20＝118.95"
      - artifact: "sdlc/specs/features/paper-export/test/docx-math-rendering/test-cases.md"
        assertion: '`＋` 和 `＝` 字号 = 19，分子分母字号 = 18'
        source_ref: src/main/java/com/mathquestion/generator/DocxGenerator.java:353
        excerpt: "appendOmmlRun(sb, num, fontSize - 1, isAnswer);"
        verdict: "consistent"
        note: "80 题时 178 行取 fontSize＝19，分子分母为 19－1＝18"
      - artifact: "sdlc/specs/features/desktop-ui/test/choose-answer-explanation/test-cases.md"
        assertion: '一、二、三、四年级：「详解」灰色且未勾选，显示「五年级起支持」'
        source_ref: sdlc/specs/features/desktop-ui/behaviors/choose-answer-explanation.gherkin:44
        excerpt: "Then 「详解」始终显示为灰色且未勾选"
        verdict: "consistent"
        note: "说明文字的依据在同文件 45 行"
      - artifact: "sdlc/specs/storylines/test/paper-generation-flow.md"
        assertion: '分「第 1 页，第 1 ~ 20 题」「第 2 页，第 1 ~ 20 题」两组，共 40 道'
        source_ref: sdlc/specs/features/paper-export/algorithms.md:202
        excerpt: "2. 页数 > 1 时，每组开头写一段「第 X 页，第 1 ~ N 题」（21 半磅、加粗），并与下一段同页"
        verdict: "consistent"
        note: "2 页×20 题＝40；另用脚本核对该文件 158 处行为编号引用，都存在"
      - artifact: "sdlc/specs/features/desktop-ui/storylines/test/desktop-paper-flow.md"
        assertion: '答案文字为深红色 `#C00000`'
        source_ref: sdlc/specs/features/desktop-ui/storylines/desktop-paper-flow.md:72
        excerpt: "- 预览中分数以分子在上、分母在下的上下结构呈现；答案文字深红 `#C00000`。"
        verdict: "consistent"
        note: "这是预览弹窗的颜色；另用脚本核对该文件 84 处行为编号引用，都存在"
  g4:
    state: todo
    audited_at: null
    evidence: []
  g5:
    state: todo
    audited_at: null
    evidence: []
# Human 覆盖放行留痕：覆盖只改变放行判定，violations/evidence 记录保留不清除。
override: null           # null | {gate, reason, by, at}
---

# 信源校验审计（sources audit）

<!-- Delivery 级审计产物：放在 deliveries/{slug}/sources-audit.md -->
<!-- 受众：Gate hook（机读 frontmatter state）+ Gate 审查 Builder（人读证据与不符项） -->
<!-- 抽查 sub-agent 边界：只读产物与信源；写入限本文件一处；不修改产物/信源/SKILL/hook -->

## Summary

本 Delivery 的「产物级信源清单」Gate 校验审计记录（规则 SSoT：`knowledge/spec/provenance-grounding.md` §8）。每 Gate 转 passed 前：

1. **应读集完整性**（机械）：`node hooks/lib/sources-manifest.js check --delivery-dir <本目录> --gate <gN>` 产 report——差集/降级项列入 Gate 决策问题（advisory）。
2. **引用忠实性**（sub-agent 抽查）：每切片产物抽 ≤ 3 条断言，比对"产物断言 ↔ 所引信源原文"，证据（file:line + 原文摘录）写入对应 `phases.{gate}.evidence`。
3. **复核卫**：main agent 抽验 evidence 摘录 ↔ 信源实际内容——摘录不符 → 该条 `verdict: voided`（作废，不计入通过依据）。
4. 全部 consistent（或不符项由 Human 修正/显式接受留痕）→ `state: done`；该 Gate 才放行。

## evidence 条目 schema

```yaml
- artifact: decisions.md                  # 被抽产物（deliveries/{slug}/ 相对路径）
  assertion: "订单支付前校验库存充足"                        # 被抽断言（原文摘句）
  source_ref: contracts.md:42                               # 所引信源 file:line
  excerpt: "POST /api/order/pay 前置：库存 ≥ 下单数量"       # 信源原文摘录（复核卫比对对象）
  verdict: consistent   # consistent | mismatch | unattributed | voided
                        # mismatch     = 断言与信源原文不符（列 Gate 决策问题）
                        # unattributed = 断言无法追溯到清单内任一条目且无 [AI推断-待确认] 类标注（与 mismatch 同级）
                        # voided       = 摘录本身与信源实际内容不符 → 证据作废
  note: null            # Human 处置留痕（修正说明 / 显式接受理由）
```

## 覆盖放行留痕（override）

Human 在存在未解决不符项时显式覆盖放行 → frontmatter `override: {gate, reason, by, at}`；对应 evidence 的 mismatch/unattributed 记录**保留不清除**（覆盖只改变放行判定，不改写校验事实）。

---

<!-- 模板版本：v1 -->
