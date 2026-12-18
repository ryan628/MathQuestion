---
test_id_version: v2
derived_from_gherkin_hash: 65e81bca9945fa5f8a0235ffef2e615371622a7c38fe7f5d3604b6464926ca1d
---

# 测试点清单

Feature：desktop-ui（桌面出卷界面）
分片：grade-mixed-mode（年级综合模式界面，SC-50 ~ SC-57）
生成时间：2026-12-18

> 编号格式 `TP-{FORM}-{FOCUS}-xxx`（FORM ∈ {api, ui}，FOCUS 闭集见 `knowledge/test/test-id-taxonomy.md`）。
>
> `covers (SC)` 列反指 `behaviors/grade-mixed-mode.gherkin` 的 SC-NN；Extension TP 段填 `(EXT)`。不使用 `us:` 字段 / `US` 列。
>
> 验证方式说明：本项目是 Java 17 + JavaFX 桌面应用，没有 HTTP 端点，也没有 JavaFX 界面自动化框架（决策 ADR-04 明确不引入 TestFX）。所以本分片的 `form=ui` 测试点由 Verify 阶段**实机走查**，不对应自动化脚本；这是已确认的决策，不是设计遗漏。

## 知识来源

> **知识来源**
> - `sdlc/specs/features/desktop-ui/ui/views/pc-home.md`、`pc-count-input.md`、`pc-result.md` → 三个页面的入口/出口、操作表、`gradeMixedMode` 状态变更语义、标签字段映射
> - `sdlc/specs/features/desktop-ui/contracts.md` → 声明「无 HTTP / RPC 对外接口，端点数 0」，作为 `form=api` 全格 N/A 的依据
> - `sdlc/specs/features/desktop-ui/ui/views/pc-preview-dialog.md` → 预览弹窗标题格式「题目与答案实时预览 - {名称}」（SC-55、SC-57 的标题断言依据；原规格空白 GAP-002 已由 Human 确认纳入并新增 SC-57）
> - `[知识库无对应记录，依赖需求文档]`：项目没有 `knowledge/{domain}/` 业务知识库，业务规则全部取自上面的 specs 与交付决策

## 信源清单

<!-- sources-manifest:begin -->
### fix-grade-mixed-mode @ 2026-12-18

- specs：`sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin#SC-50 ~ SC-57`
- specs：`sdlc/specs/features/desktop-ui/ui/views/pc-home.md#功能点`、`#路由与字段映射`、`#内部状态`、`#操作语义`
- specs：`sdlc/specs/features/desktop-ui/ui/views/pc-count-input.md#功能点`、`#路由与字段映射`、`#操作`、`#操作语义`、`#页面事件`
- specs：`sdlc/specs/features/desktop-ui/ui/views/pc-result.md#功能点`、`#路由与字段映射`、`#操作语义`
- specs：`sdlc/specs/features/desktop-ui/ui/views/pc-preview-dialog.md#功能点`
- specs：`sdlc/specs/features/desktop-ui/contracts.md`（无 HTTP / RPC 接口声明）
- 文档：交付 `fix-grade-mixed-mode` 的 `decisions.md#ADR-01`、`#ADR-03`、`#ADR-04`；`tasks.md`（mainview-mixed-labels、mainview-close-switch、wire-mixed-export 三个任务）
<!-- sources-manifest:end -->

## 测试点总览

