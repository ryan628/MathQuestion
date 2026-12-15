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
<!-- 暂无活跃条目（Brownfield adopt 阶段不创建 Backlog 条目，需求由 /sdlc:backlog 录入） -->

## 快速导航

- 条目目录：`backlog/{slug}/`（每个条目一个目录，含 `_index.md` + `stories.md`）
- 状态流转：collected → triaged → refined → ready → in_delivery → done / split / discarded
