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

- specs：`sdlc/specs/_index.md`、`sdlc/specs/brief.md`、`sdlc/specs/architecture/system.md`、`sdlc/specs/architecture/_index.md`、`sdlc/specs/concepts/question-type.md`、`sdlc/specs/concepts/paper.md`、`sdlc/specs/features/question-generation/_index.md`、`sdlc/specs/features/question-generation/contracts.md`、`sdlc/specs/features/question-generation/algorithms.md`、`sdlc/specs/features/question-generation/behaviors/*.gherkin`、`sdlc/specs/features/paper-export/contracts.md`、`sdlc/specs/features/paper-export/_index.md`、`sdlc/specs/features/desktop-ui/_index.md`、`sdlc/specs/features/desktop-ui/contracts.md`、`sdlc/specs/features/desktop-ui/behaviors/generate-result-page.gherkin`、`sdlc/specs/features/desktop-ui/behaviors/output-directory-preference.gherkin`、`sdlc/specs/features/desktop-ui/ui/views/pc-result.md`
- code：`src/main/java/com/mathquestion/model/QuestionType.java:179,189,199`；`src/main/java/com/mathquestion/generator/QuestionGenerator.java:1394,1469,1547`；`src/main/java/com/mathquestion/generator/Exporter.java:17-25`；`src/main/java/com/mathquestion/ui/MainView.java:724-737`；`package-mac.sh`；`app.icns`
<!-- sources-manifest:end -->
