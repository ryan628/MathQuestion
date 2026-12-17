# D-001 追平 resync 未覆盖的规格语义漂移：交付范围

## Summary

**目标**：把 `sdlc/specs/` 中滞后于已合并代码的 4 项语义内容（题型 130→133、默认导出目录按 OS 解析、macOS 打开分支、macOS 打包脚本与图标）对齐到代码现状。
**受益方**：读取 `sdlc/specs` 做增量交付 / 评审 / 验收的维护者与 AI 协作者；规格重新成为可信真相源。
**核心实体**：题型字典（QuestionType 133 项）、学期、导出目录（`Exporter.DEFAULT_EXPORT_DIR`）、打开文件行为、macOS 打包产物。

---

## 问题陈述

**现状**：`/sdlc:resync` 只落了模板注记（drift 分类全为 structural-only），`sdlc/specs` 仍写 130 题型、固定 `C:\口算题`、仅 Desktop API 打开行为；`package-mac.sh` / `app.icns` 未入架构说明。
**问题**：specs 作为产品真相与已合并代码不一致，后续 Delivery 据 spec 推导或验收会产生偏差。
**成功标准**：`sdlc/specs` 中受影响的计数/行为/说明全部与代码一致，题型合计 133 且各层计数自洽；`mvn test` 回归基线保持全绿。

---

## 包含（In Scope）

- US-01 题型计数与目录 130→133（含 G7T2_7 / G8T1_6 / G8T2_6 三个综合练习题型）— 原文出处：`backlog/fix-spec-semantic-drift/stories.md#US-01`
- US-02 默认导出目录按 OS 解析（Windows → `C:\口算题`；其他 → `${user.home}/口算题`）— 原文出处：`stories.md#US-02`
- US-03 macOS 打开文件行为（`os.name` 含 mac → `ProcessBuilder("open", path)`）与 macOS 打包说明（`package-mac.sh`、仓库根 `app.icns`）— 原文出处：`stories.md#US-03`
- **AC 映射说明**（原文出处：`stories.md#US-01` ~ `stories.md#US-03`）：
  - 由 behaviors Gherkin 直接承接：US-01 AC-3（SC-60 ~ SC-62 三个综合练习场景）、US-02 AC-1（BH-06 + SC-22 默认导出目录场景）、US-03 AC-1（BH-25/BH-26 + SC-48 macOS 分支）与 AC-4（SC-49 打开异常提示）
  - 文档类 AC（US-01 AC-1/AC-2/AC-4、US-02 AC-2/AC-3、US-03 AC-2/AC-3 与 AC-4 文档部分）不直接映射 Scenario，由静态核对与 grep 核验承接（逐文件清单见本交付变更清单与 tasks）
- **scope 说明**：冷审补入 SC-49（打开异常提示）使 desktop-ui 场景总数为 49（较 G1 stories AC-1 预估 48 多 1），属既有代码异常分支的行为完整性补全，非需求扩大

---

## 不包含

- 不改产品代码（`src/**`）与测试
- 不修复 `/sdlc:resync` 自动语义分类的缺陷
- 不重写未受上述漂移影响的规格内容
- 不处理其他未识别漂移（发现则另立 backlog）

---

## 约束

- **功能约束**：仅编辑 `sdlc/specs/**` 文档；新增行为场景编号延续 feature 内最大序号（新场景用 `SC-NN` 前缀，历史 `BH-NN` 不迁）
- **性能约束**：无
- **安全约束**：无
- **依赖声明**：影响 `question-generation`、`paper-export`、`desktop-ui` 的 specs 与全局 specs（brief / architecture / concepts / nfr / storylines / ui）；无外部服务依赖；无产品代码运行时 surface 变更（`test_surface: none`）

---

## 信源清单

<!-- sources-manifest:begin -->
### D-001 @ 2026-12-16

- specs：`sdlc/specs/_index.md#产品概述`、`sdlc/specs/brief.md#产品范围`、`sdlc/specs/architecture/system.md#技术栈`、`sdlc/specs/architecture/_index.md#架构决策记录`、`sdlc/specs/concepts/question-type.md#定义`、`sdlc/specs/concepts/paper.md#属性`、`sdlc/specs/features/question-generation/_index.md#不变量`、`sdlc/specs/features/question-generation/contracts.md#公共数据结构`、`sdlc/specs/features/question-generation/algorithms.md#ALG-001`、`sdlc/specs/features/question-generation/behaviors/grade-term-catalog.gherkin#BH-03`、`sdlc/specs/features/question-generation/behaviors/generate-question-by-type.gherkin#BH-10`、`sdlc/specs/features/question-generation/behaviors/junior-high-random-variants.gherkin#SC-60`、`sdlc/specs/features/paper-export/contracts.md#数据传递契约`、`sdlc/specs/features/paper-export/_index.md#边界声明`、`sdlc/specs/features/desktop-ui/_index.md#不变量`、`sdlc/specs/features/desktop-ui/contracts.md#公共数据结构`、`sdlc/specs/features/desktop-ui/behaviors/generate-result-page.gherkin#BH-25`、`sdlc/specs/features/desktop-ui/behaviors/output-directory-preference.gherkin#BH-39`、`sdlc/specs/features/desktop-ui/ui/views/pc-result.md#操作`
- code：`src/main/java/com/mathquestion/model/QuestionType.java:179`、`src/main/java/com/mathquestion/model/QuestionType.java:189`、`src/main/java/com/mathquestion/model/QuestionType.java:199`、`src/main/java/com/mathquestion/generator/QuestionGenerator.java:1394`、`src/main/java/com/mathquestion/generator/QuestionGenerator.java:1469`、`src/main/java/com/mathquestion/generator/QuestionGenerator.java:1547`、`src/main/java/com/mathquestion/generator/Exporter.java:17-25`、`src/main/java/com/mathquestion/ui/MainView.java:724-737`、`package-mac.sh`、`app.icns`
<!-- sources-manifest:end -->
