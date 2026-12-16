---
# catalog schema（详见 Feature catalog-registration）
schema_version: 1
features: []
global_artifacts:
  brief:
    path: brief.md
    role: 产品定义
  architecture:
    path: architecture/_index.md
    role: 架构基线（business / system）
  nfr_baseline:
    path: nfr-baseline.md
    role: 全局 NFR
  ui:
    path: ui/_index.md
    role: UI 架构（JavaFX 桌面界面站点地图）
extensions: []     # 全局 extension 注册数组；数组顺序为冲突 tie-breaker
agent_decision: no  # 企业 agent 应用决策（setup 收集）：no = 不涉及
apaas_decision: no  # 企业 aPaaS 平台应用决策（define 收集）：no = 不涉及
dpaas_decision: no  # 企业 dPaaS（数据工作台）应用决策（define 收集）：no = 不涉及
---

# MathQuestion — 产品知识入口

## 产品概述

面向教师/家长的苏教版 1-9 年级口算出题与 Word 试卷导出桌面工具：基于 Java 17 + JavaFX 的桌面应用，按学期与题型一键生成随机口算题目，并导出规范排版的 `口算题.docx`（18 个学期、133 种题型）。

→ 产品简述：[brief.md](brief.md)
→ NFR 基线：[nfr-baseline.md](nfr-baseline.md)
→ 架构：[architecture/](architecture/_index.md)（业务架构 + 系统架构）
→ UI 架构：[ui/](ui/_index.md)（JavaFX 桌面界面站点地图）
→ 业务主线：[storylines/](storylines/_index.md)（跨 Feature 端到端业务主线）
→ 业务概念：[concepts/](concepts/_index.md)

## Feature 地图

<!-- Feature = 用户可感知的产品能力，不按交付状态分，按功能域组织 -->
<!-- 状态：active（功能存续中）/ deprecated（计划下线）-->

| Feature | 一句话描述 | 状态 |
|---------|-----------|------|
| [question-generation](features/question-generation/) | 按 1-9 年级 18 学期 133 种题型随机生成口算/代数速算题目（算式 + 答案） | active |
| [paper-export](features/paper-export/) | 将分页题目导出为规范排版的 Word 试卷 `口算题.docx`（原生 OpenXML） | active |
| [desktop-ui](features/desktop-ui/) | JavaFX 桌面出卷界面：学期选择 → 题型选择 → 题量页数 → 生成结果 → 预览弹窗 | active |

## 业务概念

→ 详见 [concepts/](concepts/_index.md)
