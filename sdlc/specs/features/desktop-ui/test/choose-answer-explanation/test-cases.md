---
test_id_version: v2
derived_from_gherkin_hash: c606e6101b3f2b7adec721ed0660a5352a6c8bcd04e7e0d19b5edb68070a0b0b
---

# 验收测试规格

> 生成自：`behaviors/choose-answer-explanation.gherkin` + `test/choose-answer-explanation/test-points.md`
> 版本：2026-12-29
> Feature：desktop-ui（桌面出卷界面）／分片：choose-answer-explanation（SC-58 ~ SC-67）

> **知识来源**
> - `sdlc/specs/features/desktop-ui/ui/views/pc-count-input.md`、`pc-preview-dialog.md`、`pc-result.md` → 勾选框的默认值、联动、禁用条件，预览内容，结果页操作
> - `sdlc/specs/features/desktop-ui/contracts.md` → `exportAnswer`、`exportExplanation` 的保留和清除规则，`withExplanation` 取值，提示文字
> - `[知识库无对应记录，依赖需求文档]`：项目无业务知识库，规则全部取自 specs

> 编号格式 `TC-{FORM}-{FOCUS}-xxx`（FORM ∈ {api, ui}，FOCUS 闭集见 `knowledge/test/test-id-taxonomy.md`）。`covers (SC)` 列反指 gherkin 的 SC-NN；Extension TC 段填 `(EXT)`。不使用 `us:` 字段 / `US` 列。
>
> **验证方式**：`form=ui` 用例由 TestFX 用例 `MainViewExplanationUiTest` 操作真实窗口完成，Verify 阶段再按 `manual-cases.md` 实机走查。每条 TC 的「Script Path」写明测试类和对应 MTC 编号。

## 信源清单

<!-- sources-manifest:begin -->
### feat-answer-explanation @ 2026-12-29

- specs：`sdlc/specs/features/desktop-ui/behaviors/choose-answer-explanation.gherkin#SC-58`（SC-58 ~ SC-67）
- specs：`sdlc/specs/features/desktop-ui/ui/views/pc-count-input.md#功能点`、`#路由与字段映射`、`#内部状态`、`#答案选项区 (form)`、`#操作`、`#操作语义`
- specs：`sdlc/specs/features/desktop-ui/ui/views/pc-preview-dialog.md#功能点`、`#答案页签 (tabs)`
- specs：`sdlc/specs/features/desktop-ui/ui/views/pc-result.md#功能点`、`#操作语义`
- specs：`sdlc/specs/features/desktop-ui/contracts.md#MainView 界面状态字段`、`#常量与界面文案（MainView）`
- 同分片：`test/choose-answer-explanation/test-points.md`、`review-report.md`
<!-- sources-manifest:end -->

---

## BH form 适用性声明

| BH-ID | form | 理由 |
|-------|------|------|
| SC-58 | ui | 勾选框的显示和初始状态，只能在窗口里看 |
| SC-59 | ui | 勾选框联动，再从界面导出文件核对 |
| SC-60 | ui | 点击灰色勾选框，只能在窗口里验证 |
| SC-61 | ui | 勾选框联动，再从界面导出文件核对 |
| SC-62 | ui | 勾选框状态和说明文字，只能在窗口里看 |
| SC-63 | ui | 离开页面再进入后的勾选状态 |
| SC-64 | ui | 重新打开界面后的勾选状态 |
| SC-65 | ui | 换年级后的勾选状态，再从界面导出文件核对 |
| SC-66 | ui | 换年级后的勾选状态 |
| SC-67 | ui | 预览弹窗的显示内容 |

---

## Overview Table

> 全部主表 TC 一览。Extension TC 见后文 Extension TC 段。

