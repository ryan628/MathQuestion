---
test_id_version: v2
derived_from_gherkin_hash: 65e81bca9945fa5f8a0235ffef2e615371622a7c38fe7f5d3604b6464926ca1d
---

# 验收测试规格

> 生成自：`behaviors/grade-mixed-mode.gherkin` + `test/grade-mixed-mode/test-points.md`
> 版本：2026-12-18
> Feature：desktop-ui（桌面出卷界面）／分片：grade-mixed-mode（SC-50 ~ SC-57）

> **知识来源**
> - `sdlc/specs/features/desktop-ui/ui/views/pc-home.md`、`pc-count-input.md`、`pc-result.md` → 页面入口出口、`gradeMixedMode` 状态语义、标签字段映射、操作表与操作语义
> - `sdlc/specs/features/desktop-ui/contracts.md` → 无 HTTP / RPC 接口（端点数 0）
> - `[知识库无对应记录，依赖需求文档]`：项目无业务知识库，规则全部取自 specs 与交付决策

> 编号格式 `TC-{FORM}-{FOCUS}-xxx`（FORM ∈ {api, ui}，FOCUS 闭集见 `knowledge/test/test-id-taxonomy.md`）。`covers (SC)` 列反指 gherkin 的 SC-NN；Extension TC 段填 `(EXT)`。不使用 `us:` 字段 / `US` 列。
>
> **验证方式（重要）**：本项目是桌面应用，没有 HTTP 端点。决策 ADR-04 已改为引入 TestFX：本文件 `form=ui` 用例由 TestFX 自动化用例 `MainViewMixedModeUiTest` 承接（每个界面任务一个测试方法，见 tasks.md），Verify 阶段再按 `manual-cases.md` 里对应的 MTC-UI 用例补一次实机截图核对；每条 TC 的「Script Path」写明测试类与对应 MTC 编号。

## 信源清单

<!-- sources-manifest:begin -->
### fix-grade-mixed-mode @ 2026-12-18

- specs：`sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin#SC-50 ~ SC-57`
- specs：`sdlc/specs/features/desktop-ui/ui/views/pc-home.md#功能点`、`#内部状态`、`#操作语义`
- specs：`sdlc/specs/features/desktop-ui/ui/views/pc-count-input.md#功能点`、`#路由与字段映射`、`#操作`、`#操作语义`、`#页面事件`
- specs：`sdlc/specs/features/desktop-ui/ui/views/pc-result.md#功能点`、`#路由与字段映射`、`#操作`、`#操作语义`
- specs：`sdlc/specs/features/desktop-ui/ui/views/pc-preview-dialog.md#功能点`（预览弹窗标题格式）
- specs：`sdlc/specs/features/desktop-ui/contracts.md`（无 HTTP / RPC 接口声明）
- 文档：交付 `fix-grade-mixed-mode` 的 `decisions.md#ADR-01`、`#ADR-02`、`#ADR-03`、`#ADR-04`；`tasks.md`
- 同分片：`test/grade-mixed-mode/test-points.md`、`review-report.md`
<!-- sources-manifest:end -->

---

## BH form 适用性声明

| BH-ID | form | 理由 |
|-------|------|------|
| SC-50 | ui | 首页点击与页面跳转，无后端请求 |
| SC-51 | ui | 输入页标签渲染，无后端请求 |
| SC-52 | ui | 结果页标签渲染，无后端请求 |
| SC-53 | ui | 点击按钮后的页面流转，无后端请求 |
| SC-54 | ui | 页面选择流程与标签恢复，无后端请求 |
| SC-55 | ui | 输入页与结果页标签渲染，无后端请求 |
| SC-56 | ui | 点击与键盘事件触发的页面流转，无后端请求 |
| SC-57 | ui | 结果页点击预览后弹窗标题渲染，无后端请求 |

---

## Overview Table

> 全部主表 TC 一览。Extension TC 见后文 Extension TC 段。

