---
delivery: D-004-fix-grade-mixed-mode
feature: question-generation, paper-export, desktop-ui
env: local
stage: 1
loop_count: 1
loop_history:
  - round: 1
    failed: [TC-UI-IDEMPOTENT-001]
    classified_as: 代码缺陷
    routed_to: implement
    evidence: "无归档日志，来自当时会话记录；归档日志最早一次为33条全绿"
flaky: []
---

# 年级综合模式修复（D-004）：验收报告

## Summary

**验收结果**：通过（42/42 条 TC 通过）
**执行环境**：local（本机单阶段；本项目是 JavaFX 桌面应用，没有 DI/TF 环境，Human 已确认「记为本机环境单阶段」。框架里这一阶段叫 DF）
**回环轮次**：第 1 轮（验证中发现 1 个代码缺陷，回 Implement 修复后重跑全绿；该次失败无归档日志，来自会话记录，见「回环计数」证据说明）
**切片范围**：全量，无切片
**通过率**：42/42（100%），数字单一信源见 `test-report.md`
**Flaky quarantine**：0 个
**回归**：features_affected 三个 Feature 的全部 JUnit + TestFX 用例通过，没有回归失败

---

## 执行台账

| 范围 | 测试线 / 判定 | 门禁? | 执行 | 结果 | 富报告(HTML) | 报告地址 | 备注 / N-A原因 / 放行依据 |
|------|-------------|------|------|------|------|---------|------------------------|
| 基线 | 单元测试 | ✅前置 | ✅ 已执行（Implement） | ✅ 19/19 | — | target/surefire-reports/ | Implement 基线；本轮 verify 全量重跑后共 54 条用例（含新增 35 条） |
| 阶段1·DF（本机） | API 线（JUnit：出题/导出/年级） | ✅ | ✅ 已执行 | ✅ 29/29 | — | attachments/test-reports/TEST-com.mathquestion.generator.*.xml、TEST-com.mathquestion.model.GradeTest.xml | 项目无 HTTP 接口，用 JUnit 承担 API 线 |
| 阶段1·DF（本机） | UI 线（TestFX） | ✅* | ✅ 已执行 | ✅ 25/25 | — | attachments/test-reports/TEST-com.mathquestion.ui.MainViewMixedModeUiTest.xml | 需要交互式桌面会话 |
| 阶段1·DF（本机） | 跨 Feature 回归 | ✅ | ✅ 已执行 | ✅ 54/54 | — | 同上（全量 `mvn -o test`） | 项目只有一个测试套件，回归 = 全量 |
| **阶段1·DF** | **是否放行** | — | — | ✅ 放行 | — | — | 双 100%（API 29/29 + UI 25/25） |
| 阶段2·TF | — | — | ⬜ N/A | N/A | — | — | 项目无 TF 环境；`verify_stages` 按 Human 确认「记为本机环境单阶段」 |

> 执行数字（分母 42、五态、待豁免 0）单一信源 = `test-report.md`，由 `aggregate-test-report.js --stage DF` 机械生成。

---

## 主追溯矩阵（SC → TC → 实现位置 → 测试运行结果）

测试方法名即用例；用例显示名以 `TC-…` 开头并带分片后缀（如 `/paper-export/answer-export`），这是对账脚本认账的依据。surefire 通过 pom 里的 `usePhrasedTestCaseMethodName` 把显示名写进 junit。

### question-generation / grade-mixed-quiz

| SC | TC | 实现代码位置 | 测试运行结果 |
|----|----|------------|------------|
| SC-63 | TC-API-FUNCTIONAL-001 | `QuestionGenerator.generateGradeMixedBatch` + `GradeMixedQuizTest` | PASS |
| SC-63 | TC-API-BOUNDARY-001 | `QuestionGeneratorTest.testGenerateGradeMixedBatch`（9 个年级） | PASS |
| SC-64 | TC-API-FUNCTIONAL-002 | `GradeMixedQuizTest`（同种子复现、整十整百×一位数） | PASS |
| SC-63 | TC-UI-FUNCTIONAL-001 | `MainView` + `MainViewMixedModeUiTest.testMixed60Generate` | PASS |
| SC-64 | TC-UI-FUNCTIONAL-002 / 003 / 004 | `MainView.closeGradeMixedMode` + `testCloseSwitchAndBack` / `testSingleTypeAfterCloseSample` | PASS |

### paper-export / answer-export