| ID | SC | Type | Title | Priority |
|----|----|------|-------|----------|
| TC-UI-FUNCTIONAL-001 | SC-58 | UI | 首次进入时有「详解」且未勾选 | P0 |
| TC-UI-FUNCTIONAL-002 | SC-59 | UI | 五年级勾选详解后答案文档带详解 | P0 |
| TC-UI-FUNCTIONAL-003 | SC-59 | UI | 九年级综合勾选详解后答案文档带详解 | P0 |
| TC-UI-FUNCTIONAL-004 | SC-61 | UI | 取消答案后详解变灰且只生成试卷 | P0 |
| TC-UI-FUNCTIONAL-005 | SC-61 | UI | 重新勾选答案后详解仍未勾选 | P0 |
| TC-UI-FUNCTIONAL-006 | SC-63 | UI | 返回后换题型仍记住勾选 | P0 |
| TC-UI-FUNCTIONAL-007 | SC-63 | UI | 生成后换到九年级仍记住勾选 | P0 |
| TC-UI-FUNCTIONAL-008 | SC-64 | UI | 重新构造界面后详解未勾选 | P0 |
| TC-UI-FUNCTIONAL-009 | SC-65 | UI | 改选四年级导出时没有题号和详解 | P0 |
| TC-UI-FUNCTIONAL-010 | SC-65 | UI | 改回五年级后恢复详解勾选 | P0 |
| TC-UI-FUNCTIONAL-011 | SC-67 | UI | 预览只显示完整等式和最简答案 | P0 |
| TC-UI-BOUNDARY-001 | SC-60 | UI | 未勾选答案时点详解没有反应 | P0 |
| TC-UI-BOUNDARY-002 | SC-62 | UI | 四年级始终不能勾选详解 | P0 |
| TC-UI-BOUNDARY-003 | SC-59, SC-62 | UI | 一到九年级综合逐个核对能否勾选 | P1 |
| TC-UI-BOUNDARY-004 | SC-66 | UI | 在四年级取消答案会清除详解勾选 | P0 |
| TC-UI-IDEMPOTENT-001 | SC-61 | UI | 反复勾选和取消结果相同 | P1 |

---

## 主表（按 SC-NN 顺序分组）

### SC-58：参数输入页提供详解勾选项且首次未勾选

| TC-ID | covers (SC) | Type | Title | Priority |
|-------|-------------|------|-------|----------|
| TC-UI-FUNCTIONAL-001 | SC-58 | UI | 首次进入时有「详解」且未勾选 | P0 |

### SC-59：勾选同时导出答案后五到九年级可以勾选详解

| TC-ID | covers (SC) | Type | Title | Priority |
|-------|-------------|------|-------|----------|
| TC-UI-FUNCTIONAL-002 | SC-59 | UI | 五年级勾选详解后答案文档带详解 | P0 |
| TC-UI-FUNCTIONAL-003 | SC-59 | UI | 九年级综合勾选详解后答案文档带详解 | P0 |

### SC-60：未勾选同时导出答案时不能勾选详解

| TC-ID | covers (SC) | Type | Title | Priority |
|-------|-------------|------|-------|----------|
| TC-UI-BOUNDARY-001 | SC-60 | UI | 未勾选答案时点详解没有反应 | P0 |

### SC-61：取消同时导出答案时详解一起取消

| TC-ID | covers (SC) | Type | Title | Priority |
|-------|-------------|------|-------|----------|
| TC-UI-FUNCTIONAL-004 | SC-61 | UI | 取消答案后详解变灰且只生成试卷 | P0 |
| TC-UI-FUNCTIONAL-005 | SC-61 | UI | 重新勾选答案后详解仍未勾选 | P0 |
| TC-UI-IDEMPOTENT-001 | SC-61 | UI | 反复勾选和取消结果相同 | P1 |

### SC-62：一到四年级的详解始终不能勾选

| TC-ID | covers (SC) | Type | Title | Priority |
|-------|-------------|------|-------|----------|
| TC-UI-BOUNDARY-002 | SC-62 | UI | 四年级始终不能勾选详解 | P0 |
| TC-UI-BOUNDARY-003 | SC-59, SC-62 | UI | 一到九年级综合逐个核对能否勾选 | P1 |