| ID | SC | Type | Title | Priority |
|----|----|------|-------|----------|
| TC-UI-FUNCTIONAL-001 | SC-50 | UI | 点击七年级「年级综合」直达输入页 | P0 |
| TC-UI-FUNCTIONAL-002 | SC-51 | UI | 核对综合模式输入页只显示七年级综合 | P0 |
| TC-UI-FUNCTIONAL-003 | SC-52 | UI | 核对综合模式结果页只显示七年级综合 | P0 |
| TC-UI-FUNCTIONAL-004 | SC-53 | UI | 点关闭年级综合回首页并退出综合模式 | P0 |
| TC-UI-FUNCTIONAL-005 | SC-54 | UI | 关闭综合后按三年级上册单题型出题 | P0 |
| TC-UI-FUNCTIONAL-006 | SC-55 | UI | 核对单学期输入页与结果页标签不变 | P0 |
| TC-UI-FUNCTIONAL-007 | SC-56 | UI | 综合模式点返回回首页并关闭综合 | P0 |
| TC-UI-FUNCTIONAL-008 | SC-56 | UI | 综合模式按 ESC 回首页并关闭综合 | P0 |
| TC-UI-FUNCTIONAL-012 | SC-57 | UI | 综合模式预览弹窗标题只显示七年级综合 | P0 |
| TC-UI-BOUNDARY-001 | SC-51, SC-52 | UI | 核对一年级与九年级综合标签 | P1 |
| TC-UI-IDEMPOTENT-001 | SC-50, SC-53 | UI | 两轮进入关闭综合模式表现一致且回填上次题量页数 | P1 |

---

## 主表（按 SC-NN 顺序分组）

### SC-50：点击年级综合按钮进入综合模式输入页

| TC-ID | covers (SC) | Type | Title | Priority |
|-------|-------------|------|-------|----------|
| TC-UI-FUNCTIONAL-001 | SC-50 | UI | 点击七年级「年级综合」直达输入页 | P0 |
| TC-UI-IDEMPOTENT-001 | SC-50, SC-53 | UI | 两轮进入关闭综合模式表现一致且回填上次题量页数 | P1 |

### SC-51：综合模式输入页标签显示 X年级综合

| TC-ID | covers (SC) | Type | Title | Priority |
|-------|-------------|------|-------|----------|
| TC-UI-FUNCTIONAL-002 | SC-51 | UI | 核对综合模式输入页只显示七年级综合 | P0 |
| TC-UI-BOUNDARY-001 | SC-51, SC-52 | UI | 核对一年级与九年级综合标签 | P1 |

### SC-52：综合模式结果页标签显示 X年级综合

| TC-ID | covers (SC) | Type | Title | Priority |
|-------|-------------|------|-------|----------|
| TC-UI-FUNCTIONAL-003 | SC-52 | UI | 核对综合模式结果页只显示七年级综合 | P0 |

### SC-53：综合模式界面提供关闭开关并恢复单学期选择状态

| TC-ID | covers (SC) | Type | Title | Priority |
|-------|-------------|------|-------|----------|
| TC-UI-FUNCTIONAL-004 | SC-53 | UI | 点关闭年级综合回首页并退出综合模式 | P0 |

### SC-54：关闭综合模式后恢复单学期单题型选择与出题

| TC-ID | covers (SC) | Type | Title | Priority |
|-------|-------------|------|-------|----------|
| TC-UI-FUNCTIONAL-005 | SC-54 | UI | 关闭综合后按三年级上册单题型出题 | P0 |

### SC-55：单学期模式界面标签保持不变

| TC-ID | covers (SC) | Type | Title | Priority |
|-------|-------------|------|-------|----------|
| TC-UI-FUNCTIONAL-006 | SC-55 | UI | 核对单学期输入页与结果页标签不变 | P0 |

### SC-56：综合模式下点击返回或按 ESC 返回首页并关闭综合模式

| TC-ID | covers (SC) | Type | Title | Priority |
|-------|-------------|------|-------|----------|
| TC-UI-FUNCTIONAL-007 | SC-56 | UI | 综合模式点返回回首页并关闭综合 | P0 |
| TC-UI-FUNCTIONAL-008 | SC-56 | UI | 综合模式按 ESC 回首页并关闭综合 | P0 |

### SC-57：综合模式预览弹窗标题显示 X年级综合

