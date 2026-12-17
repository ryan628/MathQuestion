---
delivery: D-001-fix-spec-semantic-drift
feature: fix-spec-semantic-drift
env: df
stage: 1
loop_count: 0
loop_history: []
flaky: []
---

# fix-spec-semantic-drift：验收报告

## Summary

**验收结果**：通过
**执行环境**：df（本机验证；纯规格文档交付无部署环境）
**回环轮次**：第 0 轮（首跑，loop_count=0）
**切片范围**：全量（`test_surface: none` + `test_surface_reason`: 纯规格文档追平交付，仅编辑 `sdlc/specs/**` 文档，无产品源码/API/UI 运行时实现变更，无 TC 分母）
**通过率**：T1 静态一致性核验 6 组断言（逐文件强化版）全 PASS；T2 回归基线 `mvn test` 8/8 PASS（无 API/UI TC）
**Flaky quarantine**：0 个
**回归**：跨 Feature 回归以 `mvn test` 全量 8/8 代替（无 tests/api、tests/browser 业务目录），全通过

---

## 执行台账（单元测试 + DF/TF × API/UI/跨回归 + 放行）

| 范围 | 测试线 / 判定 | 门禁? | 执行 | 结果 | 富报告(HTML) | 报告地址 | 备注 / N-A原因 / 放行依据 |
|------|-------------|------|------|------|------|---------|------------------------|
| 基线 | 单元测试 | ✅前置 | ✅ 已执行（Implement） | ✅ 8/8 | — | target/surefire-reports/（汇总读 frontmatter implementation.unit_tests） | Implement 基线；Verify 本轮重跑 `mvn test` 复核 8/8 PASS |
| 阶段1·DF | API | ✅ | ⬜ N/A | N/A | — | — | `test_surface: none`：本交付不改产品代码，项目亦无 tests/api 层 |
| 阶段1·DF | UI（PC/H5） | ✅* | ⬜ N/A | N/A | — | — | 无 UI 代码/UI 规格运行时变更（仅文档）；Step 3.7 本地 UI 询问后 Human 选择跳过 |
| 阶段1·DF | 跨 Feature 回归(API) | ✅ | ⬜ N/A | N/A | — | — | 无 tests/api 业务目录；以 T2 全量 `mvn test` 8/8 作回归基线 |
| **阶段1·DF** | **🚦 是否放行** | — | — | ✅ 放行 | — | — | 手动豁免：`test_surface: none` 纯规格文档交付，验收由 T1 静态核验 + T2 `mvn test` 8/8 + Human G4 审查承担 |
| 阶段2·TF | API | ✅ | ⬜ N/A | N/A | — | — | 无部署环境（桌面出题工具纯文档交付），无 API 运行时验证面 |
| 阶段2·TF | UI（PC/H5） | ✅* | ⬜ N/A | N/A | — | — | 同上，无 UI 运行时验证面 |
| 阶段2·TF | 跨 Feature 回归(API) | ✅ | ⬜ N/A | N/A | — | — | 同阶段 1，无 tests/api 业务目录 |
| **阶段2·TF** | **🚦 是否放行** | — | — | ✅ 放行 | — | — | 手动豁免：纯规格文档交付无部署环境；系统验收即 Human G4 对 validation-report 与 spec 差异的审查 |

---

## 当前 Feature 验证（数字单一信源指针）

本交付 `test_surface: none`（`test_surface_reason`: 纯规格文档追平交付，仅编辑 `sdlc/specs/**` 文档，无产品源码/API/UI 运行时实现变更），无 test-report.md 聚合产物，无 TC 分母。

实际验证证据：

