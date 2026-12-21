<!-- design-digest · 交付级设计摘要（正式审核页的方案概要输入）· define 首产时实例化，各阶段填 owner 段 -->
<!-- 就绪信号：填完本段内容后【删除对应 placeholder 注释】——write-guard 按 Gate 校验 owner 段 marker 已清且非空白 -->
<!-- 内容纪律：只派生自本交付既有产物（scope/coverage/decisions/tasks/validation-report/release-plan），不新增事实、不做新代码调查 -->
<!-- review-section 是稳定的显示标记，必须保留；只删除已填段的 placeholder。默认内容分工与引用写法见 ${PLUGIN_DIR}/templates/gate-review/inline-digest.md。 -->

# 设计摘要 · 年级综合模式命名与关闭开关（D-004-fix-grade-mixed-mode）

> 本文提供方案概要，正式审核将其与 Gate 正文、题集、依据冻结在同一页；正式决策以该固定版本为准。

- 类型：桌面端（JavaFX）修复；改界面标签、导出命名与文档标题，新增一个界面开关；无新表、无新接口、无架构变更
- 段落 owner：`[define]` → `[design]` → `[verify]` → `[deliver]`（各阶段填自己的段，填完删该段 placeholder 注释）

## 1. 需求摘要 `[define]`
<!-- review-section: requirements -->

教师或家长选「年级综合」出题时，导出的卷子文件名是「七年级上册_口算题.docx」，主标题是「七年级第一学期口算题」，副标题还是上册第一个题型名「有理数加法（含负数）」，但内容其实是上下册混合题。界面上的「您选择的是」也同样显示单学期值，进入综合模式后又没有关闭开关，只能退回重选。

改后：综合模式导出的文件名、主标题、副标题和界面标签都如实写成「七年级综合」，综合模式界面有「关闭年级综合」开关，关闭后回到单学期单题型选择。结果页打开的「实时预览题目」弹窗标题同样显示「七年级综合」，不再带上册第一个题型名（设计阶段经 Human 确认纳入）。单学期模式的命名和界面保持不变。

## 2. 已核实的现有情况 `[define]`
<!-- review-section: current-facts -->

| 核查对象 | 已确认的情况 | 依据 |
|---|---|---|
| 综合模式入口 | 点「年级综合」后把所选学期置为该年级上册、题型置为上册第一个题型，再进入参数输入页 | [MainView.java:204](../../../src/main/java/com/mathquestion/ui/MainView.java) |
| 界面标签 | 输入页和结果页的年级标签用 `getYear()` 拼成「7年级综合」（数字而非中文），题型标签仍显示单题型名 | [MainView.java:297-305](../../../src/main/java/com/mathquestion/ui/MainView.java) |
| 导出文件名与标题 | 文件名前缀和主/副标题都取所选学期与题型，没有综合模式分支 | [Exporter.java:79-83](../../../src/main/java/com/mathquestion/generator/Exporter.java)、[DocxGenerator.java:61-62](../../../src/main/java/com/mathquestion/generator/DocxGenerator.java) |
| 关闭开关 | 界面没有关闭综合模式的控件；「返 回」跳到上册题型选择页，且代码里没有清除综合模式标志 | [MainView.java:440-444](../../../src/main/java/com/mathquestion/ui/MainView.java) |
| 预览弹窗标题 | 弹窗标题取所选题型名，综合模式下会显示上册第一个题型名 | [MainView.java:622](../../../src/main/java/com/mathquestion/ui/MainView.java) |
| 中文年级名 | `Grade` 没有现成的「七年级」访问器，取值来源留 Design 决定 | [scope.md 约束](scope.md) |

## 3. 核心改法 `[design]`
<!-- review-section: approach -->

用户在综合模式点「确 定」生成时，界面把「当前是综合模式」这个标志一并交给导出层：导出层据此把文件名前缀、试卷与答案的主标题、副标题改成「七年级综合」「七年级综合口算题」「全册综合」，单学期走原来的写法，所以旧调用和旧测试不用改。中文年级名只在 `Grade` 里定义一处（`getMixedName()`），输入页、结果页、预览弹窗标题、文件名、主标题都用它，不会各拼各的。

