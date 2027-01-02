---
test_id_version: v2
derived_from_gherkin_hash: c606e6101b3f2b7adec721ed0660a5352a6c8bcd04e7e0d19b5edb68070a0b0b
---

# 测试点清单

Feature：desktop-ui（桌面出卷界面）
分片：choose-answer-explanation（选择答案是否带详解，SC-58 ~ SC-67）
生成时间：2026-12-29

> 编号格式 `TP-{FORM}-{FOCUS}-xxx`（FORM ∈ {api, ui}，FOCUS 闭集见 `knowledge/test/test-id-taxonomy.md`）。
>
> `covers (SC)` 列反指 `behaviors/choose-answer-explanation.gherkin` 的 SC-NN；Extension TP 段填 `(EXT)`。不使用 `us:` 字段 / `US` 列。
>
> 验证方式说明：本项目是 JavaFX 桌面应用，没有 HTTP 端点。`form=ui` 指用 TestFX 操作真实窗口：点击、读勾选框状态、解压导出的文件核对。`form=api` 指调用进程内公开 API。

## 知识来源

> **知识来源**
> - `sdlc/specs/features/desktop-ui/ui/views/pc-count-input.md` → 两个勾选框的默认值、联动、禁用条件、说明文字和位置
> - `sdlc/specs/features/desktop-ui/ui/views/pc-preview-dialog.md` → 预览弹窗两个页签的内容，不显示题号和详解
> - `sdlc/specs/features/desktop-ui/contracts.md` → `exportAnswer`、`exportExplanation` 的保留和清除规则，传给导出的 `withExplanation` 取值
> - `sdlc/specs/features/desktop-ui/ui/views/pc-result.md` → 「再出一组题」「返回主菜单」的行为、试卷文件名
> - `[知识库无对应记录，依赖需求文档]`：项目没有 `knowledge/{domain}/` 业务知识库，规则全部取自上面的 specs

## 信源清单

<!-- sources-manifest:begin -->
### feat-answer-explanation @ 2026-12-29

- specs：`sdlc/specs/features/desktop-ui/behaviors/choose-answer-explanation.gherkin#SC-58`（SC-58 ~ SC-67）
- specs：`sdlc/specs/features/desktop-ui/ui/views/pc-count-input.md#功能点`、`#路由与字段映射`、`#内部状态`、`#答案选项区 (form)`、`#操作`、`#操作语义`
- specs：`sdlc/specs/features/desktop-ui/ui/views/pc-preview-dialog.md#功能点`、`#答案页签 (tabs)`
- specs：`sdlc/specs/features/desktop-ui/ui/views/pc-result.md#操作语义`
- specs：`sdlc/specs/features/desktop-ui/contracts.md#数据传递契约（被引用的 schema / 内部传参约束 / 跨模块数据形状）`、`#MainView 界面状态字段`、`#常量与界面文案（MainView）`
<!-- sources-manifest:end -->

## 测试点总览

