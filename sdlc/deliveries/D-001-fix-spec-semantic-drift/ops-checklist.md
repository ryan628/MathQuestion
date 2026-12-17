---
delivery: "D-001-fix-spec-semantic-drift"
generated_at: "2026-12-16"
has_ops_actions: false
---

# 运维侧待办清单：D-001-fix-spec-semantic-drift

> 上线时逐项对照执行、勾选（`- [ ]` → `- [x]`）。本清单只「识别+清点+对照指引」，**不自动执行**——具体执行走对应工具/skill。

---

## 运维侧动作识别

本 Delivery 无运维侧上线动作（纯规格文档交付：无配置/权限/路由/调度/topic/langkey 等代码外动作；无 `<!-- pending-review -->` 项）。diff 信号对账命中的 `sdlc/specs/features/question-generation/algorithms.md` 为 catalog hybrid 误判信号，已在下方登记「误报否决」（非真实 DDL 项，不产生上线动作）。

## 持久化结构变更（DDL）逐信号对账

- [x] 误报否决：`sdlc/specs/features/question-generation/algorithms.md` 为纯算法规格文档（题型分发生成/上标转换），无建表/改表/DDL 语句；被 catalog hybrid 推断为 entity_spec 信号属误报，无需执行
  <!-- ddl-item: {"channel":"entities-spec-change","status":"误报否决","evidence":"sdlc/specs/features/question-generation/algorithms.md"} -->


## 信源清单

<!-- sources-manifest:begin -->
### D-001 @ 2026-12-16

- 仅对话信源（define 骨架初种，未读额外 specs/源码）
<!-- sources-manifest:end -->
