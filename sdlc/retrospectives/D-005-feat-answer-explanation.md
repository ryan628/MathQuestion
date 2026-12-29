---
delivery: "D-005-feat-answer-explanation"
created_at: "2026-12-26"
phases_appended: [define, design]
# 4 维度状态：待累积 | 已填 | N/A
dimensions:
  verify_safety_net: 待累积
  spec_gap_test_value: 已填
  flow_blockage: 已填
  experience: 待累积
---

# 正向防护网复盘：D-005-feat-answer-explanation

> 每个阶段收口时追加对应内容，发布前四个维度都要填完。

## 维度① 执行 verify 遇到的问题（正向防护网）

待累积。

## 维度② specs 缺失的内容 + test-cases 是否提高 implement 质量

**spec 缺口**：

**[确认是真问题] 参数输入页规格漏写「同时导出答案」勾选框 → Feature desktop-ui**
- 现象：[define] 软件里早就有这个勾选框（`src/main/java/com/mathquestion/ui/MainView.java:405`），`pc-count-input.md` 却没有记录
- 现状：完全缺失
- 期望：本交付在 Define 阶段连同「详解」一起补上
- 根因：之前上线「同时导出答案」时没有同步页面规格

**[确认是真问题] 规格写了「约成最简」，程序没做到，也没有检查拦住 → Feature question-generation**
- 现象：[define] `algorithms.md` 写明分数除法约成最简，程序仍会输出 `1/1`；同类问题共涉及 14 种题型
- 现状：规格只写在公式说明里，没有对应的行为场景，也没有测试
- 期望：补成可验收的场景，并对全部 133 种题型扫描
- 根因：规格由代码反推得来，没有逐题型核对答案写法

**[确认是真问题] 题号紧贴数字会被看成小数 → Feature paper-export**
- 现象：[design] 规格只写题号为 `1.`，样张里第 79 题 `3.82－2.07` 印成 `79.3.82－2.07`
- 现状：写测试用例时才被提出，需求和行为规格都没有考虑
- 期望：题目以数字开头时，题号后空一格（用户已选）
- 根因：定题号样式时只看了文字描述，没有对着小数题看实际效果

**test-cases 质量贡献**：[design] 写用例时找出规格 4 处没写死的地方（化简写几步、倒数写法、负系数括号、根式平方的依据），都在写代码前定了下来；implement 阶段再补。

## 维度③ 正向流程是否阻塞

**[确认是真问题] 验收条件在本机做不到，到技术设计才发现**
- 现象：[design] 需求写明「Word 能打开」，但本机只有 WPS；用户改为只用 WPS 验收，需求和规格都要重新审核
- 期望：需求阶段就确认验收要用的软件本机有没有
- 根因：`Word.Application` 这个接口实际指向 WPS，容易误以为装了微软 Word

## 维度④ 经验沉淀（对话中需遗留在项目中的）

待累积。
