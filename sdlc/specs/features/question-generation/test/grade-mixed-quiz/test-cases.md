---
test_id_version: v2
---

# 验收测试规格

> 生成自：`behaviors/grade-mixed-quiz.gherkin` + `test/grade-mixed-quiz/test-points.md`
> 版本：2026-12-18
> Feature：question-generation（口算题生成）/ 分片：grade-mixed-quiz（年级综合出题，SC-63、SC-64）

> 编号格式 `TC-{FORM}-{FOCUS}-xxx`（FORM ∈ {api, ui}，FOCUS 闭集见 `knowledge/test/test-id-taxonomy.md`）。
>
> `covers (SC)` 列反指 `behaviors/grade-mixed-quiz.gherkin` 的 SC-NN；Extension TC 段填 `(EXT)`。不使用 `us:` / `US` 列。
>
> **本项目的两个事实**（决定 form 的落地方式）：
> - **form=api** = 进程内公开方法调用（JUnit 5 直接调 `QuestionGenerator` 并断言返回值），不是 HTTP 请求；无 HTTP 端点（端点数 0）。可重复自动化。
> - **form=ui** = JavaFX 桌面界面操作。界面自动化由 TestFX 承担（decisions ADR-04）；form=ui 的 `Script Path` 写 TestFX 测试类名，Verify 阶段再按 `manual-cases.md` 的 MTC-UI 补充实机走查。
> - SC-63 是既有行为、本交付不改动，其 api 层已有 `QuestionGeneratorTest.testGenerateGradeMixedBatch`（数量与非空）守护，本分片的 TC-API-FUNCTIONAL-001 是在它之上补「无 `^`」断言。

## 知识来源

> **知识来源**
> - `sdlc/specs/features/question-generation/contracts.md` → `generateBatch`、`QuestionGenerator(long seed)`、`Question` 字段；未列 `generateGradeMixedBatch`（存量缺口，见 review-report GAP-003）
> - `sdlc/specs/features/question-generation/_index.md#不变量` → INV-001 题面与答案不含 `^`
> - `sdlc/specs/features/desktop-ui/ui/views/pc-count-input.md` → 「关闭年级综合」按钮的显示条件、动作与页面标签
> - `sdlc/deliveries/` 本交付 `decisions.md` → ADR-03（关闭 = 回首页，不快照）、ADR-04（引入 TestFX 做界面自动化）、覆盖豁免
> - `[知识库无对应记录，依赖需求文档]`：项目无独立领域知识库目录

## 信源清单

<!-- sources-manifest:begin -->
### fix-grade-mixed-mode @ 2026-12-18

- specs：`sdlc/specs/features/question-generation/behaviors/grade-mixed-quiz.gherkin#SC-63`、`#SC-64`
- specs：`sdlc/specs/features/question-generation/contracts.md#数据传递契约`、`#公共数据结构`、`#错误码`
- specs：`sdlc/specs/features/question-generation/_index.md#不变量`（INV-001）
- specs：`sdlc/specs/features/question-generation/test/grade-mixed-quiz/test-points.md`、`review-report.md`（本分片 2T1/2T2 产物）
- specs：`sdlc/specs/features/desktop-ui/ui/views/pc-count-input.md#功能点`、`#操作`、`#操作语义`
- specs：`sdlc/specs/features/desktop-ui/ui/views/pc-home.md`（仅确认页面存在，用于页面数取数）
- specs：`sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin#SC-51`、`#SC-53`、`#SC-54`
- deliveries：`decisions.md#ADR-03`、`#ADR-04`、`#覆盖豁免`；`tasks.md#mainview-close-switch`
- code（仅作测试位置线索）：`src/test/java/com/mathquestion/generator/QuestionGeneratorTest.java:134-148`
- knowledge：`knowledge/test/test-id-taxonomy.md`、`test-coverage-rules.md`、`business-coverage-rules.md`、`knowledge-usage.md`、`autotest-constraints.md`
<!-- sources-manifest:end -->

---

## BH form 适用性声明

