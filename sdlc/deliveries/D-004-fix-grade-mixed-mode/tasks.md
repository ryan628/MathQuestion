# 年级综合模式命名与关闭开关：任务计划

## 任务 DAG

```
add-grade-mixed-name
    ├── docx-mixed-titles ── export-mixed-file-name ── wire-mixed-export
    ├── mainview-preview-title
    └── mainview-mixed-labels ── mainview-close-switch
                     └── wire-mixed-export（另一条依赖边）
ui-test-infra ── mainview-mixed-labels / mainview-close-switch / wire-mixed-export / mainview-preview-title（四个界面任务都依赖它）
```

说明：wire-mixed-export 另依赖 mainview-mixed-labels；MainView 的 4 个任务同改一个文件，按 labels → close-switch → wire-mixed-export → preview-title 串行实施，避免同文件冲突；ui-test-infra 与 add-grade-mixed-name 无先后，先做它即可。

---

## 任务列表

### add-grade-mixed-name: 给 Grade 增加「X年级综合」名称访问器

- **一句话**：任何一个学期都能直接取到「七年级综合」这样的中文名称，界面、文件名和标题都用它。
- **层级**：DOMAIN
- **变更点**：`Grade` 新增 `getMixedName()`，内部用私有静态数组按 `year-1` 取中文年级名再拼「综合」；下标越界时退回现有的数字写法（如「7年级综合」）并记日志。
- **落点依据**：
    - 规格来源：`sdlc/specs/features/paper-export/contracts.md#DOCX 固定文本与版式常量`（文件名前缀行）；`sdlc/specs/features/paper-export/behaviors/answer-export.gherkin#SC-25`
    - 代码落点：`src/main/java/com/mathquestion/model/Grade.java:50-52`（`getYear()` 之后新增访问器，`year` 字段在 `Grade.java:36`）
    - 定位方式：`answer-export.gherkin#SC-25`（文件名「七年级综合_口算题.docx」）→ 文件名前缀由 `Exporter.exportPages` 拼装（`Exporter.java:79-81`）→ 其输入 `grade` 为 `Grade` 枚举 → 中文年级名需来自 `Grade`（`Grade.java:42-48` 构造只存 `year/term/displayName/titleName/stageName`，无「七年级」）✅追踪闭合
- **覆盖场景**：SC-25, SC-27（名称来源；SC-51、SC-52 的界面显示由 mainview-mixed-labels 承担）
- **验证**：新建 JUnit 测试类 `GradeTest`（现仓库无此类）并加用例 `testMixedNameCoversAllEighteenTerms`（18 个学期逐个断言，如 `GRADE7_TERM1.getMixedName()` 等于「七年级综合」，上下册结果相同）
- **影响范围回归**：`mvn test` 现有用例
- **依赖**：无
- **地基验证**：已验证（`mvn -q -o test` 本地可跑，基线无报错输出、退出码 0）
- **复杂度信号**：文件数=2（`Grade.java` + 新建 `GradeTest.java`），跨层=否，决策可逆=是，外部澄清=否

---

### docx-mixed-titles: 综合模式下文档主标题与副标题如实标注

