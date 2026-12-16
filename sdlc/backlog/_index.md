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
| [fix-spec-semantic-drift/](fix-spec-semantic-drift/) | ready | P1 | 追平 resync 未覆盖的规格语义漂移（题型 130→133 / 默认导出目录按 OS / macOS 打开分支 / 打包脚本） |

## 快速导航

- 条目目录：`backlog/{slug}/`（每个条目一个目录，含 `_index.md` + `stories.md`）
- 状态流转：collected → triaged → refined → ready → in_delivery → done / split / discarded