综合模式输入页在年级标签下方多一个「关闭年级综合」按钮；点它、点「返 回」或按 ESC 都是退出综合模式并回首页，不保存也不恢复之前的选择，回到首页后用户本来就要重新选学期和题型。

谁受益：选「年级综合」的教师和家长，文件名、标题、界面和预览都不再误导。谁承担代价：导出方法多了几个带布尔参数的重载，且两个相邻布尔参数要靠测试防传反。验证方式：命名与标题用 JUnit 解包 docx 断言（可重复）；界面行为（SC-50~57 与界面传参）按你在 G3 的要求引入 TestFX 做自动化用例（本机已用临时工程实测可行），Verify 阶段再补一次实机截图核对。依赖都在本仓，旧签名保留，已实际读过代码确认。

## 4. 修改位置与任务 `[design]`
<!-- review-section: implementation -->

| 涉及部分 | 文件 | 修改内容 | 对应任务 |
|---|---|---|---|
| 测试底座 | pom.xml（待改）、MainViewMixedModeUiTest.java（新建） | 增加 TestFX 测试依赖；建立启动主界面并点击断言的测试类，后面四个界面任务往里加用例 | [ui-test-infra](tasks.md) |
| 模型 | [Grade.java](../../../src/main/java/com/mathquestion/model/Grade.java)（待改）、GradeTest.java（新建） | 新增「X年级综合」名称访问器，越界兜底并记日志；新建测试逐学期断言 | [add-grade-mixed-name](tasks.md) |
| 文档标题 | [DocxGenerator.java](../../../src/main/java/com/mathquestion/generator/DocxGenerator.java)（待改） | 试卷与答案生成各加带综合标志的重载，综合时主标题、副标题改写 | [docx-mixed-titles](tasks.md) |
| 导出命名 | [Exporter.java](../../../src/main/java/com/mathquestion/generator/Exporter.java)（待改） | 导出方法加带综合标志的重载，综合时前缀改为「X年级综合」 | [export-mixed-file-name](tasks.md) |
| 界面标签 | [MainView.java](../../../src/main/java/com/mathquestion/ui/MainView.java)（待改） | 输入页、结果页年级标签用新名称，综合时不显示题型标签 | [mainview-mixed-labels](tasks.md) |
| 关闭开关 | MainView.java（待改） | 输入页加「关闭年级综合」按钮，综合模式下「返 回」/ESC 同样回首页并关闭 | [mainview-close-switch](tasks.md) |
| 生成传参 | MainView.java（待改） | 生成时把综合标志传给导出 | [wire-mixed-export](tasks.md) |
| 预览标题 | MainView.java（待改） | 综合模式预览弹窗标题用新名称 | [mainview-preview-title](tasks.md) |

## 5. 实施前需确认的事 `[design]`
<!-- review-section: open-items -->

- 界面自动化依赖：新增测试依赖 `testfx-junit5:4.0.18`（仅测试范围）；本机已实测可启动界面并点击断言。尚未验证的是综合模式生成用例能否把导出目录指向临时目录，已在对应任务里写成前置确认项。界面测试按文字找控件，改文案要同步改用例；纯无头构建机上需另配（本项目暂无 CI，未验证）。
- 「恢复原有选择状态」按「回首页重新选择」实现：这是对 G2 已通过文字的解读，已列入 G3 题集请你确认。
- 综合入口会把所选学期置为上册、题型置为上册第一个题型，这两个值在综合模式下仍存在但不再显示；实现时需保证标签、标题和文件名都不读取它们。

## 6. 本次不做 `[define 初版 → design 定稿]`
<!-- review-section: scope -->

- 混合抽题逻辑本身（已验证正确，不改）
- 单学期模式的命名、界面与出题行为（回归不变）
- 综合题池空池防御（低概率防御项，不在本交付范围）

## 7. 验证结论 `[verify]`
<!-- review-section: verification -->