| TP-ID | covers (SC) | 验证条件摘要 | 期望结果摘要 | form | 来源 |
|-------|-------------|------------|------------|------|------|
| TP-UI-FUNCTIONAL-001 | SC-50 | 首页点七年级卡片「年级综合」 | 直接进入输入页，不经过题型选择页 | ui | pc-home.md 功能点 4 |
| TP-UI-FUNCTIONAL-002 | SC-51 | 综合模式输入页看已选摘要 | 年级标签「七年级综合」，无题型标签 | ui | pc-count-input.md 功能点 1 |
| TP-UI-FUNCTIONAL-003 | SC-52 | 综合模式生成后看结果页摘要 | 年级标签「七年级综合」，无题型名 | ui | pc-result.md 功能点 1 |
| TP-UI-FUNCTIONAL-004 | SC-53 | 综合模式输入页点「关闭年级综合」 | 回到首页，综合模式已关 | ui | pc-count-input.md 功能点 2、ADR-03 |
| TP-UI-FUNCTIONAL-005 | SC-54 | 关闭后重选三年级上册 + 整十整百数乘一位数并生成 | 按单学期单题型出题，标签与文件名恢复单学期 | ui | pc-count-input.md、pc-result.md 功能点 2 |
| TP-UI-FUNCTIONAL-006 | SC-55 | 单学期模式看输入页与结果页摘要，并在结果页打开预览弹窗 | 年级标签「三年级第一学期」+ 题型标签「整十整百数乘一位数」；弹窗标题「题目与答案实时预览 - 整十整百数乘一位数」 | ui | pc-count-input.md 路由与字段映射、pc-preview-dialog.md 功能点 |
| TP-UI-FUNCTIONAL-007 | SC-56 | 综合模式输入页点「返 回」 | 回首页，综合模式已关，重选后标签为单学期 | ui | pc-count-input.md 操作表 |
| TP-UI-FUNCTIONAL-008 | SC-56 | 综合模式输入页按 ESC | 同上 | ui | pc-count-input.md 操作表、页面事件 |
| TP-UI-FUNCTIONAL-012 | SC-57 | 综合模式生成后在结果页点「实时预览题目」 | 弹窗标题「题目与答案实时预览 - 七年级综合」，不含上册第一个题型名 | ui | pc-preview-dialog.md 功能点 |
| TP-UI-BOUNDARY-001 | SC-51, SC-52 | 首尾年级（一年级、九年级）综合标签 | 「一年级综合」「九年级综合」，不出现阿拉伯数字年级名 | ui | ADR-02 |
| TP-UI-IDEMPOTENT-001 | SC-50, SC-53 | 进入综合模式、关闭、再进入、再关闭 | 两轮表现一致，无残留；再进入时题量、页数框回填上次填的值 | ui | pc-home.md 内部状态、pc-count-input.md「原值回填」 |

---

## SC-50：点击年级综合按钮进入综合模式输入页

### TP-UI-FUNCTIONAL-001 首页「年级综合」直达输入页

> covers (SC): SC-50

- **验证条件**：用户位于首页，点击「七年级」卡片上的「年级综合」按钮。
- **期望结果**：界面切换到参数输入页（有题量输入框、页数输入框、保存路径、「确 定」「返 回」按钮）；过程中没有出现题型选择页；输入页左侧年级标签为「七年级综合」。
- **form**：ui（focus = functional）
- **来源**：pc-home.md 功能点 4「进入年级综合：…直接进入参数输入页（跳过题型选择）」；pc-home.md 操作语义「年级综合」行

## SC-51：综合模式输入页标签显示 X年级综合

### TP-UI-FUNCTIONAL-002 综合模式输入页摘要只显示年级综合

> covers (SC): SC-51

- **验证条件**：用户位于「七年级」综合模式的输入页，查看左侧已选摘要。
- **期望结果**：年级标签文字等于「七年级综合」；摘要区没有任何题型名文字，也没有题型标签控件；标签不是「七年级第一学期」「七年级上册」「7年级综合」。
- **form**：ui（focus = functional）
- **来源**：pc-count-input.md 功能点 1「综合模式只显示『X年级综合』…不显示题型标签」；路由与字段映射「左侧题型标签 ← 综合模式：不显示」

## SC-52：综合模式结果页标签显示 X年级综合

### TP-UI-FUNCTIONAL-003 综合模式结果页摘要只显示年级综合

> covers (SC): SC-52

- **验证条件**：用户已按「七年级」综合模式点「确 定」完成一次生成，停留在结果页，查看左侧摘要。
- **期望结果**：年级标签等于「七年级综合」；摘要区没有题型名；摘要里「每页 N 题 × 共 M 页」与「共计: N 道题目」仍然正常显示。
- **form**：ui（focus = functional）
- **来源**：pc-result.md 功能点 1「综合模式只显示『X年级综合』，不显示题型名」；选择摘要区数据绑定

## SC-53：综合模式界面提供关闭开关并恢复单学期选择状态

### TP-UI-FUNCTIONAL-004 点「关闭年级综合」回首页

> covers (SC): SC-53