### SC-63：软件不关闭时记住详解的勾选

| TC-ID | covers (SC) | Type | Title | Priority |
|-------|-------------|------|-------|----------|
| TC-UI-FUNCTIONAL-006 | SC-63 | UI | 返回后换题型仍记住勾选 | P0 |
| TC-UI-FUNCTIONAL-007 | SC-63 | UI | 生成后换到九年级仍记住勾选 | P0 |

### SC-64：重新打开软件后详解恢复为未勾选

| TC-ID | covers (SC) | Type | Title | Priority |
|-------|-------------|------|-------|----------|
| TC-UI-FUNCTIONAL-008 | SC-64 | UI | 重新构造界面后详解未勾选 | P0 |

### SC-65：改选一到四年级时不带详解且改回后恢复勾选

| TC-ID | covers (SC) | Type | Title | Priority |
|-------|-------------|------|-------|----------|
| TC-UI-FUNCTIONAL-009 | SC-65 | UI | 改选四年级导出时没有题号和详解 | P0 |
| TC-UI-FUNCTIONAL-010 | SC-65 | UI | 改回五年级后恢复详解勾选 | P0 |

### SC-66：在一到四年级取消同时导出答案会清除记住的详解勾选

| TC-ID | covers (SC) | Type | Title | Priority |
|-------|-------------|------|-------|----------|
| TC-UI-BOUNDARY-004 | SC-66 | UI | 在四年级取消答案会清除详解勾选 | P0 |

### SC-67：预览弹窗显示修正后的答案且不显示题号和详解

| TC-ID | covers (SC) | Type | Title | Priority |
|-------|-------------|------|-------|----------|
| TC-UI-FUNCTIONAL-011 | SC-67 | UI | 预览只显示完整等式和最简答案 | P0 |

---

## form=api 详细规格（`TC-API-{focus}-{序号}`）

本分片无 `form=api` 用例。依据：`contracts.md` 端点数 0，gherkin 头部没有 `# 端点:`；契约没有读写勾选状态的公开方法，勾选和预览只能在窗口里验证。导出方法的进程内测试归 paper-export 的 `answer-explanation-export` 分片。

---

## form=ui 详细规格（`TC-UI-{focus}-{序号}`）

> **共同前提**：每条用例都从新构造的 `MainView` 开始，保存目录指向本用例专用的空临时目录。未另写题量时，每页 20 题、1 页。
>
> **常用入口**：「五年级输入页」= 首页点「五年级」「上 册」，选「两位小数加法口算」；「四年级输入页」= 首页点「四年级」「下 册」，选「整百数乘整十数口算」。
>
> **勾选框的读法**：「灰色」= 勾选框处于禁用状态；「可勾选」= 没有禁用；「勾选 / 未勾选」读勾选框的选中状态。
>
> **文档的读法**：解压 docx，读 `word/document.xml` 的文字。「带题号」= 题目所在单元格以 `1.` 这样的题号开头（数字加点，点后不是数字，避免把小数当题号）；「带详解」= 答案表之后还有逐题的依据和步骤文字。这里只判断有没有，具体版式由 paper-export 的用例核对。

### TC-UI-FUNCTIONAL-001

- **Title**: 首次进入时有「详解」且未勾选
- **covers (SC)**: SC-58
- **Preconditions**: 界面刚构造，没有动过任何勾选框
- **Steps**:
  1. 进入五年级输入页
  2. 查看保存目录下方的两个勾选框
- **断言**（Then 逐条翻译）:
  - ✅ 「『同时导出答案』旁显示『详解』勾选项」→ 两个勾选框都可见，文字分别是「同时导出答案」「详解」，在同一行，「详解」在右
  - ✅ 「『详解』未勾选」→「详解」未勾选
  - ✅ 页面上看不到「五年级起支持」
- **Script Path**: TestFX 自动化用例 `MainViewExplanationUiTest`；补充实机走查 `manual-cases.md` MTC-UI-001

### TC-UI-FUNCTIONAL-002