| TC-ID | covers (SC) | Type | Title | Priority |
|-------|-------------|------|-------|----------|
| TC-UI-FUNCTIONAL-012 | SC-57 | UI | 综合模式预览弹窗标题只显示七年级综合 | P0 |

---

## form=api 详细规格（`TC-API-{focus}-{序号}`）

本分片无 `form=api` 用例。依据：`contracts.md` 声明无 HTTP / RPC 对外接口（端点数 0），gherkin 头部无 `# 端点:` 注释行，本分片没有真实 HTTP 请求可发（见覆盖率统计的 gap 说明）。

---

## form=ui 详细规格（`TC-UI-{focus}-{序号}`）

> 以下用例均由 Verify 阶段实机走查，对应 `manual-cases.md`。启动方式：`java -jar target/math-question-1.0.0.jar`。

### TC-UI-FUNCTIONAL-001

- **Title**: 点击七年级「年级综合」直达输入页
- **covers (SC)**: SC-50
- **Preconditions**: 桌面程序已启动并显示首页（9 张年级卡片）
- **Steps**:
  1. 在首页找到「七年级」卡片
  2. 点击该卡片上的「年级综合」按钮
- **断言**（Then 逐条翻译）:
  - ✅ 「进入该年级的综合模式参数输入页」→ 界面显示参数输入页：有「输入题目数 (每页):」输入框（默认 100）、「出多少页:」输入框（默认 1）、「保存路径」、「确 定」「返 回」按钮
  - ✅ 隐含：不经过题型选择页 → 点击后直接出现输入页，中间没有出现题型按钮列表
  - ✅ 左侧年级标签文字等于「七年级综合」
- **Script Path**: TestFX 自动化用例 MainViewMixedModeUiTest（ADR-04，对应任务见 tasks.md）；补充实机走查 `manual-cases.md` MTC-UI-001

### TC-UI-FUNCTIONAL-002

- **Title**: 核对综合模式输入页只显示七年级综合
- **covers (SC)**: SC-51
- **Preconditions**: 已通过首页「七年级」「年级综合」进入输入页
- **Steps**:
  1. 查看输入页左侧已选摘要区域
- **断言**（Then 逐条翻译）:
  - ✅ 「年级标签显示『七年级综合』」→ 年级标签文字严格等于「七年级综合」（不是「七年级第一学期」「七年级上册」「7年级综合」）
  - ✅ 「摘要不显示具体题型名」→ 摘要区没有题型标签；整个输入页没有任何题型名文字（如「整十整百数乘一位数」之类）
- **Script Path**: TestFX 自动化用例 MainViewMixedModeUiTest（ADR-04，对应任务见 tasks.md）；补充实机走查 `manual-cases.md` MTC-UI-002

### TC-UI-FUNCTIONAL-003

- **Title**: 核对综合模式结果页只显示七年级综合
- **covers (SC)**: SC-52
- **Preconditions**: 在「七年级」综合模式输入页保持默认题量 100、页数 1，点「确 定」并生成成功，停留在结果页
- **Steps**:
  1. 查看结果页左侧摘要
- **断言**（Then 逐条翻译）:
  - ✅ 「年级标签显示『七年级综合』」→ 年级标签文字严格等于「七年级综合」
  - ✅ 「摘要不显示具体题型名」→ 摘要区没有题型名
  - ✅ 摘要里其余项正常：显示「每页 100 题 × 共 1 页」与「共计: 100 道题目」（确认标签改动没有破坏摘要其他内容）
- **Script Path**: TestFX 自动化用例 MainViewMixedModeUiTest（ADR-04，对应任务见 tasks.md）；补充实机走查 `manual-cases.md` MTC-UI-003

### TC-UI-FUNCTIONAL-004

- **Title**: 点关闭年级综合回首页并退出综合模式
- **covers (SC)**: SC-53
- **Preconditions**: 已进入「七年级」综合模式输入页
- **Steps**:
  1. 在年级标签正下方找到「关闭年级综合」按钮，点击
  2. 在首页点「三年级」的「上 册」，在题型选择页点任一题型进入输入页