- **验证条件**：用户处于「七年级」综合模式输入页，在年级标签正下方点击「关闭年级综合」按钮。
- **期望结果**：界面回到首页（学期选择页，9 张年级卡片）；之后不再处于综合模式——用户必须重新点「上 册」/「下 册」选学期、再选题型，进入的输入页不再带「七年级综合」标签，也没有残留上一次综合模式的年级或题型选择（决策 ADR-03：不保存、不恢复进入综合前的选择）。
- **form**：ui（focus = functional）
- **来源**：pc-count-input.md 功能点 2 与操作表「关闭年级综合」行；decisions ADR-03

## SC-54：关闭综合模式后恢复单学期单题型选择与出题

### TP-UI-FUNCTIONAL-005 关闭综合后单学期出题正常

> covers (SC): SC-54

- **验证条件**：用户先开启并关闭了综合模式，再在首页点「三年级」的「上 册」，选题型「整十整百数乘一位数」，进入输入页后生成。
- **期望结果**：输入页年级标签为「三年级第一学期」、题型标签为「整十整百数乘一位数」；生成后结果页同样显示这两个标签；结果页「保存路径」中导出文件名为「三年级上册_口算题.docx」（不是「…综合_口算题.docx」）；点「实时预览题目」，题目均属于「整十整百数乘一位数」一类，不混入其他学期题型。
- **form**：ui（focus = functional）
- **来源**：pc-count-input.md 路由与字段映射；pc-result.md 功能点 2（文件名示例）；pc-home.md 操作语义「上 册」（`gradeMixedMode=false`）

## SC-55：单学期模式界面标签保持不变

### TP-UI-FUNCTIONAL-006 单学期输入页与结果页标签不变

> covers (SC): SC-55

- **验证条件**：用户从未开启综合模式，选择「三年级上册」+「整十整百数乘一位数」，依次查看输入页与结果页的已选摘要，并在结果页点「实时预览题目」打开预览弹窗。
- **期望结果**：输入页与结果页年级标签均为「三年级第一学期」，题型标签均为「整十整百数乘一位数」；两页都不出现「三年级综合」字样；预览弹窗标题显示「题目与答案实时预览 - 整十整百数乘一位数」。
- **form**：ui（focus = functional）
- **来源**：pc-count-input.md、pc-result.md「左侧年级标签 / 左侧题型标签」单学期映射；pc-preview-dialog.md 功能点（标题格式）

## SC-56：综合模式下点击返回或按 ESC 返回首页并关闭综合模式

### TP-UI-FUNCTIONAL-007 点「返 回」回首页并关闭综合模式

> covers (SC): SC-56

- **验证条件**：用户处于「七年级」综合模式输入页，点击底部「返 回」按钮。
- **期望结果**：回到首页（不是题型选择页）；综合模式已关闭；此后用户选「三年级上册」+「整十整百数乘一位数」进入输入页，年级标签显示「三年级第一学期」，题型标签显示「整十整百数乘一位数」。
- **form**：ui（focus = functional）
- **来源**：pc-count-input.md 出口「『返 回』按钮 / ESC → …综合模式：关闭综合模式并回首页」；操作表「返 回」行；decisions ADR-03

### TP-UI-FUNCTIONAL-008 按 ESC 回首页并关闭综合模式

> covers (SC): SC-56

- **验证条件**：用户处于「七年级」综合模式输入页（焦点不在文本输入框内），按键盘 ESC。
- **期望结果**：与 TP-UI-FUNCTIONAL-007 完全一致——回到首页、综合模式已关闭、之后单学期选择显示单学期标签与题型名。
- **form**：ui（focus = functional）
- **来源**：pc-count-input.md 操作表「键盘 ESC」行、页面事件「ESC → backBtn.fire()」

## SC-57：综合模式预览弹窗标题显示 X年级综合

### TP-UI-FUNCTIONAL-012 综合模式预览弹窗标题只显示年级综合

> covers (SC): SC-57

- **验证条件**：用户已按「七年级」综合模式完成一次生成，停留在结果页，点击「👁 实时预览题目」。
- **期望结果**：预览弹窗标题严格等于「题目与答案实时预览 - 七年级综合」；标题中不出现上册第一个题型名（综合入口内部把所选题型置为上册首个题型，标题不得泄露它）。关闭弹窗后，同一结果页再点一次，标题不变。
- **form**：ui（focus = functional）
- **来源**：gherkin SC-57；pc-preview-dialog.md 功能点（标题格式「题目与答案实时预览 - {名称}」）；Human 确认纳入本次修复范围

