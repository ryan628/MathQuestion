# Review Report — desktop-ui / grade-mixed-mode

> 生成自 test-review（测试设计评审）；`test-points.md` 与本文件同目录，`behaviors/grade-mixed-mode.gherkin` 在 Feature 根目录。
> 评审来源：视角 A（业务轴）+ 视角 B（focus × form 矩阵）。fan-out 模式无 Human 口头补充，待确认项见「Pending Human Confirmation」。
> 评审日期：2026-12-18；评审对象：SC-50 ~ SC-57（SC-57 为增量刷新时新增）。

## 硬下限未达警告

无。三项硬下限全部达标（详见「硬下限校验」）。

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

- 轴 1：gherkin 与三个页面规格只涉及一种端——PC 桌面窗口（JavaFX），没有「管理端 / 学员端 / H5」等多端标识。
- 轴 2：本分片没有查询 / 列表 / 详情接口，也没有对外回传字段；界面标签来自进程内字段。
- 轴 3：三个页面规格「权限」均为 `public（单机桌面应用，无权限体系）`；gherkin 无角色 / 权限表述。
- 轴 4：单机桌面应用，无租户概念；也没有 `architecture/system.md` 的 `isMultiTenant: true` 声明。
- 轴 5：`contracts.md` 声明端点数 0，没有 void 响应与 MQ / 异步任务。

---

## 视角 B：focus × form 矩阵扫描（6 行 × 2 列）

### 矩阵快照（审计时点：test-points 已生成，test-cases 尚未生成）

| focus \ form | api | ui |
|--------------|-----|-----|
| functional | N/A(无 HTTP 端点，见下) | TP-UI-FUNCTIONAL-001 ~ 008, 012<br>EXT: TP-UI-FUNCTIONAL-009, 010, 011 |
| boundary | N/A(无 HTTP 端点，见下) | TP-UI-BOUNDARY-001 |
| security | N/A(无 HTTP 端点，见下) | N/A(无权限体系，见下) |
| idempotent | N/A(无 HTTP 端点，见下) | TP-UI-IDEMPOTENT-001（本次评审补入） |
| exception | N/A(无 HTTP 端点，见下) | EXT: TP-UI-EXCEPTION-001（本次评审补入） |
| performance | N/A(无 HTTP 端点，见下) | N/A(无性能要求，见下) |

### 0 格 / N/A 格 gap 判定

| focus / form | 当前值 | 状态 | 是否有具体依据 | 处理 |
|--------------|--------|------|--------------|------|
| 全部 api 列（6 格） | 0 | N/A | ✅ `contracts.md` 明文「无 HTTP / RPC 对外接口，端点数 0」；gherkin 头部无 `# 端点:`；`form=api` 的判定锚点是真实 HTTP 请求，本分片无请求可发。「X年级综合」名称取值正确性属 Implement 阶段 JUnit 单测（unit 层不进矩阵） | 保留 N/A |
| security / ui | 0 | N/A | ✅ 三页「权限」均为 public；本分片无角色、租户、可见性表述；项目无多租户 | 保留 N/A |
| performance / ui | 0 | N/A | ✅ gherkin 与交付决策均无性能指标；performance 在无明文要求时不强制 | 保留 N/A |
| idempotent / ui | 0 | ❌ 无依据 | 综合模式「进入—关闭」可重复触发，`gradeMixedMode` 每次被置位 / 复位，存在残留状态风险（pc-home.md dataFields） | 补 TP-UI-IDEMPOTENT-001（挂 SC-50, SC-53） |
| exception / ui | 0 | ❌ 无依据 | 综合模式输入页「确 定」有校验失败分支（pc-count-input.md 操作语义），失败后综合状态是否保持 gherkin 未覆盖 | 补 Extension TP-UI-EXCEPTION-001（EXT） |

**绝对禁止**的「api / ui 整列免 gap」未发生：api 列逐格给出了依据，ui 列除 security、performance 外都有测试点。

### 硬下限校验

| 维度 | 分母 | 当前主表合计（不含 Extension） | 状态 |
|------|------|------------------------------|------|
| form=api | 0（gherkin 无 `# 端点:`；`contracts.md` 端点数 0） | 0 | ✅ 通过（0 ≥ 0） |
| form=ui | max(页面数 3：pc-home / pc-count-input / pc-result，ui_facing 场景数 8) = 8 | TP 主表 11（TC 阶段落成同数量主表 TC） | ✅ 通过（11 ≥ 8） |
| api × security（多租户） | 不触发（非多租户） | 0 | ✅ 不适用 |

ui_facing 场景数 = 8：SC-50 ~ SC-57 的 When / Then 均含点击、页面标签或弹窗标题关键词。

---

## Pending Human Confirmation

当前无待确认项。下面两条原待确认项均已由 Human 决定，保留记录。

