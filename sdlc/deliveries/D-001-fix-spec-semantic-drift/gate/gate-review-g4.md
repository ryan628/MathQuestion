# G4 审查 — D-001-fix-spec-semantic-drift

> 说人话：这次交付只改规格文档、没改产品代码。验证做了两件事：用脚本逐文件核对 27 个规格文档是否真的和已合并代码一致（题型 133、默认导出目录按操作系统、macOS 打开分支与失败提示、打包说明），以及重跑既有 8 个单元测试确认没破坏。没有线上环境也没有界面自动化测试可跑（本地 UI 已由你选择跳过）。要确认的是这些验证结果是否足以放行进入交付。

## 本次改动

本交付把 `sdlc/specs/**` 的 27 个文档对齐到已合并代码现状：题型总数 133（新增 G7T2_7 / G8T1_6 / G8T2_6 三个综合练习题型，question-generation 新增 SC-60~SC-62）、`Exporter.DEFAULT_EXPORT_DIR` 按 OS 解析（paper-export 拆分 BH-06 / SC-22）、desktop-ui 补 macOS `open` 分支 SC-48 与打开失败提示 SC-49；另补 macOS 打包脚本 `package-mac.sh` 与 `app.icns` 说明。验证阶段无产品源码改动（`src/` + `src/test/` 相对基准 `7b0fe6b` 零 diff）。

本轮验证：

- **T1 静态一致性核验（6 组逐文件机械断言，归档脚本 `t1-static-verify.js`）**：全 PASS，`failed=0`，退出码 0——① `src`/`src/test` 零改动；② specs 改动 27 文件；③ 逐学期枚举计数与规格分布一致、合计 133；④ 旧计数残留检查（130 仅命中行号 1300-1520、中文「一百三十」非「三」零命中）；⑤ 逐文件规则断言（11 个 OS 默认目录承载文档逐一断言且全树承载文件白名单闭合、6 个 macOS 打开分支/异常提示承载文档逐文件断言、打包说明断言）；⑥ 16 个计数类文档逐文件含新计数 + 三 Feature behaviors 总数 62/22/49 与实计一致。
- **T2 回归基线**：`mvn test` → `Tests run: 8, Failures: 0, Errors: 0, Skipped: 0` / `BUILD SUCCESS`。

## 尚未确认的问题

- 无阻断项。L2 独立只读冷审 4 维度：test-coverage / regression-risk / upstream-traceability 均 pass；criterion-adequacy 发现 1 条 minor F-001（T1 原为全树存在性检查，局部语义回退可过检）→ 已修复：T1 强化为逐文件断言并归档脚本，修复后复跑 `T1 PASS=true` 收敛（fixed-attested）。
- 自审缺口：当前单模型宿主无 L3 跨家族外部校准（已在 dossier gaps 呈现，供 Human 决策）。
- 未测范围：纯规格文档交付无部署环境、无 API/UI 运行时测试面；本地 UI 验证已询问并由 Human 选择跳过，以 T1/T2 实测 + Human 本次 G4 对规格差异的审查替代。
- 依据核对：应读材料 0/0（G4 信源清单机械校验 0 项差集）；抽查 validation-report 3 条断言，全部与信源原文一致（见 `sources-audit.md` g4 evidence）。
- 规格同步（仅供参考，不自动阻止审核）：判定单元 0 条（`src/` 零 diff，本交付改动全部在 `sdlc/specs/**` 规格层）；已同步 0 / 漂移 0 / 无需同步 0 / 规格缺失 0；闭合 是；枚举对账 已闭合；可疑项 0。
- 暂停使用的测试：无（Flaky 0）。
- 报告入口：无 API/UI 自动化报告（本项目无 tests/api、tests/browser 层）；T1 脚本 `t1-static-verify.js` 可复跑，T2 结果见 `target/surefire-reports/`。

## 影响决定的问题

完整问题、选项、推荐与理由见题集 `gate/questions-g4.json`（终端与正式审核页读取同一份）。

## 依据

- 验收报告：[validation-report-df-20261217-1013.md — 当前 Feature 验证 / 执行台账 / 结论](../validation-report-df-20261217-1013.md)
- 方案摘要：[design-digest.md — 验证结论](../design-digest.md)
- 交付范围与 AC 映射：[scope.md — 包含（In Scope）](../scope.md)
- 技术决策：[decisions.md — ADR-01 / ADR-02 / ADR-03](../decisions.md)
- 任务计划与验证断言：[tasks.md — T1 / T2](../tasks.md)
- 核验脚本归档：[t1-static-verify.js](../t1-static-verify.js)
- 信源抽查审计：[sources-audit.md — g4 evidence](../sources-audit.md)
- 上游需求：[stories.md — US-01 / US-02 / US-03](../../../backlog/fix-spec-semantic-drift/stories.md)

<!-- changes:auto -->
