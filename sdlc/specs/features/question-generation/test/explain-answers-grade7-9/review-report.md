# Review Report — question-generation / explain-answers-grade7-9

> 生成自 `test-review` skill；`test-points.md` / `test-cases.md` 与本文件同目录，行为文件是 `behaviors/explain-answers-grade7-9.gherkin`（未修改）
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
| 4 多租户数据隔离 | 否（`architecture/system.md` 没有 `isMultiTenant` 声明，单机无租户） | 静默跳过 | 0 | — |
| 5 异步触发接口数据量边界 | 否（没有消息和异步任务） | 静默跳过 | 0 | — |

---

## 视角 B：focus × form 矩阵扫描（单张矩阵，6 行 × 2 列）

### 矩阵快照（2T2 评审后，读自 test-points.md）

| focus \ form | api | ui |
|--------------|-----|-----|
| functional | TP-API-FUNCTIONAL-001 ~ 014 | N/A(软件窗口不显示详解，也不能指定题目) |
| boundary | TP-API-BOUNDARY-001, 002, 003 | N/A(特殊数字不能在窗口里输入，详解也不在窗口显示) |
| security | N/A(单机进程内调用，无登录、角色、租户) | N/A(同左) |
| idempotent | TP-API-IDEMPOTENT-001 | N/A(窗口没有种子输入项，不能重复同一批题) |
| exception | N/A(纯计算无外部依赖；ALG-004 规则 7 无公开入口可制造错误，见 GAP-003) | N/A(构造详解出错只写日志，规格没有定义界面提示) |
| performance | N/A(gherkin 与 decisions 未对详解生成提性能要求) | N/A(同左) |

### 0 格 / N/A 格 gap 判定

| focus / form | 当前值 | 状态 | 是否有具体依据 | 处理 |
|--------------|--------|------|--------------|------|
| functional、boundary / ui | 0 | N/A | ✅ `ui/views/_index.md` 写明无独立页面；desktop-ui 的 SC-67 写明预览不显示详解；逐条 SC 理由见 test-points.md | 保留 N/A |
| idempotent / ui | 0 | N/A | ✅ 参数输入页没有种子输入项 | 保留 N/A |
| security / api · ui | 0 | N/A | ✅ 单机应用，没有登录、角色和租户 | 保留 N/A |
| exception / api · ui | 0 | N/A | ✅ contracts.md 外部接口为 0；规则 7 见 GAP-003 | 保留 N/A，规则 7 由实现阶段的单元测试验证 |
| performance / api · ui | 0 | N/A | ✅ 需求未提性能要求 | 保留 N/A |

**发现的 gap（已处理）**：

1. `idempotent / api` 原为 0，而 contracts.md 写明同种子结果一致、ALG-004 规则 1 写明详解不再取随机数 → 补 **TP-API-IDEMPOTENT-001**，挂 SC-71。
2. 两边相等的检查发现不了多写或少写步骤（如 `√6＝√6`、`2⁻¹＝1/2¹`）→ 补 **TP-API-BOUNDARY-003**，挂 SC-78。
3. SC-80 只举一道题，标题却要求「每个特殊角函数值」，其他五种混合题没有测试点 → 补 **TP-API-FUNCTIONAL-014**，挂 SC-80。
4. `ui` 列全为 N/A，理由按每条 SC 分别给出，不是整列笼统跳过。

### 硬下限校验

| 维度 | 分母取数依据 | 分母 | 当前主表 TP 合计（不含 Extension） | 状态 |
|------|------------|------|------------------------------|------|
| form=api | gherkin 头部无 `# 端点:` 行；contracts.md 声明端点数 0 | 0 | 18 | ✅ 通过 |
| form=ui | 分片名无 `pc-`/`h5-` 前缀，页面数 0；SC-71 ~ SC-80 没有页面显示、点击或导航表述，ui_facing BH 数 0 | 0 | 0 | ✅ 通过 |
| api × security（多租户） | 业务轴 4 未触发 | 0 | 0 | n/a |

---

## Pending Human Confirmation

> 三条都已处理，没有剩下的待确认项。前两条由用户选定，第三条是测试安排。

- **[GAP-001]** 合并同类项时，第一个系数是负数，步骤里要不要给它加括号
  - 来源：视角 B（boundary/api）。评审时 ALG-004 只举了 `3a＋-2a＝(3＋(-2))a` 和 `(0＋3)a`，没有说 `-2a＋1a＝` 应写 `(-2＋1)a` 还是 `((-2)＋1)a`；SC-78 正好要用这道题
  - 结论：不另加括号，`-2a＋1a＝(-2＋1)a`、`-3a＋-2a＝(-3＋(-2))a`；第一个系数写成 `(-2)`、`(-3)` 判失败。ALG-004「合并同类项口算」已写明
  - 谁定的：用户，2026-12-29 选定「按推荐写法」
  - 落实：TC-API-BOUNDARY-001 第 2 题、TC-API-FUNCTIONAL-006 对照表第 15 行
  - status: 已处理

- **[GAP-002]** 题目 `(√5)²－2⁰＝` 里，`(√5)²＝5` 这一步用哪条依据
  - 来源：视角 B（functional/api）。评审时 ALG-004 只写「求值那一步用该项自己的依据」，这一项既是乘方又含算术平方根，`乘方的意义` 和 `算术平方根的定义` 都说得通
  - 结论：依据是 `算术平方根的定义`，写成 `乘方的意义` 判失败。ALG-004「中考代数式计算综合冲刺」已写明
  - 谁定的：用户，2026-12-29 选定「按推荐写法」
  - 落实：TC-API-FUNCTIONAL-006 对照表第 57 行、TC-API-FUNCTIONAL-007 应列依据表
  - status: 已处理

- **[GAP-003]** 「构造详解出错时题目照常返回」没有公开入口可以测试
  - 来源：视角 B（exception/api）。ALG-004 规则 7；与五六年级分片的 GAP-004 是同一个问题
  - 结论：本分片不设 TC，放到实现阶段的 `ExplanationBuilder` 单元测试里，传入会出错的数据来验证。这样不必为测试专门开公开入口；正常出题时一旦构造出错，详解为空，TC-API-FUNCTIONAL-001 会失败，不会漏掉
  - 谁定的：AI 作出的测试安排，不是用户的选择，2026-12-29
  - status: 已处理（测试安排；单元测试要到实现阶段才写）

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
| 一到四年级没有详解、详解内容不能被外部改动 | 五六年级分片的 TC-API-BOUNDARY-004、TC-API-FUNCTIONAL-010 | 对所有年级通用，测一次即可 |
| 综合练习单独验证有详解 | TP-API-FUNCTIONAL-001、007 | 33 种题型已含 6 个综合练习 |

---

## 完成状态

- [x] behaviors.gherkin 未被本 Skill 修改（测试侧对 SC-NN 只读）
- [x] 补漏 TP 已回写到 test-points.md（TP-API-IDEMPOTENT-001、TP-API-BOUNDARY-003、TP-API-FUNCTIONAL-014）
- [x] 硬下限校验通过（api 分母 0，ui 分母 0）
- [x] Extension TC 复核：不适用（test-cases.md 未生成）
- [x] 视角 A / 视角 B 两类来源已合并并去重；fan-out 无 Human 口头补充
- [x] GAP-001、GAP-002 已按用户 2026-12-29 的选择改成只认一种写法；GAP-003 按测试安排放到实现阶段的单元测试
