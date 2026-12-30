---
derived_from: coverage.md
generated_at: "2026-12-26"
---

# D-005-feat-answer-explanation：覆盖账本（Test Coverage Map）

<!-- Delivery 级派生表：棕地横切场景由 /sdlc:define 步骤 3.5 产 coverage.md 时同步产出骨架，放 deliveries/{slug}/test-coverage-map.md -->
<!-- 受众：Design 阶段测试设计者 / QA subagent（在 delivery 内闭环 surface → TP/TC 覆盖账本）-->
<!-- 触发：仅 coverage.md 存在时产出（棕地横切改动）；绿地/单点 Delivery 无 coverage.md → 不产此文件、行为零回归 -->
<!-- 免 ≤100 行约束：结构化覆盖证据，非叙述文档 -->

> **目的**：把 coverage.md 的每个 surface 派生为一行，让测试设计者在 delivery 内把 surface 映射到 spec 侧 TP/TC（`test-points.md` / `test-cases.md` 主表编号），消除 surface 漏挂自动化测试的静默盲区。

## 派生规则（骨架产出，MUST）

- **派生源**：本 Delivery 的 `coverage.md`（`derived_from` 已声明）。coverage.md 不存在 → 不产本文件。
- **surface 行**：从 coverage.md **全部实施清单 surface 表**机械抄写（后端 surface / 前端展示面 / 提示词与工具面等）——`纳入 / 需改 / 零改`一视同仁，每 surface 一行，不遗漏。本表 surface 集合 = coverage.md **全部实施清单 surface 表**的并集（不多不漏）；影响面账本新增一类 surface 表时本规则自动覆盖它，无需再改本文件。**「虚构剔除」表不计入**——其候选经核验为虚构、影响面账本明文声明不写入任何实施清单。coverage.md 无提示词与工具面表（非 agent 形态）时该子集为空，不影响其余清单表。
- **列来源**：`来源 / surface / 文件:行 / 处置` 从对应 coverage.md 行机械抄；`挂 TP/TC` 列骨架阶段留空，待 Design 回填。
- **重跑幂等**：coverage.md 增量变化重跑本骨架时，**不覆盖**已回填的「挂 TP/TC」列，仅对新增 surface 补空挂点新行。

## 回填协议（Design 阶段，MUST）

> 测试设计者写完 spec 侧 `test-points.md` / `test-cases.md` 后回填本表「挂 TP/TC」列。

- **必填非空**：Delivery 推进到 **G3 之前**，每条 surface 的「挂 TP/TC」列**必填、不允许留空**——填 ≥1 个主表编号（形如 `TP-API-FUNCTIONAL-001, TC-API-FUNCTIONAL-001`，多个逗号分隔）。
- **真实存在性（闭环判据，MUST）**：回填的编号**必须**能在 spec 侧对应 shard 的 `test-points.md` / `test-cases.md` 中解引用到**真实存在的条目**。凭空编号 / 占位符（如 `TP-TODO` / `TP-PLACEHOLDER`）**不算闭环**——「非空 + 格式合规」≠「已覆盖」，填占位符绕过覆盖义务与本表消除盲区的目的直接矛盾。
- **gap 补齐**：某 surface 找不到对应 TP/TC（gap）→ 回 spec 侧对应 shard 的 `test-points.md` / `test-cases.md` **按现有规则补 TP/TC**——能挂已有 Scenario 就填 `covers (SC) = SC-NN`；否则走 Extension 段 `covers (SC) = (EXT)`，语义扭曲交 G3 review 判定合理性。补齐后回本表填对应主表编号。**不特殊化本场景、不引入新协议 / 新字段 / 新 taxonomy**。
- **提示词/工具面的挂号**：其验收用例形态可能是评测用例而非 TC-API / TC-UI。仍走上条 gap 补齐协议补进对应 shard 的主表，**不引入新 taxonomy**。

## 覆盖账本

<!-- 每行一个 surface（从 coverage.md 全部实施清单 surface 表机械抄，虚构剔除表不计）；「挂 TP/TC」列 Design 阶段回填，必填非空、须可追溯真实主表条目 -->

