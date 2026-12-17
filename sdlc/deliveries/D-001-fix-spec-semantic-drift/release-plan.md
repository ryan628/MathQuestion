# fix-spec-semantic-drift：发布计划

## Summary

**变更摘要**：纯规格文档追平交付——把 `sdlc/specs/**` 27 个文档对齐到已合并代码（题型 133、默认导出目录按 OS 解析、macOS 打开分支与失败提示、macOS 打包说明），不改产品代码。
**风险等级**：低 — 仅规格文档变更，无产品代码/数据库/接口/配置改动（`src/` 零 diff），运行时行为零影响。
**回滚方案**：先 `git revert` 收尾账本提交（若已执行步骤 2/3），再 `git revert -m 1 <merge-commit>` 恢复规格文档并推送 main；无数据库/线上状态需恢复。
**预计影响**：无运行时影响；仅影响后续读 `sdlc/specs/` 做交付/验收的维护者与 AI 协作者（得到与代码一致的规格真相）。

---

## 变更内容

- **题型总数 130→133**：规格补入 3 个综合练习题型（G7T2_7 / G8T1_6 / G8T2_6），question-generation 新增 SC-60~SC-62，各层计数/分布/契约/算法/索引同步为 133。
- **默认导出目录按操作系统解析**：Windows → `C:\口算题`，其他系统 → `${user.home}/口算题`（paper-export 拆分 BH-06 / SC-22，contracts、concepts、architecture、nfr 等同步）。
- **macOS 打开文件分支与统一异常提示**：desktop-ui 补 SC-48（macOS 用 `ProcessBuilder("open", path)`）与 SC-49（打开异常统一提示「打开失败」），更新 behaviors/contracts/ui views/storyline。
- **macOS 打包说明**：`architecture/system.md` 补 `package-mac.sh` 与仓库根 `app.icns` 说明。
- 共改 27 个 `sdlc/specs/**` 文档（无产品源码/测试代码改动）。

**受影响的系统组件**：`sdlc/specs/` 规格文档树（question-generation、paper-export、desktop-ui 及全局层）；产品运行时组件无变更。
**数据库变更**：无
**配置变更**：无

---

## 风险评估

| 风险 | 可能性 | 影响 | 缓解措施 |
|------|--------|------|---------|
| 规格文档中存在未识别的局部语义遗漏/口径不一致 | 低 | 低 | T1 6 组逐文件机械断言（归档脚本 `t1-static-verify.js`）+ G2 行为契约人审 + G3 方案人审 + G4 验收报告人审；L2 冷审 F-001 已修复 |
| 合并后影响其他并行交付对 specs 的引用 | 低 | 低 | 本次无并行交付；specs 修改均为现行代码事实追平，不改变既有行为契约语义 |

---

## 发布步骤

> **运维侧待办清单**：见 [`ops-checklist.md`](ops-checklist.md)（本 Delivery 无运维侧上线动作，`has_ops_actions: false`）。

1. G5 确认通过后，将交付分支 `D-001-fix-spec-semantic-drift` 以 `--no-ff` 合入 `main` 并推送 `origin/main`（得到 merge commit `M`）。
2. 在 main 上以独立提交记录收尾：更新交付 `_index.md`（`deploy_commit: M` / `lifecycle: done`）与 `sdlc/deliveries/_index.md` manifest 本交付行 `lifecycle: done` 并推送。
3. 在 main 上以独立提交回收并归档 backlog 条目 `fix-spec-semantic-drift`（status → done，`git mv` 至 `sdlc/backlog/_archive/`），关闭 Feature。
4. 本交付无部署物，不调用部署 skill、不执行线上部署（部署由 CI/CD 接管；无前后端改动）。

**发布窗口**：无限制（纯文档合入）
**预计停机时间**：无

---

## 灰度策略

本交付为纯规格文档变更（`src/` 零 diff、无部署物、无运行时行为变更），不存在可分批放量的发布对象，因此**不需要灰度发布策略**；合并推送即更新文档真相层，无分批放量/回滚流量步骤。

---

## 回滚计划

**触发条件**：合并后发现规格文档引入错误语义或与代码不一致（由后续交付/审查发现）。

**回滚步骤**：
1. 若已执行发布步骤 2/3，先在 main 对收尾账本/backlog 归档的独立提交做 `git revert <收尾提交>`（撤销 lifecycle done、manifest 更新与 backlog 归档，避免 modify/delete 冲突）。
2. 在 main 执行 `git revert -m 1 <merge-commit>`（撤销合并提交 `M`，恢复合并前的规格文档与交付账本状态）。
3. 推送 main 并确认 CI/后续交付基于恢复后的 specs 继续；若需修正而非回滚，按正常 SDLC 新开缺陷条目处理。

**回滚时间预估**：< 10 分钟（无数据库/线上部署状态需恢复；仅 git revert 与推送）

---

## Real-world 同类问题前置检查

本交付不触碰 CLI / IPC / 外部依赖 / 文件系统产品代码路径，无 mock-only 验收面；验证以真实命令实测完成（详见验收报告 `validation-report-df-20261217-1013.md`「Real-world 同类问题前置检查」）：

| 路径 | 实测信源 | 退出码 | 关键输出 |
|------|---------|--------|---------|
| 静态一致性核验（T1） | `node sdlc/deliveries/D-001-fix-spec-semantic-drift/t1-static-verify.js`（2026-12-17 10:51） | 0 | `{"pass":true,"failed":0,"totals":{"questionGeneration":62,"paperExport":22,"desktopUi":49}}` |
| 回归基线（T2） | `mvn test`（2026-12-17 10:13） | 0 | `Tests run: 8, Failures: 0, Errors: 0, Skipped: 0` / `BUILD SUCCESS` |

---

<!-- Delivery：D-001-fix-spec-semantic-drift | G5 审查于：2026-12-17 | 关联验收报告：validation-report-df-20261217-1013.md -->

## 信源清单

<!-- sources-manifest:begin -->
### D-001 @ 2026-12-17

- specs：`sdlc/specs/features/question-generation/_index.md#不变量`、`sdlc/specs/features/question-generation/behaviors/junior-high-random-variants.gherkin#SC-60`、`sdlc/specs/features/paper-export/contracts.md#数据传递契约`、`sdlc/specs/features/desktop-ui/contracts.md#公共数据结构`、`sdlc/specs/architecture/system.md#外部依赖`
- code：`src/main/java/com/mathquestion/model/QuestionType.java:179`、`src/main/java/com/mathquestion/generator/Exporter.java:17`、`src/main/java/com/mathquestion/ui/MainView.java:724`、`src/test/java/com/mathquestion/generator/QuestionGeneratorTest.java:20`、`package-mac.sh`
<!-- sources-manifest:end -->