| SC | TC | 实现代码位置 | 测试运行结果 |
|----|----|------------|------------|
| SC-23 | TC-API-FUNCTIONAL-001 / 002，TC-UI-FUNCTIONAL-001 | `Exporter.exportPages` + `ExporterTest` / `testSingleTermAnswerExport` | PASS |
| SC-24 | TC-API-FUNCTIONAL-003，TC-UI-FUNCTIONAL-002 | 同上 | PASS |
| SC-25 | TC-API-FUNCTIONAL-004，TC-API-BOUNDARY-001 / TC-API-BOUNDARY-005，TC-UI-FUNCTIONAL-003 | `Grade.mixedName` + `Exporter`（文件名） | PASS |
| SC-26 | TC-API-FUNCTIONAL-005，TC-API-BOUNDARY-002 / TC-API-BOUNDARY-004，TC-UI-FUNCTIONAL-004 | `DocxGenerator`（主副标题、页码） | PASS |
| SC-27 | TC-API-FUNCTIONAL-006 / TC-API-FUNCTIONAL-007，TC-UI-FUNCTIONAL-005 | `Exporter` + `DocxGenerator`（综合答案） | PASS |
| SC-28 | TC-API-FUNCTIONAL-008，TC-API-BOUNDARY-003，TC-UI-FUNCTIONAL-006 | 旧签名等价、单学期标题不变 | PASS |
| （EXT） | TC-API-EXCEPTION-001 | 导出目录无法创建时报错 | PASS |

### desktop-ui / grade-mixed-mode

| SC | TC | 实现代码位置 | 测试运行结果 |
|----|----|------------|------------|
| SC-50 | TC-UI-FUNCTIONAL-001，TC-UI-IDEMPOTENT-001 | `MainView.showCountInputPage` | PASS |
| SC-51 | TC-UI-FUNCTIONAL-002，TC-UI-BOUNDARY-001 | 综合标签 | PASS |
| SC-52 | TC-UI-FUNCTIONAL-003 | 结果页标签 | PASS |
| SC-53 | TC-UI-FUNCTIONAL-004，TC-UI-IDEMPOTENT-001 | 「关闭年级综合」按钮 | PASS |
| SC-54 | TC-UI-FUNCTIONAL-005 | 关闭后单学期出题 | PASS |
| SC-55 | TC-UI-FUNCTIONAL-006 | 单学期标签不变 | PASS |
| SC-56 | TC-UI-FUNCTIONAL-007 / TC-UI-FUNCTIONAL-008 | 返回 / ESC | PASS |
| SC-57 | TC-UI-FUNCTIONAL-012 | 预览弹窗标题 | PASS |

## Extension TC 矩阵

| TC | 实现代码位置 | 测试运行结果 |
|----|------------|------------|
| desktop-ui TC-UI-FUNCTIONAL-009（单学期无关闭开关、返回回题型页） | `testCloseSwitchAndBack` | PASS |
| desktop-ui TC-UI-FUNCTIONAL-010（再出一组题保持综合） | `testRegenerateKeepsMixed` | PASS |
| desktop-ui TC-UI-FUNCTIONAL-011（返回主菜单后改选单学期） | `testGenerateUsesMixedName` | PASS |
| desktop-ui TC-UI-EXCEPTION-001（非法题量不破坏综合状态） | `testInvalidCountKeepsMixedState` | PASS |

> 注：这里有 7 个 UI 场景方法被 19 个 TC 入口复用（每个 TC 一个入口，同一场景各自再跑一遍）。这样做是因为对账脚本要求「一个用例名只带一个 TC 编号」。代价是 UI 测试多跑约 2 分钟，没有放宽任何断言。

---

## 反向追溯

### 轴一 · 测试覆盖存在性

**结论**：无多余实现。本交付新增的产品代码只有 `MainView.rememberCountAndPages`（回填缺陷的修复），对应 SC-50 / SC-53（TC-UI-IDEMPOTENT-001）。

### 轴二 · 改动 ↔ 规格同步核对（advisory，不阻断门禁）

判定单元 8 条 | 已同步 7 / 漂移 1（已修）/ 无需同步 0 / 规格缺失 0 | 闭合 是 | 枚举对账 已闭合

