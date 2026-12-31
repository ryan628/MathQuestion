---
checkpoint: code-review
delivery: "D-005-feat-answer-explanation"
antipatterns_checked: "10/10"
dimensions_checked: "8/8"
traps_scanned: "5/5"
issues_critical: 0
issues_high: 0
issues_medium: 0
report_timestamp: "2026-12-30T14:05:00Z"
confidence_filter:
  threshold: 80
  candidates_total: 4
  kept_total: 2
  filtered_total: 2
  evaluation_decision: "C"
---

# Code Review Report — D-005-feat-answer-explanation

> 审查范围：交付分支 `e61c914` 至 `bbe232f` 的 `src/main/` 改动（7 个文件）和新增测试。状态值：PASS / FAIL / N/A。
> 审查方式：开发者自审。另有一次后台自动审查，没有发现规格与代码冲突。

## 1. Antipatterns 快检（10 类反模式）

| # | 类别 | 状态 | 命中位置 | 修复 commit |
|---|------|------|---------|------------|
| 1 | 多租户隔离 | N/A（单机桌面软件） | — | — |
| 2 | 服务层架构一致性 | PASS | — | — |
| 3 | DTO/VO 命名约定 | N/A | — | — |
| 4 | 错误码 vs 错误消息 | N/A | — | — |
| 5 | i18n 硬编码检测 | N/A（只有中文界面） | — | — |
| 6 | 跨页面状态管理 | PASS | — | — |
| 7 | HTTP 方法 vs 参数方式 | N/A | — | — |
| 8 | Java 时间类型 | N/A | — | — |
| 9 | 并发安全 | PASS（没有新增线程或共享可变状态） | — | — |
| 10 | 前端性能 | PASS | — | — |

## 2. 8 维度审查

| 维度 | 状态 | 命中位置 | 修复 commit |
|------|------|---------|------------|
| 安全（注入/XSS/认证/敏感数据） | PASS：写进文档的文字都经过 `escapeXml` | — | — |
| 边界条件（空值/溢出/并发/极端输入） | PASS：没有详解、空页、一万题、最宽题型都有用例 | — | — |
| API 契约对齐（与 contracts.md 一致） | PASS：原方法签名保留，等价于不带详解 | — | — |
| 不变量遵守（_index.md 不变量表） | PASS | — | — |
| 实体约束对齐（entities.md / states.md） | N/A（没有这两份规格） | — | — |
| 错误处理（错误码覆盖/异常传播/用户提示） | PASS：构造详解出错时记日志、题目照常返回；目录建不了时提示原因 | — | — |
| 依赖（未声明/循环/版本锁定） | PASS：没有新增依赖 | — | — |
| 架构一致性（分层/模块边界/依赖方向） | PASS | — | — |
| 代码质量（命名/复杂度/重复/SOLID） | PASS | — | — |
| 测试质量（覆盖率/Mock/边界 Case/Scenario 绑定） | PASS，有一项未完成：两条界面加 WPS 的用例还没跑成，见下方「尚未验证」 | — | — |

## 3. Engineering-Traps（5 类陷阱）

| 类 | 状态 | 命中位置 | 修复 commit |
|----|------|---------|------------|
| 1. 框架边界 | PASS | — | — |
| 2. 精度序列化 | PASS：小数结果用 `BigDecimal` 写出，用例用精确算术逐题验算 | — | — |
| 3. 占位硬编码 | PASS | — | — |
| 4. 异步并发 | N/A | — | — |
| 5. 部署配置 | N/A（没有配置、数据库、环境变量改动） | — | — |

## 测试结果

| 范围 | 结果 |
|------|------|
| 除界面和 WPS 外的全部用例 | 103 条通过，0 失败（2026-12-31 18:29） |
| WPS 版面与最大题量（MaxSizeExportTest） | 7 条全部通过（2026-12-31 18:54）。12-30 那次有几次因 WPS 启动超时失败，重跑后通过 |
| 真实鼠标的界面用例（不含 WPS） | 76 条都有通过记录（2026-12-31）：`MainViewExplanationUiTest` 23 条、`MainViewMixedModeUiTest` 25 条、`StorylineUiTest` 28 条（其中 1 条加 `-Djava.awt.headless=true` 单独运行） |

