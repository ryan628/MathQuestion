<!-- design-digest · 交付级设计摘要（正式审核页的方案概要输入）· define 首产时实例化，各阶段填 owner 段 -->
<!-- 就绪信号：填完本段内容后【删除对应 placeholder 注释】——write-guard 按 Gate 校验 owner 段 marker 已清且非空白 -->
<!-- 内容纪律：只派生自本交付既有产物（scope/coverage/decisions/tasks/validation-report/release-plan），不新增事实、不做新代码调查 -->
<!-- review-section 是稳定的显示标记，必须保留；只删除已填段的 placeholder。默认内容分工与引用写法见 ${PLUGIN_DIR}/templates/gate-review/inline-digest.md。 -->

# 设计摘要 · D-001-fix-spec-semantic-drift

> 本文提供方案概要，正式审核将其与 Gate 正文、题集、依据冻结在同一页；正式决策以该固定版本为准。

- 类型：纯规格文档追平（编辑 `sdlc/specs/**` 文档，无代码/新表/新 endpoint/架构变更）
- 段落 owner：`[define]` → `[design]` → `[verify]` → `[deliver]`（各阶段填自己的段，填完删该段 placeholder 注释）

## 1. 需求摘要 `[define]`
<!-- review-section: requirements -->

`sdlc/specs` 落后于已合并代码：题型仍写 130（实际 133，含 3 个综合练习题型）、默认导出目录仍写死 `C:\口算题`（实际按 OS 解析）、打开文件只描述 Desktop API（实际 macOS 优先 `ProcessBuilder("open", path)`，打开异常有统一提示）、macOS 打包脚本 `package-mac.sh` 与仓库根 `app.icns` 未入规格。读 specs 做增量交付或验收的维护者/AI 协作者会被旧值误导。本次只改规格文档，把上述内容对齐代码现状并让各层计数自洽（题型合计 133），改后 spec 重新成为可信真相源。

## 2. 已核实的现有情况 `[define]`
<!-- review-section: current-facts -->

| 核查对象 | 已确认的情况 | 依据 |
|---|---|---|
| 题型枚举与分发 | `QuestionType` 含 133 个常量（新增 G7T2_7 / G8T1_6 / G8T2_6 为综合练习题型，随机抽本学期子题型）；`generateSingle` switch 分发 | `src/main/java/com/mathquestion/model/QuestionType.java:179,189,199`；`src/main/java/com/mathquestion/generator/QuestionGenerator.java:1394,1469,1547` |
| 默认导出目录 | `DEFAULT_EXPORT_DIR = resolveDefaultExportDir()`：`os.name` 含 windows → `C:\口算题`，其他 → `user.home/口算题` | `src/main/java/com/mathquestion/generator/Exporter.java:17-25` |
| 打开文件 | `openFileInDesktop`：`os.name` 含 mac → `ProcessBuilder("open", path)`；否则 `Desktop.isDesktopSupported()` → `Desktop.open`；否则 Alert 提示；异常统一 catch → 「打开失败」Alert | `src/main/java/com/mathquestion/ui/MainView.java:724-737` |
| macOS 打包 | `package-mac.sh` 用 jpackage 构 `.app`/`.dmg`；缺 `app.icns` 时由 `sips`/`iconutil` 从 `src/main/resources/icons/app.png` 生成仓库根 `app.icns` | `package-mac.sh`；仓库根 `app.icns` |
| specs 残留位置 | 130 / 一百三十、默认目录、打开分支、打包说明共 27 个 specs 文档（逐文件行号见 backlog 条目「漂移证据」） | `sdlc/backlog/fix-spec-semantic-drift/_index.md`「漂移证据」 |

## 3. 核心改法 `[design]`
<!-- review-section: approach -->

采用「规格文档追平 + 静态核对」方案，不触碰产品代码与测试：以已合并代码为唯一事实来源（`QuestionType` 133 常量 / `Exporter.resolveDefaultExportDir` / `MainView.openFileInDesktop` / `package-mac.sh`），在 Delivery 分支内完成 27 个 specs 文档修订（行为契约已在 Define 完成并 G2 锁定）。编号策略：历史 BH 编号保持不动，新增场景按 Feature 最大序号续编并使用 SC 前缀（SC-60~SC-62 / SC-22 / SC-48 / SC-49）。验收由 `test_surface: none` 豁免四件套：T1 静态一致性核验（6 条机械断言：src 未改 / 27 文件 / 逐学期计数 / grep 旧值 / 索引计数 / 关键字）+ T2 `mvn test` 回归基线（8 用例）。代价：无自动化脚本守护规格文本，内容正确性依赖 L2 冷审、spec-reviewer 与本交付静态核对及人工 G2/G3 审查。文档类 AC 的原文出处见 `scope.md`「AC 映射说明」。

## 4. 修改位置与任务 `[design]`
<!-- review-section: implementation -->