1. **T1 静态一致性核验（6 组机械断言，逐文件强化版；2026-12-17 10:51 重跑，退出码 0，`T1 PASS=true`）**
   - 归档脚本：`sdlc/deliveries/D-001-fix-spec-semantic-drift/t1-static-verify.js`（复跑命令 `node sdlc/deliveries/D-001-fix-spec-semantic-drift/t1-static-verify.js`；输出 `pass=true`、`failed=0`）
   - 断言① `1-src-unchanged`：`src/` + `src/test/` 相对基准 `7b0fe6b` 零 diff（`true`）
   - 断言② `2-specs-count-27`：`sdlc/specs` 改动文件 27 个
   - 断言③ `3-grade-distribution-133` / `3b-contracts-sum-line`：逐学期题型计数与 `sdlc/specs/concepts/question-type.md` 分布行、`question-generation/contracts.md` 合计算式（17+15+…+4）逐项一致，枚举合计 133
   - 断言④ `4-no-old-count-130` / `4-no-old-count-cn`：specs 全树 grep「130」仅允许命中 `sdlc/specs/features/question-generation/_index.md:47` 的代码行号片段 `QuestionGenerator.java:1300-1520`（非题型计数，经核非漂移）；非「一百三十三」形态的「一百三十」零命中
   - 断言⑤ 逐文件规则断言（非全文存在性）：
     - `5-os-default`（11 个 OS 默认目录承载文档逐文件断言新表述：`architecture/_index.md`、`architecture/system.md`、`concepts/paper.md`、`desktop-ui/_index.md`、`desktop-ui/behaviors/output-directory-preference.gherkin`、`desktop-ui/contracts.md`、`desktop-ui/storylines/desktop-paper-flow.md`、`paper-export/_index.md`、`paper-export/behaviors/export-paper-docx.gherkin`（BH-06 + SC-22）、`paper-export/contracts.md`、`nfr-baseline.md`）全 PASS；`5b-os-carrier-closed=true`：全树含 `C:\口算题` 的文件全部闭合在该白名单内
     - `5c-macos-open`（6 个 macOS 打开分支/异常提示承载文档逐文件断言：`architecture/system.md`、`desktop-ui/behaviors/generate-result-page.gherkin`（SC-48/SC-49）、`desktop-ui/contracts.md`、`desktop-ui/ui/views/pc-result.md`、`desktop-ui/storylines/desktop-paper-flow.md`、`desktop-ui/_index.md`）全 PASS
     - `5d-packaging=true`：`architecture/system.md` 含 `package-mac.sh`、`app.icns`、`jpackage`
     - `6-new-count`（16 个计数类文档逐文件含 `133` 或 `一百三十三`）全 PASS
     - `6b-index-totals` / `6c-scenario-totals`：三 Feature `behaviors/_index.md` 总计行（8 Rules, 62 Scenarios / 3 Rules, 22 Scenarios / 7 Rules, 49 Scenarios）与场景实计一致（question-generation 62 / paper-export 22 / desktop-ui 49）
2. **T2 回归基线（2026-12-17 10:13 重跑，退出码 0）**
   - 命令：`mvn test`
   - 结果：`Tests run: 8, Failures: 0, Errors: 0, Skipped: 0` / `BUILD SUCCESS`

---

## 主追溯矩阵（SC → TC → 实现位置 → 测试运行结果）

N/A — `test_surface: none`：本次交付无 `specs/features/*/test/test-cases.md`，无 TC-ID 分母；27 个规格文档的改动语义由 Define 阶段 133 个 behaviors ID 及 G2/G3 人工审查锁定，静态核对见上节 T1。

---

## Extension TC 矩阵（TC → 实现位置 → 运行结果）

N/A — 无 test-cases.md，无 Extension TC。

---

## 反向追溯（双轴）

### 轴一 · 测试覆盖存在性

**结论**：无多余实现（本交付无 `src/` 产品源码改动，相对基准 `7b0fe6b` 的 `src/` + `src/test/` diff 为空；仅修改 `sdlc/specs/**` 27 个文档）。

| # | 实现路径 | 状态 | 建议 |
|---|---------|------|------|
| — | 无（未触碰产品代码） | — | — |

### 轴二 · 改动 ↔ 规格同步核对（advisory，不阻断门禁）

判定单元 0 条 | 已同步 0 / 漂移 0 / 无需同步 0 / 规格缺失 0 | 闭合 是 | 枚举对账 已闭合

- 派生口径：对基准 `7b0fe6b..HEAD` 的改动路径执行 `git diff --name-only -- src src/test`，结果为空（T1 断言 1 `srcOk=true`）——本交付无任何产品源码改动，判定单元 = 0。
- 本交付改动全部落在 `sdlc/specs/**`（27 个文档，规格层自身），即本次交付的目的就是规格追平代码现状，不属「产品源码改动 → 同步回规格」的审计对象。
- 规格内容一致性由 T1 的 6 条机械断言对已合并代码逐项核对（含 133 计数、OS 默认导出目录、macOS open 分支与异常提示、package-mac.sh 说明），无未同步漂移。

| 改动位置 | 桶 / 归桶依据 | 对应规格元素 | 判定 | 建议 | 处置 |
|---|---|---|---|---|---|
| — | — | — | — | — | — |

**证据对**

- `src/` 零 diff（T1 `srcOk=true`）→ 现有 133 behaviors 场景（question-generation 62 / paper-export 22 / desktop-ui 49）经 T1 逐项计数一致，无需再做代码→规格同步判定。

**已审视并排除的可疑项**

- `sdlc/specs/features/question-generation/_index.md:47`：grep 「130」唯一命中，来源是代码行号范围 `QuestionGenerator.java:1300-1520` 中的数字片段「130」，不是题型总数表述 — 该元素字面内容与代码一致，不构成语义漂移。

**改判留痕**：本次无改判。

---

## 跨 Feature 回归

| Feature | 回归用例数 | 结果 | 说明 |
|---------|-----------|------|------|
| question-generation | 8 条（全量回归基线 `mvn test`） | ✅ 全通过 | 项目无 tests/api、tests/browser 业务目录；以 Implement 基线测试全量重跑替代，`Tests run: 8, Failures: 0, Errors: 0` |
| paper-export | 8 条（同上共享基线） | ✅ 全通过 | 同上，`src/` 零改动，代码行为未受影响 |
| desktop-ui | 8 条（同上共享基线） | ✅ 全通过 | 同上，`src/` 零改动，代码行为未受影响 |