- **Title**: 五年级勾选详解后答案文档带详解
- **covers (SC)**: SC-59
- **Preconditions**: 位于五年级输入页，「同时导出答案」未勾选
- **Steps**:
  1. 读「详解」状态
  2. 勾选「同时导出答案」，读「详解」状态
  3. 勾选「详解」，读状态
  4. 点「确 定」，等待结果页，解压导出目录里的答案文档
- **断言**（Then 逐条翻译）:
  - ✅ Given 核对：第 1 步「详解」为灰色
  - ✅ 「『详解』变为可勾选」→ 第 2 步「详解」可勾选，且仍是未勾选
  - ✅ 第 3 步「详解」为勾选
  - ✅ 「导出的答案文档带详解」→ 导出目录里有试卷和答案共 2 个 docx，答案文档带详解
- **Script Path**: TestFX 自动化用例 `MainViewExplanationUiTest`；补充实机走查 `manual-cases.md` MTC-UI-002

### TC-UI-FUNCTIONAL-003

- **Title**: 九年级综合勾选详解后答案文档带详解
- **covers (SC)**: SC-59
- **Preconditions**: 在首页点「九年级」卡片的「年级综合」，位于参数输入页，「同时导出答案」未勾选
- **Steps**:
  1. 读「详解」状态
  2. 勾选「同时导出答案」，读「详解」状态
  3. 勾选「详解」，点「确 定」，等待结果页，解压答案文档
- **断言**（Then 逐条翻译）:
  - ✅ Given 核对：第 1 步「详解」为灰色
  - ✅ 「『详解』变为可勾选」→ 第 2 步「详解」可勾选
  - ✅ 「导出的答案文档带详解」→ 导出目录有「九年级综合_口算题.docx」和一个答案文档，答案文档带详解
- **Script Path**: TestFX 自动化用例 `MainViewExplanationUiTest`；补充实机走查 `manual-cases.md` MTC-UI-003

### TC-UI-FUNCTIONAL-004

- **Title**: 取消答案后详解变灰且只生成试卷
- **covers (SC)**: SC-61
- **Preconditions**: 位于五年级输入页，已勾选「同时导出答案」和「详解」，导出目录为空
- **Steps**:
  1. 取消「同时导出答案」，读「详解」状态
  2. 点「确 定」，等待结果页，列出导出目录的文件
- **断言**（Then 逐条翻译）:
  - ✅ 「『详解』变为未勾选且灰色」→ 第 1 步「详解」未勾选且灰色
  - ✅ 「此时确定只生成试卷」→ 导出目录只有 1 个 docx，即「五年级上册_口算题.docx」，没有答案文档
- **Script Path**: TestFX 自动化用例 `MainViewExplanationUiTest`；补充实机走查 `manual-cases.md` MTC-UI-005

### TC-UI-FUNCTIONAL-005

- **Title**: 重新勾选答案后详解仍未勾选
- **covers (SC)**: SC-61
- **Preconditions**: 位于五年级输入页，已勾选「同时导出答案」和「详解」
- **Steps**:
  1. 取消「同时导出答案」
  2. 重新勾选「同时导出答案」，读「详解」状态
- **断言**（Then 逐条翻译）:
  - ✅ 「『详解』可勾选但未勾选」→ 第 2 步「详解」可勾选且未勾选
- **Script Path**: TestFX 自动化用例 `MainViewExplanationUiTest`；补充实机走查 `manual-cases.md` MTC-UI-005

### TC-UI-FUNCTIONAL-006

- **Title**: 返回后换题型仍记住勾选
- **covers (SC)**: SC-63
- **Preconditions**: 位于五年级输入页，已勾选「同时导出答案」和「详解」
- **Steps**:
  1. 点「返 回」，回到题型选择页
  2. 选「两位小数减法口算」，读两个勾选框的状态
- **断言**（Then 逐条翻译）:
  - ✅ 「『同时导出答案』和『详解』仍为勾选」→ 两个勾选框都是勾选，且「详解」可勾选（不是灰色）
