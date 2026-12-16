# G3 审查 — D-001-fix-spec-semantic-drift

> 说人话：这次交付只改规格文档、不改代码。方案关键就三件事：历史场景编号不重排只续编新 SC 编号、因为无运行时测试面所以不写自动化脚本而用静态核对 + `mvn test` 回归基线验收、任务只有核验两步。要确认的是这套做法和验收安排是否靠谱，能否作为实施蓝图。

## 本次改动

本次交付把 `sdlc/specs/**` 的 27 个文档对齐到已合并代码（题型 133、默认导出目录按 OS、macOS 打开与异常、macOS 打包说明），行为契约已在 G2 锁定。Design 阶段补充了技术决策、契约增量与任务计划：

- 决策：`decisions.md` 记录 3 条 ADR——ADR-01 编号策略（保留历史 BH 编号，新增场景延续 Feature 最大序号用 SC 前缀：SC-60~62 / SC-22 / SC-48 / SC-49）；ADR-02 `test_surface: none` 纯文档交付豁免四件套，以静态核对 + `mvn test` 验收；ADR-03 G2 冷审补入 SC-49 打开异常场景（desktop-ui 计数 48→49）
- 契约：`contracts.md` 汇总三个 Feature 契约增量（QuestionType 133、`Exporter.DEFAULT_EXPORT_DIR` 按 OS 解析、`outputDirectory` 默认值与打开失败提示触发条件）；无新增端点/字段
- 任务：`tasks.md` 两条可并行任务——T1 静态一致性核验（6 条机械断言：`src` 未改、specs 27 文件、逐学期枚举计数、grep 旧值/中文数字、索引计数 62/22/49、关键字检查）、T2 `mvn test` 回归基线（8 用例）

代价：无自动化脚本守护规格文本，内容正确性依赖 L2 冷审、spec-reviewer、静态核对与人工审查。

## 尚未确认的问题

- 无阻断项。自审 L1 机械检查 0 命中；L2 独立只读冷审 4 条发现（T1 验证力度 / `src` 未改核验 / 26→27 文件数 / T1 落点依据不全）已修订回写，F-001（覆盖场景差集说明）经复验 fixed-attested 收敛。
- 自审缺口：当前单模型宿主无 L3 跨家族外部校准（已在 dossier gaps 呈现）。
- 信源抽查：`decisions.md` / `tasks.md` 抽 4 条断言全部一致（SC-49 / SC-60~62 编号 / 133 分布 / 8 用例）。
- 复用的功能是否可用：n/a（本交付无复用/消费既有组件的主张）。
- 改动位置与范围：T1/T2 落点依据三要素齐全（定位方式均为 spec 锚点 → 代码落点追踪链）；scope In Scope 条目均附需求原文出处，0 项 scope 扩大待确认。
- 流程分支/跨服务交互：无（`flow_diagrams_waived: true`）。
- 测试设计：`test_surface: none` 豁免四件套；由 T1 6 条机械断言 + T2 `mvn test` 承担验收。

## 影响决定的问题

完整问题、选项、推荐与理由见题集 `gate/questions-g3.json`（终端与正式审核页读取同一份）。

## 依据

- 交付范围与 AC 映射：[scope.md — 包含（In Scope）](../scope.md)
- 技术决策 ADR：[decisions.md — ADR-01 / ADR-02 / ADR-03](../decisions.md)
- 任务计划与验证断言：[tasks.md — T1 / T2](../tasks.md)
- 契约增量：[contracts.md — 契约变更总览](../contracts.md)
- 方案摘要：[design-digest.md — 核心改法 / 修改位置与任务](../design-digest.md)
- 上游需求：[stories.md — US-01 / US-02 / US-03](../../../backlog/fix-spec-semantic-drift/stories.md)

<!-- changes:auto -->