| BH-ID | form | 理由 |
|-------|------|------|
| SC-63 | api | 核心断言是出题层方法的返回值（数量、算式/答案有效、无 `^`），JUnit 可直接调用；界面侧「点年级综合进入并生成」另有 TC-UI-FUNCTIONAL-001 做冒烟，故同时存在 ui TC |
| SC-64 | ui | 核心断言是界面状态（点「关闭年级综合」回首页、重选后标签与按钮显示），出题层仅有间接侧面（TC-API-FUNCTIONAL-002）；ui 自动化由 TestFX 承担（ADR-04），Verify 补充实机走查 |

## Step 1b 测试点对齐

| TP-ID | 验证条件（摘要） | covers (SC) | 状态 |
|-------|----------------|-------------|------|
| TP-API-FUNCTIONAL-001 | 三年级 60 题，数量与题目有效、无 `^` | SC-63 | ✅ 已覆盖 → TC-API-FUNCTIONAL-001 |
| TP-API-FUNCTIONAL-002 | 题型池 = 上下册合并 | SC-63 | ⏸ 待确认（GAP-001），暂不生成 TC |
| TP-API-BOUNDARY-001 | 非法年级 0 / 10 | SC-63 | ✅ 已覆盖 → TC-API-BOUNDARY-001（带待确认标记） |
| TP-API-FUNCTIONAL-003 | 单学期单题型批量出题，同种子一致 | SC-64 | ✅ 已覆盖 → TC-API-FUNCTIONAL-002 |
| TP-UI-FUNCTIONAL-001 | 首页进入年级综合并生成 | SC-63 | ✅ 已覆盖 → TC-UI-FUNCTIONAL-001 |
| TP-UI-FUNCTIONAL-002 | 点「关闭年级综合」回首页 | SC-64 | ✅ 已覆盖 → TC-UI-FUNCTIONAL-002 |
| TP-UI-FUNCTIONAL-003 | 关闭后重选单学期单题型并生成 | SC-64 | ✅ 已覆盖 → TC-UI-FUNCTIONAL-003 |
| TP-UI-FUNCTIONAL-004 | 抽检导出题面只属所选题型 | SC-64 | ✅ 已覆盖 → TC-UI-FUNCTIONAL-004（带待确认标记） |

---

## Overview Table

| ID | covers (SC) | Type | Title | Priority |
|----|-------------|------|-------|----------|
| TC-API-FUNCTIONAL-001 | SC-63 | API | 生成三年级综合题目并校验数量与有效性 | P0 |
| TC-API-BOUNDARY-001 | SC-63 | API | 拒绝非法年级入参 | P1 |
| TC-API-FUNCTIONAL-002 | SC-64 | API | 按单学期单题型批量出题且同种子可复现 | P0 |
| TC-UI-FUNCTIONAL-001 | SC-63 | UI | 首页进入年级综合并生成 | P0 |
| TC-UI-FUNCTIONAL-002 | SC-64 | UI | 关闭年级综合回首页 | P0 |
| TC-UI-FUNCTIONAL-003 | SC-64 | UI | 关闭后重选单学期单题型并生成 | P0 |
| TC-UI-FUNCTIONAL-004 | SC-64 | UI | 抽检导出题面属于所选题型 | P1 |

> Type 列闭集：`API` / `UI`；Priority 列闭集：`P0` / `P1`。

---

## 主表（按 SC-NN 顺序分组）

### SC-63：启用「年级综合」模式生成全年级综合题目

| TC-ID | covers (SC) | Type | Title | Priority |
|-------|-------------|------|-------|----------|
| TC-API-FUNCTIONAL-001 | SC-63 | API | 生成三年级综合题目并校验数量与有效性 | P0 |
| TC-API-BOUNDARY-001 | SC-63 | API | 拒绝非法年级入参 | P1 |
| TC-UI-FUNCTIONAL-001 | SC-63 | UI | 首页进入年级综合并生成 | P0 |

### SC-64：关闭「年级综合」模式恢复单学期单题型出题

| TC-ID | covers (SC) | Type | Title | Priority |
|-------|-------------|------|-------|----------|
| TC-API-FUNCTIONAL-002 | SC-64 | API | 按单学期单题型批量出题且同种子可复现 | P0 |
| TC-UI-FUNCTIONAL-002 | SC-64 | UI | 关闭年级综合回首页 | P0 |
| TC-UI-FUNCTIONAL-003 | SC-64 | UI | 关闭后重选单学期单题型并生成 | P0 |
| TC-UI-FUNCTIONAL-004 | SC-64 | UI | 抽检导出题面属于所选题型 | P1 |