---

## Real-world 同类问题前置检查

本交付仅编辑 `sdlc/specs/**` 文档，不触碰 CLI / IPC / 外部依赖 / 文件系统产品代码路径，无「mock-only 验收」风险面；验证以真实命令实测完成：

| 路径 | 实测信源 | 退出码 | 关键输出 |
|------|---------|--------|---------|
| 静态一致性核验（T1） | `node sdlc/deliveries/D-001-fix-spec-semantic-drift/t1-static-verify.js`（2026-12-17 10:51） | 0 | `{"pass":true,"failed":0,"totals":{"questionGeneration":62,"paperExport":22,"desktopUi":49}}` / `T1 PASS=true`（6 组断言全 true，含 11 个 OS 默认目录承载文档、6 个 macOS 打开承载文档、16 个计数类文档逐文件断言） |
| 回归基线（T2） | `mvn test`（2026-12-17 10:13） | 0 | `Tests run: 8, Failures: 0, Errors: 0, Skipped: 0` / `BUILD SUCCESS` |

---

## Bug 4 类分类（失败 TC 分流）

无失败 TC（0 条失败；无 TC 分母）。

---

## Flaky 处置（quarantine，独立于 4 类）

无 Flaky TC（0 个）。

---

## 回环计数

| 项 | 值 | 说明 |
|----|-----|------|
| 本次回环轮次 `loop_count` | 0 | 首跑，一次通过 |
| 累计跨 stage 回环（define + design + implement） | 0 | 本 Verify 阶段无回退上游 |

---

## UI 自修复 Summary（Playwright 受控修复回环）

N/A — 本交付无 UI 测试脚本（纯文档交付，Step 3.7 本地 UI 由 Human 选择跳过），未触发自修复循环，`self_heal_attempts_total = 0`。

---

## loop_count 与自修复计数（四 counter 语义解耦，SC-036）

| 计数字段 | 本次值 | 增量条件 |
|---------|-------|---------|
| `loop_count` | 0 | 每次 verify → implement 退回 +1 |
| `self_heal_attempts_total` | 0 | 每次 patch + rerun +1 |
| `self_heal_scripts_healed` | 0 | 循环收敛（测试通过）+1 |
| `self_heal_scripts_escalated` | 0 | 升级 escalation 脚本数 +1 |

**分流规则**：本次无脚本失败，分流结果 = 无触发。

---

## Hard Gate 选项（有失败 TC 时填）

N/A — 无失败 TC。

---

## 本地 UI 决策（Step 3.7）

- **AI 询问时间**：2026-12-17 10:05
- **决策上下文呈现**：UI spec=无（`has_ui: false`，本次仅规格文档追平）/ TF=无部署环境 / 本机框架=JavaFX 桌面应用（非 browser 自动化目标）/ AI 预判=无需本地 UI 验证
- **用户决策**：跳过
- **决策依据**（用户回答原文或概括）：用户在 verify Step 3.7 问询中选择「跳过（推荐）」
- **替代方案**（仅跳过时）：以 T1 静态一致性核验 + T2 `mvn test` 回归基线 + Human G4 对规格差异文档审查替代
- **执行结果**（仅执行时）：未执行（跳过）

---

## 语义 Advisory（Gate 人审）

无 — 本交付未声明 reuse-guard ledger（无 `reuse-guard-ledger.jsonl`），无 gate_review advisory 行。

---

## 结论

全通过 → 待 G4 审查（T1 静态一致性核验 6 组断言逐文件强化版全 PASS，T2 `mvn test` 8/8 PASS，无失败 TC，无 Flaky，loop_count=0；L2 冷审 F-001 已修复并复验）。

---

## 信源清单

<!-- sources-manifest:begin -->
### D-001 @ 2026-12-17

- specs：`sdlc/specs/concepts/question-type.md#概念定位`、`sdlc/specs/features/question-generation/behaviors/junior-high-random-variants.gherkin#SC-60`、`sdlc/specs/features/paper-export/contracts.md#数据传递契约`、`sdlc/specs/features/desktop-ui/behaviors/generate-result-page.gherkin#SC-49`、`sdlc/specs/architecture/system.md#外部依赖`
- code：`src/main/java/com/mathquestion/model/QuestionType.java:179`、`src/main/java/com/mathquestion/generator/Exporter.java:17`、`src/main/java/com/mathquestion/ui/MainView.java:724`、`src/test/java/com/mathquestion/generator/QuestionGeneratorTest.java:20`、`src/test/java/com/mathquestion/generator/AllFeaturesVerificationTest.java:22`
<!-- sources-manifest:end -->

---

<!-- Delivery ID：D-001-fix-spec-semantic-drift | Feature：fix-spec-semantic-drift | 执行环境：df | 验收执行于：2026-12-17 10:13 -->
<!-- 实现度量基线：见 deliveries/D-001-fix-spec-semantic-drift/_index.md frontmatter -->
<!-- 测试与 AC 脱钩：本报告交付对象 = 交付验证证据；AC 是否满足由业务方在 stories.md 上独立判断 -->
