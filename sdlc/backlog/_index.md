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
| [test-legacy-scenario-mapping/](test-legacy-scenario-mapping/) | collected | P2 | 122 条早期场景与测试逐条对应，并消除两个功能之间的重复编号 |
| [spec-explanation-error-contract/](spec-explanation-error-contract/) | collected | P3 | 接口说明补上详解拼不出来时的处理：记日志、题目照常返回、详解为空 |

## Archive

已归档 3 条（`_archive/`）：fix-spec-semantic-drift（done，2026-12-17）、fix-grade-mixed-mode（done，2026-12-21）、feat-answer-explanation（done，2027-01-02）。

## 快速导航

- 条目目录：`backlog/{slug}/`（每个条目一个目录，含 `_index.md` + `stories.md`）
- 状态流转：collected → triaged → refined → ready → in_delivery → done / split / discarded