---

## form=api 详细规格（`TC-API-{focus}-{序号}`）

> 本项目 api = 进程内方法调用（JUnit 5），无 HTTP。`Script Path` 为建议路径；既有单测可复用部分已注明。

### TC-API-FUNCTIONAL-001

- **Title**: 生成三年级综合题目并校验数量与有效性
- **covers (SC)**: SC-63
- **Preconditions**: 构造一个默认随机源的 `QuestionGenerator`；无外部依赖、无需造数
- **Steps**: 以年级数字 3、题量 60 调用年级综合批量出题方法（`generateGradeMixedBatch(3, 60)`）
- **Then→断言逐条翻译（SC-63）**:
  - ⏸ Then#1「合并上下册全部题型池」→ 不写确定断言，见 review-report GAP-001（`[待Human确认]`）
  - ✅ Then#2「生成 60 道有效题目」→ 返回列表 `size() == 60`
  - ✅ Then#3「每道题含合法算式与答案」→ 每题 `getExpression()`、`getAnswer()` 非 null 且去空白后非空
  - ✅ Then#3「符合数学上标规范」→ 每题 `getExpression()` 与 `getAnswer()` 均不含字符 `^`（INV-001）
- **断言**:
  - `list.size() == 60`
  - 对列表内每道题：`expression` 非空、`answer` 非空、二者均不含 `^`
  - `getFullEquation()` 等于 `expression + answer`（contracts.md `Question` 字段表）
- **Script Path**: 数量与非空部分已有 `src/test/java/com/mathquestion/generator/QuestionGeneratorTest.java` 的 `testGenerateGradeMixedBatch`（既有，本交付不改）；「无 `^`」与 `getFullEquation` 断言建议新增在 `src/test/java/com/mathquestion/generator/GradeMixedQuizTest.java`，方法名含 `TC-API-FUNCTIONAL-001`，标注 `SC-63`

### TC-API-BOUNDARY-001

- **Title**: 拒绝非法年级入参 `[AI推断-待确认]`
- **covers (SC)**: SC-63
- **Preconditions**: 构造默认 `QuestionGenerator`
- **Steps**: 分别以年级数字 0、10 调用年级综合批量出题方法，题量 10
- **断言**:
  - 两次调用均抛出 `IllegalArgumentException`
  - 说明：该期望仅见于既有单测（`QuestionGeneratorTest.java:146-147`），contracts.md 未声明，待 GAP-003 确认后转为确定性断言
- **Script Path**: 已有等价断言在 `src/test/java/com/mathquestion/generator/QuestionGeneratorTest.java` 的 `testGenerateGradeMixedBatch` 末两行；本 TC 无需新增脚本，GAP-003 确认删除该 TP 时随之移除

### TC-API-FUNCTIONAL-002

- **Title**: 按单学期单题型批量出题且同种子可复现
- **covers (SC)**: SC-64
- **Preconditions**: 通过 `QuestionType.getByGrade(三年级上册)` 取得名称为「整十整百数乘一位数」的题型；取一个固定 `long` 种子（脚本内自定，无业务唯一键）
- **Steps**:
  1. 用该种子构造生成器 A，调用批量出题（题型 = 上述题型，题量 20）
  2. 用同一种子构造生成器 B，同样调用一次
- **Then→断言逐条翻译（SC-64 Then#2）**:
  - ✅ 出题按所选学期的所选题型批量生成 → 返回长度 20，每题算式与答案非空
  - ✅ 可复现（contracts.md 构造器行）→ A、B 结果逐题 `getFullEquation()` 相等
  - ⏸ 「不含综合题型池中的其他题型」→ 题面到题型的判据 spec 未给出，见 review-report GAP-002（`[待Human确认]`）
- **断言**:
  - `listA.size() == 20` 且 `listB.size() == 20`
  - 每题 `expression`、`answer` 非空
  - 对任一下标 i：`listA.get(i).getFullEquation().equals(listB.get(i).getFullEquation())`
- **Script Path**: 建议 `src/test/java/com/mathquestion/generator/GradeMixedQuizTest.java`，方法名含 `TC-API-FUNCTIONAL-002`，标注 `SC-64`

---

## form=ui 详细规格（`TC-UI-{focus}-{序号}`）

