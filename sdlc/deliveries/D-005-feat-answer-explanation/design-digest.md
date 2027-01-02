<!-- design-digest · 交付级设计摘要（正式审核页的方案概要输入）· define 首产时实例化，各阶段填 owner 段 -->
<!-- 就绪信号：填完本段内容后【删除对应 placeholder 注释】——write-guard 按 Gate 校验 owner 段 marker 已清且非空白 -->
<!-- 内容纪律：只派生自本交付既有产物（scope/coverage/decisions/tasks/validation-report/release-plan），不新增事实、不做新代码调查 -->
<!-- review-section 是稳定的显示标记，必须保留；只删除已填段的 placeholder。默认内容分工与引用写法见 ${PLUGIN_DIR}/templates/gate-review/inline-digest.md。 -->

# 设计摘要 · 答案详解

> 本文提供方案概要，正式审核将其与 Gate 正文、题集、依据冻结在同一页；正式决策以该固定版本为准。

- 类型：桌面软件功能，涉及出题、导出和参数输入页；没有数据表，也没有网络接口
- 段落 owner：`[define]` → `[design]` → `[verify]` → `[deliver]`（各阶段填自己的段，填完删该段 placeholder 注释）

## 1. 需求摘要 `[define]`
<!-- review-section: requirements -->

- **现在的问题**：答案文档只有结果。家长和老师批改五到九年级的题时，看不出用了哪条公式、怎么一步步算出来。
- **改后**：五到九年级勾选「同时导出答案」和「详解」后，答案表后面另起一页，按题号写出每题的依据和步骤；试卷、答案表、详解的题号一致，每页都从 1 开始，出多页时靠页码区分；题目以数字开头时题号后空一格。
- **顺带修正**：部分答案没有化到最简，例如 `2/4`、`889.0`、`1a`、`√4`。改后所有年级都写成最简形式，不勾详解也生效。
- **不勾详解时**：除答案写法修正外，文档和现在一样。
- **怎么算能打开**：每页 200 题、50 页的文档能在 WPS 中打开；微软 Word 不在本次验收范围，交付时写明没有验证。

<!-- 锚点纪律：行内代码里的文件路径按仓内存在性校验；引用待建文件 / 运行期产物时紧随标注（待建）/（运行期）/（新增），如 `x/new.test.js`（待建） -->
## 2. 已核实的现有情况 `[define]`
<!-- review-section: current-facts -->

影响面逐项核对见 [coverage.md](coverage.md)。

| 核查对象 | 已确认的情况 | 依据 |
|---|---|---|
| 题目数据 | 只有算式和答案，没有依据和步骤 | [题目值对象](../../../src/main/java/com/mathquestion/model/Question.java) |
| 答案写法 | 14 种单项题型会写出没化到最简的答案 | [出题代码](../../../src/main/java/com/mathquestion/generator/QuestionGenerator.java)，行号见 [coverage.md](coverage.md) |
| 试卷和答案表 | 每行 4 题、不折行，没有题号；每页 80 题起改用更小的字号 | [文档生成代码](../../../src/main/java/com/mathquestion/generator/DocxGenerator.java) |
| 答案勾选 | 「同时导出答案」默认不勾，软件不关就记住 | [界面代码](../../../src/main/java/com/mathquestion/ui/MainView.java) |
| 预览弹窗 | 直接显示算式加答案，答案修正后会一起变 | [界面代码](../../../src/main/java/com/mathquestion/ui/MainView.java) |

## 3. 核心改法 `[design]`
<!-- review-section: approach -->

1. **先留对照**：改代码前，用固定的随机种子保存一批算式和不带详解的文档，用来证明出的题没变，不勾详解时的文档除答案写法外也没变。
2. **修正答案**：14 种题型的答案化到最简，所有年级生效，不改随机数的取用顺序。
3. **出题时写好详解**：五到九年级每道题用自己的数字写出依据和步骤，跟着题目走。这样不用从算式文字里反推；代价是不勾「详解」时也会多花一点计算和内存。
4. **导出时才用上**：勾了「详解」，试卷和答案表加题号，答案表后另起一页，分两栏写详解；没勾就走原来的排版。代价是带题号的表格左右各宽约 5 毫米，另有一套宽度和字号要维护。
5. **字号按页判断**：先估算每道题的宽度，某一页有题放不下，这一页才缩到 9 磅。现有题型里只有顶点坐标题的答案会缩小。宽度是估算的，以后加更长的题型要重新核对。
6. **怎样验证**：每种题型随机出 5000 道，逐步核对算得对不对；导出的真实文件在 WPS 里检查折行、裁切、两栏和页数；界面在真实窗口里操作。

选择理由和没有采用的做法见 [decisions.md](decisions.md)。

## 4. 修改位置与任务 `[design]`
<!-- review-section: implementation -->