| 改动位置 | 桶 / 归桶依据 | 对应规格元素 | 判定 | 建议 | 处置 |
|---|---|---|---|---|---|
| `MainView.java` 综合模式关闭/返回前记下题量页数 | product-source / `src/main/java` 下业务实现 | `desktop-ui/behaviors/grade-mixed-mode.gherkin#SC-53`、`ui/views/pc-count-input.md` | 漂移 (b)：规格与 Human 决定 GAP-001 写「保留上次填的值」，实现原先没做 | 在关闭/返回时保存合法的题量与页数 | 本交付内补 ✅ 回验通过（TC-UI-IDEMPOTENT-001 绿） |
| `Exporter.java` / `DocxGenerator.java` 综合文件名与标题 | product-source | `paper-export/behaviors/answer-export.gherkin#SC-25~SC-28` | 已同步 | — | — |
| `Grade.java` 综合名称 | product-source | `SC-25` / `SC-51` | 已同步 | — | — |
| `QuestionGenerator.generateGradeMixedBatch` | product-source | `question-generation/behaviors/grade-mixed-quiz.gherkin#SC-63/64` | 已同步 | — | — |
| `MainView.java` 关闭开关与返回 | product-source | `SC-53` / `SC-56` | 已同步 | — | — |
| `MainView.java` 综合模式标签 | product-source | `SC-51` / `SC-52` / `SC-55` | 已同步 | — | — |
| `MainView.java` 预览弹窗标题 | product-source | `SC-57` | 已同步 | — | — |
| `pom.xml` surefire 配置 | build-config | （无对应规格元素，不承载产品行为） | 已同步 | — | — |

**改判留痕**：本次无改判。

---

## 跨 Feature 回归

| Feature | 回归用例数 | 结果 | 说明 |
|---------|-----------|------|------|
| question-generation | 7 + 2 + 2（含 AllFeatures） | ✅ 全通过 | — |
| paper-export | 17（ExporterTest） | ✅ 全通过 | — |
| desktop-ui | 25（TestFX） | ✅ 全通过 | — |

---

## Bug 4 类分类（失败 TC 分流）

> 本表这一条失败**没有归档日志**（归档日志最早一次是 33 条全绿），失败现象与分类来自当时会话记录，不是可核对的归档证据；表中「实际是 100」等描述按会话记录转录。

| # | 失败 TC | SC | 失败摘要 | 分类 | 自信度（Tier） | 自动回环目标 |
|---|---------|----|--------|------|------------|------------|
| 1 | TC-UI-IDEMPOTENT-001（首轮） | SC-50 / SC-53 | 关闭综合再进入后，题量框应回填上次填的 50，实际是 100：题量和页数只在点「确 定」时才保存，点「关闭年级综合」/返回/ESC 退出时没保存 | 代码 bug | 0.9（Tier 1，规格与 Human 决定 GAP-001 明确写了回填） | implement：`MainView.java`（已修，见下） |

**修复**：`MainView.rememberCountAndPages` 在「关闭年级综合」和返回/ESC 退出综合模式前，读取输入框里合法的题量（1–200）与页数（1–50）并保存；不合法就保持原值，不弹提示。单学期路径与「确 定」校验路径没有改动。

## Flaky 处置

本次无 Flaky TC。

## 回环计数

| 项 | 值 | 说明 |
|----|-----|------|
| 本次回环轮次 `loop_count` | 1 | 会话记录中的 1 个代码缺陷（无归档日志），回 Implement 修复后重跑全绿；该计数是按会话记录填的，不是日志可证的数字 |
| 累计跨 stage 回环 | 1（G2 曾回退一次，之前已记录在 gate-events.md） | — |

- 第 0 轮（首跑）：33 条用例中 1 个失败 → 代码 bug → 回 implement（Human 在 verify 中选「回 Implement 修代码」）
  - **证据说明**：这一轮失败没有归档日志。`test-run-log.jsonl` 里最早的记录（06:38Z）是 33 条（generator 19 + model 1 + UI 13）全绿、`failed_cases` 为空，与「1 条失败」不一致。失败结论来自当时会话里的执行与 Human 的选择，不是可核对的归档证据；本报告不把它计入本轮通过或失败数字。可核对的事实是：修复代码（`MainView.rememberCountAndPages`）与规格回填要求一致，且 `TC-UI-IDEMPOTENT-001` 在归档的全量运行里通过。
- 第 1 轮（重跑）：54/54 通过，对账 42/42 通过

## UI 自修复 Summary

触发次数 N/A（本次没有脚本工程问题触发自修复循环，不生成附件）。

## loop_count 与自修复计数

| 计数字段 | 本次值 |
|---------|-------|
| `loop_count` | 1 |
| `self_heal_attempts_total` | 0 |
| `self_heal_scripts_healed` | 0 |
| `self_heal_scripts_escalated` | 0 |

---

## 本地 UI 决策（Step 3.7）

