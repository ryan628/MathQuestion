# G5 审查 — D-001-fix-spec-semantic-drift

> 说人话：这次交付只改规格文档、不改产品代码，合入后不会影响程序运行，只让 `sdlc/specs/` 重新和代码对上（题型 133、默认导出目录按系统、macOS 打开分支与失败提示、macOS 打包说明）。验证已在 G4 通过；这里要确认是否同意把它合入 main（G5 通过即执行合入），以及是否接受没有灰度发布（纯文档无部署物）。

## 本次改动

合并内容 = 交付分支 `D-001-fix-spec-semantic-drift` 相对基准 `7b0fe6b` 的已审变更：
- `sdlc/specs/**` 27 个规格文档追平已合并代码：题型 130→133（新增 G7T2_7 / G8T1_6 / G8T2_6 与 question-generation SC-60~SC-62）、`Exporter.DEFAULT_EXPORT_DIR` 按 OS 解析（paper-export 拆分 BH-06 / SC-22）、desktop-ui 补 macOS `open` 分支 SC-48 与打开失败提示 SC-49、`architecture/system.md` 补 `package-mac.sh` / `app.icns` 打包说明；
- 交付记录与审核产物（`sdlc/deliveries/D-001-fix-spec-semantic-drift/**`）；
- 产品源码与测试零改动（`src/` + `src/test/` 相对基准零 diff），无数据库/配置变更。

**发布方式**：G5 通过后，交付分支以 `--no-ff` 合入 `main` 并推送；随后在 main 上以独立提交记录 `deploy_commit` / manifest `lifecycle: done` 与 backlog 归档。不调用部署 skill，不执行线上部署（部署由 CI/CD 接管，本交付无部署物）。

## 尚未确认的问题

- **发布内容与影响**：仅影响后续读取 `sdlc/specs/` 的维护者与 AI 协作者（得到与代码一致的规格真相）；对程序运行时使用者无影响，无调用方需要改造。
- **发布前条件**：G4 已通过（`validation-report-df-20261217-1013.md`：T1 6 组逐文件断言全 PASS、T2 `mvn test` 8/8 PASS；L2 冷审 F-001 已修复并复验）；`ops-checklist.md` 已收口 `has_ops_actions: false`（本交付无运维侧上线动作；diff 信号对账命中的 `sdlc/specs/features/question-generation/algorithms.md` 为 catalog hybrid 误报，已在清单登记「误报否决」留痕）；无真实 DDL/配置/权限等上线前置。**待确认**：你本次 G5 合入确认（未确认则不合入）。
- **实际环境与依据核对**：本交付不触碰 CLI/IPC/外部依赖产品代码路径，实测信源为 T1 归档脚本 `t1-static-verify.js` 与 `mvn test`（见发布计划 Real-world 段与验收报告）；应读材料机械校验 0 项差集；抽查 `release-plan.md` 3 条断言（见 `sources-audit.md` g5 evidence）。
- **恢复办法**：合并后发现规格语义错误 → 若已执行收尾账本/backlog 提交，先在 main `git revert <收尾提交>`，再 `git revert -m 1 <merge-commit>` 撤销合并并推送 main；无数据库/线上部署状态需恢复，耗时 < 10 分钟；若需修正而非回滚，按正常 SDLC 新开缺陷条目处理。
- **没有灰度策略**：本交付 `src/` 零 diff、无部署物、无运行时行为变更，不存在可分批放量的发布对象，因此不需要灰度发布策略——合并推送即更新文档真相层。
- **自审**：L1 机械检查 0 命中；L2 冷审 4 维度（change-summary / upstream-traceability pass；rollback-plan / criterion-adequacy 的 F-001 回滚步骤冲突与 F-002 缺灰度说明均已修复复验）。自审缺口：当前单模型宿主无 L3 跨家族外部校准（已在 dossier gaps 呈现，供 Human 决策）。
- **合并范围**：仅交付分支已审内容 `--no-ff` 合入 main，无未审变更夹带（`src/`、`src/test/` 零 diff）。
- **非破坏性变更**：无 Breaking Changes（无 ontology/对外接口变更）。

## 影响决定的问题

完整问题、选项、推荐与理由见题集 `gate/questions-g5.json`（终端与正式审核页读取同一份）。

## 依据

- 发布计划：[release-plan.md — Summary / 风险评估 / 回滚计划 / 灰度策略](../release-plan.md)
- 验收报告：[validation-report-df-20261217-1013.md — Summary / 结论](../validation-report-df-20261217-1013.md)
- 方案摘要：[design-digest.md — 发布要点](../design-digest.md)
- 交付范围与 AC 映射：[scope.md — 包含（In Scope）](../scope.md)
- 技术决策：[decisions.md — ADR-01 / ADR-02 / ADR-03](../decisions.md)
- 运维侧待办清单：[ops-checklist.md — has_ops_actions: false](../ops-checklist.md)
- 信源抽查审计：[sources-audit.md — g5 evidence](../sources-audit.md)
- 上游需求：[stories.md — US-01 / US-02 / US-03](../../../backlog/fix-spec-semantic-drift/stories.md)

<!-- changes:auto -->
