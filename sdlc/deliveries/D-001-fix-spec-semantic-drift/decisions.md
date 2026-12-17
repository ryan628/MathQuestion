# D-001-fix-spec-semantic-drift：技术决策

## Summary

**方案要点**：纯规格文档追平交付——以已合并代码为唯一事实源，按 behaviors → contracts → 索引/全局文档逐层修订 `sdlc/specs` 并做静态一致性核验；不改产品代码与测试。
**架构影响**：无架构变更（仅同步既有规格文字与架构说明中滞后的描述）
**关键权衡**：新增行为场景延续 Feature 最大编号并使用 `SC-` 新前缀（不重排历史 BH 编号），保持追溯链连续且零迁移成本

---

## ADR-01：以代码现状为准追平规格，不新增/不重排历史行为编号

**背景**：`/sdlc:resync` 自动层只落模板注记，真实语义漂移（133 题型 / 默认导出目录按 OS / macOS 打开分支 / 打包说明）未进入 specs。
**决策**：规格文档直接对齐已合并代码；历史 `BH-NN` 场景保持原号不迁，新增场景延续 Feature 最大序号并使用 `SC-NN` 前缀（question-generation SC-60~SC-62、paper-export SC-22、desktop-ui SC-48 / SC-49）。
**理由**：编号是下游 covers/测试追溯的稳定 ID，重排会断链；沿用既有命名规则与「新产物用 SC」约定。
**代价**：同一 Feature 内并存 BH/SC 两种前缀（协议双接受）。

**被否定的方案**

| 方案 | 否定原因 |
|------|---------|
| 全量重排/统一前缀 | 改动面扩大，破坏既有 covers 引用 |
| 新增独立 `SC-01` 全新序列 | 与 Feature 内编号连续性约定冲突 |

---

## ADR-02：test_surface: none——纯文档交付豁免四件套，以静态核对 + 回归基线作为验收

**背景**：本交付仅修改 `sdlc/specs/**` 文档，无 API/UI 运行时 surface，无产品源码变更。
**决策**：交付 `_index.md` 声明 `test_surface: none`（附理由），不产 API/UI 自动化脚本与 test-points/test-cases 四件套（含 storyline STC）；验收由静态一致性核对（grep 计数/值）与 `mvn test` 回归基线承担。
**理由**：无运行时行为变化，测试面为规格文本一致性。
**代价**：无自动化脚本保障规格文本正确性，依赖 Implement/Verify 的静态核对任务与人工审查。

**被否定的方案**

| 方案 | 否定原因 |
|------|---------|
| 强行新写 API/UI 脚本 | 无对应运行时 surface，脚本无对象可测 |
| 用 spec_level: L2 一键解闸 | L2 限纯文档配置且影响七处校验，语义不精确；test_surface 是与 spec 完备度正交的专门轴 |

---

## ADR-03：冷审补入 SC-49（打开异常提示）并同步计数为 49

**背景**：G2 L2 冷审发现 `openFileInDesktop` 的 catch 异常分支无行为场景覆盖；US-03 AC-4 要求规格反映统一异常提示。
**决策**：desktop-ui 新增 `SC-49 打开文件过程抛出异常时提示打开失败`（desktop-ui 场景 48→49），并在 storyline 步骤 7 补挂 behavior 引用、scope.md 注明计数变化。
**理由**：异常分支是已有代码行为，纳入行为契约使 specs 与代码一致且可验证。
**代价**：与 G1 stories AC-1 预估的 48 略有出入（已在 scope.md 显式说明，非需求扩大）。

**被否定的方案**

| 方案 | 否定原因 |
|------|---------|
| 维持 48 不补场景 | 异常分支持续无规格覆盖，与「specs 与代码一致」目标不符 |

---

## 方案权衡

| 维度 | 选择 | 放弃 |
|------|------|------|
| 变更范围 | 只改 specs 文档 27 处 + delivery 记录 | 同时改 CLAUDE.md 等仓库说明（未纳入 AC，另留观察） |
| 追溯策略 | 保留历史 BH 编号 + 新场景 SC 编号 | 全量重编号 |
| 验收方式 | test_surface: none + 静态核对 / 回归基线 | 新增自动化测试脚本 |

---

## 信源清单

<!-- sources-manifest:begin -->
### D-001 @ 2026-12-16

- specs：`sdlc/specs/features/question-generation/_index.md#不变量`、`sdlc/specs/features/paper-export/contracts.md#数据传递契约`、`sdlc/specs/features/desktop-ui/behaviors/generate-result-page.gherkin#SC-49`、`sdlc/specs/architecture/system.md#外部依赖`
- code：`src/main/java/com/mathquestion/model/QuestionType.java:179`、`src/main/java/com/mathquestion/generator/Exporter.java:17-25`、`src/main/java/com/mathquestion/ui/MainView.java:724-737`、`package-mac.sh`
<!-- sources-manifest:end -->