- **AI 询问时间**：2026-12-18（resume 之后、verify 开始时）
- **决策上下文呈现**：UI spec=有 / TF=无 / 本机框架=TestFX 已就绪 / AI 预判=可执行，但框架的本机 local-ui（Playwright）不适用于 JavaFX 桌面应用
- **用户决策**：跳过
- **决策依据**：用户回答「跳过，以 TestFX 为准」
- **替代方案**：TestFX 自动化界面测试 25 条全绿；SC-64（抽检题目属于所选题型）另做了两处核对：① 测试 `testSingleTypeAfterCloseSample` 抽 20 道题断言「整十整百数×一位数」；② 用 jshell 对 `generateGradeMixedBatch(3, 60)` 做过一次性抽查（60 题、无 `^`、同种子可复现）。jshell 那次不是可重复证据，只作参考
- **未做**：真机截图逐页走查、用 Word 打开导出文件目视检查。这两项由 docx XML 断言替代，未用真实 Word 渲染验证

---

## 自动化脚本存在性（框架 G4 硬闸要求，Verify 末尾补做）

框架要求测试设计里的每条 TC-API / TC-UI 都要有对应脚本（API 落 `tests/api/{功能}/`、UI 落 `tests/browser/{功能}/`）。本项目是 Java 桌面应用，没有 HTTP 接口也没有浏览器，42 条 TC 实际由 JUnit 与 TestFX 实现。为满足存在性要求，补了「薄包装」脚本，每条 TC 对应到实际承载它的 Java 测试类（对应关系取自归档 junit 的用例显示名）：

- `tests/api/question-generation/`、`tests/api/paper-export/`：Python 脚本，每条 TC-API 一个带 pytest 标记的函数，调 `mvn -o test -Dtest=<类>`，共 17 条。**本机没有 Python，这两个文件没有在本机执行过**，只能证明脚本存在与对应关系，不能证明它们能跑。
- `tests/browser/{question-generation,paper-export,desktop-ui}/`：node 脚本，调 `mvn -o test -Dtest=<类>`，覆盖 25 条 TC-UI。已真实执行 `question-generation` 那份：退出码 0，MainViewMixedModeUiTest 25 个用例 0 失败，BUILD SUCCESS（约 222 秒）。其余两份内容同构，未单独再跑。
- 包装脚本按「类」运行，不是按单条 TC 筛选；它们没有新增任何断言，验收证据仍是上文的 54 个用例结果。

另补原型还原度报告 `fidelity-pc-count-input.md`（人工对照，没有运行框架的网页比对工具，没有截图比对）：1 处差异（关闭按钮缺「✕」符号），已在 G4 问题中交 Human 裁定。

## 范围说明（SC-63 / SC-64 豁免、零实证场景、基线口径）

- **SC-63 / SC-64**：`decisions.md` 的「覆盖豁免」写明综合出题行为本交付不改（SC-63 无新接口承接；SC-64 的界面行为由参数输入页规格的「关闭年级综合」承接，同 SC-53 与 SC-54，出题层无新接口）。上面追溯矩阵里它们有 TC 映射并通过，是额外的验证，不改变豁免。SC-64（所抽题目属于所选题型）的真实证据只有 `testSingleTypeAfterCloseSample`（抽 20 题、断言「整十整百数×一位数」）加一次不可重复的 jshell 抽查，不是全量证明。
- **零实证场景**：`test-report.md` 固定段列出的零实证场景（SC-22、SC-48、SC-49、SC-60、SC-61、SC-62）分属导出试卷、生成结果页、初中随机变体三个存量行为文件，不在 D-004 范围内，不算本交付漏测。
- **基线口径**：上面执行台账「基线 19/19」指 Implement 阶段 HEAD 已提交的 19 条用例，不含当时工作区里已有的界面与年级名称用例；归档日志里更早的一次全量是 33 条。本轮可核对的数字只有 54 条（JUnit 29 + TestFX 25）。
- **矩阵里的 TC-UI-FUNCTIONAL-004（paper-export 分片，显示名「Word 中查看综合试卷标题」）**：实际是对 docx 内部 XML 的断言，不是用真实 Word 打开目视检查，详见下方「本地 UI 决策」的「未做」。
- **复用入口**：SC-56 的「返回」与「ESC」（TC-UI-FUNCTIONAL-007 / 008）以及「单学期无关闭开关」（TC-UI-FUNCTIONAL-009）都复用 `testCloseSwitchAndBack` 这一个大场景，任一断言失败会让这几条一起变红；三种退出方式的覆盖是真实存在的，但没有各自独立隔离。

## Real-world 同类问题前置检查

本交付触碰的真实外部路径只有两类：本机文件系统（导出 docx 到磁盘、偏好设置写入）和 JavaFX 真实窗口与鼠标事件；没有 CLI、IPC、网络服务。

