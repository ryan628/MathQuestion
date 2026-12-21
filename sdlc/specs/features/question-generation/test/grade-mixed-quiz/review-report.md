# Review Report — question-generation / grade-mixed-quiz

> 生成自 `test-review` skill；`test-points.md` / `test-cases.md` 与本文件同目录（`test/grade-mixed-quiz/`），`behaviors.gherkin` 在 Feature 根 `behaviors/grade-mixed-quiz.gherkin`（本 skill 未修改）
> 评审来源：视角 A（业务轴 gap）+ 视角 B（focus × form 矩阵 gap）；fan-out 模式无 Human 口头补充
> 评审时点：test-cases.md 尚未生成，故「Extension TC 复核」为空
> 矩阵口径 SSoT：`knowledge/test/test-coverage-rules.md`「gap 矩阵 — 单张 focus × form」段

## 硬下限未达警告（若有，置顶）

无。硬下限分母取数与校验结果见下方「视角 B · 硬下限校验」（按 TP 层折算：api、ui 均达标）。

---

## 视角 A：业务轴扫描

| 业务轴 | 触发 | 覆盖状态 | 缺漏数 | 补充 TP / Extension TP ID |
|--------|------|---------|--------|-------------------------|
| 1 多端差异 | 否（仅「桌面端」一个端；gherkin 与 pc-count-input.md 无第二端标识） | 静默跳过 | 0 | — |
| 2 数据查询与字段断言 | 否（无查询/列表接口、无「外部数据对接」章节）。唯一接近项是「随机抽题」，但 SC-63 不含过滤型业务规则 | 静默跳过 | 0 | — |
| 3 权限分级与越权 | 否（pc-count-input.md「权限」= public，gherkin 无角色/管理员表述） | 静默跳过 | 0 | — |
| 4 多租户数据隔离 | 否（单机桌面应用，无租户概念；未读到 `isMultiTenant: true` 声明，按字段缺失处理） | 静默跳过 | 0 | — |
| 5 异步触发接口数据量边界 | 否（无 void 响应 + MQ/异步任务接口） | 静默跳过 | 0 | — |

---

## 视角 B：focus × form 矩阵扫描（单张矩阵，6 行 × 2 列）

### 矩阵快照（2T2 评审后，读自 test-points.md）

| focus \ form | api | ui |
|--------------|-----|-----|
| functional | TP-API-FUNCTIONAL-001, 002, 003 | TP-UI-FUNCTIONAL-001, 002, 003, 004 |
| boundary | TP-API-BOUNDARY-001 | N/A(SC-63/SC-64 在界面层无可变输入；题量/页数边界属参数输入页另一组行为) |
| security | N/A(单机进程内调用，pc-count-input.md 权限 public，无角色/租户体系) | N/A(同左) |
| idempotent | N/A(每次调用独立随机抽题，无持久化/计数副作用) | N/A(「关闭年级综合」按钮关闭后即消失，同一状态无法重复点击) |
| exception | N/A(进程内纯计算，无外部依赖；contracts.md 不抛业务异常，非法入参归 boundary) | N/A(「关闭年级综合」无失败反馈/确认弹窗，生成失败 Alert 属「确 定」按钮另一组行为) |
| performance | N/A(gherkin 与 decisions 均未提性能要求) | N/A(同左) |

### 0 格 / N/A 格 gap 判定

| focus / form | 当前值 | 状态 | 是否有具体依据 | 处理 |
|--------------|--------|------|--------------|------|
| boundary / ui | 0 | N/A | ✅ 依据指向 pc-count-input.md 功能点 7（题量/页数校验不在本分片 gherkin） | 保留 N/A |
| security / api · ui | 0 | N/A | ✅ pc-count-input.md「权限」= public；单机无租户 | 保留 N/A |
| idempotent / api | 0 | N/A | ✅ 调用无状态；同种子一致性已在 TP-API-FUNCTIONAL-003 | 保留 N/A |
| idempotent / ui | 0 | N/A | ✅ 操作表「显示条件：仅 gradeMixedMode=true」→ 关闭后按钮不可见 | 保留 N/A |
| exception / api · ui | 0 | N/A | ✅ contracts.md 外部服务依赖为无；操作语义表无失败反馈 | 保留 N/A |
| performance / api · ui | 0 | N/A | ✅ 需求未提性能要求（taxonomy 约定） | 保留 N/A |

**发现的 gap（已处理）**：

1. SC-64 Then#2「题目仅来自所选学期的所选题型」在 ui 列原无承接（TP-UI-FUNCTIONAL-003 只验标签与生成成功），属「二 form 独立判断」漏项 → 回写 **TP-UI-FUNCTIONAL-004**（`REVIEW-SUPPLEMENT-MATRIX-GAP`，挂 SC-64）。
2. 未发现 api / ui 整列被免 gap 的情况。

### 硬下限校验