| 涉及部分 | 文件 | 修改内容 | 对应任务 |
|---|---|---|---|
| specs 一致性 | `sdlc/specs/**`（27 个文档，清单见交付变更清单） | 133 计数 / OS 默认目录 / macOS 打开与异常 / 打包说明 | T1 |
| 回归基线 | `src/test/java/com/mathquestion/generator/QuestionGeneratorTest.java`、`AllFeaturesVerificationTest.java`（只读） | 运行 `mvn test` 确认 8 用例全绿（无代码改动） | T2 |

## 5. 实施前需确认的事 `[design]`
<!-- review-section: open-items -->

- 无待确认的架构/技术选择；唯一 scope 调整（SC-49 补场景使 desktop-ui 计数 48→49）已在 `scope.md` 显式说明并经 G2 审查确认。
- 实施前核对：T1 的 grep 核验以本分支当前 specs 文本为准；如发现漏改则回退 G2 补 spec 后再继续。
- 未纳入范围：`CLAUDE.md` 等仓库说明中的旧计数（不在 stories AC 内），留待后续 backlog 观察。

## 6. 本次不做 `[define 初版 → design 定稿]`
<!-- review-section: scope -->

派生自 `scope.md`「不包含」：不改产品代码（`src/**`）与测试；不修复 `/sdlc:resync` 自动语义分类的缺陷；不重写未受上述漂移影响的规格内容；不处理其他未识别漂移（发现则另立 backlog）。design 定稿复核：范围无变化。

## 7. 验证结论 `[verify]`
<!-- review-section: verification -->

**结论**：通过（df 本机验证，无 TC 分母；`test_surface: none` 纯规格文档交付）。详细证据见 `validation-report-df-20261217-1013.md`。

| 验证项 | 实测环境/命令 | 结果 | 证据锚点 |
|---|---|---|---|
| T1 静态一致性核验 | 2026-12-17 10:51 本机归档脚本 `t1-static-verify.js`（git diff / 枚举计数 / specs grep / 逐文件 OS 默认目录·macOS 打开·计数断言 / behaviors 计数） | 6 组断言全 PASS（`failed=0`），退出码 0 | `validation-report-df-20261217-1013.md`「当前 Feature 验证」§1 |
| T2 回归基线 | 2026-12-17 10:13 本机 `mvn test` | `Tests run: 8, Failures: 0, Errors: 0` / `BUILD SUCCESS` | `validation-report-df-20261217-1013.md`「当前 Feature 验证」§2 |

- 失败项：无（loop_count=0，Flaky 0）。
- 反向追溯：轴一无多余实现（`src/` + `src/test/` 相对 `7b0fe6b` 零 diff）；轴二判定单元 0 条（本交付无产品源码改动，改动全在 `sdlc/specs/**` 规格层）。
- 未验证范围及影响：无部署环境与 API/UI 运行时测试面（纯文档交付）；Step 3.7 本地 UI 已询问 Human 并选择跳过，以 T1 静态核对 + Human G4 规格差异审查替代。无遗留缺口；`CLAUDE.md` 等仓库说明旧计数仍不在本次范围（见 §5）。

## 8. 发布要点 `[deliver]`
<!-- review-section: release -->

**发布什么**：仅 `sdlc/specs/**` 27 个规格文档追平已合并代码（题型 133、默认导出目录按 OS 解析、macOS 打开分支与异常提示、macOS 打包说明），不改产品代码（`src/` 零 diff），运行时零影响。

**谁受影响**：无运行时用户影响；后续读 `sdlc/specs/` 做交付/验收的维护者与 AI 协作者获得与代码一致的规格真相。

**先满足哪些条件**：
- 已完成：G4 通过（验证报告 `validation-report-df-20261217-1013.md`；T1 6 组逐文件断言 PASS、T2 `mvn test` 8/8 PASS；L2 冷审 F-001 已修复）；ops-checklist 收口 `has_ops_actions: false`（无运维侧上线动作）；无数据库/配置变更；无部署物。
- 待确认：G5 Human 确认合入 main（本页决策）。

**失败后怎样恢复及代价**：合并后发现规格语义错误 → 若已执行收尾账本/backlog 提交，先 `git revert` 收尾提交，再 `git revert -m 1 <merge-commit>` 撤销合并并推送 main；无数据库/线上状态需恢复，耗时 < 10 分钟；若需修正而非回滚，按正常 SDLC 新开缺陷条目处理。

**灰度发布**：不需要——纯规格文档变更（`src/` 零 diff、无部署物、无运行时行为变更），无分批放量对象，合并推送即更新文档真相层。

**发布方式**：G5 通过后 feature branch `D-001-fix-spec-semantic-drift` `--no-ff` 合入 `main` 并推送；收尾账本、backlog 归档作为 main 上独立提交；不调用部署 skill、不执行线上部署（部署由 CI/CD 接管，本交付无部署物）。

---

> 内容派生自本交付既有产物，不新增事实；按需展开的依据与概要使用同一审核版本。
