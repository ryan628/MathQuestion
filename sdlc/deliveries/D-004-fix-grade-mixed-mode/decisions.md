# 年级综合模式命名与关闭开关：技术决策

## Summary

**方案要点**：给 `Grade` 加一个「X年级综合」名称访问器，导出层靠新增的 `gradeMixed` 布尔参数切换文件名与标题，界面（含预览弹窗标题）用同一个名称并新增「关闭年级综合」按钮。
**架构影响**：无架构变更（`architecture/` 不动）；无新表、无新接口，仅改 3 个类的公开方法签名（新增重载，旧签名保留）。
**关键权衡**：选「新增重载带布尔参数」放弃「把综合模式塞进 QuestionType 参数」，换来旧调用点与旧测试零改动，代价是方法签名变多、两个相邻布尔参数要靠测试防传反。

---

## ADR-01：导出层如何得知「当前是综合模式」

**背景**：综合模式入口把 `selectedGrade` 置为上册、`selectedType` 置为上册首个题型（`MainView.java:204-208`），`Exporter` / `DocxGenerator` 只能看到这两个值，所以文件名、主副标题都套用了单学期值（`Exporter.java:79-83`、`DocxGenerator.java:61-62,80`）。需要让导出层区分两种模式。
**决策**：`Exporter.exportPages` 现有 4 参、5 参（含 `exportAnswer`）两个签名，新增一个末尾多 `boolean gradeMixed` 的最全重载，旧的两个依次委托它并传 `false`；`DocxGenerator.generateQuestionDocxPages` / `generateAnswerDocxPages` 同样各加一个重载。`gradeMixed=true` 时前缀取 `grade.getMixedName()`，主标题取「{名称}口算题」/「{名称}口算题答案」，副标题取固定文案「全册综合」；`grade` 为空时按旧逻辑降级并记日志。
**理由**：旧签名的调用点（`QuestionGeneratorTest`、`ExporterTest`、`AllFeaturesVerificationTest`，直接调用 6 处，另有内部委托）和单学期行为完全不变，满足 scope 的「单学期回归不变」约束；模式作为显式参数，不靠猜。
**代价**：多 3 个重载；`gradeMixed=true` 时 `type` 参数不再使用（`MainView` 仍会传入，实现按空值安全处理）；`exportAnswer` 与 `gradeMixed` 是相邻两个布尔参数，容易传反，测试要覆盖 4 种组合。

**被否定的方案**

| 方案 | 否定原因 |
|------|---------|
| 综合模式传 `type=null` 当标记 | 靠空值隐含语义，旧调用误传 null 会静默变成综合命名；`MainView` 还要多维护一套「综合时清空 selectedType」 |
| 新建 `ExportNaming` 记录类承载前缀/标题 | 为 3 处文案多造一个类，单学期调用也得改；本交付改动面小，过度设计 |

## ADR-02：中文年级名「七年级」从哪里来

**背景**：行为要求显示「七年级综合」（SC-25、SC-51、SC-57），现有 `MainView` 用 `getYear()` 拼出「7年级综合」（`MainView.java:297-299,504-506`），`Grade` 没有「七年级」访问器（scope 约束已点明）。导出层、界面与预览弹窗都要用，必须同源。
**决策**：在 `Grade` 增加 `public String getMixedName()`，返回「{中文年级名}综合」，供输入页、结果页、预览弹窗标题、文件名前缀、文档主标题共用；中文年级名取自类内私有静态数组 `{"一年级",…,"九年级"}` 按 `year-1` 取值，不改 18 个枚举常量的构造参数。下标越界时退回 `getYear()+"年级综合"` 并记日志，不返回空串。
**理由**：模型层单点定义，界面标签、文件名前缀、主标题三处共用同一个值，不会各拼各的；不动枚举常量，改动只在 `Grade.java` 一处。
**代价**：`Grade` 公开 API 多一个访问器；私有数组与 `displayName` 是两份并行数据，改名时要同步（测试逐学期断言兜底）；枚举目前只有 1-9 年级，越界兜底只是防御。

**被否定的方案**

| 方案 | 否定原因 |
|------|---------|
| `MainView` 内用 `createGradeCard` 的 `gradeName` 参数 | 导出层拿不到，文件名与标题又得另传字符串，两处各存一份 |
| 从 `getDisplayName()` 截掉「上册/下册」 | 依赖显示名恰好以两字结尾，改名即静默出错 |
| 取 `getDisplayName()` 中「年级」之前的前缀 | 依赖显示名格式恒为「X年级…」，格式一变就静默出错；与数组相比省不了测试 |
| 给 18 个枚举常量的构造器加一个参数 | 要改 18 处常量，改动面远大于一个静态数组 |

## ADR-03：关闭开关与「返 回」怎么处理选择状态

**背景**：SC-53 要求关闭后「恢复原有的单学期与单题型选择状态」；SC-56 要求综合模式下「返 回」/ESC 回首页并关闭综合模式。现状「返 回」固定进上册题型页且不清标志（`MainView.java:440-444`）。G2 阶段留下的待办：「原有选择状态」未定义是恢复进入前的值还是清空。
**决策**：关闭按钮与「返 回」/ESC（综合模式下）都只做 `gradeMixedMode = false` 后 `showHomePage()`，不保存、不恢复进入前的 `selectedGrade` / `selectedType`；首页每个入口按钮本来就会重新设置 `gradeMixedMode` 与 `selectedGrade`（`MainView.java:185,195,205`），题型页会重新设置 `selectedType`，所以回首页后用户必须重新选，旧值不会被读到。关闭按钮只放在输入页；结果页靠既有的「返回主菜单」退出。
**理由**：不加快照字段，状态机最简；与 SC-54「重新选择学期与题型并生成」一致。
**代价**：把 SC-53 的「恢复原有选择状态」读成「回到首页重新选」，这是对 G2 已通过文字的解读（SC-53 的「学期选择页」按首页理解，与 SC-56 一致），已列入 G3 题集请 Human 确认；用户在综合模式前的单学期选择不会被「记住」。