| TP-ID | covers (SC) | 验证条件摘要 | 期望结果摘要 | form | 来源 |
|-------|-------------|------------|------------|------|------|
| TP-UI-FUNCTIONAL-001 | SC-58 | 刚打开软件，进五年级题型的输入页 | 有「详解」勾选框，未勾选 | ui | pc-count-input.md 功能点 8 |
| TP-UI-FUNCTIONAL-002 | SC-59 | 五年级单题型，先勾答案再勾详解并确定 | 「详解」由灰变可勾选，答案文档带详解 | ui | pc-count-input.md 功能点 7、8 |
| TP-UI-FUNCTIONAL-003 | SC-59 | 九年级「年级综合」，先勾答案再勾详解并确定 | 同上 | ui | pc-count-input.md 功能点 8 |
| TP-UI-FUNCTIONAL-004 | SC-61 | 两个都勾选后取消答案，再确定 | 「详解」未勾选且灰色，只生成试卷 | ui | contracts.md `exportExplanation` |
| TP-UI-FUNCTIONAL-005 | SC-61 | 取消答案后重新勾选答案 | 「详解」可勾选但未勾选 | ui | pc-count-input.md 操作语义 |
| TP-UI-FUNCTIONAL-006 | SC-63 | 勾选两项后点「返 回」，换同学期另一题型 | 两项仍勾选 | ui | contracts.md 界面状态字段 |
| TP-UI-FUNCTIONAL-007 | SC-63 | 勾选两项并生成，返回主菜单后进入九年级题型 | 两项仍勾选 | ui | contracts.md 界面状态字段 |
| TP-UI-FUNCTIONAL-008 | SC-64 | 勾选两项后重新构造 MainView，再进五年级输入页 | 「详解」未勾选；偏好里没有勾选记录 | ui | contracts.md「不写入磁盘」 |
| TP-UI-FUNCTIONAL-009 | SC-65 | 五年级勾选两项后改选四年级并导出 | 「详解」未勾选且灰色，两个文档都没有题号和详解 | ui | contracts.md `withExplanation` |
| TP-UI-FUNCTIONAL-010 | SC-65 | 接上一条，不取消答案，改回五年级 | 「详解」恢复勾选 | ui | pc-count-input.md 路由与字段映射 |
| TP-UI-FUNCTIONAL-011 | SC-67 | 勾选详解生成后打开预览，看参考答案 | 完整等式、答案最简、没有题号和详解 | ui | pc-preview-dialog.md 功能点 4 |
| TP-UI-BOUNDARY-001 | SC-60 | 未勾选答案时点击「详解」 | 保持灰色且未勾选 | ui | pc-count-input.md 操作表 |
| TP-UI-BOUNDARY-002 | SC-62 | 四年级下册单题型，勾选和取消答案 | 「详解」始终灰色且未勾选，写明「五年级起支持」 | ui | pc-count-input.md 答案选项区 |
| TP-UI-BOUNDARY-003 | SC-59, SC-62 | 一到九年级「年级综合」逐个查看 | 一到四年级不能勾，五到九年级能勾 | ui | pc-count-input.md computed |
| TP-UI-BOUNDARY-004 | SC-66 | 五年级勾详解后，在四年级取消并重勾答案，再改回 | 「详解」可勾选但未勾选 | ui | contracts.md `exportExplanation` |
| TP-UI-IDEMPOTENT-001 | SC-61 | 连续两轮「勾答案、勾详解、取消答案」 | 两轮结果相同，没有残留勾选 | ui | pc-count-input.md 操作语义 |

---

## SC-58：参数输入页提供详解勾选项且首次未勾选

### TP-UI-FUNCTIONAL-001 首次进入时有「详解」且未勾选

> covers (SC): SC-58

- **验证条件**：软件刚打开，没有动过任何勾选框，选「五年级」「上 册」「两位小数加法口算」进入参数输入页。
- **期望结果**：「同时导出答案」与「详解」两个勾选框在同一行，「详解」在右；两者都未勾选；页面上没有「五年级起支持」。
- **form**：ui（focus = functional）
- **来源**：gherkin SC-58；pc-count-input.md 答案选项区的「默认值」「位置」，说明文字「仅一到四年级显示」

## SC-59：勾选同时导出答案后五到九年级可以勾选详解

### TP-UI-FUNCTIONAL-002 五年级单题型勾选详解并导出

> covers (SC): SC-59

- **验证条件**：五年级输入页，「同时导出答案」未勾选，「详解」为灰色；勾选「同时导出答案」，再勾选「详解」，点「确 定」。
- **期望结果**：勾选答案后「详解」变为可勾选，且仍未自动勾上；点击后「详解」为勾选；导出目录里有试卷和答案两个文档，答案文档带详解。
- **form**：ui（focus = functional）
- **来源**：gherkin SC-59；pc-count-input.md 操作表「确 定」「详解」两行

### TP-UI-FUNCTIONAL-003 九年级「年级综合」勾选详解并导出

> covers (SC): SC-59

- **验证条件**：点「九年级」卡片的「年级综合」进入输入页，步骤与 TP-UI-FUNCTIONAL-002 相同。
- **期望结果**：与 TP-UI-FUNCTIONAL-002 相同；试卷文件名为「九年级综合_口算题.docx」。
- **form**：ui（focus = functional）
- **来源**：gherkin SC-59「五到九年级或其『年级综合』」；pc-result.md 功能点 2