- **Script Path**: TestFX 自动化用例 `MainViewExplanationUiTest`；补充实机走查 `manual-cases.md` MTC-UI-006

### TC-UI-FUNCTIONAL-007

- **Title**: 生成后换到九年级仍记住勾选
- **covers (SC)**: SC-63
- **Preconditions**: 位于五年级输入页，已勾选「同时导出答案」和「详解」
- **Steps**:
  1. 点「确 定」，等待结果页
  2. 点「返回主菜单」，点「九年级」「上 册」，选「一元二次方程直接开平方」
  3. 读两个勾选框的状态
- **断言**（Then 逐条翻译）:
  - ✅ 「『同时导出答案』和『详解』仍为勾选」→ 两个勾选框都是勾选，且「详解」可勾选（不是灰色）
- **Script Path**: TestFX 自动化用例 `MainViewExplanationUiTest`；补充实机走查 `manual-cases.md` MTC-UI-006

### TC-UI-FUNCTIONAL-008

- **Title**: 重新构造界面后详解未勾选
- **covers (SC)**: SC-64
- **Preconditions**: 位于五年级输入页；已记下 `Preferences.userNodeForPackage(MainView.class)` 现有的键
- **Steps**:
  1. 勾选「同时导出答案」和「详解」，点「确 定」，等待结果页
  2. 再读一次本地偏好的键
  3. 重新构造 `MainView` 放进窗口，代表重新打开软件，进入五年级输入页，读「详解」状态
  4. 勾选「同时导出答案」，再读「详解」状态
- **断言**（Then 逐条翻译）:
  - ✅ 「『详解』未勾选」→ 第 3 步「详解」未勾选
  - ✅ 第 4 步「详解」可勾选且未勾选，证明没有残留的记忆
  - ✅ 第 2 步的键与勾选前相同，勾选没有写入磁盘
- **Script Path**: TestFX 自动化用例 `MainViewExplanationUiTest`；真正关掉再打开软件见 `manual-cases.md` MTC-UI-007

### TC-UI-FUNCTIONAL-009

- **Title**: 改选四年级导出时没有题号和详解
- **covers (SC)**: SC-65
- **Preconditions**: 在五年级输入页已勾选「同时导出答案」和「详解」
- **Steps**:
  1. 点「返 回」回到题型选择页，再返回首页，进入四年级输入页，读两个勾选框的状态
  2. 不动勾选框，点「确 定」，等待结果页，解压试卷和答案文档
- **断言**（Then 逐条翻译）:
  - ✅ 「参数输入页的『详解』显示为未勾选且灰色」→ 第 1 步「详解」未勾选且灰色，「同时导出答案」为勾选
  - ✅ 「导出的试卷和答案文档没有题号」→ 导出目录有试卷和答案共 2 个 docx，各有 20 道题，都不带题号
  - ✅ 「也没有详解」→ 两个文档都不带详解
- **Script Path**: TestFX 自动化用例 `MainViewExplanationUiTest`；补充实机走查 `manual-cases.md` MTC-UI-008

### TC-UI-FUNCTIONAL-010

- **Title**: 改回五年级后恢复详解勾选
- **covers (SC)**: SC-65
- **Preconditions**: 已在五年级勾选两项，改选四年级并导出一次，期间没有取消过「同时导出答案」，停留在结果页
- **Steps**:
  1. 点「返回主菜单」，进入五年级输入页，读两个勾选框的状态
  2. 不动勾选框，点「确 定」，等待结果页，解压五年级的答案文档
- **断言**（Then 逐条翻译）:
  - ✅ 「用户改回五到九年级后『详解』恢复为勾选」→ 第 1 步「详解」为勾选且不是灰色，「同时导出答案」为勾选
  - ✅ 第 2 步的答案文档带详解，证明恢复的勾选真的生效
- **Script Path**: TestFX 自动化用例 `MainViewExplanationUiTest`；补充实机走查 `manual-cases.md` MTC-UI-008