- **一句话**：综合模式导出的试卷主标题是「七年级综合口算题」、副标题是「全册综合」，答案卷主标题是「七年级综合口算题答案」；单学期文档不变。
- **层级**：DOMAIN
- **变更点**：`DocxGenerator.generateQuestionDocxPages` 与 `generateAnswerDocxPages` 各新增带 `boolean gradeMixed` 的重载，旧签名委托并传 `false`；`gradeMixed=true` 时主标题 = `grade.getMixedName()` + 「口算题」/「口算题答案」，副标题 = 「全册综合」，不读取 `type`。
- **落点依据**：
    - 规格来源：`sdlc/specs/features/paper-export/behaviors/answer-export.gherkin#SC-26`；`sdlc/specs/features/paper-export/behaviors/answer-export.gherkin#SC-27`；`sdlc/specs/features/paper-export/behaviors/answer-export.gherkin#SC-28`；`sdlc/specs/features/paper-export/contracts.md#DOCX 固定文本与版式常量`（题目卷主标题、答案卷主标题、副标题行）
    - 代码落点：`src/main/java/com/mathquestion/generator/DocxGenerator.java:60-67`（题目卷标题拼装）、`:78-84`（答案卷标题拼装）
    - 定位方式：`answer-export.gherkin#SC-26`（综合模式主标题、副标题）→ `contracts.md` 常量表「副标题」行 → `DocxGenerator.generateQuestionDocxPages` 的 `mainTitle` / `baseSubTitle`（`DocxGenerator.java:61-62`）→ 传入 `buildMultiPageDocumentXml`（`:65`、定义 `:121`）；答案卷同理（`:79-82`）✅追踪闭合
    - 复用锚点说明：多页时在副标题后追加「（第 X 页 / 共 N 页）」的现有逻辑，综合副标题直接传入即可保持该行为，不改它。{origin: local, source_ref: {path: src/main/java/com/mathquestion/generator/DocxGenerator.java, selector: L143-L145}, existence: verified, readiness: verified, evidence: src/main/java/com/mathquestion/generator/DocxGenerator.java#L143-L145}
- **覆盖场景**：SC-26, SC-27, SC-28
- **验证**：新增 JUnit 用例 `ExporterTest.testMixedModeDocxTitles`（直接调用本任务新增的 `DocxGenerator.generateQuestionDocxPages` / `generateAnswerDocxPages` 重载，不经 `Exporter`，避免依赖后续任务；生成 2 页综合文档与答案文档，解包 `word/document.xml`，断言试卷与答案文档都含「七年级综合口算题」/「七年级综合口算题答案」与「全册综合（第 1 页 / 共 2 页）」，不含「七年级第一学期」）；并在同一用例内加单学期正向断言：三年级上册文档主标题含「三年级第一学期口算题」、副标题为题型名，答案卷同理（SC-28。既有测试不解包标题，不能证明单学期不变）
- **影响范围回归**：`ExporterTest` 既有两条用例、`AllFeaturesVerificationTest` 仍能编译并通过
- **依赖**：add-grade-mixed-name
- **地基验证**：已验证（`DocxGenerator.java` 与旧签名调用点已读：测试里直接调用 6 处，`DocxGenerator.java:39/48`、`Exporter.java:50/57` 为内部委托，旧签名都不改）
- **复杂度信号**：文件数=1，跨层=否，决策可逆=是，外部澄清=否

---

### export-mixed-file-name: 综合模式导出文件名前缀如实标注

- **一句话**：综合模式导出的文件叫「七年级综合_口算题.docx」，勾选同时导出答案时另有「七年级综合_答案.docx」；单学期文件名不变。
- **层级**：DOMAIN
- **变更点**：`Exporter.exportPages` 新增带 `boolean gradeMixed` 的重载，旧签名委托并传 `false`；`gradeMixed=true` 时前缀 = `grade.getMixedName() + "_"`，并把 `gradeMixed` 传给 `DocxGenerator` 的两个新重载。
- **落点依据**：
    - 规格来源：`sdlc/specs/features/paper-export/behaviors/answer-export.gherkin#SC-25`；`sdlc/specs/features/paper-export/behaviors/answer-export.gherkin#SC-27`；`sdlc/specs/features/paper-export/behaviors/answer-export.gherkin#SC-23`；`sdlc/specs/features/paper-export/behaviors/answer-export.gherkin#SC-24`；`sdlc/specs/features/paper-export/contracts.md#DOCX 固定文本与版式常量`（文件名前缀、口算题文件名、答案文件名行）
    - 代码落点：`src/main/java/com/mathquestion/generator/Exporter.java:71-97`（`exportPages` 全方法，前缀拼装在 `:79-81`，两次生成调用在 `:83`、`:88`）
    - 定位方式：`answer-export.gherkin#SC-25`（综合模式文件名）→ `contracts.md` 常量表「口算题文件名」行 → `Exporter.exportPages` 的 `prefix` 变量（`Exporter.java:79-81`）→ 生成调用 `DocxGenerator.generateQuestionDocxPages(...)`（`:83`）与 `generateAnswerDocxPages(...)`（`:88`）✅追踪闭合
- **覆盖场景**：SC-23, SC-24, SC-25, SC-27, SC-28
- **验证**：新增 JUnit 用例 `ExporterTest.testMixedModeFileNames`（下列断言全部写在这一个方法内，按 `exportAnswer` × `gradeMixed` 共 4 种组合逐一断言，其中综合组合的 `type` 入参传 null 以证明空值安全；综合模式勾选答案：断言文件名「七年级综合_口算题.docx」「七年级综合_答案.docx」；不勾选：断言答案文件为 null；并断言旧签名对单学期仍得「三年级上册_口算题.docx」；4 种组合用于防两个相邻布尔参数传反，对应 ADR-01）
- **影响范围回归**：`ExporterTest` 既有两条、`QuestionGeneratorTest`（导出相关两处）
- **依赖**：docx-mixed-titles
- **地基验证**：已验证（`Exporter.java` 已读，调用链完整）
- **复杂度信号**：文件数=1，跨层=否，决策可逆=是，外部澄清=否

---

### ui-test-infra: 引入 TestFX 并建立启动 MainView 的测试底座

- **一句话**：项目里能用自动测试启动主界面、点击按钮、读取标签文字，后面四个界面任务都靠它做自动验收。
- **层级**：UI
- **变更点**：`pom.xml` 增加 `org.testfx:testfx-junit5:4.0.18`（test 范围）；新建测试类 `MainViewMixedModeUiTest`（`ApplicationExtension`），底座包含：① `@BeforeEach` 先用 `prefs.get(key,null)` 保存原值，再在构造 `MainView` 之前把偏好设置 `custom_output_dir`（`java.util.prefs.Preferences.userNodeForPackage(MainView.class)`）指向临时目录；`@AfterEach` 与 `@AfterAll`（兜底）恢复：原值为 null 时 `remove` 该键，否则 `put` 回原值，放进 try/catch 并打日志（ADR-04，Human 已选）；② `@Start` 里 `new MainView(stage)`、自建 `Scene` 并设窗口大小，要保证 9 张年级卡片都在可视区（首页内容在 ScrollPane 里，七至九年级卡片靠下），否则辅助方法点击前先把目标卡片滚入可视区；③ 辅助方法：按「某年级卡片」限定范围点击其「年级综合」「上 册」「下 册」按钮。后续任务往同一个类里加用例。
- **落点依据**：
    - 规格来源：`sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin#SC-50`；首页「年级综合」入口是各界面用例的起点
    - 代码落点：`pom.xml` 依赖段；`src/main/java/com/mathquestion/ui/MainView.java:78-97`（构造方法，接收 `Stage` 并默认显示首页）
    - 定位方式：`grade-mixed-mode.gherkin#SC-50` → 首页入口由 `MainView.showHomePage()` 生成（`MainView.java:102`、综合入口按钮在 `:204-209`）→ 构造方法 `MainView(Stage)` 直接调 `showHomePage()`（`:96`），测试只需传入 `Stage` 即可启动 ✅追踪闭合
- **覆盖场景**：SC-50
- **验证**：新增 JUnit 用例 `MainViewMixedModeUiTest.testHomeShowsGradeMixedEntry`：启动后断言首页存在 9 个「年级综合」按钮（每个年级卡片一个）；再点「七年级」卡片的「年级综合」进入输入页，断言以「保存路径: 」开头的标签包含临时目录路径（同时验证隔离生效与卡片可点）
- **影响范围回归**：`mvn -q -o test` 现有 8 个用例仍通过；离线构建需先联网拉一次 TestFX 依赖（`~/.m2` 目前没有）
- **依赖**：无
- **地基验证**：部分已验证（临时工程用 `testfx-junit5:4.0.18` + JavaFX 17.0.2 + JUnit 5.10.0，`mvn test` 退出码 0，窗口启动、点击、断言通过，仅有「类从未命名模块加载」警告；`MainView` 本身在 TestFX 下的启动由本任务首个用例确认。导出目录取自偏好设置键 `custom_output_dir`，见 `MainView.java:36,45,49-51`）
- **复杂度信号**：文件数=2（`pom.xml` + 新测试类），跨层=否，决策可逆=是，外部澄清=否

---

### mainview-mixed-labels: 综合模式下输入页与结果页的已选摘要如实显示

- **一句话**：综合模式的输入页和结果页只显示「七年级综合」，不再出现单个题型名；单学期模式的摘要不变；首页「年级综合」入口行为不变。
- **层级**：UI
- **变更点**：`MainView.showCountInputPage` 与 `showResultPage` 的年级标签改用 `selectedGrade.getMixedName()`，综合模式下不创建也不加入题型标签；单学期分支保持原样。
- **落点依据**：
    - 规格来源：`sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin#SC-51`；`sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin#SC-52`；`sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin#SC-55`；`sdlc/specs/features/desktop-ui/ui/views/pc-count-input.md`（路由与字段映射：左侧年级标签、左侧题型标签）；原型 `sdlc/deliveries/D-004-fix-grade-mixed-mode/ui/pc-count-input.proposal.html`
    - 代码落点：`src/main/java/com/mathquestion/ui/MainView.java:297-307`（输入页标签与 `leftInfo` 装配）、`:504-521`（结果页标签与 `leftInfo` 装配）
    - 定位方式：`pc-count-input.md` 「左侧年级标签 ← / 左侧题型标签 ←」映射行 → `MainView.showCountInputPage()` 的 `gradeLabel` / `typeLabel`（`MainView.java:297-305`）；`grade-mixed-mode.gherkin#SC-52` → `MainView.showResultPage()` 的 `gradeLabel` / `typeLabel`（`:504-510`）✅追踪闭合
- **覆盖场景**：SC-51, SC-52, SC-55
- **验证**：新增 TestFX 用例 `MainViewMixedModeUiTest.testMixedLabels`：① 用底座的按卡片点击方法点「七年级」卡片的「年级综合」，进输入页后点「确  定」（两个空格）走到结果页，断言输入页与结果页年级标签为「七年级综合」，且不存在文字等于上册首个题型名（取自 `QuestionType.getByGrade(Grade.GRADE7_TERM1).get(0).getName()`，不写死）的标签；② 另走「三年级上册」+「整十整百数乘一位数」，断言年级标签为「三年级第一学期」、题型标签为题型名
- **影响范围回归**：`mvn -q -o test` 全部通过（含首页入口用例 `testHomeShowsGradeMixedEntry`）
- **依赖**：add-grade-mixed-name, ui-test-infra
- **地基验证**：已验证（TestFX 在本机可启动 JavaFX 界面，见 ui-test-infra）
- **复杂度信号**：文件数=1，跨层=否，决策可逆=是，外部澄清=否

---

### mainview-close-switch: 综合模式提供「关闭年级综合」开关并让返回同样退出

- **一句话**：综合模式的输入页在标签正下方有「关闭年级综合」按钮，点它或点「返 回」/按 ESC 都回到首页并退出综合模式，之后重选学期与题型按单学期出题。
- **层级**：UI
- **变更点**：`MainView.showCountInputPage` 在综合模式下于年级标签正下方加「关闭年级综合」按钮（单学期不显示）；该按钮动作 = `gradeMixedMode=false` 后 `showHomePage()`；「返 回」按钮在综合模式下改为同一动作，单学期仍回题型页（ESC 经 `backBtn.fire()` 自动跟随）。
- **落点依据**：
    - 规格来源：`sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin#SC-53`；`sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin#SC-54`；`sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin#SC-56`；`sdlc/specs/features/question-generation/behaviors/grade-mixed-quiz.gherkin#SC-64`；`sdlc/specs/features/desktop-ui/ui/views/pc-count-input.md`（操作表：关闭年级综合、返 回、键盘 ESC 三行）；原型 `sdlc/deliveries/D-004-fix-grade-mixed-mode/ui/pc-count-input.proposal.html`
    - 代码落点：`src/main/java/com/mathquestion/ui/MainView.java:290-307`（`leftInfo` 装配处）、`:440-444`（`backBtn`）、`:454-460`（ESC 事件）
    - 定位方式：`pc-count-input.md` 「操作」表「返 回」行 → `MainView.showCountInputPage()` 的 `backBtn.setOnAction`（`MainView.java:444`）；ESC 行 → `page.setOnKeyPressed` 调 `backBtn.fire()`（`:457-458`）；关闭开关位置取 `leftInfo`（`:290-307`）✅追踪闭合
- **覆盖场景**：SC-53, SC-54, SC-56, SC-64
- **验证**：新增 TestFX 用例 `MainViewMixedModeUiTest.testCloseSwitchAndBack`，同一用例内分步断言：① 综合模式输入页点「关闭年级综合」回首页；② 再进入点「返 回」回首页；③ 再进入先点预设「20 题」按钮拿到焦点再按 ESC 回首页（ESC 处理器挂在页面容器上，无焦点时事件收不到；不用输入框拿焦点，因为文本框可能先消费 ESC）；每次回首页后断言已退出综合模式；④ 再从首页进单学期，输入页没有「关闭年级综合」按钮，在单学期输入页点「返  回」回题型页、再点题型页「返  回」回首页（每次点击前按当前页重新查找按钮）；⑤ 关闭后重选「三年级上册」+「整十整百数乘一位数」，输入页标签为单学期，点「确  定」生成后结果页标签也为单学期（SC-54；SC-64 在 decisions.md 已豁免，由 Verify 人工抽查生成的题目）
- **影响范围回归**：`mvn -q -o test` 全部通过；单学期题型页「返 回」仍回首页（`MainView.java:264`）与输入页「返 回」仍回题型页（已含在 `testCloseSwitchAndBack` 的第 ④ 步）
- **依赖**：mainview-mixed-labels, ui-test-infra
- **地基验证**：已验证（同 mainview-mixed-labels）
- **复杂度信号**：文件数=1，跨层=否，决策可逆=是，外部澄清=否

---

### wire-mixed-export: 界面生成时把「综合模式」传给导出

- **一句话**：在综合模式点「确 定」生成后，结果页和磁盘上的文件名都是「七年级综合」，不再是「七年级上册」。
- **层级**：UI
- **变更点**：`MainView.executeGenerate` 调用 `Exporter.exportPages(...)` 时改用新重载，把 `gradeMixedMode` 作为最后一个参数传入；其余生成逻辑（混合抽题）不改。
- **落点依据**：
    - 规格来源：`sdlc/specs/features/paper-export/behaviors/answer-export.gherkin#SC-25`；`sdlc/specs/features/paper-export/behaviors/answer-export.gherkin#SC-27`；综合出题行为本交付不改，见 decisions.md 覆盖豁免
    - 代码落点：`src/main/java/com/mathquestion/ui/MainView.java:466-481`（`executeGenerate`，导出调用在 `:476`）
    - 定位方式：`answer-export.gherkin#SC-25`（综合模式用户执行导出）→ `contracts.md` `Exporter.exportPages` 行 → 唯一调用点 `MainView.executeGenerate`（`MainView.java:476`；全仓检索 `Exporter.exportPages` 在 `src/main` 仅此一处）✅追踪闭合
- **覆盖场景**：SC-25, SC-27
- **验证**：新增 TestFX 用例 `MainViewMixedModeUiTest.testGenerateUsesMixedName`，同一用例内分步断言：导出目录由底座指向临时目录，每步前清空目录并用 `File.exists` 断言文件（不依赖结果页文字）。① 综合模式勾选「同时导出答案」生成，目录里出现「七年级综合_口算题.docx」与「七年级综合_答案.docx」；② 返回后重进综合模式，先取消勾选「同时导出答案」再生成，只出现「七年级综合_口算题.docx」；③ 点「🏠 返回主菜单」（包含匹配「返回主菜单」）回首页，单学期生成，此时不再勾选答案，只断言「三年级上册_口算题.docx」存在。docx 内标题与副标题已由 `testMixedModeDocxTitles` 覆盖
- **影响范围回归**：`mvn -q -o test` 全部通过；单学期文件名「三年级上册_口算题.docx」不变（已含在用例第 ③ 步）
- **依赖**：export-mixed-file-name, mainview-mixed-labels, ui-test-infra
- **地基验证**：已验证（导出目录取自偏好设置键 `custom_output_dir`，`MainView.java:36,45,49-51`；隔离方案由 Human 选定并在 ui-test-infra 实现；TestFX 可用性见 ui-test-infra）
- **复杂度信号**：文件数=1，跨层=否，决策可逆=是，外部澄清=否

---

### mainview-preview-title: 综合模式下预览弹窗标题如实标注

- **一句话**：综合模式在结果页点「实时预览题目」，弹窗标题是「题目与答案实时预览 - 七年级综合」，不再显示上册第一个题型名；单学期仍显示所选题型名。
- **层级**：UI
- **变更点**：`MainView.showPreviewDialog` 设置弹窗标题处，综合模式取 `selectedGrade.getMixedName()`，单学期保持 `selectedType.getName()`。
- **落点依据**：
    - 规格来源：`sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin#SC-57`；`sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin#SC-55`；`sdlc/specs/features/desktop-ui/ui/views/pc-preview-dialog.md`（路由与字段映射：弹窗标题）
    - 代码落点：`src/main/java/com/mathquestion/ui/MainView.java:622`（`showPreviewDialog` 中的 `dialog.setTitle(...)`）
    - 定位方式：`grade-mixed-mode.gherkin#SC-57`（预览弹窗标题）→ `pc-preview-dialog.md` 映射行「弹窗标题 ←」→ `MainView.showPreviewDialog()` 里 `dialog.setTitle("题目与答案实时预览 - " + selectedType.getName())`（`MainView.java:622`）✅追踪闭合
- **覆盖场景**：SC-55, SC-57
- **验证**：新增 TestFX 用例 `MainViewMixedModeUiTest.testPreviewTitle`，同一用例内两步断言：① 综合模式生成后点「实时预览题目」，弹窗标题为「题目与答案实时预览 - 七年级综合」（按钮文字为「👁 实时预览题目」，用包含匹配；弹窗标题经 `listWindows()` 过滤出显示中且标题以「题目与答案实时预览」开头的窗口取得；断言后用 `interact(() -> dialogWindow.hide())` 关闭，不靠按钮文字，否则 `showAndWait` 会阻塞后续操作）；② 点「🏠 返回主菜单」回首页重走单学期生成后仍为「题目与答案实时预览 - 整十整百数乘一位数」
- **影响范围回归**：`mvn -q -o test` 全部通过；预览弹窗页签与分页在 Verify 阶段实机补一次截图核对
- **依赖**：add-grade-mixed-name, ui-test-infra
- **地基验证**：已验证（同 mainview-mixed-labels）
- **复杂度信号**：文件数=1，跨层=否，决策可逆=是，外部澄清=否

---

## 总览

| 指标 | 值 |
|------|-----|
| 任务总数 | 8 |
| Gate 数量 | 0 个 Human 中途确认点 |
| 关键路径 | add-grade-mixed-name → docx-mixed-titles → export-mixed-file-name → wire-mixed-export（ui-test-infra 并行先做） |

---

<!-- Delivery：D-004-fix-grade-mixed-mode | 由 /sdlc:design 生成于 2026-12-18 -->
<!-- 执行状态由 deliveries/D-004-fix-grade-mixed-mode/_index.md implementation 字段追踪 -->


## 信源清单

<!-- sources-manifest:begin -->
### D-004-fix-grade-mixed-mode @ 2026-12-18

- specs：`sdlc/specs/features/paper-export/behaviors/answer-export.gherkin#SC-23 ~ SC-28`
- specs：`sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin#SC-50 ~ SC-57`
- specs：`sdlc/specs/features/desktop-ui/ui/views/pc-preview-dialog.md#路由与字段映射`
- specs：`sdlc/specs/features/question-generation/behaviors/grade-mixed-quiz.gherkin#SC-63`、`#SC-64`
- specs：`sdlc/specs/features/paper-export/contracts.md#DOCX 固定文本与版式常量`
- specs：`sdlc/specs/features/desktop-ui/ui/views/pc-count-input.md#路由与字段映射`、`#操作`
- code：`src/main/java/com/mathquestion/model/Grade.java:36-64`
- code：`src/main/java/com/mathquestion/generator/Exporter.java:71-97`
- code：`src/main/java/com/mathquestion/generator/DocxGenerator.java:60-84`、`:121-145`
- code：`src/main/java/com/mathquestion/ui/MainView.java:290-307`、`:440-460`、`:466-481`、`:504-521`、`:622`
- 其他：`sdlc/deliveries/D-004-fix-grade-mixed-mode/ui/pc-count-input.proposal.html`（界面改后示意图）
<!-- sources-manifest:end -->