- **断言**（Then 逐条翻译）:
  - ✅ 「退出综合模式并返回学期选择页」→ 点击后界面显示首页（9 张年级卡片），不是题型选择页
  - ✅ 「界面恢复原有的单学期与单题型选择状态」→ 按 ADR-03，回首页后用户必须重新选；第 2 步进入的输入页年级标签为「三年级第一学期」+ 所选题型名，没有「七年级综合」字样，也没有上一次综合模式残留的年级或题型
- **Script Path**: TestFX 自动化用例 MainViewMixedModeUiTest（ADR-04，对应任务见 tasks.md）；补充实机走查 `manual-cases.md` MTC-UI-004

### TC-UI-FUNCTIONAL-005

- **Title**: 关闭综合后按三年级上册单题型出题
- **covers (SC)**: SC-54
- **Preconditions**: 此前已进入并关闭过「七年级」综合模式，当前位于首页
- **Steps**:
  1. 点「三年级」的「上 册」，在题型选择页选「整十整百数乘一位数」，进入输入页
  2. 保持默认题量 100、页数 1，点「确 定」
  3. 在结果页点「👁 实时预览题目」，浏览预览内容后关闭
- **断言**（Then 逐条翻译）:
  - ✅ 「出题按所选单学期单题型生成」→ 预览中的题目都属于「整十整百数乘一位数」这一类，不混入其他学期、其他题型的题目；结果页「保存路径」里文件名为「三年级上册_口算题.docx」（不是「…综合_口算题.docx」）
  - ✅ 「界面标签恢复显示『三年级第一学期』与所选题型名」→ 输入页与结果页年级标签均为「三年级第一学期」，题型标签均为「整十整百数乘一位数」
- **Script Path**: TestFX 自动化用例 MainViewMixedModeUiTest（ADR-04，对应任务见 tasks.md）；补充实机走查 `manual-cases.md` MTC-UI-005

### TC-UI-FUNCTIONAL-006

- **Title**: 核对单学期输入页与结果页标签不变
- **covers (SC)**: SC-55
- **Preconditions**: 程序刚启动，未开启过综合模式
- **Steps**:
  1. 首页点「三年级」「上 册」，选题型「整十整百数乘一位数」，进入输入页，查看左侧摘要
  2. 点「确 定」生成，在结果页查看左侧摘要
  3. 在结果页点「👁 实时预览题目」，查看预览弹窗标题，然后关闭
- **断言**（Then 逐条翻译）:
  - ✅ 「年级标签显示『三年级第一学期』」→ 输入页与结果页年级标签都等于「三年级第一学期」，不出现「三年级综合」
  - ✅ 「题型标签显示『整十整百数乘一位数』」→ 输入页与结果页题型标签都等于「整十整百数乘一位数」
  - ✅ 「弹窗标题显示『题目与答案实时预览 - 整十整百数乘一位数』」→ 预览弹窗标题严格等于该文字，不出现「三年级综合」
- **Script Path**: TestFX 自动化用例 MainViewMixedModeUiTest（ADR-04，对应任务见 tasks.md）；补充实机走查 `manual-cases.md` MTC-UI-006

### TC-UI-FUNCTIONAL-007

- **Title**: 综合模式点返回回首页并关闭综合
- **covers (SC)**: SC-56
- **Preconditions**: 已进入「七年级」综合模式输入页
- **Steps**:
  1. 点击底部「返 回」按钮
  2. 在首页点「三年级」「上 册」，选题型「整十整百数乘一位数」，进入输入页
- **断言**（Then 逐条翻译）:
  - ✅ 「返回首页」→ 点击后显示首页，不是题型选择页
  - ✅ 「综合模式已关闭」→ 由第 2 步间接证实：新进入的输入页没有「关闭年级综合」按钮
  - ✅ 「年级标签显示所选学期名并显示所选题型名」→ 年级标签为「三年级第一学期」，题型标签为「整十整百数乘一位数」
- **Script Path**: TestFX 自动化用例 MainViewMixedModeUiTest（ADR-04，对应任务见 tasks.md）；补充实机走查 `manual-cases.md` MTC-UI-007

### TC-UI-FUNCTIONAL-008