## 边界：首尾年级

### TP-UI-BOUNDARY-001 首尾年级的综合标签

> covers (SC): SC-51, SC-52

- **验证条件**：分别点击「一年级」（小学首个年级）与「九年级」（初中末个年级）卡片上的「年级综合」，查看输入页标签；各生成一次，查看结果页标签。
- **期望结果**：输入页与结果页标签分别为「一年级综合」「九年级综合」；标签里的年级是中文数字，不出现「1年级综合」「9年级综合」；两页都没有题型名。
- **form**：ui（focus = boundary）
- **来源**：decisions ADR-02（中文年级名数组 `{"一年级",…,"九年级"}` 按 `year-1` 取值，首尾下标是数组边界）；pc-home.md 功能点 1（小学 6 张 + 初中 3 张卡片）

---

## Extension TP（gherkin 外补强）

> 以下条款在页面规格或决策里有明文，但 gherkin 没有对应场景。`covers (SC)` 填 `(EXT)`；默认不回流改 gherkin。

> 校验脚本不允许 test-points.md 表格行出现 `(EXT)`，因此本段以清单代替汇总表，每条的 `covers (SC): (EXT)` 写在下方详细小节里。

- TP-UI-FUNCTIONAL-009：单学期输入页不显示「关闭年级综合」，「返 回」仍回题型选择页（来源 pc-count-input.md 操作表、出口）
- TP-UI-FUNCTIONAL-010：综合模式结果页「再出一组题」后仍为综合标签与文件名前缀（来源 pc-result.md 操作语义、ADR-01）
- TP-UI-FUNCTIONAL-011：综合模式结果页「返回主菜单」后改选单学期，不残留综合模式（来源 pc-result.md 操作表、pc-home.md dataFields）
- TP-UI-EXCEPTION-001：综合模式输入页输入非法题量后停留本页且综合状态不变（来源 pc-count-input.md 操作语义「确 定」失败反馈）`REVIEW-SUPPLEMENT-MATRIX-GAP`

### TP-UI-FUNCTIONAL-009 单学期输入页不出现关闭开关且「返 回」不变

> covers (SC): (EXT)

- **验证条件**：用户经「三年级」「上 册」选题型进入单学期输入页，查看是否有「关闭年级综合」按钮；再点「返 回」。
- **期望结果**：页面上没有「关闭年级综合」按钮；点「返 回」回到题型选择页（不是首页），年级、题型标签保持单学期。
- **form**：ui（focus = functional）
- **来源**：pc-count-input.md 操作表「关闭年级综合：显示条件仅 gradeMixedMode=true」；出口「『返 回』…单学期：题型选择页」

### TP-UI-FUNCTIONAL-010 综合模式「再出一组题」保持综合

> covers (SC): (EXT)

- **验证条件**：综合模式已生成并停留结果页，点「🔄 再出一组题」。
- **期望结果**：仍停留结果页并刷新数据；年级标签仍为「七年级综合」且无题型名；「保存路径」中文件名仍以「七年级综合_」开头。
- **form**：ui（focus = functional）
- **来源**：pc-result.md 操作语义「再出一组题 → executeGenerate() → showResultPage()」；decisions ADR-01（`gradeMixed` 由 `gradeMixedMode` 传入导出）

### TP-UI-FUNCTIONAL-011 综合结果页返回主菜单后改选单学期

> covers (SC): (EXT)

- **验证条件**：综合模式已生成，在结果页点「🏠 返回主菜单」，再点「三年级」「上 册」选「整十整百数乘一位数」并生成。
- **期望结果**：新输入页与新结果页标签为「三年级第一学期」+ 题型名；文件名为「三年级上册_口算题.docx」；没有残留「七年级综合」。
- **form**：ui（focus = functional）
- **来源**：pc-home.md 操作语义「上 册」置 `gradeMixedMode=false`；pc-result.md 操作表「返回主菜单 → showHomePage()」

### TP-UI-EXCEPTION-001 综合模式下输入非法题量不破坏综合状态

> covers (SC): (EXT)