## SC-60：未勾选同时导出答案时不能勾选详解

### TP-UI-BOUNDARY-001 灰色的「详解」点了没有反应

> covers (SC): SC-60

- **验证条件**：五年级输入页，「同时导出答案」未勾选；分别点击「详解」的方框和文字。
- **期望结果**：每次点击后「详解」都是灰色且未勾选；「同时导出答案」也没有被带着勾上。
- **form**：ui（focus = boundary，不允许的操作要被挡住）
- **来源**：gherkin SC-60；pc-count-input.md 操作表「详解」禁用条件

## SC-61：取消同时导出答案时详解一起取消

### TP-UI-FUNCTIONAL-004 取消答案后只生成试卷

> covers (SC): SC-61

- **验证条件**：五年级输入页，两项都已勾选，导出目录为空；取消「同时导出答案」，点「确 定」。
- **期望结果**：取消后「详解」变为未勾选且灰色；导出目录里只有一个试卷文档，没有答案文档。
- **form**：ui（focus = functional）
- **来源**：gherkin SC-61；pc-count-input.md 功能点 7

### TP-UI-FUNCTIONAL-005 重新勾选答案后详解不会自动勾上

> covers (SC): SC-61

- **验证条件**：五年级输入页，两项都已勾选；取消「同时导出答案」，再重新勾选。
- **期望结果**：「详解」可勾选，但未勾选。
- **form**：ui（focus = functional）
- **来源**：gherkin SC-61；contracts.md `exportExplanation`「取消『同时导出答案』时清除」

### TP-UI-IDEMPOTENT-001 反复勾选和取消结果不变

> covers (SC): SC-61

- **验证条件**：五年级输入页，连续两轮执行「勾选答案 → 勾选详解 → 取消答案」。
- **期望结果**：两轮每一步的状态都相同；每轮取消后「详解」都是未勾选且灰色，下一轮勾选答案后「详解」仍是未勾选。
- **form**：ui（focus = idempotent）
- **来源**：gherkin SC-61；pc-count-input.md 操作语义「同时导出答案」

## SC-62：一到四年级的详解始终不能勾选

### TP-UI-BOUNDARY-002 四年级单题型不能勾选详解

> covers (SC): SC-62

- **验证条件**：选「四年级」「下 册」「整百数乘整十数口算」进入输入页；依次在答案未勾选、勾选、再取消三种状态下点击「详解」。
- **期望结果**：三种状态下「详解」都是灰色且未勾选；「详解」旁始终显示「五年级起支持」。
- **form**：ui（focus = boundary，四年级是不支持的最高年级）
- **来源**：gherkin SC-62；pc-count-input.md 答案选项区

### TP-UI-BOUNDARY-003 一到九年级「年级综合」逐个核对

> covers (SC): SC-59, SC-62

- **验证条件**：先勾选「同时导出答案」，再依次从首页进入一到九年级的「年级综合」输入页。
- **期望结果**：一到四年级「详解」灰色且未勾选，并显示「五年级起支持」；五到九年级「详解」可勾选，不显示「五年级起支持」。分界正好在四、五年级之间。
- **form**：ui（focus = boundary）
- **来源**：gherkin SC-59、SC-62；pc-count-input.md computed `explanationSupported`（年级 ≥ 5）

## SC-63：软件不关闭时记住详解的勾选

### TP-UI-FUNCTIONAL-006 点「返 回」后换题型仍记住

> covers (SC): SC-63

- **验证条件**：五年级上册「两位小数加法口算」输入页勾选两项，点「返 回」，改选「两位小数减法口算」。
- **期望结果**：新的输入页里「同时导出答案」和「详解」都是勾选。
- **form**：ui（focus = functional）
- **来源**：gherkin SC-63；contracts.md `exportAnswer`、`exportExplanation`「软件不关闭时保留」

### TP-UI-FUNCTIONAL-007 生成后换到九年级仍记住

> covers (SC): SC-63