- **Title**: 综合模式按 ESC 回首页并关闭综合
- **covers (SC)**: SC-56
- **Preconditions**: 已进入「七年级」综合模式输入页；键盘焦点不在题量 / 页数输入框内（先点一下页面空白处）
- **Steps**:
  1. 按键盘 ESC
  2. 在首页点「三年级」「上 册」，选题型「整十整百数乘一位数」，进入输入页
- **断言**（Then 逐条翻译）:
  - ✅ 「返回首页」→ 按键后显示首页
  - ✅ 「综合模式已关闭」→ 新进入的输入页没有「关闭年级综合」按钮
  - ✅ 「年级标签显示所选学期名并显示所选题型名」→ 年级标签「三年级第一学期」，题型标签「整十整百数乘一位数」
- **Script Path**: TestFX 自动化用例 MainViewMixedModeUiTest（ADR-04，对应任务见 tasks.md）；补充实机走查 `manual-cases.md` MTC-UI-008

### TC-UI-FUNCTIONAL-012

- **Title**: 综合模式预览弹窗标题只显示七年级综合
- **covers (SC)**: SC-57
- **Preconditions**: 在「七年级」综合模式输入页保持默认题量 100、页数 1，点「确 定」并生成成功，停留在结果页
- **Steps**:
  1. 在结果页点「👁 实时预览题目」
  2. 查看预览弹窗标题，关闭弹窗
  3. 再点一次「👁 实时预览题目」，再次查看标题
- **断言**（Then 逐条翻译）:
  - ✅ 「预览弹窗标题显示『题目与答案实时预览 - 七年级综合』」→ 标题文字严格等于该文字（不是「…- 七年级第一学期」「…- 7年级综合」）
  - ✅ 「弹窗标题不包含上册第一个题型名」→ 标题中没有任何题型名（如上册首个题型名）
  - ✅ 两次打开标题一致
- **Script Path**: TestFX 自动化用例 MainViewMixedModeUiTest（ADR-04，对应任务见 tasks.md）；补充实机走查 `manual-cases.md` MTC-UI-015

### TC-UI-BOUNDARY-001

- **Title**: 核对一年级与九年级综合标签
- **covers (SC)**: SC-51, SC-52
- **Preconditions**: 位于首页
- **Steps**:
  1. 点「一年级」卡片的「年级综合」，查看输入页年级标签；点「确 定」生成，查看结果页年级标签；点「🏠 返回主菜单」
  2. 点「九年级」卡片的「年级综合」，重复同样的查看
- **断言**:
  - 一年级：输入页与结果页年级标签均等于「一年级综合」，无题型名
  - 九年级：输入页与结果页年级标签均等于「九年级综合」，无题型名
  - 两处标签都不出现「1年级综合」「9年级综合」等阿拉伯数字写法
- **Script Path**: TestFX 自动化用例 MainViewMixedModeUiTest（ADR-04，对应任务见 tasks.md）；补充实机走查 `manual-cases.md` MTC-UI-009

### TC-UI-IDEMPOTENT-001

- **Title**: 两轮进入关闭综合模式表现一致且回填上次题量页数
- **covers (SC)**: SC-50, SC-53
- **Preconditions**: 位于首页
- **Steps**:
  1. 点「七年级」「年级综合」，记录输入页年级标签；把题量框改成 50、页数框改成 2（不点「确 定」）；点「关闭年级综合」
  2. 再次点「七年级」「年级综合」，记录输入页年级标签并查看题量、页数框；再次点「关闭年级综合」
- **断言**:
  - 两次进入都直达输入页，年级标签都等于「七年级综合」，都没有题型标签
  - 两次关闭都回到首页
  - 第二轮没有多出的残留控件、错位标签或需要额外点击
  - 题量页数回填上次值（Human 已决定，review-report 的 GAP-001）：第二次进入时题量框显示 50、页数框显示 2，不是默认的 100 / 1
- **Script Path**: TestFX 自动化用例 MainViewMixedModeUiTest（ADR-04，对应任务见 tasks.md）；补充实机走查 `manual-cases.md` MTC-UI-010

---

## Extension TC（gherkin 外补强）

> 页面规格有明文、gherkin 没有场景的补强用例。`covers (SC)` 填 `(EXT)`。
>
> 追溯策略：Extension TC 进 `focus × form` 矩阵，但不进 SC 追溯；不计入硬下限分母。回流策略：默认不回流改 gherkin。