| 涉及部分 | 文件 | 修改内容 | 对应任务 |
|---|---|---|---|
| 出题 | [QuestionGenerator.java](../../../src/main/java/com/mathquestion/generator/QuestionGenerator.java) | 14 种答案化到最简；五到九年级写详解 | [simplify-answers、explain-grade5-6、explain-grade7、explain-grade8、explain-grade9](tasks.md) |
| 题目数据 | [Question.java](../../../src/main/java/com/mathquestion/model/Question.java) | 题目能带上依据和步骤 | [add-explanation-model](tasks.md) |
| 文档排版 | [DocxGenerator.java](../../../src/main/java/com/mathquestion/generator/DocxGenerator.java) | 题号、字号判断和两栏详解 | [number-paper-tables、write-explanation-section](tasks.md) |
| 导出 | [Exporter.java](../../../src/main/java/com/mathquestion/generator/Exporter.java) | 能选择带不带详解，原来的调用方式不变 | [export-with-explanation](tasks.md) |
| 参数输入页 | [MainView.java](../../../src/main/java/com/mathquestion/ui/MainView.java) | 「详解」勾选和「五年级起支持」说明 | [add-explanation-checkbox](tasks.md) |
| 只做检查 | 不改产品代码 | 保存对照、核对题没变、最大题量和 WPS 版面、预览弹窗 | [capture-baseline、verify-same-questions、export-max-size、verify-preview](tasks.md) |

## 5. 实施前需确认的事 `[design]`
<!-- review-section: open-items -->

没有必须先解决才能动手的事。下面几点还没有证据或有余量风险，由开发时补齐：

- **真实文件还没查过版面**：现在的 WPS 结论来自临时样张。最终代码写完后，用真实导出的文件再查一次。
- **最宽的题余量小**：不到 80 题时，小学总复习的长题离放不下只差约 0.6 磅。同样长度的样张在 WPS 12.1 中没有折行；换别的软件或字体可能折行。
- **最大题量打开较慢**：620 页的样张用了 258 秒，当时电脑很忙，空闲时没有测；样张和最终版式不完全相同，见 [样张实测记录](attachments/wps-sample-results.md)。
- **微软 Word 没有验证**：用户选定只用 WPS 验收，交付时写明。

## 6. 本次不做 `[define 初版 → design 定稿]`
<!-- review-section: scope -->

- 一到四年级的详解
- 预览弹窗里显示题号或详解
- 单独的详解文档
- 改变出题方式或数字范围
- 用微软 Word 验收

## 7. 验证结论 `[verify]`
<!-- review-section: verification -->

2026-12-31 在本机全部重跑：188 条自动测试通过，163 条用例编号都有通过记录，没有失败。完整结果见 [验收报告](validation-report-local-20261231-2315.md)。

| 约定 | 实际结果 |
|---|---|
| 五到九年级能导出详解，步骤算得对 | 通过。每种题型用大量随机题逐步核对 |
| 试卷、答案表、详解题号一致，详解另起一页、分两栏 | 通过，在 WPS 里测量过真实导出的文件 |
| 旧答案化到最简，所有年级生效 | 通过 |
| 不勾详解时，除答案写法外文档和以前一样，出的题不变 | 通过。固定题目导出的 6 份文档正文与改动前相同；同一随机种子下，每种题型 200 道算式逐题相同 |
| 每页 200 题、50 页能在 WPS 中打开 | 通过。试卷 100 页，5 秒打开；答案 597 页，23 秒打开 |

**还没有验证的，以及会影响什么：**

- **详解好不好懂**：测试只能证明算得对，孩子能不能看懂要人来看。
- **微软 Word**：没有测，用 Word 打开时版式可能不同。
- **一部分原有功能没有对应到测试**：规格共 192 条场景，其中 122 条早期整理的原有场景没有和测试逐条对应，不知道具体有多少条没测。已知没测的有：非 Windows 系统上的默认目录和打开文件、软件启动、按回车提交、选择目录的系统窗口、成功打开试卷和文件夹。这些地方以后被改坏时，测试可能不会提醒。
- **规格核对只覆盖产品代码**：7 个代码文件与行为场景、接口约定没有发现不一致；一份概念说明的颜色写法过时，已改正；有 1 处契约没写清楚「详解构造出错时怎么办」，软件行为与算法说明一致。

## 8. 发布要点 `[deliver]`
<!-- review-section: release -->

- **发布什么**：「详解」勾选和带详解的答案文档；14 种题型的答案化到最简。
- **谁受影响**：换上新 jar 的人，做到涉及的 14 种题型时会看到改对的答案；勾了「详解」的人还会看到题号和详解。免安装版 exe 和 dmg 不更新。没有数据库、网络和配置变化。
- **顺序**：你批准后，AI 合入主线并推送。之后由你先关掉软件，备份主目录 `target` 里的 jar 和免安装版 `dist` 文件夹，再打包。快捷方式打开的就是 `target` 里的 jar，打包命令会先清空整个 `target`，所以顺序不能反。
- **出错怎么办**：关掉软件，把备份的旧 jar 复制回 `target`，再用 `git revert` 撤销本次合并；交付记录会有 1 处冲突，处理办法已写进发布计划。已导出的文件不受影响；代价是改对的答案写法也会一起撤掉。
- **演练结果**：在临时副本里合并没有冲突，新 jar 能打包、能打开窗口；换回旧 jar 也能打开；撤销后代码与合并前完全相同。这些没有在你正在用的软件上做过。
- **仍没有验证**：微软 Word、其他电脑和 WPS 版本、非 Windows 系统。早期场景的测试梳理和一处接口说明，合入时登记为待办。

完整步骤和风险见 [release-plan.md](release-plan.md)。

---

> 内容派生自本交付既有产物，不新增事实；按需展开的依据与概要使用同一审核版本。
