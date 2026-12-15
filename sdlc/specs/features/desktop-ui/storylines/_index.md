# 桌面出卷界面（desktop-ui） — Storyline 索引（per-Feature）

> 本 Feature 内端到端业务主线。ref 限本 Feature behaviors（跨 Feature 主线见全局 `specs/storylines/`）。

## Storyline 索引

| 文件 | 视角 | actors | step 数 | 状态 |
|------|------|--------|---------|------|
| [desktop-paper-flow.md](desktop-paper-flow.md) | 用户从启动应用到生成并打开口算题试卷的桌面操作主线 | user, system | 7 | approved |

## 拆分原则速查

- **唯一判据**：是不是不同的端到端业务主线 → 不同主线 = 多文件
- **命名**：按业务语义 slug（跟全局 `specs/storylines/` 完全同款风格）
- **简单 Feature**：单条主线时也按业务 slug 命名（如 `enroll-flow.md`），不用 `default.md`

## 信源清单

<!-- sources-manifest:begin -->
### adopt @ 2026-12-15

- code: `src/main/java/com/mathquestion/ui/MainView.java`, `App.java`
- specs: `specs/features/desktop-ui/behaviors/*.gherkin`
<!-- sources-manifest:end -->
