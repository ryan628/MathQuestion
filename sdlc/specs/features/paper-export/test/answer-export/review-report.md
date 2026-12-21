# Review Report — paper-export / answer-export（SC-23 ~ SC-28）

> 生成自 `test-review`；`test-points.md` 与本文件同目录，`behaviors/answer-export.gherkin` 在 Feature 根。
> 评审来源：视角 A（业务轴 gap）+ 视角 B（focus × form 矩阵 gap）；fan-out 模式无 Human 口头补充，需 Human 判断的项见「Pending Human Confirmation」。

## 硬下限未达警告

无。核对结果：

| 维度 | 当前主表合计 | 硬下限 | 缺口 | 说明 |
|------|------------|--------|------|------|
| `form=api` 主表 TP | 13 | 0 | 0 | 本项目无 HTTP 端点，分片头部无 `# 端点:` 注释，分母按 0 计；进程内公开 API 的 TP 仍按 api 设计 |
| `form=ui` 主表 TP | 6 | 6 | 0 | 页面分母：paper-export 无独立页面（`ui/views/_index.md` 占位声明），页面数 0；`ui_facing` BH 数：SC-23 ~ SC-28 的 Given / When 均含界面选择、勾选、点击导出操作，按「Given/When 含点击操作」口径计 6，故下限 = max(0, 6) = 6 |
| `focus=security` × `form=api` | 0 | 不触发 | — | 无 `isMultiTenant: true` 声明（`sdlc/specs` 全树检索无该字段） |

（TC 层硬下限在 test-cases.md 落盘时校验。）

---

## 视角 A：业务轴扫描

| 业务轴 | 触发 | 覆盖状态 | 缺漏数 | 补充 TP / Extension TP ID |
|--------|------|---------|--------|-------------------------|
| 1 多端差异 | 否 | 静默跳过 | 0 | — 依据：gherkin 与 contracts 只出现「桌面界面」一个端 |
| 2 数据查询与字段断言 | 否 | 静默跳过 | 0 | — 依据：无查询 / 列表接口，无外部数据回传；导出文件名与标题属输出文本，已由 functional 逐字断言 |
| 3 权限分级与越权 | 否 | 静默跳过 | 0 | — 依据：单机桌面应用，无角色、权限概念 |
| 4 多租户隔离 | 否 | 静默跳过 | 0 | — 依据：无 `isMultiTenant: true` |
| 5 异步触发接口数据量边界 | 否 | 静默跳过 | 0 | — 依据：导出为同步调用，无 void 响应 + MQ / 异步任务 |

---

## 视角 B：focus × form 矩阵扫描（单张矩阵，6 行 × 2 列）

### 矩阵快照（回写后）

| focus \ form | api | ui |
|--------------|-----|-----|
| functional | TP-API-FUNCTIONAL-001 ~ 008 | TP-UI-FUNCTIONAL-001 ~ 006 |
| boundary | TP-API-BOUNDARY-001 ~ 005 | N/A(界面只有勾选 / 综合二态选择，无数值或文本输入框) |
| security | N/A(单机桌面应用，无登录 / 角色 / 租户；文件名前缀来自枚举，无用户输入拼接) | N/A(同左) |
| idempotent | N/A(规格未定义同目录重复导出语义，见 GAP-001) | N/A(同左) |
| exception | EXT: TP-API-EXCEPTION-001 | N/A(导出失败弹窗属 desktop-ui BH-24，不在本分片) |
| performance | N/A(需求未提性能要求) | N/A(需求未提性能要求) |

### 0 格 / N/A 格 gap 判定

