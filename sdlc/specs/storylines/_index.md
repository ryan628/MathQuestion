# Storylines — 全局端到端业务主线索引

> 条件目录：产品有端到端业务主线（产品 narrate 视为关键流程，或架构识别为跨能力组合视图）时创建。

## Storyline 索引

| 文件 | 主线名 | actors | 涉及 features | step 数 | 状态 |
|------|--------|--------|--------------|---------|------|
| [paper-generation-flow.md](paper-generation-flow.md) | 中小学口算试卷出卷与导出主线 | user, system | question-generation, paper-export, desktop-ui | 7 | approved |

## 信源清单

<!-- sources-manifest:begin -->
### adopt @ 2026-12-15

- specs: `specs/features/question-generation/behaviors/*.gherkin`, `specs/features/paper-export/behaviors/*.gherkin`, `specs/features/desktop-ui/behaviors/*.gherkin`, `specs/features/desktop-ui/storylines/desktop-paper-flow.md`
- graph: `.sdlc/graph/graph.json`
<!-- sources-manifest:end -->