### TC-UI-FUNCTIONAL-011

- **Title**: 预览只显示完整等式和最简答案
- **covers (SC)**: SC-67
- **Preconditions**: 首页点「五年级」「下 册」，选「分数加减混合运算口算」；每页 100 题、2 页；勾选「同时导出答案」和「详解」；点「确 定」，停留在结果页
- **Steps**:
  1. 点「实时预览题目」，读「试卷题目」页签每道题的文字
  2. 切到「参考答案」页签，读每道题的文字
  3. 页码切到第 2 页，两个页签再各读一次
- **断言**（Then 逐条翻译）:
  - ✅ 「每道题仍显示完整等式」→ 每页 100 道；每道参考答案都以同一位置的题目文字开头，等号后面有答案
  - ✅ 「答案是化到最简的写法」→ 只看等号后面：是分数时分子和分母没有大于 1 的公因数，且分母不是 1
  - ✅ 「弹窗里没有题号」→ 两个页签的每道题都不以「数字加点」开头（本题型没有小数，文字里不应出现点）
  - ✅ 「也没有详解」→ 弹窗的题目区每页只有 100 道题，没有依据和步骤文字
- **Script Path**: TestFX 自动化用例 `MainViewExplanationUiTest.previewHasNoNumberOrExplanation`；补充实机走查 `manual-cases.md` MTC-UI-010

### TC-UI-BOUNDARY-001

- **Title**: 未勾选答案时点详解没有反应
- **covers (SC)**: SC-60
- **Preconditions**: 位于五年级输入页，「同时导出答案」未勾选
- **Steps**:
  1. 用鼠标点「详解」的方框，读两个勾选框的状态
  2. 用鼠标点「详解」的文字，再读一次
- **断言**（Then 逐条翻译）:
  - ✅ 「『详解』保持灰色且未勾选」→ 两次点击后「详解」都是灰色且未勾选
  - ✅ 两次点击后「同时导出答案」仍未勾选
- **Script Path**: TestFX 自动化用例 `MainViewExplanationUiTest`；补充实机走查 `manual-cases.md` MTC-UI-002

### TC-UI-BOUNDARY-002

- **Title**: 四年级始终不能勾选详解
- **covers (SC)**: SC-62
- **Preconditions**: 位于四年级输入页，「同时导出答案」未勾选
- **Steps**:
  1. 点「详解」，读状态和旁边的说明文字
  2. 勾选「同时导出答案」，点「详解」，再读一次
  3. 取消「同时导出答案」，点「详解」，再读一次
- **断言**（Then 逐条翻译）:
  - ✅ 「『详解』始终显示为灰色且未勾选」→ 三步里「详解」都是灰色且未勾选
  - ✅ 「旁边写明『五年级起支持』」→ 三步里「详解」右边都显示「五年级起支持」
  - ✅ 第 2 步「同时导出答案」能正常勾上，说明只限制了「详解」
- **Script Path**: TestFX 自动化用例 `MainViewExplanationUiTest`；补充实机走查 `manual-cases.md` MTC-UI-004

### TC-UI-BOUNDARY-003

- **Title**: 一到九年级综合逐个核对能否勾选
- **covers (SC)**: SC-59, SC-62
- **Preconditions**: 位于首页；已在任一输入页勾选「同时导出答案」，「详解」未勾选
- **Steps**:
  1. 从一年级到九年级，依次点卡片的「年级综合」进入输入页，读「详解」状态和说明文字，再点「返 回」回首页
- **断言**:
  - 一、二、三、四年级：「详解」灰色且未勾选，显示「五年级起支持」
  - 五、六、七、八、九年级：「详解」可勾选且未勾选，不显示「五年级起支持」
- **Script Path**: TestFX 自动化用例 `MainViewExplanationUiTest`；补充实机走查 `manual-cases.md` MTC-UI-004

### TC-UI-BOUNDARY-004

