# Review Report — paper-export / answer-explanation-export（SC-29 ~ SC-37）

> 生成自 `test-review`；`test-points.md` 与本文件同目录，`behaviors/answer-explanation-export.gherkin` 在 Feature 根。
> 评审来源：视角 A（业务轴 gap）+ 视角 B（focus × form 矩阵 gap）。没有 Human 口头补充，需要 Human 判断的项见「Pending Human Confirmation」。

## 硬下限未达警告

无。核对结果：

| 维度 | 当前主表合计 | 硬下限 | 缺口 | 说明 |
|------|------------|--------|------|------|
| `form=api` 主表 TP | 29 | 0 | 0 | 没有 HTTP 端点，分片头部无 `# 端点:` 注释 |
| `form=ui` 主表 TP | 9 | 9 | 0 | 页面数 0；9 个场景的 Given / When 都含勾选、导出或打开操作，下限 = max(0, 9) |
| `focus=security` × `form=api` | 0 | 不触发 | — | 没有多租户声明 |

---

## 视角 A：业务轴扫描

| 业务轴 | 触发 | 覆盖状态 | 缺漏数 | 补充 TP / Extension TP ID |
|--------|------|---------|--------|-------------------------|
| 1 多端差异 | 否 | 静默跳过 | 0 | — 只有桌面一个端 |
| 2 数据查询与字段断言 | 否 | 静默跳过 | 0 | — 没有查询接口；文档内容已逐项断言 |
| 3 权限分级与越权 | 否 | 静默跳过 | 0 | — 没有角色和权限 |
| 4 多租户隔离 | 否 | 静默跳过 | 0 | — 没有租户 |
| 5 异步触发接口数据量边界 | 否 | 静默跳过 | 0 | — 导出是同步调用；最大题量由 SC-34 的测试点覆盖 |

---

## 视角 B：focus × form 矩阵扫描（单张矩阵，6 行 × 2 列）

### 矩阵快照（回写后）

| focus \ form | api | ui |
|--------------|-----|-----|
| functional | TP-API-FUNCTIONAL-001 ~ 018 | TP-UI-FUNCTIONAL-001 ~ 006 |
| boundary | TP-API-BOUNDARY-001 ~ 011<br>EXT: TP-API-BOUNDARY-012 | TP-UI-BOUNDARY-001 ~ 003 |
| security | N/A(单机应用，无登录 / 角色 / 租户；没有用户输入的文字写进文档) | N/A(同左) |
| idempotent | N/A(规格没有规定重复导出的结果，本次未改动) | N/A(同左) |
| exception | EXT: TP-API-EXCEPTION-001, 002 | N/A(导出失败弹窗属 desktop-ui) |
| performance | N/A(规格没有规定用时) | N/A(同左) |

### 0 格 / N/A 格 gap 判定

| focus / form | 当前值 | 状态 | 是否有具体依据 | 处理 |
|--------------|--------|------|--------------|------|
| exception / api | 初稿 0 | ❌ 待补 | ❌ contracts.md 写明「没有详解时只写题号和完整等式并记录日志」和目录建不了时抛异常 | 补 TP-API-EXCEPTION-001、002 |
| boundary / api（局部） | 初稿 10 | ❌ 待补 | ❌ 漏了两处：① 字号按「这一页」判断，多页时互不影响；② 不到 80 题时仍用 22 半磅，`79. 24×3/4＋24×1/4＝24` 连空格估算 118.36 磅，离上限 118.95 只差 0.59 磅 | 补 TP-API-BOUNDARY-011、012 |
| exception / ui | 0 | N/A | ✅ 9 个场景没有失败路径，失败弹窗属 desktop-ui | 保留 N/A |
| security / api、ui | 0 | N/A | ✅ 无租户和角色 | 保留 N/A |
| idempotent / api、ui | 0 | N/A | ✅ 规格未定义，且本次未改动 | 保留 N/A |
| performance / api、ui | 0 | N/A | ✅ 规格没有用时要求 | 保留 N/A |

**绝对禁止**整列免 gap：两种 form 都有主表覆盖，未整列免除。

### 硬下限校验

| 维度 | 分母 | 当前主表合计（不含 Extension） | 状态 |
|------|------|------------------------------|------|
| api | 0 | 29（18 functional + 11 boundary） | ✅ 通过 |
| ui | 9 | 9（6 functional + 3 boundary） | ✅ 通过 |
| api × security（多租户） | 不触发 | 0 | ✅ 不适用 |

---

## 本次回写 TP 清单

| 新增 ID | 位置 | 来源视角 | 标注 |
|---------|------|---------|------|
| TP-API-BOUNDARY-011 | 主表，挂 SC-35 | 视角 B boundary / api | REVIEW-SUPPLEMENT-MATRIX-GAP |
| TP-API-BOUNDARY-012 | Extension TP 段（`(EXT)`） | 视角 B boundary / api | REVIEW-SUPPLEMENT-MATRIX-GAP |
| TP-API-EXCEPTION-001 | Extension TP 段（`(EXT)`） | 视角 B exception / api | REVIEW-SUPPLEMENT-MATRIX-GAP |
| TP-API-EXCEPTION-002 | Extension TP 段（`(EXT)`） | 视角 B exception / api | REVIEW-SUPPLEMENT-MATRIX-GAP |

---

## Pending Human Confirmation

- **[GAP-001]**（已处理）最大题量的文档（SC-34）用哪个软件验收：本机只有 WPS，没有微软 Word
  - 来源：SC-34 第二条；`decisions.md`「验证范围与已知限制」
  - 用户决定：2026-12-29 选定只用 WPS 验收，SC-34 已改为「两个文档都能在 WPS 中打开」
  - 现在的安排：TC-API-FUNCTIONAL-013 自动用 WPS 打开，MTC-UI-006 手工用 WPS 走查；微软 Word 没有验证，交付时写明
  - status: resolved

---

## Extension TC 复核

test-cases.md 在本步骤时尚未生成，没有可复核的 Extension TC；落盘后的 3 条 Extension TC 默认保留。

---

## 判重丢弃

| 待新增条目（摘要） | 已有对应 ID | 判定理由 |
|------------------|------------|---------|
| 年级综合混入顶点坐标题时缩小字号 | TP-API-BOUNDARY-005、TP-API-BOUNDARY-011 | 字号只看这一页的文本宽度，与题目来自哪个入口无关 |
| 空页（没有题目）用原字号 | — | 界面题量最少 1 题，用户到不了；不单列 |
| 详解里完整等式的分数写法 | TP-API-FUNCTIONAL-008 | 该条已断言整个详解段的分数写法 |

---

## 完成状态

- [x] behaviors/answer-explanation-export.gherkin 未被修改
- [x] 补漏 TP 已回写到 test-points.md（主表 1 条，Extension 3 条）
- [x] 硬下限校验通过
- [x] Extension TC 复核：test-cases.md 尚未生成，默认保留
- [x] 视角 A / 视角 B 已合并并去重；需判断的 1 项（GAP-001）已处理，没有剩余待确认项
