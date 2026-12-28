---
schema_version: 1
extensions: []
---

# Backlog 队列

<!-- Backlog 供给子系统总览：收集 → Triage → Refine → G1 DoD → G1，为交付流水线提供就绪条目 -->
<!-- session-start hook 依赖 Active 表格式：| 条目 | 状态 | 优先级 | 描述 |（四列，条目列为 [slug/](slug/) 链接）-->

## Active

| 条目 | 状态 | 优先级 | 描述 |
|------|------|--------|------|
| [feat-answer-docx/](feat-answer-docx/) | done | P2 | 新增答案.docx（含按年级命名） |
| [feat-grade-mixed-quiz/](feat-grade-mixed-quiz/) | done | P2 | 新增年级综合出题 |
| [feat-answer-explanation/](feat-answer-explanation/) | in_delivery | P1 | 答案文档增加详解选项（五到九年级：公式/定理 + 逐步依据），并修正 14 种题型的旧答案写法 |

## Archive

已归档 2 条（`_archive/`）：fix-spec-semantic-drift（done，2026-12-17）、fix-grade-mixed-mode（done，2026-12-21）。

## 快速导航

- 条目目录：`backlog/{slug}/`（每个条目一个目录，含 `_index.md` + `stories.md`）
- 状态流转：collected → triaged → refined → ready → in_delivery → done / split / discarded