- **验证条件**：五年级输入页勾选两项并点「确 定」，在结果页点「返回主菜单」，再选「九年级」「上 册」「一元二次方程直接开平方」。
- **期望结果**：九年级输入页里两项都是勾选。
- **form**：ui（focus = functional）
- **来源**：gherkin SC-63「再进入五到九年级任一题型」；pc-result.md 操作表「返回主菜单」

## SC-64：重新打开软件后详解恢复为未勾选

### TP-UI-FUNCTIONAL-008 重新构造界面后不带旧勾选

> covers (SC): SC-64

- **验证条件**：五年级输入页勾选两项并生成一次；重新构造 `MainView` 放进窗口，代表重新打开软件；再进入五年级输入页。
- **期望结果**：「详解」未勾选；勾选「同时导出答案」后「详解」仍未勾选；本地偏好的键与勾选前相同，没有新增勾选记录。
- **form**：ui（focus = functional）
- **来源**：gherkin SC-64；contracts.md `exportExplanation`「默认 false」「不写入磁盘」
- **备注**：真正关掉再打开软件由手工用例 MTC-UI-007 补核对

## SC-65：改选一到四年级时不带详解且改回后恢复勾选

### TP-UI-FUNCTIONAL-009 四年级导出的文档没有题号和详解

> covers (SC): SC-65

- **验证条件**：五年级勾选两项后，改选「四年级」「下 册」「整百数乘整十数口算」，不动「同时导出答案」，点「确 定」。
- **期望结果**：四年级输入页「同时导出答案」为勾选，「详解」未勾选且灰色；试卷和答案文档都已生成，都没有题号，也没有详解。
- **form**：ui（focus = functional）
- **来源**：gherkin SC-65；contracts.md `withExplanation` = 五到九年级且两项都为 true

### TP-UI-FUNCTIONAL-010 改回五年级后恢复勾选

> covers (SC): SC-65

- **验证条件**：接 TP-UI-FUNCTIONAL-009，期间没有取消过「同时导出答案」，返回主菜单改选五年级题型。
- **期望结果**：「同时导出答案」和「详解」都是勾选；点「确 定」后答案文档带详解。
- **form**：ui（focus = functional）
- **来源**：gherkin SC-65；pc-count-input.md 路由与字段映射「一到四年级：固定显示未勾选，不改动 `exportExplanation`」

## SC-66：在一到四年级取消同时导出答案会清除记住的详解勾选

### TP-UI-BOUNDARY-004 在四年级取消答案会清掉记住的勾选

> covers (SC): SC-66

- **验证条件**：五年级勾选两项，改选四年级；取消「同时导出答案」再重新勾选；改回五年级。
- **期望结果**：「同时导出答案」为勾选，「详解」可勾选但未勾选。
- **form**：ui（focus = boundary，跨年级分界的状态清除）
- **来源**：gherkin SC-66；pc-count-input.md 路由与字段映射「变为 false 时同时把 `exportExplanation` 置为 false」

## SC-67：预览弹窗显示修正后的答案且不显示题号和详解

### TP-UI-FUNCTIONAL-011 预览只显示完整等式

> covers (SC): SC-67

- **验证条件**：五年级下册「分数加减混合运算口算」，每页 100 题、2 页，勾选两项并生成；在结果页打开预览，查看「参考答案」，再切到第 2 页查看。
- **期望结果**：两页的每道题都是「题目 + 答案」的完整等式；等号后面的分数都已约到最简，分母不为 1；两个页签里都没有题号，也没有依据、步骤文字。
- **form**：ui（focus = functional）
- **来源**：gherkin SC-67；pc-preview-dialog.md 功能点 4、答案页签

---

## Extension TP（gherkin 外补强）

> 以下条款在页面规格或契约里有明文，但本分片 gherkin 没有对应场景。`covers (SC)` 填 `(EXT)`；默认不回流改 gherkin。本段用清单代替汇总表。

- TP-UI-FUNCTIONAL-012：带详解生成后点「再出一组题」，新的答案文档仍带详解（来源 pc-result.md 操作语义、contracts.md `withExplanation`）
- TP-UI-FUNCTIONAL-013：只勾答案、不勾详解时，答案文档没有详解（来源 pc-count-input.md 操作表「确 定」）
- TP-UI-EXCEPTION-001：题量填错被提示后，两项勾选不变（来源 pc-count-input.md 入口「自循环」、操作语义「确 定」）