- **验证条件**：综合模式输入页，把题量填 0 点「确 定」；再填 201 点「确 定」；再填非数字（如 abc）点「确 定」。每次关闭弹窗后观察页面。
- **期望结果**：每次都弹出错误提示（范围提示或「请输入合法的数字！」）；关闭后仍在综合模式输入页，年级标签仍是「七年级综合」，无题型标签，「关闭年级综合」按钮仍显示。
- **form**：ui（focus = exception）
- **来源**：pc-count-input.md 操作语义「确 定」失败反馈；入口「自循环：校验失败停留在本页」

---

## 补充：幂等

### TP-UI-IDEMPOTENT-001 重复进入、关闭综合模式 `REVIEW-SUPPLEMENT-MATRIX-GAP`

> covers (SC): SC-50, SC-53

- **验证条件**：首页点「七年级」「年级综合」→ 点「关闭年级综合」回首页 → 再点「七年级」「年级综合」→ 再点「关闭年级综合」，共两轮。
- **期望结果**：两轮表现完全一致——每次进入都直达输入页且标签为「七年级综合」，每次关闭都回到首页；第二轮没有因第一轮残留而多出题型标签、错位标签或需要额外点击。**题量与页数回填上次值**（Human 已决定，GAP-001）：第一轮把题量改成 50、页数改成 2 后关闭，第二轮再进入时题量框显示 50、页数框显示 2（不是默认 100 / 1）。
- **form**：ui（focus = idempotent）
- **来源**：pc-home.md dataFields `gradeMixedMode`（每次点「年级综合」置 true，关闭置 false）；ADR-03（不保存快照）；pc-count-input.md「原值回填」；Human 对 GAP-001 的决定「保留上次填的值」

---

## 覆盖率自检（focus × form 单张矩阵）

| focus \ form | api | ui |
|--------------|-----|-----|
| functional | N/A(见下) | TP-UI-FUNCTIONAL-001, 002, 003, 004, 005, 006, 007, 008, 012<br>EXT: TP-UI-FUNCTIONAL-009, 010, 011 |
| boundary | N/A(见下) | TP-UI-BOUNDARY-001 |
| security | N/A(见下) | N/A(见下) |
| idempotent | N/A(见下) | TP-UI-IDEMPOTENT-001 |
| exception | N/A(见下) | EXT: TP-UI-EXCEPTION-001 |
| performance | N/A(见下) | N/A(见下) |

### gap 检查说明（0 格依据）

- **全部 api 列（6 格）**：`contracts.md` 明文「无 HTTP / RPC 对外接口（单机桌面应用，端点数 0）」，本分片 gherkin 头部也没有 `# 端点:` 注释行；`form=api` 的判定锚点是「发真实 HTTP 请求」，本分片没有可发的请求。「X年级综合」名称由模型层取值的正确性（18 个学期逐个断言）属于 Implement 阶段 JUnit 单测，按分类规则 unit 层不进 gap 矩阵、不挂 `covers (SC)`。
- `security / ui`：三个页面规格的「权限」一栏均为 `public（单机桌面应用，无权限体系）`；本分片 SC-50~56 没有角色、租户、可见性相关表述，且项目无多租户架构。
- `performance / ui`：gherkin 与交付决策均未提出性能要求（无响应时间或数据量指标），按分类规则 performance 在无明文要求时不强制。
- 其余 ui 格都有测试点，不属于 0 格。

### SC 覆盖表（SC-50 ~ SC-57）

| SC | TP |
|----|----|
| SC-50 | TP-UI-FUNCTIONAL-001, TP-UI-IDEMPOTENT-001 |
| SC-51 | TP-UI-FUNCTIONAL-002, TP-UI-BOUNDARY-001 |
| SC-52 | TP-UI-FUNCTIONAL-003, TP-UI-BOUNDARY-001 |
| SC-53 | TP-UI-FUNCTIONAL-004, TP-UI-IDEMPOTENT-001 |
| SC-54 | TP-UI-FUNCTIONAL-005 |
| SC-55 | TP-UI-FUNCTIONAL-006（含预览弹窗标题断言） |
| SC-56 | TP-UI-FUNCTIONAL-007, 008 |
| SC-57 | TP-UI-FUNCTIONAL-012（新增） |

计数：主表 TP 11 条（FUNCTIONAL 9 + BOUNDARY 1 + IDEMPOTENT 1，均 form=ui），Extension TP 4 条，合计 15 条；SC 覆盖 8 / 8。