| focus / form | 当前值 | 状态 | 是否有具体依据 | 处理 |
|--------------|--------|------|--------------|------|
| boundary / ui | 0 | N/A | ✅ 六个场景在界面侧只有勾选与否、综合与否的二态，无输入框 | 保留 N/A |
| security / api | 0 | N/A | ✅ 无租户 / 角色；前缀取自 `Grade` 枚举 | 保留 N/A |
| security / ui | 0 | N/A | ✅ 同上 | 保留 N/A |
| idempotent / api | 0 | N/A | ⚠️ 依据是「规格未定义」，该行为是否属测试范围需 Human 确认 | 转 GAP-001 |
| idempotent / ui | 0 | N/A | ⚠️ 同上 | 转 GAP-001 |
| exception / api | 0 | ❌ 待补 | ❌ 初稿无依据：`contracts.md` 错误码段明确 `exportPages` 在目录无法创建时抛 IOException，新重载是新增入口 | 补 Extension TP-API-EXCEPTION-001 |
| exception / ui | 0 | N/A | ✅ 失败弹窗属 desktop-ui BH-24 | 保留 N/A |
| performance / api、ui | 0 | N/A | ✅ gherkin / contracts / decisions 均未提性能要求（taxonomy「performance 短期不强制」） | 保留 N/A |
| boundary / api（局部） | 初稿 3 条 | ❌ 待补 | ❌ 初稿遗漏两个具体边界：① ALG-001 边界「单页不追加页码」；② ADR-01 代价「综合模式 `type` 为空要按空值安全处理」 | 补 TP-API-BOUNDARY-004、TP-API-BOUNDARY-005 |

**绝对禁止**：`api` / `ui` 整列免 gap——本分片两 form 均有 functional 覆盖，未整列免除。

### 硬下限校验

| 维度 | 分母 | 当前主表合计（不含 Extension） | 状态 |
|------|------|------------------------------|------|
| api | 0 | 13（8 functional + 5 boundary） | ✅ 通过 |
| ui | 6（见上） | 6 | ✅ 通过 |
| api × security（多租户） | 不触发 | 0 | ✅ 不适用 |

---

## 本次回写 TP 清单

| 新增 ID | 位置 | 来源视角 | 标注 |
|---------|------|---------|------|
| TP-API-BOUNDARY-004 | 主表，挂 SC-26 | 视角 B boundary / api | REVIEW-SUPPLEMENT-MATRIX-GAP |
| TP-API-BOUNDARY-005 | 主表，挂 SC-25, SC-26, SC-27 | 视角 B boundary / api | REVIEW-SUPPLEMENT-MATRIX-GAP |
| TP-API-EXCEPTION-001 | Extension TP 段（`(EXT)`） | 视角 B exception / api | REVIEW-SUPPLEMENT-MATRIX-GAP |

> 提示：校验钩子 `validate-test-id.js` 不接受 test-points.md 表格行内出现 `(EXT)`，与模板中 Extension TP 汇总表示例冲突；本分片 Extension TP 因此只以详述条目登记，不设汇总表。

---

## Pending Human Confirmation

- **[GAP-001]** 同一目录重复导出时，已有同名文件被覆盖、保留还是改名，规格未定义
  - 来源：视角 B（focus×form：idempotent / api、idempotent / ui）
  - 建议补强：若 Human 认定「重复导出覆盖旧文件」是应守护的行为，补 `TP-API-IDEMPOTENT-001`（同入参连续导出两次，第二次不抛异常、文件仍可打开），挂 Extension；否则维持 N/A
  - 需 Human 确认：该行为是否属于本次交付要守护的范围（本交付未改动该行为，`contracts.md` 与 `behaviors` 均未写）；是否归为 Extension
  - status: pending

---

## Extension TC 复核

test-cases.md 在本步骤时尚未生成，无 Extension TC 可复核；待 2T3 落盘后其中 Extension TC 默认保留。

---

## 判重丢弃

| 待新增条目（摘要） | 已有对应 ID | 判定理由 |
|------------------|------------|---------|
| 综合模式答案文档着色与无学生信息栏 | TP-API-FUNCTIONAL-002、TP-API-FUNCTIONAL-007 | 着色与信息栏断言已落在这两条（单学期与综合各一条），综合答案卷不再单列 |
| 综合模式文件名在上册 / 下册学期下一致 | TP-API-BOUNDARY-001 | 已含七年级上下册相同的断言 |
| 综合模式「题目卷」副标题含页码 | TP-API-BOUNDARY-002 | 该条已同时断言试卷与答案两份文档 |

---

## 完成状态

- [x] behaviors/answer-export.gherkin 未被本 Skill 修改
- [x] 所有补漏 TP 已回写到 test-points.md（主表 2 条，Extension 1 条）
- [x] 硬下限校验通过
- [x] Extension TC 复核：test-cases.md 尚未生成，待后续
- [x] 视角 A / 视角 B 已合并并去重；fan-out 模式无 Human 口头补充，需判断项已进 Pending 段
