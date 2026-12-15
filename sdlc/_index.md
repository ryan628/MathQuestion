---
bootstrap_status: completed
sdlc_version: "v2"                     # SDLC 框架版本
spec_maturity: "L2"                    # L1 | L2 | L3
testid_audit: enabled                  # enabled | disabled，缺省视为 enabled 向后兼容
fusion_tf_fallback_streak: 0           # fusion TF 人工兜底连续计数（项目级跨 delivery 唯一）
# protected_patterns:                  # 可选，武装源码守卫——声明后绕流程改这些文件会被机械拦截
#   - "src/**"
# exempt_patterns:                     # 文件级挖洞：test / 生成物 / lockfile / 文档
#   - "src/**/*.test.*"
updated: "2026-12-15"
resync:
  specs_baseline_commit: 72bcfa88faeca7e51d483c3e27d3a7db06925364
  specs_baseline_at: "2026-12-15T09:33:37Z"
  target_branch: main
---

# MathQuestion — 项目仪表盘

<!-- 项目级文档：由 /sdlc:setup 创建，/sdlc:progress 读取并更新 -->
<!-- 放在 sdlc/_index.md -->
<!-- 受众：所有协作者（快速了解项目整体状态）-->

## Backlog 活跃项

> 详见 `backlog/_index.md`

| slug | 标题 | 优先级 | 状态 |
|------|------|--------|------|
<!-- 暂无活跃条目（Brownfield adopt 阶段不创建 Backlog 条目） -->

## 快速导航

| 目标 | 路径 |
|------|------|
| 产品规格索引 | `specs/_index.md` |
| 产品定义 | `specs/brief.md` |
| 系统架构 | `specs/architecture/_index.md` |
| Delivery 索引 | `deliveries/_index.md` |
| Backlog | `backlog/_index.md` |

## Gate Reviews

### G0 Review — 2026-12-15 17:30

**Q1**: 确认基线可以作为后续开发的基准？
**A**: 确认基线可作为基准（G0 通过）。

**Q2**: 本仓 verify 启用哪些阶段（集成 stage 1 / 系统 stage 2）？
**A**: 集成 + 系统（默认全开，verify_stages 缺省不写 = 全开）。

**Decision**: passed — 2026-12-15 17:33