> form=ui 在本项目是 JavaFX 桌面界面操作，由 TestFX 自动化用例承接（ADR-04）；Verify 阶段再按 `manual-cases.md` 对应 MTC-UI 补充实机走查。

### TC-UI-FUNCTIONAL-001

- **Title**: 首页进入年级综合并生成
- **covers (SC)**: SC-63
- **Preconditions**: 桌面应用已启动，位于首页；保存目录可写
- **Steps**:
  1. 在首页点击「三年级」卡片上的「年级综合」按钮
  2. 在参数输入页保持题量 60、页数 1（或手动输入 60、1），查看汇总提示
  3. 点击「确 定」
- **断言**:
  - 步骤 1 后进入综合模式的参数输入页，左侧年级标签显示「三年级综合」，不显示题型标签
  - 步骤 2 后汇总提示为「共计 60 道题」
  - 步骤 3 后无错误弹窗，进入生成结果页
- **Script Path**: TestFX 自动化用例 MainViewMixedModeUiTest（ADR-04）；补充手工用例 `manual-cases.md#MTC-UI-001`

### TC-UI-FUNCTIONAL-002

- **Title**: 关闭年级综合回首页
- **covers (SC)**: SC-64
- **Preconditions**: 用户已通过首页「年级综合」按钮进入「七年级」的综合模式参数输入页
- **Steps**:
  1. 确认输入页左侧标签正下方有「关闭年级综合」按钮，点击它
  2. 在首页点击「三年级上册」卡片进入题型选择页，选择任一题型进入参数输入页
- **断言**:
  - 步骤 1 后回到首页（学期选择页），综合模式已关闭
  - 步骤 1 后不保留进入综合前的学期与题型（ADR-03）
  - 步骤 2 的输入页左侧显示所选学期名与所选题型名，且不出现「关闭年级综合」按钮
- **Script Path**: TestFX 自动化用例 MainViewMixedModeUiTest（ADR-04）；补充手工用例 `manual-cases.md#MTC-UI-002`

### TC-UI-FUNCTIONAL-003

- **Title**: 关闭后重选单学期单题型并生成
- **covers (SC)**: SC-64
- **Preconditions**: 已按 TC-UI-FUNCTIONAL-002 关闭综合模式并位于首页
- **Steps**:
  1. 选择「三年级上册」，在题型选择页选择「整十整百数乘一位数」
  2. 在参数输入页查看左侧标签与按钮
  3. 输入题量 20、页数 1，点击「确 定」
- **断言**:
  - 步骤 2：年级标签显示「三年级第一学期」，题型标签显示「整十整百数乘一位数」，无「关闭年级综合」按钮
  - 步骤 3：无错误弹窗，进入生成结果页
- **Script Path**: TestFX 自动化用例 MainViewMixedModeUiTest（ADR-04）；补充手工用例 `manual-cases.md#MTC-UI-003`

### TC-UI-FUNCTIONAL-004

- **Title**: 抽检导出题面属于所选题型 `[AI推断-待确认]`
- **covers (SC)**: SC-64
- **Preconditions**: 已完成 TC-UI-FUNCTIONAL-003，生成成功；保存目录中有导出的试卷文档
- **Steps**: 打开导出的试卷文档，抽检前 10 道题的题面
- **断言**:
  - 抽检的每道题均为整十 / 整百数乘一位数的形态（如 `30×4＝`），不出现分数、小数、代数式
  - 说明：形态判据来自题型名称语义，spec 未给出该题型题面规则，待 GAP-002 确认
- **Script Path**: TestFX 自动化用例 MainViewMixedModeUiTest（ADR-04）；补充手工用例 `manual-cases.md#MTC-UI-003`（抽检步骤并入）

---

## Extension TC（gherkin 外补强）

> 本分片暂无 Extension TC：多租户 / 越权 / 异步等横切基线均不触发（见 review-report 视角 A）。

（无）

---

## 覆盖率统计

### 矩阵：focus × form

| focus \ form | api | ui |
|--------------|-----|-----|
| functional | TP-API-FUNCTIONAL-001, 002, 003；TC-API-FUNCTIONAL-001, 002 | TP-UI-FUNCTIONAL-001, 002, 003, 004；TC-UI-FUNCTIONAL-001, 002, 003, 004 |
| boundary | TP-API-BOUNDARY-001；TC-API-BOUNDARY-001 | N/A(见 gap 检查说明) |
| security | N/A(见 gap 检查说明) | N/A(见 gap 检查说明) |
| idempotent | N/A(见 gap 检查说明) | N/A(见 gap 检查说明) |
| exception | N/A(见 gap 检查说明) | N/A(见 gap 检查说明) |
| performance | N/A(见 gap 检查说明) | N/A(见 gap 检查说明) |