**本轮实际结果**（本机单环境，全量，详见 [验收报告](validation-report-local-20261219-1503.md)）：42 条测试用例全部通过，全量 54 个自动用例（JUnit 29 + TestFX 界面 25）无失败、无跳过；待豁免清单为空，缺凭据为无。三个受影响功能（出题、导出、桌面界面）的回归用例均通过。

**中途发现并修复 1 个缺陷**：验证中发现关闭综合模式或返回时没保存已填的题量和页数，再进入后回填成默认值，与规格「保留上次填的值」不符，已回 Implement 修复（`MainView.rememberCountAndPages`），重跑全绿。需如实说明：这次失败没有归档日志（归档日志里最早的一次是 33 条全绿），失败结论来自当时会话，不是可核对证据；可核对的是修复代码与规格一致、对应用例在归档的全量运行里通过。2026-12-19 本机又重跑一次 `mvn -o test`：54 条全过，退出码 0。

**验收报告写法订正（G4 签后受控重入）**：报告主追溯矩阵里 4 条用例写成「001 / 005」式简写（TC-API-BOUNDARY-004/005、TC-API-FUNCTIONAL-007、TC-UI-FUNCTIONAL-008），G5 前检查脚本识别不出，已补成完整编号；测试结果、数字、结论未改，4 条在 test-report.md 里均为通过。

**规格同步核对**（仅供参考，不自动阻止审核）：共核对 8 项改动；已同步 7 项 / 与规格不一致 1 项（即上述缺陷，已修）/ 无需同步 0 项 / 缺少规格 0 项；尚未处理 0 项，调整过分类 0 项。

**未验证的范围**：① 没有 TF 近真实环境，系统验收阶段按你确认的「本机环境单阶段」处理；② 没做真机逐页截图走查，也没用真实 Word 打开导出文件目视检查，由 docx 内部 XML 断言代替，所以字体、排版观感没被验证；③ 综合出题「所抽题目都属于所选题型」（SC-64）只有一个 20 题抽样断言加一次不可重复的 jshell 抽查，不是全量证明；④ 界面自动化需要交互式桌面，无桌面的构建机预计跑不了（未实测），且整套测试从十几秒变成约 160 秒；⑤ 为满足框架「每条 TC 要有对应脚本」的硬闸，补了 tests/api（Python，17 条）与 tests/browser（node，25 条）下的薄包装脚本，调 mvn 跑对应 Java 测试类——node 侧已真跑一份（25 个界面用例全绿），Python 侧本机无 Python、没执行过，只证明存在与对应关系；⑥ 原型还原度是人工对照（没跑网页比对工具、没截图），发现 1 处差异：关闭按钮缺「✕」，交 Human 在 G4 裁定。

## 8. 发布要点 `[deliver]`
<!-- review-section: release -->

**发布什么、谁受影响**：「年级综合」模式的导出文件名、试卷标题、界面标签和预览标题改成「N年级综合」，综合模式新增「关闭年级综合」按钮，返回和 ESC 同样退出综合。受影响的是用「年级综合」出题的老师和家长；单学期模式的名字、标题和界面不变。没有数据库、对外接口和配置变化。

**先满足哪些条件**：G4 已通过（你已接受未验证范围）。没有运维侧上线动作（`ops-checklist.md` 为空清单）。合入后需重新打包 jar 并替换旧版。尚未满足、保持可见的：没有真机截图和真实 Word 检查；Python 包装脚本没执行过；界面用例要有桌面的机器才能跑。

**失败后怎样恢复**：触发条件是使用中发现导出文件名或标题错误、界面异常。由你判断、开发者执行：先换回发布前备份的旧 jar（几分钟），再在主线 `git revert -m 1` 本次合并提交，需要时重新 `mvn clean package -DskipTests`（约 10 分钟）。这些时间是推演估计，没有演练过。程序不保存业务数据，已导出的 docx 不受影响，恢复没有数据代价；代价是回到名实不符的旧行为。

---

> 内容派生自本交付既有产物，不新增事实；按需展开的依据与概要使用同一审核版本。