| 维度 | 分母取数依据 | 分母 | 当前主表 TP 合计（不含 Extension） | 状态 |
|------|------------|------|------------------------------|------|
| form=api | `behaviors/grade-mixed-quiz.gherkin` 头部无 `# 端点:` 注释行；contracts.md 声明「端点数 0」 | 0 | 4（TP-API-FUNCTIONAL-001/002/003、TP-API-BOUNDARY-001） | ✅ 通过（0 ≤ 4）；SC-63、SC-64 的 api 覆盖按「二 form 独立判断」自愿补齐，不靠分母 |
| form=ui | 页面 = 分片前缀过滤（本分片名 `grade-mixed-quiz` 无 `pc-`/`h5-` 前缀 → 按前缀规则为 0）；按实际内容匹配：SC-63/SC-64 在 `pc-count-input` 操作、起落点涉及 `pc-home` → 页面数 2；ui_facing BH 数：SC-63（Given/And 含点击）+ SC-64（When 点击开关）= 2；取 max(2, 2) | 2 | 4（TP-UI-FUNCTIONAL-001/002/003/004） | ✅ 通过（4 ≥ 2）；TC 层需再校验 TC 数 ≥ 2 |
| api × security（多租户） | 业务轴 4 未触发 | 0 | 0 | n/a |

> 取数说明：form=ui 的页面数用 2 而非 1 是取保守值——pc-home 虽不是 SC-64 的操作页，但 SC-63 起点（首页点击）与 SC-64 终点（返回首页）都落在其上；如严格只算 pc-count-input，分母为 1，结论不变。

---

## Pending Human Confirmation

> fan-out 模式 subagent 不直接询问 Human，由 main agent 汇总。

- **[GAP-001]** SC-63 Then#1「合并上下册全部题型池」缺少可观察判据
  - 来源：视角 A 外的 SC 逐条对 TP（SC-63 Then#1 → TP-API-FUNCTIONAL-002 期望结果为 `[待Human确认]`）
  - 建议补强：保留 TP-API-FUNCTIONAL-002，待确认后写成确定性断言；候选方式（任选其一，需 Human 拍板）：① 在 contracts.md 补 `generateGradeMixedBatch` 契约并声明「题型池 = `QuestionType.getByGrade(上册) ∪ getByGrade(下册)`」，测试用同种子对比各题型 `generateSingle` 的候选集合；② 仅断言数量与有效性（当前 TP-API-FUNCTIONAL-001 已覆盖），不断言题型池；③ 视为 SC-63 既有行为、本交付豁免（decisions「覆盖豁免」已声明 SC-63 豁免）。挂 SC-63
  - 需 Human 确认：选哪一种，或确认由「豁免」兜底（→ 推荐 ③，理由：SC-63 本交付不改动，已由既有 `testGenerateGradeMixedBatch` 守护数量与有效性；为不改动的行为新增契约会扩大范围）
  - status: pending

- **[GAP-002]** SC-64 Then#2「题目仅来自所选题型」的题面判据缺失
  - 来源：视角 B（focus×form：functional/api、functional/ui）
  - 建议补强：TP-API-FUNCTIONAL-003 第 3 条期望与 TP-UI-FUNCTIONAL-004 目前依赖「题型名称语义 → 题面形态」`[AI推断-待确认]`；候选：① 在 algorithms.md ALG-001 补「整十整百数乘一位数」的题面规则，测试据此断言；② 手工走查抽检（MTC-UI），不做自动断言；③ 确认由「同种子 generateBatch 结果可重复 + 题型入参唯一」间接说明即可。挂 SC-64
  - 需 Human 确认：选哪一种（→ 推荐 ②，理由：本交付只改界面状态，出题引擎无改动，Verify 阶段手工抽检成本最低）
  - status: pending

- **[GAP-003]** `generateGradeMixedBatch` 不在 contracts.md，非法年级入参行为无 spec 信源
  - 来源：视角 B（boundary/api）
  - 建议补强：TP-API-BOUNDARY-001 的期望（抛 `IllegalArgumentException`）仅来自既有单测，标 `[AI推断-待确认]`；候选：① 在 contracts.md 补该方法与入参约束（属 question-generation 的存量缺口，decisions「覆盖豁免」已承认）；② 本分片保留该 TC 但标待确认，不阻塞；③ 删除该 TP。挂 SC-63
  - 需 Human 确认：是否本交付补契约（→ 推荐 ②，理由：补契约属存量缺口、超出本次小修范围，保留待确认 TC 又不损失既有单测的守护）
  - status: pending

---

## Extension TC 复核（test-cases.md 已存在时执行）

评审时点 `test-cases.md` 尚未生成，本节不适用。后续 2T3 若产出 Extension TC，由 main agent 视情况复核。

---

## 判重丢弃

| 待新增条目（摘要） | 已有对应 ID | 判定理由 |
|------------------|------------|---------|
| SC-63 全年级（1~9）逐年级生成数量断言 | TP-API-FUNCTIONAL-001 + 既有 `QuestionGeneratorTest.testGenerateGradeMixedBatch` | gherkin SC-63 只写「三年级」示例，全年级遍历属既有单测，不为不改动的行为重复造 TP |
| 综合模式返回/ESC 回首页 | 不属本分片 | 该行为是 desktop-ui 的 SC-56，命名空间不同，不在本分片写 TP |
| 关闭后再进入再关闭（状态残留） | TP-UI-FUNCTIONAL-002（「再进入输入页无按钮」断言）+ TP-UI-FUNCTIONAL-003 | 同一状态机路径，已被两条覆盖 |

---

## 完成状态

- [x] behaviors.gherkin 未被本 Skill 修改（测试侧对 SC-NN 只读）
- [x] 补漏 TP 已回写到 test-points.md（TP-UI-FUNCTIONAL-004）
- [x] 硬下限校验通过（api 分母 0；ui 分母 2，当前 4）
- [x] Extension TC 复核：不适用（test-cases.md 未生成）
- [x] 视角 A / 视角 B 两类来源已合并并去重；fan-out 无 Human 口头补充
