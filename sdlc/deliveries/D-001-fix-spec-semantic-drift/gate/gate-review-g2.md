# G2 审查 — D-001-fix-spec-semantic-drift

> 说人话：这次只是把规格文档对齐到已经合并的代码（题型数量、默认导出目录、macOS 打开文件、macOS 打包说明），不改任何产品代码；需要确认的是更新后的行为契约是否完整、准确，可以当作后续任务与验收的依据。

## 本次改动

读 `sdlc/specs` 做增量交付或验收的维护者与 AI 协作者，会遇到规格仍写「130 种题型」「默认导出目录固定为 `C:\口算题`」「只用 Desktop API 打开文件」「没有 macOS 打包说明」的问题，与已经合并的代码（133 种题型、按操作系统解析默认目录、macOS 使用 `open` 命令、`package-mac.sh` 打包）不一致。改后规格回到与代码一致的状态：

- 题型 130 → 133：新增 G7T2_7（七年级下学期综合练习）、G8T1_6（八年级上学期综合练习）、G8T2_6（八年级下学期综合练习）三个综合练习题型，行为场景 SC-60 ~ SC-62 描述其随机抽取本学期子题型；各层计数与学期分布同步为 133
- 默认导出目录按操作系统解析：Windows 为 `C:\口算题`，其他系统为用户主目录下的 `口算题`；行为场景 BH-06（Windows）+ SC-22（非 Windows）覆盖两条分支
- 打开文件：macOS 走 `open` 命令（SC-48），非 macOS 走 Desktop API（BH-25）或不支持时提示（BH-26），打开过程抛异常统一弹窗提示（SC-49）；契约、视图与架构说明同步
- macOS 打包：`package-mac.sh` 用 jpackage 构建 `.app`/`.dmg`，缺 `app.icns` 时由 `sips`/`iconutil` 从 `app.png` 生成仓库根 `app.icns`；`system.md` 技术栈行记录

影响面为 26 个 `sdlc/specs/**` 文档，无产品代码 / 测试文件改动（`test_surface: none`）。变更清单见 [本交付变更清单](../_index.md)。

## 尚未确认的问题

- 无阻断项。规格更新已通过 L1 机械检查（0 命中）、L2 独立只读冷审（4 镜头；4 条发现均已修订回写，F-005 经复验为 fixed-attested 收敛态）与 spec-reviewer 审查（6 个 gherkin 文件、50 个场景格式/语义合规，0 违规）。
- 自审缺口：当前宿主为单模型会话，无 L3 跨家族外部校准（已在 dossier gaps 呈现）。
- 信源抽查：scope.md 抽 3 条断言均一致（133 题型枚举 / Exporter 按 OS 解析默认目录 / MainView macOS `open` 分支）。
- 计数说明：冷审补入 SC-49（打开异常提示）后 desktop-ui 场景总数为 49，较 G1 stories AC-1 中预估的 48 多 1，属既有代码异常分支的行为完整性补全，非需求扩大。

## 影响决定的问题

完整问题、选项、推荐与理由见题集 `gate/questions-g2.json`（终端与正式审核页读取同一份）。

## 依据

- 交付范围与 AC 映射：[scope.md — 包含（In Scope）](../scope.md)
- 需求来源：[stories.md — US-01 / US-02 / US-03](../../../backlog/fix-spec-semantic-drift/stories.md)
- 133 题型契约：[question-generation/contracts.md — QuestionType 各学期题型数量](../../../specs/features/question-generation/contracts.md)
- OS 默认导出目录契约：[paper-export/contracts.md — Exporter.DEFAULT_EXPORT_DIR](../../../specs/features/paper-export/contracts.md)
- macOS 打开分支与异常场景：[desktop-ui/behaviors/generate-result-page.gherkin — SC-48 / SC-49](../../../specs/features/desktop-ui/behaviors/generate-result-page.gherkin)
- 架构与打包说明：[architecture/system.md — 技术栈 / 外部依赖](../../../specs/architecture/system.md)
- 变更清单：[_index.md — 本交付变更清单](../_index.md)

<!-- changes:auto -->
