# Review Report — question-generation / explain-answers-grade5-6

> 生成自 `test-review` skill；`test-points.md` / `test-cases.md` 与本文件同目录，行为文件是 `behaviors/explain-answers-grade5-6.gherkin`（未修改）
> 评审来源：视角 A（业务轴 gap）+ 视角 B（focus × form 矩阵 gap）；fan-out 模式无 Human 口头补充
> 评审时点：test-cases.md 尚未生成，故「Extension TC 复核」为空
> 矩阵口径 SSoT：`knowledge/test/test-coverage-rules.md`「gap 矩阵 — 单张 focus × form」段

## 硬下限未达警告（若有，置顶）

无。

---

## 视角 A：业务轴扫描

| 业务轴 | 触发 | 覆盖状态 | 缺漏数 | 补充 TP / Extension TP ID |
|--------|------|---------|--------|-------------------------|
| 1 多端差异 | 否（只有桌面端） | 静默跳过 | 0 | — |
| 2 数据查询与字段断言 | 否（没有查询、列表或对外回传接口） | 静默跳过 | 0 | — |
| 3 权限分级与越权 | 否（gherkin 没有角色或权限表述） | 静默跳过 | 0 | — |
| 4 多租户数据隔离 | 否（`architecture/` 没有 `isMultiTenant` 声明，单机无租户） | 静默跳过 | 0 | — |
| 5 异步触发接口数据量边界 | 否（没有消息和异步任务） | 静默跳过 | 0 | — |

---

## 视角 B：focus × form 矩阵扫描（单张矩阵，6 行 × 2 列）

### 矩阵快照（2T2 评审后，读自 test-points.md）

| focus \ form | api | ui |
|--------------|-----|-----|
| functional | TP-API-FUNCTIONAL-001 ~ 009 | N/A(软件窗口不显示详解，也不能指定题目) |
| boundary | TP-API-BOUNDARY-001, 002, 003 | N/A(特殊数字不能在窗口里输入，详解也不在窗口显示) |
| security | N/A(单机进程内调用，无登录、角色、租户) | N/A(同左) |
| idempotent | TP-API-IDEMPOTENT-001 | N/A(窗口每次用新的随机数出题，不能指定种子) |
| exception | N/A(纯计算无外部依赖；ALG-004 规则 7 无公开入口可制造错误，放到实现阶段的单元测试，见 GAP-004) | N/A(构造详解出错只写日志，规格没有定义界面提示) |
| performance | N/A(gherkin 与 decisions 未对详解生成提性能要求) | N/A(同左) |

### 0 格 / N/A 格 gap 判定

| focus / form | 当前值 | 状态 | 是否有具体依据 | 处理 |
|--------------|--------|------|--------------|------|
| functional、boundary / ui | 0 | N/A | ✅ `ui/views/_index.md` 写明无独立页面；desktop-ui 的 SC-67 写明预览不显示详解；逐条 SC 理由见 test-points.md | 保留 N/A |
| idempotent / ui | 0 | N/A | ✅ 参数输入页没有种子输入项 | 保留 N/A |
| security / api · ui | 0 | N/A | ✅ 单机应用，参数输入页「权限」为 public | 保留 N/A |
| exception / api · ui | 0 | N/A | ✅ contracts.md 外部接口为 0；规则 7 见 GAP-004 | 保留 N/A，规则 7 由实现阶段的 `ExplanationBuilder` 单元测试验证 |
| performance / api · ui | 0 | N/A | ✅ 需求未提性能要求 | 保留 N/A |

**发现的 gap（已处理）**：

1. `idempotent / api` 原为 0，而 contracts.md 写明同种子结果一致、ALG-004 规则 1 写明详解不再取随机数 → 补 **TP-API-IDEMPOTENT-001**，挂 SC-65。
2. ALG-004 规则 4、5 的「不需要时不加」没有测试点，多写一步 `3/6＝3/6` 也能通过两边相等的检查 → 补 **TP-API-BOUNDARY-003**，挂 SC-70。
3. `ui` 列全为 N/A，理由按每条 SC 分别给出，不是整列笼统跳过。

### 硬下限校验

| 维度 | 分母取数依据 | 分母 | 当前主表 TP 合计（不含 Extension） | 状态 |
|------|------------|------|------------------------------|------|
| form=api | gherkin 头部无 `# 端点:` 行；contracts.md 声明端点数 0 | 0 | 13 | ✅ 通过 |
| form=ui | 分片名无 `pc-`/`h5-` 前缀，页面数 0；SC-65 ~ SC-70 没有页面显示、点击或导航表述，ui_facing BH 数 0 | 0 | 0 | ✅ 通过 |
| api × security（多租户） | 业务轴 4 未触发 | 0 | 0 | n/a |

