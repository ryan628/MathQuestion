---
checkpoint: code-review
delivery: "D-004-fix-grade-mixed-mode"
antipatterns_checked: "10/10"
dimensions_checked: "8/8"
traps_scanned: "5/5"
issues_critical: 0
issues_high: 0
issues_medium: 1
report_timestamp: "2026-12-18T15:47:10Z"
confidence_filter:
  threshold: 80
  candidates_total: "3"
  kept_total: "1"
  filtered_total: "2"
  evaluation_decision: "C"
---

# Code Review Report — D-004-fix-grade-mixed-mode

> implement 阶段二产物。状态值约定：PASS / FAIL / N/A。
> 评审范围：`fa7c00e..HEAD` 的 8 个任务提交，生产代码 4 个文件（`Grade` / `DocxGenerator` / `Exporter` / `MainView`），测试 3 个文件，`pom.xml` 加 TestFX。

## 1. Antipatterns 快检（10 类反模式）

| # | 类别 | 状态 | 命中位置 | 修复 commit |
|---|------|------|---------|------------|
| 1 | 多租户隔离 | N/A | 单机桌面应用，无租户概念 | — |
| 2 | 服务层架构一致性 | N/A | 无服务层；改动沿用既有「模型 / 生成器 / 界面」分层，新增逻辑都落在原有类里 | — |
| 3 | DTO/VO 命名约定 | N/A | 无 DTO | — |
| 4 | 错误码 vs 错误消息 | N/A | 无错误码体系；沿用既有 `showAlert` 文案 | — |
| 5 | i18n 硬编码检测 | N/A | 本产品仅中文界面，无多语言机制，新增文案与现有写法一致 | — |
| 6 | 跨页面状态管理 | PASS | `MainView.closeGradeMixedMode`：关闭开关、「返 回」、ESC 都统一清 `gradeMixedMode` 再回首页；`testCloseSwitchAndBack` 三条路径各自断言已退出综合模式 | — |
| 7 | HTTP 方法 vs 参数方式 | N/A | 无 HTTP | — |
| 8 | Java 时间类型 | N/A | 无时间处理 | — |
| 9 | 并发安全 | PASS | 全部界面改动在 JavaFX 应用线程内，无新增共享可变状态 | — |
| 10 | 前端性能 | N/A | 无 Web 前端；界面只多一个按钮 | — |

## 2. 8 维度审查

| 维度 | 状态 | 命中位置 | 修复 commit |
|------|------|---------|------------|
| 安全（注入/XSS/认证/敏感数据） | PASS | 文件名前缀只来自 `Grade` 枚举常量（`Grade.java:getMixedName`），无用户输入拼路径；无外部输入进入 shell | — |
| 边界条件（空值/溢出/并发/极端输入） | PASS | 综合模式 `type` 传 null 已被 `testMixedModeFileNames` / `testMixedModeDocxTitles` 证明空值安全；`getMixedName` 越界退回数字写法 | — |
| API 契约对齐（与 contracts.md 一致） | PASS | `gradeMixed` 末位布尔参数、旧签名等价 `false`，与 `paper-export/contracts.md` 年级综合传入方式一致；文件名与标题文本与常量表一致 | — |
| 不变量遵守（_index.md 不变量表） | PASS | desktop-ui INV-002/003/005/006、paper-export INV-001/003/004 均保持成立且有测试守护（9 个综合入口、答案可选、多页副标题带页码）；question-generation 不变量未触碰 | — |
| 实体约束对齐（entities.md / states.md） | N/A | 本项目无持久化实体 | — |
| 错误处理（错误码覆盖/异常传播/用户提示） | PASS | `getMixedName` 兜底并记日志；导出失败仍走既有 `showAlert("导出文件失败…")` | — |
| 依赖（未声明/循环/版本锁定） | PASS | 仅新增 `org.testfx:testfx-junit5:4.0.18`，`test` 范围、版本固定，不进 fat JAR；本机离线可构建 | — |
| 架构一致性（分层/模块边界/依赖方向） | PASS | 依赖方向 UI → 生成器 → 模型不变；旧签名保留并转调新重载，三个旧调用方无需改动 | — |
| 代码质量（命名/复杂度/重复/SOLID） | PASS | 新增方法都很短；`gradeMixed ? A : B` 分支各一处，没有引入平行 helper；实现过程中误删过一处既有空格，已在提交前还原，最终 diff 不含无关改动 | — |
| 测试质量（覆盖率/Mock/边界 Case/Scenario 绑定） | PASS | 新增 8 个用例，不使用 mock：真实写 docx、真实起界面、真实点击；每个用例头注释写 `covers: SC-xx`；红灯均先于实现、且原因与要修的缺陷一致 | — |

## 3. Engineering-Traps（5 类陷阱）