| TC-ID | covers (SC) | Type | Title | Priority |
|-------|-------------|------|-------|----------|
| TC-UI-FUNCTIONAL-009 | (EXT) | UI | 单学期输入页无关闭开关且返回仍回题型页 | P1 |
| TC-UI-FUNCTIONAL-010 | (EXT) | UI | 综合结果页再出一组题保持综合 | P1 |
| TC-UI-FUNCTIONAL-011 | (EXT) | UI | 综合结果页返回主菜单后改选单学期 | P1 |
| TC-UI-EXCEPTION-001 | (EXT) | UI | 综合输入页非法题量不破坏综合状态 | P1 |

### Extension TC 详细规格

#### TC-UI-FUNCTIONAL-009

- **Title**: 单学期输入页无关闭开关且返回仍回题型页
- **covers (SC)**: (EXT)
- **Preconditions**: 位于首页
- **Steps**:
  1. 点「三年级」「上 册」，选题型「整十整百数乘一位数」，进入输入页，查看页面
  2. 点底部「返 回」
- **断言**:
  - 输入页没有「关闭年级综合」按钮
  - 点「返 回」后显示题型选择页（不是首页），且仍在「三年级第一学期」的题型列表中
- **Script Path**: TestFX 自动化用例 MainViewMixedModeUiTest（ADR-04，对应任务见 tasks.md）；补充实机走查 `manual-cases.md` MTC-UI-011

#### TC-UI-FUNCTIONAL-010

- **Title**: 综合结果页再出一组题保持综合
- **covers (SC)**: (EXT)
- **Preconditions**: 已在「七年级」综合模式生成一次，停留在结果页
- **Steps**:
  1. 点「🔄 再出一组题」
  2. 查看结果页左侧摘要与「保存路径」
- **断言**:
  - 仍停留结果页并刷新
  - 年级标签仍为「七年级综合」，无题型名
  - 「保存路径」中文件名仍以「七年级综合_」开头
- **Script Path**: TestFX 自动化用例 MainViewMixedModeUiTest（ADR-04，对应任务见 tasks.md）；补充实机走查 `manual-cases.md` MTC-UI-012

#### TC-UI-FUNCTIONAL-011

- **Title**: 综合结果页返回主菜单后改选单学期
- **covers (SC)**: (EXT)
- **Preconditions**: 已在「七年级」综合模式生成一次，停留在结果页
- **Steps**:
  1. 点「🏠 返回主菜单」
  2. 点「三年级」「上 册」，选题型「整十整百数乘一位数」，进入输入页，点「确 定」生成
  3. 查看结果页左侧摘要与「保存路径」
- **断言**:
  - 年级标签为「三年级第一学期」，题型标签为「整十整百数乘一位数」
  - 「保存路径」中文件名为「三年级上册_口算题.docx」
  - 页面任何位置都没有「七年级综合」字样
- **Script Path**: TestFX 自动化用例 MainViewMixedModeUiTest（ADR-04，对应任务见 tasks.md）；补充实机走查 `manual-cases.md` MTC-UI-013

#### TC-UI-EXCEPTION-001

- **Title**: 综合输入页非法题量不破坏综合状态
- **covers (SC)**: (EXT)
- **Preconditions**: 已进入「七年级」综合模式输入页
- **Steps**:
  1. 题量框填 0，点「确 定」，关闭弹窗
  2. 题量框填 201，点「确 定」，关闭弹窗
  3. 题量框填 abc，点「确 定」，关闭弹窗
- **断言**:
  - 每次都弹出错误提示（范围提示或「请输入合法的数字！」）
  - 每次关闭弹窗后仍在综合模式输入页：年级标签仍为「七年级综合」、无题型标签、「关闭年级综合」按钮仍显示
- **Script Path**: TestFX 自动化用例 MainViewMixedModeUiTest（ADR-04，对应任务见 tasks.md）；补充实机走查 `manual-cases.md` MTC-UI-014

---

## 覆盖率统计

