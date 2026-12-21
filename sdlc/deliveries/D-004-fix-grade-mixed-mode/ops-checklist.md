---
delivery: "D-004-fix-grade-mixed-mode"
generated_at: "2026-12-17"
has_ops_actions: false
---

# 运维侧待办清单：D-004-fix-grade-mixed-mode

> 上线时逐项对照执行、勾选（`- [ ]` → `- [x]`）。本清单只「识别+清点+对照指引」，**不自动执行**。

（define 种骨架，待 implement 回填 / deliver 收口定 has_ops_actions：本项目为单机桌面应用修复，无服务器部署/配置类运维动作，待收口确认。）

> implement 阶段回填：8 个任务逐个按「机械特征 + 语义兜底」判定，均没有代码部署带不到、需人工执行的动作，未新增清单项。
> 唯一的环境事项：新增 `test` 范围依赖 TestFX 4.0.18，全新环境首次构建需联网拉取一次；这是开发环境事项，不属上线动作，不进清单。`has_ops_actions` 仍由 deliver 收口裁定。

> deliver 收口裁定：补漏扫描（对照改动文件和规格，没有 DDL、配置、权限、MQ、多语言、产线补数据类改动）后确认，**本 Delivery 无运维侧上线动作**，清单为空，`has_ops_actions: false`。

---

## 信源清单

<!-- sources-manifest:begin -->
### D-004-fix-grade-mixed-mode @ 2026-12-17

- 仅对话信源（模板骨架实例化，无产品断言）
<!-- sources-manifest:end -->