### TP-UI-FUNCTIONAL-012 再出一组题仍带详解

> covers (SC): (EXT)

- **验证条件**：五年级勾选两项并生成，在结果页点「再出一组题」。
- **期望结果**：停留在结果页；重新生成的答案文档仍带详解。
- **form**：ui（focus = functional）
- **来源**：pc-result.md 操作语义「再出一组题 → `executeGenerate()`」；contracts.md `withExplanation`

### TP-UI-FUNCTIONAL-013 只勾答案不勾详解

> covers (SC): (EXT)

- **验证条件**：五年级输入页只勾选「同时导出答案」，点「确 定」。
- **期望结果**：试卷和答案文档都已生成，答案文档没有详解，两个文档都没有题号。
- **form**：ui（focus = functional）
- **来源**：pc-count-input.md 操作表「`exportAnswer` 与 `exportExplanation` 都为 true 时带详解」

### TP-UI-EXCEPTION-001 题量填错后勾选不丢

> covers (SC): (EXT)

- **验证条件**：五年级输入页勾选两项，题量分别填 0、201、abc 后点「确 定」，关闭提示。
- **期望结果**：0 和 201 提示「每页题目数请输入 1 到 200 之间的正整数！」，abc 提示「请输入合法的数字！」；每次关闭提示后仍在输入页，两项都保持勾选；导出目录没有新文件。
- **form**：ui（focus = exception）
- **来源**：pc-count-input.md 入口「校验失败停留在本页」、操作语义「确 定」；contracts.md 校验提示

---

## 覆盖率自检（focus × form 单张矩阵）

| focus \ form | api | ui |
|--------------|-----|-----|
| functional | N/A(见下) | TP-UI-FUNCTIONAL-001 ~ 011<br>EXT: TP-UI-FUNCTIONAL-012, 013 |
| boundary | N/A(见下) | TP-UI-BOUNDARY-001, 002, 003, 004 |
| security | N/A(见下) | N/A(见下) |
| idempotent | N/A(见下) | TP-UI-IDEMPOTENT-001 |
| exception | N/A(见下) | EXT: TP-UI-EXCEPTION-001 |
| performance | N/A(见下) | N/A(见下) |

### gap 检查说明（0 格依据）

- **全部 api 列（6 格）**：`contracts.md` 写明端点数 0，gherkin 头部没有 `# 端点:`。本分片的行为是勾选框的显示、联动和记忆，以及预览弹窗的内容，契约里没有可以读写勾选状态的公开方法，只能在窗口里验证。导出方法 `Exporter.exportPages` 属于 paper-export，它的进程内测试归 paper-export 的 `answer-explanation-export` 分片。
- `security / ui`：两个页面规格的「权限」都是 `public（单机桌面应用，无权限体系）`，gherkin 没有角色或数据可见性的表述。
- `performance / ui`：本分片 gherkin 没有时间或数据量要求。
- 其余 ui 格都有测试点。

### SC 覆盖表（SC-58 ~ SC-67）

| SC | TP |
|----|----|
| SC-58 | TP-UI-FUNCTIONAL-001 |
| SC-59 | TP-UI-FUNCTIONAL-002, 003, TP-UI-BOUNDARY-003 |
| SC-60 | TP-UI-BOUNDARY-001 |
| SC-61 | TP-UI-FUNCTIONAL-004, 005, TP-UI-IDEMPOTENT-001 |
| SC-62 | TP-UI-BOUNDARY-002, 003 |
| SC-63 | TP-UI-FUNCTIONAL-006, 007 |
| SC-64 | TP-UI-FUNCTIONAL-008 |
| SC-65 | TP-UI-FUNCTIONAL-009, 010 |
| SC-66 | TP-UI-BOUNDARY-004 |
| SC-67 | TP-UI-FUNCTIONAL-011 |

计数：主表 TP 16 条（FUNCTIONAL 11 + BOUNDARY 4 + IDEMPOTENT 1，均 form=ui），Extension TP 3 条，合计 19 条；SC 覆盖 10 / 10。