- **[GAP-001]** 综合模式关闭后再次进入时，题量与页数输入框是回填上一次的值，还是恢复默认值（100 / 1）？
  - 来源：视角 B（focus×form：idempotent / ui）
  - 背景：pc-count-input.md 说题量、页数「原值回填」，ADR-03 说关闭综合模式不保存、不恢复进入前的选择，但没提「题量 / 页数」这两个输入值属不属于「选择状态」。gherkin 与规格都没有明文。
  - 结论：Human 已决定「保留上次填的值」。
  - 处理：TP-UI-IDEMPOTENT-001、TC-UI-IDEMPOTENT-001、MTC-UI-010 均已加入「第一轮改题量 50 / 页数 2，第二轮再进入仍显示 50 / 2」的断言。
  - status: resolved

- **[GAP-002]** 综合模式下，结果页「实时预览题目」弹窗的标题要怎么显示？
  - 来源：视角 A 之外的规格空白（识别自 pc-preview-dialog.md 功能点 1）
  - 背景：弹窗标题固定写作「题目与答案实时预览 - {题型名}」。综合模式没有单一题型名，SC-52 只规定了结果页摘要不显示题型名，没提预览弹窗。
  - 结论：Human 已确认纳入本次修复范围，并在行为规格里新增 SC-57（综合模式标题「题目与答案实时预览 - 七年级综合」，不含上册第一个题型名）；SC-55 同步补一句单学期标题断言（「题目与答案实时预览 - 整十整百数乘一位数」）。
  - 处理：新增 TP-UI-FUNCTIONAL-012 / TC-UI-FUNCTIONAL-012 / MTC-UI-015 覆盖 SC-57；TP-UI-FUNCTIONAL-006 / TC-UI-FUNCTIONAL-006 / MTC-UI-006 补标题断言；走查时标题是通过 / 不通过的明确判据，不再只做「目击记录」。
  - status: resolved

---

## Extension TC 复核

审计时点 `test-cases.md` 尚未生成，无 Extension TC 可复核。后续 TC 阶段对 4 条 Extension TP（FUNCTIONAL-009 / 010 / 011、EXCEPTION-001）各落 1 条 Extension TC，复核结论预先给出：

| Extension 项 | 描述 | 判别 | 理由 |
|--------------|------|------|------|
| TP-UI-FUNCTIONAL-009 | 单学期不显示关闭开关、「返 回」仍回题型页 | ✅ 保留 | 防止综合模式改动回归污染单学期页面；页面规格有明文 |
| TP-UI-FUNCTIONAL-010 | 综合结果页「再出一组题」保持综合 | ✅ 保留 | 规格有明文；导出命名随综合状态传递，需实机确认 |
| TP-UI-FUNCTIONAL-011 | 结果页返回主菜单后改选单学期 | ✅ 保留 | 状态复位路径，gherkin SC-54 只覆盖输入页路径 |
| TP-UI-EXCEPTION-001 | 非法题量不破坏综合状态 | ✅ 保留 | 默认保留；是否回流 G1 补场景由 Human 在后续自行判断 |

---

## 判重丢弃

| 待新增条目（摘要） | 已有对应 ID | 判定理由 |
|------------------|------------|---------|
| 综合模式点「返 回」后标签恢复单学期 | TP-UI-FUNCTIONAL-007 | SC-56 第三个 Then 已含该断言 |
| 综合模式点「关闭年级综合」后重选单学期标签 | TP-UI-FUNCTIONAL-005 | SC-54 已覆盖该路径 |
| 综合模式文件名前缀「七年级综合_」断言 | 不属本分片 | 文件命名行为在 paper-export 分片（SC-25 ~ SC-28）；本分片仅在 TP-UI-FUNCTIONAL-005 / 010 把结果页可见的文件名当作界面传参的佐证 |

---

## 完成状态

- [x] behaviors/grade-mixed-mode.gherkin 未被本流程修改
- [x] 补漏 TP 已回写到 test-points.md（TP-UI-IDEMPOTENT-001、TP-UI-EXCEPTION-001）
- [x] 硬下限校验通过
- [x] Extension TC 复核：预判完成，TC 落盘后沿用
- [x] 视角 A / 视角 B 已合并并去重；原 2 条待 Human 业务判断项（GAP-001、GAP-002）均已解决，无待确认项
- [x] 增量刷新：gherkin 新增 SC-57、SC-55 增加标题断言，test-points / test-cases / manual-cases 已同步

## 信源清单

<!-- sources-manifest:begin -->
### fix-grade-mixed-mode @ 2026-12-18

- specs：`sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin#SC-50 ~ SC-57`
- specs：`sdlc/specs/features/desktop-ui/ui/views/pc-home.md`、`pc-count-input.md`、`pc-result.md`、`pc-preview-dialog.md`
- specs：`sdlc/specs/features/desktop-ui/contracts.md`（无 HTTP / RPC 接口声明）
- 文档：交付 `fix-grade-mixed-mode` 的 `decisions.md#ADR-01`、`#ADR-03`、`#ADR-04`；`tasks.md`
- 测试规则：`knowledge/test/test-id-taxonomy.md`、`test-coverage-rules.md`、`business-coverage-rules.md`
<!-- sources-manifest:end -->
