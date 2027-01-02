# Review Report — question-generation / simplest-form-answers

> `test-points.md` / `test-cases.md` 与本文件同目录；行为文件是 `behaviors/simplest-form-answers.gherkin`（本次未修改）
> 评审来源：视角 A（业务轴 gap）+ 视角 B（focus × form 矩阵 gap）；fan-out 模式没有 Human 口头补充
> 评审时 `test-cases.md` 尚未生成

## 信源清单

<!-- sources-manifest:begin -->
### feat-answer-explanation @ 2026-12-29

- specs：`sdlc/specs/features/question-generation/behaviors/simplest-form-answers.gherkin#SC-81`（SC-81 ~ SC-88）
- specs：`sdlc/specs/features/question-generation/algorithms.md#ALG-003`、`sdlc/specs/features/question-generation/algorithms.md#ALG-004`、`sdlc/specs/features/question-generation/contracts.md#答案写法约定`
- specs：`sdlc/specs/features/question-generation/test/simplest-form-answers/test-points.md`
- specs：`sdlc/specs/features/desktop-ui/ui/views/pc-preview-dialog.md#功能点`
- knowledge：`knowledge/test/test-coverage-rules.md`、`knowledge/test/business-coverage-rules.md`
<!-- sources-manifest:end -->

## 硬下限未达警告（若有，置顶）

无。

---

## 视角 A：业务轴扫描

| 业务轴 | 触发 | 覆盖状态 | 缺漏数 | 补充 TP / Extension TP ID |
|--------|------|---------|--------|-------------------------|
| 1 多端差异 | 否（只有桌面端） | 静默跳过 | 0 | — |
| 2 数据查询与字段断言 | 否（没有查询接口和筛选规则；SC-88 的「全部 133 种题型」已逐种覆盖，不抽样） | 静默跳过 | 0 | — |
| 3 权限分级与越权 | 否（没有角色，预览页权限为 public） | 静默跳过 | 0 | — |
| 4 多租户数据隔离 | 否（单机应用，没有 `isMultiTenant: true` 声明） | 静默跳过 | 0 | — |
| 5 异步触发接口数据量边界 | 否（没有异步接口） | 静默跳过 | 0 | — |

---

## 视角 B：focus × form 矩阵扫描（单张矩阵，6 行 × 2 列）

### 矩阵快照（补齐后）

| focus \ form | api | ui |
|--------------|-----|-----|
| functional | TP-API-FUNCTIONAL-001 ~ 010 | TP-UI-FUNCTIONAL-001, 002 |
| boundary | TP-API-BOUNDARY-001, 002 | N/A(界面不能指定算式；题量边界属于参数输入页) |
| security | N/A(单机应用，没有角色和租户) | N/A(预览页权限为 public，没有角色和租户) |
| idempotent | N/A(出题没有持久化，重复调用不叠加) | N/A(预览只读，没有会叠加的操作) |
| exception | N/A(进程内计算，没有外部依赖) | N/A(本分片没有失败提示类行为) |
| performance | N/A(需求未提性能要求) | N/A(需求未提性能要求) |

### 0 格 / N/A 格 gap 判定

| focus / form | 当前值 | 状态 | 是否有具体依据 | 处理 |
|--------------|--------|------|--------------|------|
| boundary / ui | 0 | N/A | ✅ 题目随机，界面没有指定算式的入口 | 保留 N/A |
| security / api · ui | 0 | N/A | ✅ 不涉及跨租户操作和角色分级 | 保留 N/A |
| idempotent / api · ui | 0 | N/A | ✅ 无持久化；同种子重复性在 TP-API-FUNCTIONAL-010 | 保留 N/A |
| exception / api · ui | 0 | N/A | ✅ `_index.md`「外部服务依赖」为无 | 保留 N/A |
| performance / api · ui | 0 | N/A | ✅ gherkin 与 decisions 未提性能 | 保留 N/A |

### 逐条 SC 判断两种 form

| SC | api | ui | 说明 |
|----|-----|----|------|
| SC-81 ~ SC-85 | 能 | 能 | 预览会显示这些答案，ui 需单独验证 |
| SC-86 | 能 | 能 | 文档用 api，预览用 ui |
| SC-87 | 能 | 不能 | 界面没有随机种子输入，两次题目本来就不同 |
| SC-88 | 能 | 不能 | 665000 道题无法在界面逐题读取 |

**发现的 gap（已处理）**：

1. SC-81 ~ SC-85 只有 api 测试点，没有检查界面显示 → 补 **TP-UI-FUNCTIONAL-001**。
2. gherkin 示例没有覆盖系数 ±10、很小的小数（不能写成科学计数法）等 ALG-003 边界 → 补 **TP-API-BOUNDARY-002**，挂 SC-82 ~ SC-85。

### 硬下限校验

| 维度 | 分母取数依据 | 分母 | 当前主表 TP 合计 | 状态 |
|------|------------|------|----------------|------|
| form=api | gherkin 头部没有 `# 端点:` 行，contracts.md 声明端点数 0 | 0 | 12 | ✅ 通过 |
| form=ui | 分片名没有 `pc-`/`h5-` 前缀，页面数按规则为 0；SC-86 含预览显示，ui_facing 数为 1，取较大值 | 1 | 2 | ✅ 通过 |
| api × security（多租户） | 业务轴 4 未触发 | 0 | 0 | 不适用 |

---

## Pending Human Confirmation

（无）

---

## Extension TC 复核（test-cases.md 已存在时执行）

评审时 `test-cases.md` 尚未生成，不适用。

---

## 判重丢弃

| 待新增条目（摘要） | 已有对应 ID | 判定理由 |
|------------------|------------|---------|
| 预览里不显示题号和详解 | 不属本分片 | 属于桌面界面的 `choose-answer-explanation.gherkin` |
| 详解最后一步与答案写法相同 | 不属本分片 | 属于两个详解分片 |
| 同一种子连续出题两次结果相同 | TP-API-FUNCTIONAL-010 | 该测试点已逐题比较两次结果 |

---

## 完成状态

- [x] 行为文件未被修改
- [x] 补漏 TP 已写入 test-points.md（TP-API-BOUNDARY-002、TP-UI-FUNCTIONAL-001）
- [x] 硬下限校验通过
- [x] Extension TC 复核：不适用（test-cases.md 未生成）
- [x] 视角 A / 视角 B 已合并去重