**被否定的方案**

| 方案 | 否定原因 |
|------|---------|
| 进入综合模式前快照学期/题型，关闭时恢复 | 关闭后回首页，快照从不被读取；白增状态字段 |
| 关闭后直接进上册题型页 | 与 G2 已确认的「回首页」（SC-53/SC-56）不符 |

## ADR-04：怎么验证（引入 TestFX 覆盖界面场景）

**背景**：项目原本只有 JUnit 5，没有 JavaFX 界面自动化框架（`pom.xml` 依赖仅 JavaFX 与 JUnit）。SC-50~57 是界面行为，SC-25/27 中「界面把综合标志传给导出」也在界面层。Human 在 G3 明确要求补界面自动化，范围为覆盖全部界面场景。可行性已在临时工程实测：`testfx-junit5:4.0.18` 能从仓库解析，配 JavaFX 17.0.2 与 JUnit 5.10.0，本机用 `mvn test` 能启动窗口并点击按钮、断言通过（只有一条「类从未命名模块加载」的警告，不影响结果）。注意这只证明 TestFX 在本机可用，本项目 `MainView` 能否在其下启动由 ui-test-infra 的首个用例确认。
**决策**：命名与标题（SC-25~28 的导出层）用 JUnit 对生成的 docx 解包断言；界面行为（SC-50~57 及界面传参）用 TestFX 写自动化用例，按文字查找按钮和标签，不给生产代码加 id；`pom.xml` 只新增 `org.testfx:testfx-junit5:4.0.18`（test 范围）一项依赖。导出目录隔离（Human 在 G3 选定）：`MainView` 的导出目录取自偏好设置键 `custom_output_dir`（`MainView.java:36,45,49-51`，Windows 下默认 `C:\口算题`），只能经原生目录选择框修改，测试点不了；所以测试在构造 `MainView` 之前把该偏好设置指向临时目录，结束后恢复原值（原先没有该键就删除该键），不改生产代码。界面用例在 Verify 阶段仍补一次实机截图作观感核对，但验收证据以自动化为准。
**理由**：满足项目「验收证据应可重复」；依赖仅在测试范围，不进最终 jar；已实测可行，不是假设。
**代价**：新增一个测试依赖和一个测试基础任务；界面测试依赖本机有桌面会话，纯无头构建机上需另配（本项目目前没有 CI，未验证）；界面测试按文字找控件，改文案会让用例失败，需同步；查找比想象中麻烦：首页每个年级卡片都有同名「年级综合」「上 册」「下 册」按钮（各 9 个），必须按所在卡片限定范围点击；按钮文字含两个空格（「返  回」「确  定」）和 emoji 前缀（「👁 实时预览题目」），需照源码文字或包含匹配；`MainView` 构造时不创建场景，测试要自建并固定窗口大小；偏好设置会在测试期间被短暂改动，进程中途崩溃可能残留；与你全局「验证后删除测试」的习惯相反，已按你的选择保留这些测试。

**被否定的方案**

| 方案 | 否定原因 |
|------|---------|
| 只补三条关键路径、其余人工 | Human 已选全覆盖；留人工缺口不符「证据可重复」 |
| 把标签/标题选择抽成纯方法再用 JUnit 断言 | 为三处文案重构 `MainView`，违反外科手术原则，也测不到界面连线 |
| JUnit 里直接起 JavaFX 工具包自己写点击 | 要重写 TestFX 已有的点击、等待、查找，改动比价值大 |
| 全部只靠人工 | Human 已否决 |

---

## 覆盖豁免

- SC-63 豁免：综合出题接口本交付不改动，该场景只作为对照；出题 Feature 的契约本就未列该接口，缺口属存量，不在本次范围。
- SC-64 豁免：它的界面行为由参数输入页规格的「关闭年级综合」承接（同 SC-53 与 SC-54），出题层无新接口。

## 方案权衡

| 维度 | 选择 | 放弃 |
|------|------|------|
| 兼容性 | 旧签名保留、旧测试零改动 | 签名变多 |
| 单一信源 | 名称只在 `Grade` 定义一处 | 不为改名保留灵活度 |
| 状态复杂度 | 不做选择快照 | 不「记住」进入综合前的选择 |

---

<!-- Delivery：D-004-fix-grade-mixed-mode | G3 审查于：待定 -->
<!-- 相关文件：sdlc/specs/features/paper-export/contracts.md | tasks.md -->


## 信源清单

<!-- sources-manifest:begin -->
### D-004-fix-grade-mixed-mode @ 2026-12-18

- specs：`sdlc/specs/features/paper-export/contracts.md#DOCX 固定文本与版式常量`（命名与标题常量）
- specs：`sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin#SC-51`、`#SC-53`、`#SC-56`、`#SC-57`
- specs：`sdlc/specs/features/paper-export/behaviors/answer-export.gherkin#SC-25`、`#SC-26`、`#SC-27`、`#SC-28`
- code：`src/main/java/com/mathquestion/ui/MainView.java:204-208`、`:297-299`、`:440-444`、`:504-506`、`:622`
- code：`src/main/java/com/mathquestion/generator/Exporter.java:79-83`
- code：`src/main/java/com/mathquestion/generator/DocxGenerator.java:61-62`、`:80`
- code：`src/main/java/com/mathquestion/model/Grade.java:36-64`
- code：`pom.xml`（依赖清单：原无界面自动化框架）<!-- sources-manifest:end -->