> 矩阵口径以 `knowledge/test/test-coverage-rules.md`「gap 矩阵 — 单张 focus × form」段为准。格内为本 form-focus 组合下的 TP / TC 编号；Extension TC 独立换行加 `EXT:` 前缀。

### 矩阵：focus × form

| focus \ form | api | ui |
|--------------|-----|-----|
| functional | N/A(无 HTTP 端点：contracts.md 声明端点数 0，gherkin 无 `# 端点:`) | TP-UI-FUNCTIONAL-001 ~ 008, 012, TC-UI-FUNCTIONAL-001 ~ 008, 012<br>EXT: TP-UI-FUNCTIONAL-009, 010, 011, TC-UI-FUNCTIONAL-009, 010, 011 |
| boundary | N/A(无 HTTP 端点：同上，无请求参数可校验) | TP-UI-BOUNDARY-001, TC-UI-BOUNDARY-001 |
| security | N/A(无 HTTP 端点：同上；页面规格权限均为 public，无权限体系) | N/A(三个页面规格「权限」均为 public，本分片无角色 / 租户 / 可见性表述，项目非多租户) |
| idempotent | N/A(无 HTTP 端点：同上，无可重复提交的接口) | TP-UI-IDEMPOTENT-001, TC-UI-IDEMPOTENT-001 |
| exception | N/A(无 HTTP 端点：同上，无上游依赖可故障) | EXT: TP-UI-EXCEPTION-001, TC-UI-EXCEPTION-001 |
| performance | N/A(无 HTTP 端点：同上，且 gherkin 与交付决策无性能指标) | N/A(gherkin 与交付决策均无性能要求，仅为标签与页面流转) |

### 硬下限校验

| 维度 | 新增/修改数 | 当前主表合计（不含 Extension） | 状态 |
|------|------------|------------------------------|------|
| `form=api` ≥ 分片涉及的端点数 | 0 | 0 | 通过（0 ≥ 0；非 HTTP 应用，端点数 0） |
| `form=ui` ≥ max(分片页面数 3, ui_facing 场景数 8) | 8 | 11 | 通过（11 ≥ 8） |
| （多租户场景）`focus=security` × `form=api` ≥ 3 | 0 | 0 | 不适用（非多租户） |

分片页面数 3 = pc-home、pc-count-input、pc-result；ui_facing 场景数 8 = SC-50 ~ SC-57 全部。

覆盖汇总：

```
SC-NN 覆盖率：8 / 8（SC-50 ~ SC-57 均至少 1 条 TC）
Extension TC 数：4（不计入硬下限分母）
黑盒方法应用：等价类 ✓（单学期 / 综合两类入口；小学 / 初中首尾年级）/ 边界值 ✓（一年级、九年级）/ 状态转换 ✓（gradeMixedMode 置位复位）/ 错误猜测 ✓（非法题量、重复进出）
```

### gap 检查说明（覆盖率铁律段）

**Step 0（UI 断言扫描）**：SC-50 ~ SC-57 的 Then / And 均含「进入…页」「标签显示」「返回首页」等可见性关键词，所以每条 SC 的 `ui` 格都不得填 N/A，均已有独立 TC-UI。

- `api` 列全部 N/A：`contracts.md` 明文无 HTTP / RPC 对外接口，gherkin 无 `# 端点:` 行，`form=api` 要求真实 HTTP 请求，本分片没有。「X年级综合」名称取值正确性属于 JUnit 单测（`GradeTest`），按分类规则不挂 `covers (SC)`、不进本矩阵。
- `security / ui` = N/A：页面规格「权限」均为 `public（单机桌面应用，无权限体系）`，本分片无角色 / 租户相关表述。
- `performance / ui` = N/A：无任何性能指标。
- 无 `❌ 待补` 格。

---

## Supplementary Notes

### Test Data Uniqueness

本分片是界面走查，不创建需要唯一键的业务数据；导出文件落在程序当前保存目录，走查时可换一个空目录，避免与旧导出文件混淆。

### Environment Identifier

文档中不出现域名、IP 或环境标识符；走查只依赖本机运行桌面程序。

### Cleanup Strategy

走查生成的 Word 文件留在所选保存目录；走查结束后手工删除该目录即可，无需清理接口。