| 类 | 状态 | 命中位置 | 修复 commit |
|----|------|---------|------------|
| 1. 框架边界 | PASS | `ApplicationExtension` 的 `@Start` 先于 `@BeforeEach`，因此偏好设置必须在 `@Start` 里、构造 `MainView` 之前改（已按此实现并注释） | — |
| 2. 精度序列化 | N/A | 无 | — |
| 3. 占位硬编码 | PASS | 「全册综合」是规格明确的固定文案，已抽成常量 `MIXED_SUB_TITLE`；其余无占位值 | — |
| 4. 异步并发 | PASS | 界面用例的点击后一律轮询等待页面切换，不靠固定睡眠；模态预览弹窗在界面线程里 `hide()` 后才继续 | — |
| 5. 部署配置 | N/A | 无部署配置变更；TestFX 只在 `test` 范围 | — |

---

## Issue 详情（仅当含 FAIL 项）

### CRITICAL（必须 = 0 才能视同 passed）

（无）

### HIGH

（无）

### MEDIUM

**CR-001 界面自动化用例必须有交互式桌面，`mvn test` 在无桌面环境会失败**

- 位置：`src/test/java/com/mathquestion/ui/MainViewMixedModeUiTest.java`（全类，用 TestFX 真实鼠标点击）。
- 现象：本机（有桌面会话）全绿；该类依赖真实显示器与鼠标，无桌面的环境（服务器 CI、没有登录会话的远程执行）预期无法运行。**这一点未在无桌面环境实测，属推断。**
- 为什么要告知：G3 题集列出的 TestFX 代价是「新增测试依赖、任务从 7 个变 8 个、界面测试按文字找控件」，没有写这一条。
- 另一个相关事实：加上界面用例后，整套 `mvn test` 本次实测 160 秒（界面类本身约 1 分钟），此前是十几秒。
- 处置：不阻塞本交付（G3 已选 TestFX 覆盖全部界面场景）；交给 G4 由 Human 决定是否接受。若日后要进无桌面的 CI，需要补 Monocle 无头方案或把界面用例分到单独的测试分组。

---

## 4. Confidence Filter Summary

| threshold | candidates_total | kept_total | filtered_total | evaluation_decision |
|-----------|------------------|------------|----------------|---------------------|
| 80 | 3 | 1 | 2 | C |

| issue_id | category | severity_candidate | location | confidence_score | final_status | confidence_reason |
|----------|----------|--------------------|----------|------------------|--------------|-------------------|
| CR-001 | dimension（测试质量） | medium | MainViewMixedModeUiTest.java 全类 | 80 | kept | 代码里确为真实鼠标点击、本机必须有桌面才跑得过；「无桌面环境会失败」是推断，故只给到阈值 |
| CR-002 | trap（部署配置） | medium | MainViewMixedModeUiTest.java `start` / `restorePref` | 40 | filtered | 测试进程若被强杀，偏好设置 `custom_output_dir` 会残留指向已删除的临时目录，而 `loadSavedOutputDirectory` 的 `mkdirs` 会把它重建出来。但这是 G3 的 ADR-04 经 Human 选定的隔离方案并已列为代价，属已接受风险，故降分；用例结束与整个类结束都会恢复 |
| CR-003 | dimension（边界条件） | medium | DocxGenerator.java `generateQuestionDocxPages`（`grade` 为 null 时 `grade.getTitleName()` / `getMixedName()` 抛 NPE） | 30 | filtered | 既有行为：旧代码 `grade.getTitleName()` 同样会抛 NPE，本次新增分支没有让它变差，也没有任何调用方传 null；属既有问题，不在本次范围 |

> 低置信候选不得静默丢弃。以上 CR-002、CR-003 已在此留档。

---

## 自检

- [x] antipatterns 表 10 项全标 PASS / FAIL / N/A
- [x] 8 维度审查表 10 行全标 PASS / FAIL / N/A
- [x] traps 表 5 项全标 PASS / FAIL / N/A
- [x] Confidence Filter Summary 已填写，且 `filtered_total` 项不计入 `issues_critical/high/medium`
- [x] 每个候选 issue 均有 `confidence_score`、`confidence_reason`、`final_status`
- [x] frontmatter `issues_critical: 0`
- [x] FAIL 项有对应 Issue 详情段 + 修复 commit ref（本次无 FAIL 项）
- [x] frontmatter `report_timestamp` 已填 ISO-8601


## 信源清单

<!-- sources-manifest:begin -->
### D-004-fix-grade-mixed-mode @ 2026-12-18

- specs：`sdlc/specs/features/desktop-ui/_index.md#不变量`、`sdlc/specs/features/paper-export/_index.md#不变量`、`sdlc/specs/features/question-generation/_index.md#不变量`
- specs：`sdlc/specs/features/paper-export/contracts.md#DOCX 固定文本与版式常量`
- code：`src/main/java/com/mathquestion/model/Grade.java`（`getMixedName`）
- code：`src/main/java/com/mathquestion/generator/DocxGenerator.java`（两个 `gradeMixed` 重载）
- code：`src/main/java/com/mathquestion/generator/Exporter.java`（`exportPages` 最全重载）
- code：`src/main/java/com/mathquestion/ui/MainView.java`（输入页、结果页、预览弹窗、`closeGradeMixedMode`、`executeGenerate`）
- code：`src/test/java/com/mathquestion/ui/MainViewMixedModeUiTest.java`
<!-- sources-manifest:end -->
