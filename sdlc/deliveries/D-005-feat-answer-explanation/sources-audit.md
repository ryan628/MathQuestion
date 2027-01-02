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
    state: done
    audited_at: "2026-12-31T23:23:20+08:00"
    evidence:
      - artifact: "validation-report-local-20261231-2315.md"
        assertion: '三个功能的行为规格共有 192 条场景：'
        source_ref: sdlc/specs/features/desktop-ui/behaviors/app-startup.gherkin:10
        excerpt: "Scenario: BH-43 启动显示主窗口标题与尺寸"
        verdict: "consistent"
        note: "首轮不符：原文写共有 70 条场景，只数了 SC- 编号的，漏了 122 条 BH- 编号的（摘录是其中一条）。复查：用脚本重数三个功能 behaviors 下全部 gherkin，SC- 70 条（20＋21＋29）、BH- 122 条（47＋16＋59），合计 192，与断言及其下表格的 70、122 一致；从追溯矩阵按「功能 + 编号」去重，有用例的 SC- 场景为 64 条，也一致。122 条 BH- 场景各自有没有测试，报告写明没有逐条对应，本次也没有逐条核对"
      - artifact: "validation-report-local-20261231-2315.md"
        assertion: '| desktop-ui SC-49 | 打开文件出错时提示打开失败 | 有测，没挂编号：`StorylineUiTest` 移走文件后点打开，核对提示和手动访问路径 |'
        source_ref: src/test/java/com/mathquestion/ui/StorylineUiTest.java:305
        excerpt: 'assertTrue(text.startsWith("打开失败: "), text);'
        verdict: "consistent"
        note: "首轮不符：原文写「原有缺口，没有用例」，其实有测试，只是没挂 SC-49 编号。复查：assertOpens（298 ~ 311 行）先移走试卷再点「在 Word 中打开试卷」，305、306 行核对「打开失败」和手动访问路径，与改后说法一致；681、750、896、1182 行调用它，所在流程用例在归档报告里没有失败。同一张表的 SC-60 ~ SC-62 也已改为有测，依据是 src/test/java/com/mathquestion/generator/ExplainChecks.java:147 要求各子题型全部抽到，ExplainGrade7Test、ExplainGrade8Test 对含综合练习在内的每种题型各出 5000 道，一致"
      - artifact: "validation-report-local-20261231-2315.md"
        assertion: '不勾「详解」时，用固定题目导出的 6 份文档正文与改动前保存的样本完全相同（`BaselineCompareTest`、`NumberedTableTest`）。比较的是文档正文，不含样式和设置文件；样本用 20 道写死的题，都按五年级上册导出。'
        source_ref: src/test/java/com/mathquestion/generator/BaselineCompareTest.java:80
        excerpt: 'assertEquals(readBaseline(docFile(g, "paper")), documentXml(r.questionDocx()), "试卷与对照不同: " + docFile(g, "paper"));'
        verdict: "consistent"
        note: "三组题量各有试卷和答案，共 6 份；81 行同样比较答案。样本提交 e61c914（12-30 15:53）早于本分支第一次改产品代码 f4fb183（16:13）。两个测试类的归档报告都是 0 失败。措辞改过后重新比对：documentXml（164 ~ 168 行）只读 word/document.xml，确实不含样式和设置文件；FIXED（42 ~ 48 行）写死 20 道题；79 行用 GRADE5_TERM1（五年级上册）导出，都一致。局限：比较前样本的换行统一成 LF"
      - artifact: "design-digest.md"
        assertion: '通过。试卷 100 页，5 秒打开；答案 597 页，23 秒打开'
        source_ref: sdlc/deliveries/D-005-feat-answer-explanation/attachments/test-reports/TEST-com.mathquestion.generator.MaxSizeExportTest.xml:153
        excerpt: "[WPS] 九年级上册_答案.docx open 页数=597 打开用时=23秒"
        verdict: "consistent"
        note: "同文件 152 行为试卷 页数=100 打开用时=5秒，四个数字都相符；所在用例是 TC-API-FUNCTIONAL-013，没有失败。只代表九年级上册这一份样本在本机的一次测量"
      - artifact: "design-digest.md"
        assertion: '规格共 192 条场景，其中 122 条早期整理的原有场景没有和测试逐条对应，不知道具体有多少条没测。已知没测的有：非 Windows 系统上的默认目录和打开文件、软件启动、按回车提交、选择目录的系统窗口、成功打开试卷和文件夹。这些地方以后被改坏时，测试可能不会提醒。'
        source_ref: src/test/java/com/mathquestion/ui/StorylineUiTest.java:594
        excerpt: "/** covers: S1 ~ S7；「更改目录」的系统选择框和真正打开 Word 不在本用例内 */"
        verdict: "consistent"
        note: "首轮不符：原文写 6 条原有场景没有用例，以后被改坏时测试不会提醒；其中 4 条其实有测试（打开文件出错的提示见 src/test/java/com/mathquestion/ui/StorylineUiTest.java:305，初中三个学期的综合练习抽题见 src/test/java/com/mathquestion/generator/ExplainChecks.java:147）。复查：4 条已从没测的清单里去掉；192 和 122 与脚本重数结果相同。摘录直接支撑选择目录的系统窗口和成功打开试卷两项，1131 行写明打开文件夹也没有验证。其余几项靠在测试代码里查关键词：没有启动 App 或 Launcher、没有按回车键、没有改系统类型或读非 Windows 默认目录的测试。局限：关键词查找只能说明没找到，122 条原有场景没有逐条核对"
      - artifact: "design-digest.md"
        assertion: '7 个代码文件与行为场景、接口约定没有发现不一致；一份概念说明的颜色写法过时，已改正；有 1 处契约没写清楚「详解构造出错时怎么办」，软件行为与算法说明一致。'
        source_ref: sdlc/deliveries/D-005-feat-answer-explanation/attachments/spec-sync-audit.json:195
        excerpt: '"drift": 0,'
        verdict: "consistent"
        note: "措辞改过、附件行号也变了，已重新比对：同文件 covered 列了 7 个产品源码文件，197 行 spec-absent 为 1；附件 notes 记有 concepts/paper.md 的颜色写法与代码不符，该文件现在的第 39 行已改正。局限：只核对了摘要与附件的数字，没有重做附件里的 87 条判定；附件说明全部判定来自静态阅读和手算"
      - artifact: "sdlc/specs/concepts/paper.md"
        assertion: '带题号且这一页有题放不下时，这一页的算式用 18 半磅'
        source_ref: sdlc/specs/features/paper-export/contracts.md:105
        excerpt: "这一页有题放不下时，这一页用 18 半磅（9 磅），这是最小字号。"
        verdict: "consistent"
        note: "摘录是该行中的一句。代码一致：src/main/java/com/mathquestion/generator/DocxGenerator.java:38 的 MIN_FONT_SIZE＝18，215 行只在带详解（即带题号）时判断，560 行放不下时整页用它。试卷和答案表分别判断，概念文档没有写这一点，不冲突"
      - artifact: "sdlc/specs/concepts/paper.md"
        assertion: '答案卷的题号和完整等式（含真分式分子分母）为深红色 `B22222`，详解的依据和步骤为黑色；答案卷不显示学生信息栏'
        source_ref: sdlc/specs/features/paper-export/contracts.md:115
        excerpt: "| 详解颜色 | 题号和完整等式 `B22222`，依据和步骤黑色（covers: SC-37） |"
        verdict: "consistent"
        note: "sdlc/specs/features/paper-export/behaviors/answer-explanation-export.gherkin:77 说法相同。代码一致：src/main/java/com/mathquestion/generator/DocxGenerator.java:483 写等式时 red 为 true，490、495 行写依据和步骤时为 false，不设颜色即默认黑色；130 行答案卷的学生信息传 null"
  g5:
    state: done
    audited_at: "2027-01-02"
    evidence:
      - artifact: "release-plan.md"
        assertion: '**不勾详解时**：除上面的答案写法外，试卷和答案文档与以前一样。'
        source_ref: sdlc/deliveries/D-005-feat-answer-explanation/validation-report-local-20261231-2315.md:378
        excerpt: "- 不勾「详解」时，用固定题目导出的 6 份文档正文与改动前保存的样本完全相同（`BaselineCompareTest`、`NumberedTableTest`）。比较的是文档正文，不含样式和设置文件；样本用 20 道写死的题，都按五年级上册导出。"
        verdict: "consistent"
        note: "与 scope.md:42 的功能约束也一致。断言比测试范围宽，已另看 DocxGenerator.java、Exporter.java 与 main 的差异补足：新的表宽、列宽、字号、题号和详解段都只在 withExplanation 为 true 时生效，为 false 时取原值；样式和设置文件的生成代码没有改动。两个测试类的归档报告都是 0 失败。局限：自动比对只覆盖五年级上册的 20 道固定题，其余靠读代码，本次没有重跑测试"
      - artifact: "release-plan.md"
        assertion: '本次三个功能的原有测试全部通过'
        source_ref: sdlc/deliveries/D-005-feat-answer-explanation/validation-report-local-20261231-2315.md:21
        excerpt: "**回归**：三个功能的原有测试全部通过"
        verdict: "consistent"
        note: "逐个核对归档报告：QuestionGeneratorTest 7、GradeMixedQuizTest 2、AllFeaturesVerificationTest 2、ExporterTest 17、GradeTest 1、MainViewMixedModeUiTest 25，共 54 条，失败、错误、跳过都是 0，与验收报告 372 ~ 374 行一致。与 main 比较，原有测试里只有 MainViewMixedModeUiTest 改过，只是去掉辅助方法的 private，用例和断言没变。局限：核对的是 2026-12-31 的归档结果，本次没有重跑"
      - artifact: "release-plan.md"
        assertion: '| LIM-001 | 接口约定只写「没有详解时返回空」 | 详解构造出错时也返回空，并记日志，题目照常给出 |'
        source_ref: src/main/java/com/mathquestion/generator/ExplanationBuilder.java:112
        excerpt: 'System.err.println("构造详解失败，本题不带详解: " + expression + ", " + e);'
        verdict: "consistent"
        note: "摘录支撑「记日志」；同文件 106 行详解初值为 null，111 行捕获 RuntimeException，114 行照常返回题目。接口约定的依据在 sdlc/specs/features/question-generation/contracts.md:81（没有详解时返回 null），该文件确实没写构造出错的情况；sdlc/specs/features/question-generation/algorithms.md:161 写的规则与代码一致。局限：日志只输出到标准错误，界面不会提示；同一行「你已同意记入待办」属用户答复，不在本条核对范围"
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
