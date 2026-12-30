# Review Report — desktop-ui / choose-answer-explanation

> 生成自 test-review（测试设计评审）；`test-points.md` 与本文件同目录，`behaviors/choose-answer-explanation.gherkin` 在 Feature 根目录。
> 评审来源：视角 A（业务轴）+ 视角 B（focus × form 矩阵）。待确认项见「Pending Human Confirmation」。
> 评审日期：2026-12-29；评审对象：SC-58 ~ SC-67。

## 硬下限未达警告

无。硬下限全部达标（详见「硬下限校验」）。

---

## 视角 A：业务轴扫描

| 业务轴 | 触发 | 覆盖状态 | 缺漏数 | 补充 TP / Extension TP ID |
|--------|------|---------|--------|-------------------------|
| 1 多端差异需求 | 否 | N/A | 0 | — |
| 2 数据查询与字段断言 | 否 | N/A | 0 | — |
| 3 权限分级与越权 | 否 | N/A | 0 | — |
| 4 多租户数据隔离 | 否 | N/A | 0 | — |
| 5 异步触发接口数据量边界 | 否 | N/A | 0 | — |

触发判断依据：

- 轴 1：只有电脑桌面窗口一种端。
- 轴 2：没有查询、列表、详情接口，也没有对外回传字段。
- 轴 3：pc-count-input、pc-preview-dialog 的「权限」都是 `public（单机桌面应用，无权限体系）`。
- 轴 4：单机桌面应用，没有租户。
- 轴 5：`contracts.md` 端点数 0，没有消息和异步任务。

---

## 视角 B：focus × form 矩阵扫描（6 行 × 2 列）

### 矩阵快照（审计时点：test-points 已生成，test-cases 尚未生成）

| focus \ form | api | ui |
|--------------|-----|-----|
| functional | N/A(没有可调用的公开 API，见下) | TP-UI-FUNCTIONAL-001 ~ 011<br>EXT: TP-UI-FUNCTIONAL-012, 013 |
| boundary | N/A(没有可调用的公开 API，见下) | TP-UI-BOUNDARY-001 ~ 004 |
| security | N/A(没有可调用的公开 API，见下) | N/A(无权限体系，见下) |
| idempotent | N/A(没有可调用的公开 API，见下) | TP-UI-IDEMPOTENT-001 |
| exception | N/A(没有可调用的公开 API，见下) | EXT: TP-UI-EXCEPTION-001 |
| performance | N/A(没有可调用的公开 API，见下) | N/A(无性能要求，见下) |

### 0 格 / N/A 格 gap 判定

| focus / form | 当前值 | 状态 | 是否有具体依据 | 处理 |
|--------------|--------|------|--------------|------|
| 全部 api 列（6 格） | 0 | N/A | ✅ `contracts.md` 端点数 0，gherkin 没有 `# 端点:`；契约没有读写勾选状态的公开方法；`Exporter.exportPages` 属于 paper-export，由该 Feature 的分片测试 | 保留 N/A |
| security / ui | 0 | N/A | ✅ 两个页面「权限」都是 public，gherkin 没有角色或数据可见性表述 | 保留 N/A |
| performance / ui | 0 | N/A | ✅ 本分片 gherkin 没有性能指标 | 保留 N/A |

逐条核对 SC-58 ~ SC-67 的每个 Then / And，都已有对应 TP，本次评审没有发现需要回写的缺口。

### 硬下限校验

| 维度 | 分母 | 当前主表合计（不含 Extension） | 状态 |
|------|------|------------------------------|------|
| form=api | 0（gherkin 没有 `# 端点:`；`contracts.md` 端点数 0） | 0 | ✅ 通过（0 ≥ 0） |
| form=ui | max(页面数 2：pc-count-input / pc-preview-dialog，ui_facing 场景数 10) = 10 | TP 主表 16 | ✅ 通过（16 ≥ 10） |
| api × security（多租户） | 不触发（非多租户） | 0 | ✅ 不适用 |

---

## Pending Human Confirmation

（无）

---

## Extension TC 复核

评审时 `test-cases.md` 尚未生成。以下是对 3 条 Extension TP 的判断，TC 阶段各落 1 条 Extension TC：

| Extension 项 | 描述 | 判别 | 理由 |
|--------------|------|------|------|
| TP-UI-FUNCTIONAL-012 | 再出一组题仍带详解 | ✅ 保留 | 走同一个生成方法，但入口在结果页，gherkin 没有写 |
| TP-UI-FUNCTIONAL-013 | 只勾答案不勾详解 | ✅ 保留 | 确认界面没有把「详解」误传成勾选 |
| TP-UI-EXCEPTION-001 | 题量填错后勾选不丢 | ✅ 保留 | 校验失败留在本页，勾选应保持 |

---

## 判重丢弃

| 待新增条目（摘要） | 已有对应 ID | 判定理由 |
|------------------|------------|---------|
| 一到四年级进入时「同时导出答案」仍可勾选 | TP-UI-BOUNDARY-002 | 该测试点已在四年级勾选和取消答案 |
| 详解的分栏、颜色、分组和题号样式 | 不属本分片 | 归 paper-export 的 `answer-explanation-export` 分片；本分片只核对有没有详解 |
| 各题型答案的最简写法逐条核对 | 不属本分片 | 归 question-generation 的 `simplest-form-answers` 分片；本分片只核对预览显示的是最简写法 |

---

## 完成状态

- [x] behaviors/choose-answer-explanation.gherkin 未被本流程修改
- [x] 没有需要回写的 TP
- [x] 硬下限校验通过
- [x] Extension TP 已逐条判断
- [x] 视角 A / 视角 B 已合并并去重，无待确认项

## 信源清单

<!-- sources-manifest:begin -->
### feat-answer-explanation @ 2026-12-29

- specs：`sdlc/specs/features/desktop-ui/behaviors/choose-answer-explanation.gherkin#SC-58`（SC-58 ~ SC-67）
- specs：`sdlc/specs/features/desktop-ui/ui/views/pc-count-input.md`、`pc-preview-dialog.md`、`pc-result.md`
- specs：`sdlc/specs/features/desktop-ui/contracts.md`
- 测试规则：`knowledge/test/test-id-taxonomy.md`、`test-coverage-rules.md`、`business-coverage-rules.md`
<!-- sources-manifest:end -->