---

## Pending Human Confirmation

> 四条都已处理，没有还在等答复的项。「来源」写的是评审当时看到的规格，ALG-004 后来已改清楚。

- **[GAP-001]** 分数加减混合题需要通分时，规格两处写的依据不同
  - 来源：视角 B（functional/api）。SC-68 写「需要通分或约分时用分数的基本性质」；当时的 ALG-004 写通分那一步用「异分母分数加减的法则」
  - 结论：通分那一步的依据是「分数的基本性质」；含 1 时化成分数那一步的依据是「分数与除法的关系」
  - 谁定的：规格已写明，没有单独问过用户。SC-68 写「需要通分或约分时用分数的基本性质」，规格审核 2026-12-29 通过；ALG-004「分数加减混合运算口算」一行已改成与它一致
  - 落点：TC-API-FUNCTIONAL-006 第 20 行、TC-API-FUNCTIONAL-007，挂 SC-68
  - status: 已处理（2026-12-29）

- **[GAP-002]** 结果是整数时，化简写一步还是两步没有说死
  - 来源：视角 B（boundary/api）。当时的 ALG-004 规则 4 对 `36/4`、`6/2` 有两条都符合：约分用分数的基本性质，写成整数用分数与除法的关系
  - 结论：只写一步，如 `36/4＝9`，依据是「分数与除法的关系」
  - 谁定的：用户 2026-12-29 对详解写法选定「按推荐写法」；ALG-004 规则 4 已照此写明
  - 落点：固定题目对照表 ★ 步骤、TC-API-BOUNDARY-001 第 5 题、TC-API-BOUNDARY-003，挂 SC-68、SC-70
  - status: 已处理（2026-12-29）

- **[GAP-003]** 除数的倒数能化成整数但分子不是 1 时，写法没有说死
  - 来源：视角 B（functional/api）。当时的 ALG-004 没有说 `4÷2/4＝` 应写 `4×4/2` 还是 `4×2`；这类题会出现
  - 结论：写 `4÷2/4＝4×4/2`。只有除数分子是 1 时倒数才直接写整数，其他情况只交换分子分母，不接受 `4×2`
  - 谁定的：用户 2026-12-29 对详解写法选定「按推荐写法」；ALG-004「分数除法口算」一行已照此写明
  - 落点：TC-API-FUNCTIONAL-007，挂 SC-68
  - status: 已处理（2026-12-29）

- **[GAP-004]** 「构造详解出错时题目照常返回」没有公开入口可以测试
  - 来源：视角 B（exception/api）。ALG-004 规则 7；contracts.md 没有能让构造过程出错的公开方法
  - 结论：本分片不设 TC，放到实现阶段的 `ExplanationBuilder` 单元测试里，传入会出错的数据来验证记日志、题目照常返回、详解为空
  - 谁定的：AI 做的测试安排，不是用户的选择。理由：不值得为测试专门开一个公开入口；正常出题时一旦构造出错，详解为空，TC-API-FUNCTIONAL-001 会失败
  - status: 已处理（2026-12-29，只定了在哪里测，单元测试还没写）

---

## Extension TC 复核（test-cases.md 已存在时执行）

评审时点 `test-cases.md` 尚未生成，本节不适用。

---

## 判重丢弃

| 待新增条目（摘要） | 已有对应 ID | 判定理由 |
|------------------|------------|---------|
| 勾选和不勾选详解时出的题相同 | 不属本分片 | 属 `simplest-form-answers.gherkin` 的 SC-87 |
| 答案本身是否最简 | 不属本分片 | 属 SC-81 ~ SC-88；本分片只要求最后一步与答案相同且数值正确 |
| 详解写进答案文档的样式 | 不属本分片 | 属 paper-export 的 SC-29 ~ SC-37 |
| 综合练习单独验证有详解 | TP-API-FUNCTIONAL-001、007 | 24 种题型已含 4 个综合练习 |

---

## 完成状态

- [x] behaviors.gherkin 未被本 Skill 修改（测试侧对 SC-NN 只读）
- [x] 补漏 TP 已回写到 test-points.md（TP-API-IDEMPOTENT-001、TP-API-BOUNDARY-003）
- [x] 硬下限校验通过（api 分母 0，ui 分母 0）
- [x] Extension TC 复核：不适用（test-cases.md 未生成）
- [x] 视角 A / 视角 B 两类来源已合并并去重；fan-out 无 Human 口头补充
- [x] GAP-001 ~ GAP-004 均已处理，test-points.md、test-cases.md、api-test-procedure.md 里没有待确认标记