- **Title**: 在四年级取消答案会清除详解勾选
- **covers (SC)**: SC-66
- **Preconditions**: 在五年级输入页已勾选「同时导出答案」和「详解」
- **Steps**:
  1. 回到首页，进入四年级输入页
  2. 取消「同时导出答案」，再重新勾选
  3. 回到首页，进入五年级输入页，读两个勾选框的状态
- **断言**（Then 逐条翻译）:
  - ✅ 「『详解』可勾选但未勾选」→ 第 3 步「详解」可勾选且未勾选
  - ✅ 第 3 步「同时导出答案」为勾选
- **Script Path**: TestFX 自动化用例 `MainViewExplanationUiTest`；补充实机走查 `manual-cases.md` MTC-UI-009

### TC-UI-IDEMPOTENT-001

- **Title**: 反复勾选和取消结果相同
- **covers (SC)**: SC-61
- **Preconditions**: 位于五年级输入页，两个勾选框都未勾选
- **Steps**:
  1. 勾选「同时导出答案」，读「详解」状态
  2. 勾选「详解」，读状态
  3. 取消「同时导出答案」，读「详解」状态
  4. 把第 1 ~ 3 步再做一遍
- **断言**:
  - 两轮的第 1 步：「详解」都是可勾选且未勾选
  - 两轮的第 2 步：「详解」都是勾选
  - 两轮的第 3 步：「详解」都是未勾选且灰色
- **Script Path**: TestFX 自动化用例 `MainViewExplanationUiTest`；补充实机走查 `manual-cases.md` MTC-UI-005

---

## Extension TC（gherkin 外补强）

> 页面规格或契约有明文、gherkin 没有场景的补强用例。`covers (SC)` 填 `(EXT)`。
>
> 追溯策略：Extension TC 进 `focus × form` 矩阵，但不进 SC 追溯；不计入硬下限分母。默认不回流改 gherkin。

| TC-ID | covers (SC) | Type | Title | Priority |
|-------|-------------|------|-------|----------|
| TC-UI-FUNCTIONAL-012 | (EXT) | UI | 再出一组题仍带详解 | P1 |
| TC-UI-FUNCTIONAL-013 | (EXT) | UI | 只勾答案时文档没有题号和详解 | P1 |
| TC-UI-EXCEPTION-001 | (EXT) | UI | 题量填错后两项勾选不变 | P1 |

### Extension TC 详细规格

#### TC-UI-FUNCTIONAL-012

- **Title**: 再出一组题仍带详解
- **covers (SC)**: (EXT)
- **Preconditions**: 五年级输入页勾选两项并生成，停留在结果页；已清空导出目录
- **Steps**:
  1. 点「再出一组题」，等待新文件生成
  2. 解压新的答案文档
- **断言**:
  - 仍停留在结果页
  - 导出目录重新出现试卷和答案共 2 个 docx，答案文档带详解
- **Script Path**: TestFX 自动化用例 `MainViewExplanationUiTest`；补充实机走查 `manual-cases.md` MTC-UI-011

#### TC-UI-FUNCTIONAL-013

- **Title**: 只勾答案时文档没有题号和详解
- **covers (SC)**: (EXT)
- **Preconditions**: 位于五年级输入页，两个勾选框都未勾选
- **Steps**:
  1. 只勾选「同时导出答案」，点「确 定」，等待结果页
  2. 解压试卷和答案文档
- **断言**:
  - 导出目录有试卷和答案共 2 个 docx
  - 两个文档都不带题号，也不带详解
- **Script Path**: TestFX 自动化用例 `MainViewExplanationUiTest`；补充实机走查 `manual-cases.md` MTC-UI-012

#### TC-UI-EXCEPTION-001

- **Title**: 题量填错后两项勾选不变
- **covers (SC)**: (EXT)
- **Preconditions**: 位于五年级输入页，已勾选两项，导出目录为空
- **Steps**:
  1. 题量填 0，点「确 定」，读提示文字并关闭，读两个勾选框
  2. 题量填 201，重复上一步
  3. 题量填 abc，重复上一步