| 路径 | 实测方式 | 命令与结果 |
|---|---|---|
| 导出 docx 真实落盘（综合与单学期文件名） | TestFX 走真实界面生成，到临时目录用 `File.exists` 断言「七年级综合_口算题.docx」「七年级综合_答案.docx」「三年级上册_口算题.docx」；docx 内标题解包断言 XML | `mvn -o test`，退出码 0，`Tests run: 54, Failures: 0, Errors: 0, Skipped: 0`，`BUILD SUCCESS`，耗时 271 秒（2026-12-19 本机重跑，与归档报告同为 54 条；这次控制台输出没有归档，退出码与耗时是自述，可复跑核对） |
| 偏好设置写入与恢复（`custom_output_dir`） | 测试前写临时目录、结束恢复；由同一轮 TestFX 运行覆盖 | 同上；未单独检查本机注册表残留 |
| JavaFX 真实窗口、点击、ESC | TestFX `ApplicationExtension` 在交互式桌面会话里真实点击与按键 | 同上，25 条界面用例，单类耗时约 225 秒 |
| 用真实 Word 打开导出文件 | **未实测**：本机没有做目视检查。阻塞原因：没有自动化手段读取 Word 渲染结果。已由 docx 内部 XML 断言代替，字体与排版观感未验证 | 无命令；已在「本地 UI 决策」披露 |

## 披露（流程之外的改动，请 Human 过目）

1. **`test-plan.md` 提前生成**：我误把 `generate-test-plan.js --help` 当帮助执行，脚本没有识别 `--help` 而直接写了 `test-plan.md`（42 条 TC，分母 hash `79f72d4b…`）。内容正确，但是是在 Human 确认 test-plan 预览之前落盘的。已保留，没有回滚。
2. **`pom.xml` 加了 surefire 配置**：`usePhrasedTestCaseMethodName`，让 junit 里的用例名带上 `@DisplayName`（含 TC 编号），否则对账脚本会把 42 条全部判成「未执行」。这是对账需要的测试基础设施改动，不影响产品行为。
3. **新增 35 条测试**：原有 19 条之外，补了 11 个缺口用例和各 TC 的单编号入口，使每条 TC 都有可对账的自动化证据。按 G3 的 Q5 决定，测试文件保留在仓库里。
4. **有一次误开 worktree**：我曾无参数调用 EnterWorktree，建了 `.claude/worktrees/linear-squishing-orbit` 与分支 `worktree-linear-squishing-orbit`，已全部删除（`git worktree list` 只剩主仓和 D-004）。

## 结论

全通过 → 待 G4 审查。42/42 条 TC 通过，待豁免清单为空，缺凭据无，回环 1 轮（已修；该轮失败无归档日志，来自会话记录）。

## 缺凭据归因

### 缺凭据归因固定段（机械产出——生成器 credential-fixed-section，勿手改）

- 数据源指纹：8b3dce724e340acb29f258fe0285f4c47e83d6fd104471b421e9c06f51943a0e

- 归因条目：无（本轮无缺凭据未执行项）

- declared-gap：无

---

## 信源清单

<!-- sources-manifest:begin -->
### D-004-fix-grade-mixed-mode @ 2026-12-19

- specs：`sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin#SC-50 ~ SC-57`
- specs：`sdlc/specs/features/paper-export/behaviors/answer-export.gherkin#SC-23 ~ SC-28`
- specs：`sdlc/specs/features/question-generation/behaviors/grade-mixed-quiz.gherkin#SC-63`、`#SC-64`
- specs：`sdlc/specs/features/paper-export/contracts.md#DOCX 固定文本与版式常量`
- specs：`sdlc/specs/features/desktop-ui/ui/views/pc-count-input.md#路由与字段映射`、`sdlc/specs/features/desktop-ui/ui/views/pc-preview-dialog.md#路由与字段映射`
- code：`src/main/java/com/mathquestion/ui/MainView.java:454-510`、`src/main/java/com/mathquestion/ui/MainView.java:675`、`src/main/java/com/mathquestion/model/Grade.java:62`
- 其他：三个 Feature 的 `test/*/test-cases.md`、`sdlc/deliveries/D-004-fix-grade-mixed-mode/test-plan.md`、`test-report.md`、`attachments/test-reports/`（junit 与执行日志）
<!-- sources-manifest:end -->

---

<!-- Delivery ID：D-004-fix-grade-mixed-mode | Feature：question-generation, paper-export, desktop-ui | 执行环境：local | 验收执行于：2026-12-19 15:03 -->