**界面用例的失败记录**：2026-12-31 第一次运行时，`MainViewExplanationUiTest` 有 10 条失败，当时另有两组逻辑测试同时在跑。没有改代码，单独重跑 23 条全部通过，推断是同时运行时争抢资源、点击没有生效；没有做进一步的对照实验。界面用例应单独运行。

**尚未验证**：`MainViewExplanationUiTest#uiExported*` 两条（界面导出后在 WPS 里测量，SC-35、SC-36）没有跑成，运行时远程桌面断开，点击没有生效，还没走到导出。同样的版面要求已由 MaxSizeExportTest 在 WPS 中通过，但不能代替这两条界面用例。微软 Word 没有验证，用户已确定只用 WPS 验收。

---

## Issue 详情

CRITICAL、HIGH、MEDIUM：无。下面两条为 low，不计入上面的统计。

- **CR-001**：WPS 启动超时后，后台可能残留 WPS 进程。只影响跑测试的电脑，不影响软件本身。超时报错会列出可能残留的进程号，不自动结束，免得误关使用者的窗口。
- **CR-002**：`question-generation/contracts.md` 的 Question 结构表没有列详解字段，内容写在同文件「详解」段。该文件已在方案审核中批准，本次不改。

## 4. Confidence Filter Summary

| threshold | candidates_total | kept_total | filtered_total | evaluation_decision |
|-----------|------------------|------------|----------------|---------------------|
| 80 | 4 | 2 | 2 | C |

| issue_id | category | severity_candidate | location | confidence_score | final_status | confidence_reason |
|----------|----------|--------------------|----------|------------------|--------------|-------------------|
| CR-001 | dimension | low | tests/api/paper-export/measure-docx-wps.ps1:20 | 90 | kept | 实际看到测试时段启动的 WPS 进程没有退出 |
| CR-002 | dimension | low | sdlc/specs/features/question-generation/contracts.md:58 | 90 | kept | 后台审查指出；详解段已有完整说明 |
| CR-003 | dimension | medium | src/main/java/com/mathquestion/generator/DocxGenerator.java | 40 | filtered | 担心字宽估算不准导致折行；WPS 实测最宽题型没有折行 |
| CR-004 | dimension | low | src/main/java/com/mathquestion/generator/QuestionGenerator.java | 30 | filtered | 担心出题方法偏长；与原有写法一致，属风格偏好 |

---

## 自检

- [x] antipatterns 表 10 项全标 PASS / FAIL / N/A
- [x] 8 维度审查表 10 行全标 PASS / FAIL / N/A
- [x] traps 表 5 项全标 PASS / FAIL / N/A
- [x] Confidence Filter Summary 已填写，filtered 项不计入统计
- [x] 每个候选 issue 均有分数、理由和结论
- [x] frontmatter `issues_critical: 0`
- [x] 没有 FAIL 项
- [x] frontmatter `report_timestamp` 已填

## 信源清单

<!-- sources-manifest:begin -->
### D-005-feat-answer-explanation @ 2026-12-30

- specs：`sdlc/specs/features/question-generation/_index.md#不变量`、`sdlc/specs/features/paper-export/_index.md#不变量`、`sdlc/specs/features/desktop-ui/_index.md#不变量`
- specs：`sdlc/specs/features/question-generation/contracts.md#详解`
- code：`src/main/java/com/mathquestion/generator/QuestionGenerator.java`、`ExplanationBuilder.java`、`DocxGenerator.java`、`Exporter.java`
- code：`src/main/java/com/mathquestion/model/Explanation.java`、`Question.java`、`src/main/java/com/mathquestion/ui/MainView.java`
<!-- sources-manifest:end -->