- **断言**:
  - 0 和 201 的提示是「每页题目数请输入 1 到 200 之间的正整数！」，abc 的提示是「请输入合法的数字！」
  - 每次关闭提示后仍在参数输入页，两个勾选框都是勾选
  - 导出目录一直没有文件
- **Script Path**: TestFX 自动化用例 `MainViewExplanationUiTest`；补充实机走查 `manual-cases.md` MTC-UI-013

---

## 覆盖率统计

> 矩阵口径以 `knowledge/test/test-coverage-rules.md`「gap 矩阵 — 单张 focus × form」段为准。Extension TC 独立换行加 `EXT:` 前缀。

### 矩阵：focus × form

| focus \ form | api | ui |
|--------------|-----|-----|
| functional | N/A(契约端点数 0，且没有读写勾选状态的公开方法) | TP-UI-FUNCTIONAL-001 ~ 011, TC-UI-FUNCTIONAL-001 ~ 011<br>EXT: TP-UI-FUNCTIONAL-012, 013, TC-UI-FUNCTIONAL-012, 013 |
| boundary | N/A(同上，年级分界只体现在勾选框状态上) | TP-UI-BOUNDARY-001 ~ 004, TC-UI-BOUNDARY-001 ~ 004 |
| security | N/A(同上，且页面权限均为 public) | N/A(两个页面「权限」均为 public，gherkin 无角色或数据可见性表述) |
| idempotent | N/A(同上，重复勾选只能在窗口里操作) | TP-UI-IDEMPOTENT-001, TC-UI-IDEMPOTENT-001 |
| exception | N/A(同上，本分片没有外部依赖) | EXT: TP-UI-EXCEPTION-001, TC-UI-EXCEPTION-001 |
| performance | N/A(同上，且 gherkin 无性能指标) | N/A(本分片 gherkin 无时间或数据量要求) |

### 硬下限校验

| 维度 | 新增/修改数 | 当前主表合计（不含 Extension） | 状态 |
|------|------------|------------------------------|------|
| `form=api` ≥ 分片涉及的端点数 | 0 | 0 | 通过（0 ≥ 0；端点数 0） |
| `form=ui` ≥ max(分片页面数 2, ui_facing 场景数 10) | 10 | 16 | 通过（16 ≥ 10） |
| （多租户场景）`focus=security` × `form=api` ≥ 3 | 0 | 0 | 不适用（非多租户） |

分片页面数 2 = pc-count-input、pc-preview-dialog；ui_facing 场景数 10 = SC-58 ~ SC-67 全部。

覆盖汇总：

```
SC-NN 覆盖率：10 / 10（SC-58 ~ SC-67 均至少 1 条 TC）
Extension TC 数：3（不计入硬下限分母）
黑盒方法应用：等价类 ✓（支持 / 不支持详解的年级，单题型 / 年级综合）/ 边界值 ✓（四、五年级分界）/ 状态转换 ✓（两个勾选框的联动、记住和清除）/ 错误猜测 ✓（点灰色勾选框、题量填错、反复勾选）
```

### gap 检查说明（覆盖率铁律段）

- `api` 列全部 N/A：`contracts.md` 写明端点数 0，gherkin 没有 `# 端点:`；契约没有读写勾选状态的公开方法。`Exporter.exportPages` 属于 paper-export，由该 Feature 的 `answer-explanation-export` 分片测试。
- `security / ui` = N/A：两个页面「权限」均为 `public（单机桌面应用，无权限体系）`。
- `performance / ui` = N/A：本分片 gherkin 没有性能指标。
- 无 `❌ 待补` 格。

---

## Supplementary Notes

### Test Data Uniqueness

每条用例用自己的临时目录做保存目录，不会读到别的用例导出的文件。题目是随机的，断言只看状态、题数和写法，不写死某一道题。

### Environment Identifier 与 Cleanup Strategy

用例只依赖本机能显示窗口。用例结束后删除临时目录，并把 `custom_output_dir` 偏好恢复成运行前的值。