| # | 来源（coverage.md 行）| surface（端点/组件/段落）| 文件:行 | 处置 | 挂 TP/TC |
|---|--------------------|--------------------|---------|------|----------|
| 1 | 后端表 L24 | 同分母分数加法答案 | `generator/QuestionGenerator.java:826` | 纳入 | simplest-form-answers：TC-API-FUNCTIONAL-002, TC-API-FUNCTIONAL-006, TC-UI-FUNCTIONAL-001 |
| 2 | 后端表 L25 | 同分母分数减法答案 | `generator/QuestionGenerator.java:835`、`generator/QuestionGenerator.java:840` | 纳入 | simplest-form-answers：TC-API-FUNCTIONAL-002, TC-API-FUNCTIONAL-006, TC-API-BOUNDARY-002, TC-UI-FUNCTIONAL-001 |
| 3 | 后端表 L26 | 一位小数加法答案 | `generator/QuestionGenerator.java:871` | 纳入 | simplest-form-answers：TC-API-FUNCTIONAL-005, TC-API-FUNCTIONAL-006, TC-UI-FUNCTIONAL-001 |
| 4 | 后端表 L27 | 一位小数减法答案 | `generator/QuestionGenerator.java:880` | 纳入 | simplest-form-answers：TC-API-FUNCTIONAL-005, TC-API-FUNCTIONAL-006, TC-UI-FUNCTIONAL-001 |
| 5 | 后端表 L28 | 两位小数加法答案 | `generator/QuestionGenerator.java:1034` | 纳入 | simplest-form-answers：TC-API-FUNCTIONAL-005, TC-API-FUNCTIONAL-006, TC-UI-FUNCTIONAL-001 |
| 6 | 后端表 L29 | 两位小数减法答案 | `generator/QuestionGenerator.java:1043` | 纳入 | simplest-form-answers：TC-API-FUNCTIONAL-005, TC-API-FUNCTIONAL-006, TC-UI-FUNCTIONAL-001 |
| 7 | 后端表 L30 | 小数点移动答案 | `generator/QuestionGenerator.java:1068` | 纳入 | simplest-form-answers：TC-API-FUNCTIONAL-005, TC-API-FUNCTIONAL-006, TC-API-BOUNDARY-002, TC-UI-FUNCTIONAL-001 |
| 8 | 后端表 L31 | 分数加减混合答案 | `generator/QuestionGenerator.java:1146`、`generator/QuestionGenerator.java:1162` | 纳入 | simplest-form-answers：TC-API-FUNCTIONAL-002, TC-API-FUNCTIONAL-006, TC-UI-FUNCTIONAL-001 |
| 9 | 后端表 L32 | 求倒数答案 | `generator/QuestionGenerator.java:1214` | 纳入 | simplest-form-answers：TC-API-FUNCTIONAL-002, TC-API-FUNCTIONAL-006, TC-UI-FUNCTIONAL-001 |
| 10 | 后端表 L33 | 分数除以整数答案 | `generator/QuestionGenerator.java:1227` | 纳入 | simplest-form-answers：TC-API-FUNCTIONAL-002, TC-API-FUNCTIONAL-006, TC-UI-FUNCTIONAL-001 |
| 11 | 后端表 L34 | 化简比答案 | `generator/QuestionGenerator.java:1257` | 纳入 | simplest-form-answers：TC-API-FUNCTIONAL-001, TC-API-FUNCTIONAL-006, TC-UI-FUNCTIONAL-001 |
| 12 | 后端表 L35 | 百分数化小数答案 | `generator/QuestionGenerator.java:1276` | 纳入 | simplest-form-answers：TC-API-FUNCTIONAL-005, TC-API-FUNCTIONAL-006, TC-UI-FUNCTIONAL-001 |
| 13 | 后端表 L36 | 合并同类项答案 | `generator/QuestionGenerator.java:1363` | 纳入 | simplest-form-answers：TC-API-FUNCTIONAL-003, TC-API-FUNCTIONAL-006, TC-API-BOUNDARY-002, TC-UI-FUNCTIONAL-001 |
| 14 | 后端表 L37 | 二次根式乘法答案 | `generator/QuestionGenerator.java:1522` | 纳入 | simplest-form-answers：TC-API-FUNCTIONAL-004, TC-API-FUNCTIONAL-006, TC-API-BOUNDARY-002, TC-UI-FUNCTIONAL-001 |
| 15 | 后端表 L38 | 五到九年级各题型生成方法 | `generator/QuestionGenerator.java:1019`~`1656` | 纳入 | explain-answers-grade5-6：TC-API-FUNCTIONAL-001, TC-API-FUNCTIONAL-006, TC-API-FUNCTIONAL-007；explain-answers-grade7-9：TC-API-FUNCTIONAL-001, TC-API-FUNCTIONAL-006, TC-API-FUNCTIONAL-007 |
| 16 | 后端表 L39 | 综合练习与年级综合抽题 | `generator/QuestionGenerator.java:47`、`generator/QuestionGenerator.java:1075` | 零改 | simplest-form-answers：TC-API-FUNCTIONAL-007, TC-UI-FUNCTIONAL-002；explain-answers-grade5-6：TC-API-FUNCTIONAL-001；explain-answers-grade7-9：TC-API-FUNCTIONAL-001 |
| 17 | 后端表 L40 | 题目值对象 | `model/Question.java:19`、`model/Question.java:26` | 纳入 | explain-answers-grade5-6：TC-API-FUNCTIONAL-002；explain-answers-grade7-9：TC-API-FUNCTIONAL-002；simplest-form-answers：TC-API-FUNCTIONAL-008 |
| 18 | 后端表 L41 | 导出入口与便捷重载 | `generator/Exporter.java:40`、`generator/Exporter.java:80` | 纳入 | answer-explanation-export：TC-API-FUNCTIONAL-002, TC-API-BOUNDARY-003, TC-API-BOUNDARY-004 |
| 19 | 后端表 L42 | 导出文件名 | `generator/Exporter.java:88` | 零改 | answer-explanation-export：TC-API-FUNCTIONAL-002；answer-export：TC-API-FUNCTIONAL-001 |
| 20 | 后端表 L43 | 试卷文档生成 | `generator/DocxGenerator.java:63`、`generator/DocxGenerator.java:275` | 纳入 | answer-explanation-export：TC-API-FUNCTIONAL-004, TC-API-FUNCTIONAL-010, TC-UI-FUNCTIONAL-002 |
| 21 | 后端表 L44 | 答案文档生成 | `generator/DocxGenerator.java:90` | 纳入 | answer-explanation-export：TC-API-FUNCTIONAL-001, TC-API-FUNCTIONAL-007, TC-API-FUNCTIONAL-015, TC-API-FUNCTIONAL-017, TC-API-FUNCTIONAL-011 |
| 22 | 后端表 L45 | 表格字号与行高 | `generator/DocxGenerator.java:170`、`generator/DocxGenerator.java:178` | 纳入 | answer-explanation-export：TC-API-BOUNDARY-005, TC-API-BOUNDARY-006, TC-API-BOUNDARY-008, TC-API-BOUNDARY-009, TC-API-FUNCTIONAL-014, TC-API-BOUNDARY-010 |
| 23 | 后端表 L46 | 单元格数学内容渲染 | `generator/DocxGenerator.java:324` | 纳入 | answer-explanation-export：TC-API-FUNCTIONAL-008, TC-API-FUNCTIONAL-009；docx-math-rendering：TC-API-FUNCTIONAL-002, TC-API-FUNCTIONAL-004, TC-API-FUNCTIONAL-005, TC-API-FUNCTIONAL-007 |
| 24 | 后端表 L47 | 标题、副标题、学生信息栏 | `generator/DocxGenerator.java:180`、`generator/DocxGenerator.java:217` | 零改 | answer-explanation-export：TC-API-FUNCTIONAL-010, TC-API-FUNCTIONAL-011, TC-API-FUNCTIONAL-005；answer-export：TC-API-FUNCTIONAL-005, TC-API-BOUNDARY-002 |
| 25 | 后端表 L48 | 导出结果记录 | `generator/Exporter.java:30` | 零改 | answer-explanation-export：TC-API-FUNCTIONAL-002；answer-export：TC-API-FUNCTIONAL-003 |
| 26 | 前端表 L61 | 首页 | `ui/MainView.java:204` | 零改 | grade-mixed-mode：TC-UI-FUNCTIONAL-001 |
| 27 | 前端表 L62 | 题型选择页 | `ui/MainView.java` | 零改 | grade-mixed-mode：TC-UI-FUNCTIONAL-005 |
| 28 | 前端表 L63 | 参数输入页 | `ui/MainView.java:405`、`ui/MainView.java:525` | 需改:新增「详解」勾选和「五年级起支持」说明 | choose-answer-explanation：TC-UI-FUNCTIONAL-001, TC-UI-FUNCTIONAL-002, TC-UI-FUNCTIONAL-004, TC-UI-BOUNDARY-001, TC-UI-BOUNDARY-002 |
| 29 | 前端表 L64 | 生成结果页 | `ui/MainView.java:535` | 零改 | grade-mixed-mode：TC-UI-FUNCTIONAL-003；answer-explanation-export：TC-UI-FUNCTIONAL-001 |
| 30 | 前端表 L65 | 预览弹窗 | `ui/MainView.java:754` | 零改（答案写法随出题修正；不显示题号和详解，SC-67） | choose-answer-explanation：TC-UI-FUNCTIONAL-011；simplest-form-answers：TC-UI-FUNCTIONAL-001 |

<!-- 「挂 TP/TC」列由 Design 阶段逐行回填。 -->
