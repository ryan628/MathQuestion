# Review Report — paper-export / docx-math-rendering（SC-17 ~ SC-21）

> 生成自 `test-review`，日期 2026-12-29；`test-points.md` 与本文件同目录。
> 评审来源：视角 A（业务轴）+ 视角 B（focus × form 矩阵）。

## 信源清单

<!-- sources-manifest:begin -->
### feat-answer-explanation @ 2026-12-29

- specs：`sdlc/specs/features/paper-export/behaviors/docx-math-rendering.gherkin#SC-17 ~ SC-21`
- specs：`sdlc/specs/features/paper-export/algorithms.md#ALG-002`、`#ALG-004`
- specs：`sdlc/specs/features/paper-export/contracts.md#DOCX 固定文本与版式常量`、`#题号与详解段`
- 同分片产物：`test/docx-math-rendering/test-points.md`
<!-- sources-manifest:end -->

## 硬下限未达警告

无。核对结果：

| 维度 | 当前主表合计 | 硬下限 | 缺口 | 说明 |
|------|------------|--------|------|------|
| `form=api` 主表 TP | 9 | 0 | 0 | 无 HTTP 端点，分片头部没有 `# 端点:` 注释 |
| `form=ui` 主表 TP | 5 | 5 | 0 | 页面数 0；五个场景的 Given / When 都有用户导出或查看文档，按 5 计，下限 = max(0, 5) |
| `focus=security` × `form=api` | 0 | 不触发 | — | 单机应用，没有多租户声明 |

---

## 视角 A：业务轴扫描

| 业务轴 | 触发 | 覆盖状态 | 缺漏数 | 说明 |
|--------|------|---------|--------|------|
| 1 多端差异 | 否 | 跳过 | 0 | 只有桌面一个端 |
| 2 数据查询与字段断言 | 否 | 跳过 | 0 | 没有查询接口 |
| 3 权限分级与越权 | 否 | 跳过 | 0 | 没有角色 |
| 4 多租户隔离 | 否 | 跳过 | 0 | 没有租户 |
| 5 异步触发接口数据量边界 | 否 | 跳过 | 0 | 导出是同步调用 |

---

## 视角 B：focus × form 矩阵扫描（单张矩阵，6 行 × 2 列）

### 矩阵快照（回写后）

| focus \ form | api | ui |
|--------------|-----|-----|
| functional | TP-API-FUNCTIONAL-001 ~ 007 | TP-UI-FUNCTIONAL-001 ~ 005 |
| boundary | TP-API-BOUNDARY-001, 002 | N/A(界面只有选题型和勾选，没有本分片的输入取值) |
| security | N/A(单机应用，无登录、角色、租户) | N/A(同左) |
| idempotent | N/A(规格没有重复导出的规则，写法和颜色只由题目决定) | N/A(同左) |
| exception | N/A(五个场景没有失败路径，目录报错在 answer-export 分片) | N/A(导出失败弹窗属于 desktop-ui) |
| performance | N/A(没有性能要求，最大题量在 answer-explanation-export 分片) | N/A(同左) |

### gap 判定

| focus / form | 状态 | 处理 |
|--------------|------|------|
| boundary / api | 发现一处遗漏：没有核对「等式不含分数、步骤含分数」以及两类题同页时颜色是否串色 | 补 TP-API-BOUNDARY-002 |
| 其余 0 格 | 都有具体依据，见矩阵 | 保留 N/A |

### 硬下限校验

| 维度 | 分母 | 当前主表合计 | 状态 |
|------|------|------------|------|
| api | 0 | 9（7 functional + 2 boundary） | ✅ 通过 |
| ui | 5 | 5 | ✅ 通过 |
| api × security（多租户） | 不触发 | 0 | ✅ 不适用 |

---

## 本次回写 TP 清单

| 新增 ID | 位置 | 来源视角 | 标注 |
|---------|------|---------|------|
| TP-API-BOUNDARY-002 | 主表，挂 SC-20, SC-21 | 视角 B boundary / api | REVIEW-SUPPLEMENT-MATRIX-GAP |

---

## Pending Human Confirmation

（无）

---

## Extension TC 复核

本步骤时 test-cases.md 尚未生成；本分片没有 Extension TP。

---

## 判重丢弃

| 待新增条目（摘要） | 已有对应 | 判定理由 |
|------------------|---------|---------|
| 详解的分栏、分组、题号、字号 | answer-explanation-export 分片 | 版式归该分片，这里只看等式写法和颜色 |
| 试卷不出现深红色 | TP-API-FUNCTIONAL-001 | 已断言试卷没有 `B22222` |

---

## 完成状态

- [x] behaviors/docx-math-rendering.gherkin 未被修改
- [x] 补漏 TP 已回写到 test-points.md（主表 1 条，Extension 0 条）
- [x] 硬下限校验通过
- [x] 没有需要 Human 确认的项
