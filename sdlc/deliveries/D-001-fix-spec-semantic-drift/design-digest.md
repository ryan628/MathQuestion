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
| specs 残留位置 | 130 / 一百三十、默认目录、打开分支、打包说明共约 26 个 specs 文档（逐文件行号见 backlog 条目「漂移证据」） | `sdlc/backlog/fix-spec-semantic-drift/_index.md`「漂移证据」 |

## 3. 核心改法 `[design]`
<!-- review-section: approach -->

<!-- placeholder:design — 按用户操作或执行步骤讲做法、理由、谁得到收益和谁承担代价、依赖是否可用及怎样验证，派生自 decisions.md + tasks.md。必要的 SQL/API/字段名说明与本次选择的关系；具体待选项只在 Gate 题集中维护 -->

## 4. 修改位置与任务 `[design]`
<!-- review-section: implementation -->

<!-- placeholder:design — 仅在详情阅读。填写涉及部分 / 文件 / 修改内容 / 对应任务；派生自 tasks.md。文件和任务用具名链接，默认核心改法须已说清步骤和影响，不让审核人靠表格拼出方案 -->

| 涉及部分 | 文件 | 修改内容 | 对应任务 |
|---|---|---|---|

## 5. 实施前需确认的事 `[design]`
<!-- review-section: open-items -->

<!-- placeholder:design — 还缺什么证据、可能影响什么、谁如何补齐；影响当前决定的项同时写入 Gate 正文的可见风险段，不藏在详情 -->

## 6. 本次不做 `[define 初版 → design 定稿]`
<!-- review-section: scope -->

派生自 `scope.md`「不包含」：不改产品代码（`src/**`）与测试；不修复 `/sdlc:resync` 自动语义分类的缺陷；不重写未受上述漂移影响的规格内容；不处理其他未识别漂移（发现则另立 backlog）。

## 7. 验证结论 `[verify]`
<!-- review-section: verification -->

<!-- placeholder:verify — 对照约定写实际结果、实测环境与证据链接、失败项及未验证范围会影响什么，派生自 validation-report；历史结果不算本轮执行 -->

## 8. 发布要点 `[deliver]`
<!-- review-section: release -->

<!-- placeholder:deliver — 发布什么、谁受影响、先满足哪些条件、失败后怎样恢复及恢复的代价，派生自 release-plan；未满足条件保持可见 -->

---

> 内容派生自本交付既有产物，不新增事实；按需展开的依据与概要使用同一审核版本。