> 备注：TP-API-FUNCTIONAL-002 暂无 TC（待 GAP-001 确认），已在 Step 1b 对齐表标注。

### 硬下限校验

| 维度 | 新增/修改数（分母） | 当前主表合计（不含 Extension） | 状态 |
|------|------------------|------------------------------|------|
| `form=api` ≥ 分片涉及端点数 | 0（gherkin 头部无 `# 端点:` 行；contracts.md 声明端点数 0） | 3 | 通过（3 ≥ 0） |
| `form=ui` ≥ max(分片页面数, ui_facing BH 数) | 2（页面：`pc-count-input` 为操作页，`pc-home` 为 SC-63 起点与 SC-64 终点；ui_facing BH：SC-63 含点击、SC-64 含点击 = 2；max(2,2) = 2。分片名无 `pc-`/`h5-` 前缀，故前缀规则下分母为 0，此处取按内容匹配的保守值；只算 `pc-count-input` 则为 1，结论不变） | 4 | 通过（4 ≥ 2） |
| （多租户）`focus=security` × `form=api` ≥ 3 | 0（业务轴 4 不触发：单机桌面应用无租户） | 0 | n/a |

### gap 检查说明（覆盖率铁律段）

**Step 0（UI 断言扫描）**：SC-63 Then 无页面/提示类关键词，但 Given/When 含「点击」，按 ui_facing 计；SC-64 When「点击『关闭年级综合』开关」、Then「界面恢复」含界面状态，ui 格不得为 N/A，已补 TC-UI-FUNCTIONAL-002/003/004。API 的断言不能替代界面标签/按钮显示的验证，反之亦然，故两 form 均各自有 TC。

- `boundary / ui` = `N/A`：SC-63、SC-64 在界面层无可变输入——SC-63 的 60 题是固定示例；题量 1~200 / 页数 1~50 的校验属参数输入页另一组行为（pc-count-input.md 功能点 7），不在本分片 gherkin。
- `security / api`、`security / ui` = `N/A`：单机桌面应用，pc-count-input.md「权限」为 public，无角色与租户体系。
- `idempotent / api` = `N/A`：年级综合批量出题每次调用独立随机抽题，无持久化或计数副作用；同种子可复现已在 TC-API-FUNCTIONAL-002 作为 functional 断言。
- `idempotent / ui` = `N/A`：「关闭年级综合」仅在综合模式显示（pc-count-input.md 操作表「显示条件」），关闭后按钮消失，同一状态下无法重复点击。
- `exception / api` = `N/A`：进程内纯计算、无外部依赖（contracts.md 外部服务依赖为无），非法入参归 boundary。
- `exception / ui` = `N/A`：pc-count-input.md 操作语义表对「关闭年级综合」未定义失败反馈、无确认弹窗；生成失败 Alert 属「确 定」按钮另一组行为。
- `performance / api`、`performance / ui` = `N/A`：gherkin 与 decisions 均未提性能要求。

---

## Supplementary Notes

### Test Data Uniqueness

本分片全部为进程内调用与桌面界面操作，没有业务唯一键，不涉及测试数据唯一化。随机种子在脚本内取固定 `long` 值即可。

### Environment Identifier

TC 文档不含域名、IP、URL 或环境标识符。

### Cleanup Strategy

- API TC：纯内存对象，无需清理。
- UI TC：生成会在保存目录写出试卷文档，手工走查后由走查人自行清理导出的测试文件；不通过接口造数，无数据库资源。

### 待确认项汇总（见 review-report「Pending Human Confirmation」）

- GAP-001：SC-63 题型池合并如何可观察 → TP-API-FUNCTIONAL-002 暂无 TC
- GAP-002：SC-64 题面到题型的判据 → TC-API-FUNCTIONAL-002 末条、TC-UI-FUNCTIONAL-004
- GAP-003：`generateGradeMixedBatch` 契约缺失 → TC-API-BOUNDARY-001

---
