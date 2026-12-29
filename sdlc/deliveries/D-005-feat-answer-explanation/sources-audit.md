---
schema_version: 1
# 派生条件：Gate 前信源校验编排首次执行时创建（任一 Gate 均可首发）。
# 5 Gate 状态机：每 Gate 由 Gate 前派的抽查 sub-agent 写证据 + main agent 复核卫后更新 state。
# state ≠ done 且本文件存在 → 对应 Gate 硬阻断。
# 文件不存在 → 不因此阻断（未启用信源抽查的裁剪交付 / 存量交付）。
phases:
  g1:
    state: todo          # todo | done（done 前提：抽查全 consistent 或不符项已由 Human 处置留痕）
    audited_at: null     # ISO8601；sub-agent 完成抽查的时间戳
    evidence: []         # 抽查证据条目，schema 见下方「evidence 条目 schema」
  g2:
    state: done
    audited_at: "2026-12-29T15:14:11+08:00"
    evidence:
      - artifact: "scope.md"
        assertion: "旧答案化到最简，涉及 14 种单项题型及包含它们的综合练习"
        source_ref: sdlc/backlog/feat-answer-explanation/stories.md:141
        excerpt: "共 14 种题型的答案没化到最简或小数末尾多 0（清单见 US-05）"
        verdict: "consistent"
        note: "US-05 的 AC-1 ~ AC-5 逐个点名的题型为 1＋5＋1＋1＋6＝14 种，与断言一致"
      - artifact: "scope.md"
        assertion: "主线 `specs/storylines/paper-generation-flow.md` 步骤 3、4、5 同步更新"
        source_ref: sdlc/backlog/feat-answer-explanation/stories.md:17
        excerpt: "本条目落在主线 `paper-generation-flow` 的步骤 3（设置参数）、步骤 4（生成题目）、步骤 5（排版导出）；步骤 6 的预览弹窗不改。"
        verdict: "consistent"
        note: "已核对主线文件的未提交差异：「步骤」段内只改了步骤 3、4、5"
      - artifact: "scope.md"
        assertion: "**数据约束**：不联网，不保存「详解」勾选到磁盘。"
        source_ref: sdlc/backlog/feat-answer-explanation/stories.md:36
        excerpt: "关闭软件后重新打开恢复为未勾选"
        verdict: "consistent"
        note: "摘录支撑「不保存勾选」；「不联网」的依据在 sdlc/specs/storylines/paper-generation-flow.md:23（无网络与账号），首轮时清单锚点没有覆盖该行；scope.md 信源清单已补 #Context 锚点，复查确认第 23 行在「Context（可选）」段内，已覆盖"
      - artifact: "coverage.md"
        assertion: "乘 10 或 100 得到整数时带 `.0`（`generator/QuestionGenerator.java:1068`）；除法分支不会得到整数，没有这个问题"
        source_ref: src/main/java/com/mathquestion/generator/QuestionGenerator.java:1068
        excerpt: 'return new Question(val + "×" + factor + "＝", String.valueOf(res));'
        verdict: "consistent"
        note: "首轮不符（除法不会出现 .0），已修正后复查。乘法结果是 double，整数时 String.valueOf 输出带 .0；除法（1070 ~ 1071 行）的被除数为 0.10 ~ 8.99，除以 10 或 100 后最大 0.899，穷举 1780 种组合没有整数结果"
      - artifact: "coverage.md"
        assertion: "5 种模式里有 2 种不约分（`generator/QuestionGenerator.java:1146`、`generator/QuestionGenerator.java:1162`）"
        source_ref: src/main/java/com/mathquestion/generator/QuestionGenerator.java:1162
        excerpt: 'return new Question(m1 + "/" + d + "＋" + m2 + "/" + d + "－" + m3 + "/" + d + "＝", num + "/" + d);'
        verdict: "consistent"
        note: "1140 行 random.nextInt(5) 共 5 种模式；1146 行同样直接写 rem/d；其余 3 种的答案已是最简"
      - artifact: "coverage.md"
        assertion: "14 种单项题型的答案写法（出题功能 SC-81 ~ SC-88）"
        source_ref: sdlc/specs/features/question-generation/behaviors/simplest-form-answers.gherkin:4
        excerpt: "# 需求追溯: US-05（SC-81 ~ SC-88）"
        verdict: "consistent"
        note: "该文件实有 SC-81 ~ SC-88 共 8 个场景，编号连续"
      - artifact: "scope.md"
        assertion: "**容量约束**：每页 200 题、50 页勾选「详解」能生成，且 WPS 能打开；微软 Word 不在本次验收范围，交付时写明没有验证。"
        source_ref: sdlc/backlog/feat-answer-explanation/stories.md:54
        excerpt: "AC-6: 按允许的最大题量（每页 200 题、50 页）勾选「详解」导出，能正常生成且 WPS 能打开；是否能用微软 Word 打开不在本次验收范围，交付时写明没有验证"
        verdict: "consistent"
        note: "题量、页数、WPS 和微软 Word 的说法逐项一致；信源清单第 140 行记有 2026-12-29 用户选择「只用 WPS 验收」。answer-explanation-export.gherkin 的 SC-34 也只要求 WPS 能打开，与此一致"
      - artifact: "scope.md"
        assertion: "题号写成 `1.`，算式以数字开头时题号后空一格"
        source_ref: sdlc/backlog/feat-answer-explanation/stories.md:118
        excerpt: "详解的字号、间距、分栏等版式细节，以及题号的具体样式（Define / Design 阶段定）"
        verdict: "consistent"
        note: "依据边界：stories.md 只把题号具体样式留给 Define / Design 定，没有写「空一格」，本条一致仅指不冲突且在授权范围内。空格的选择出自 2026-12-29 用户在终端的答复，scope.md 已标日期，抽查员没有看到原始对话；交付账本 gate-events.md:24 记有「选定算式以数字开头时题号后空一格」，属事后转记。answer-explanation-export.gherkin 的 SC-30 新增句与此一致"
  g3:
    state: todo
    audited_at: null
    evidence: []
  g4:
    state: todo
    audited_at: null
    evidence: []
  g5:
    state: todo
    audited_at: null
    evidence: []
# Human 覆盖放行留痕：覆盖只改变放行判定，violations/evidence 记录保留不清除。
override: null           # null | {gate, reason, by, at}
---

# 信源校验审计（sources audit）

<!-- Delivery 级审计产物：放在 deliveries/{slug}/sources-audit.md -->
<!-- 受众：Gate hook（机读 frontmatter state）+ Gate 审查 Builder（人读证据与不符项） -->
<!-- 抽查 sub-agent 边界：只读产物与信源；写入限本文件一处；不修改产物/信源/SKILL/hook -->

## Summary

本 Delivery 的「产物级信源清单」Gate 校验审计记录（规则 SSoT：`knowledge/spec/provenance-grounding.md` §8）。每 Gate 转 passed 前：

1. **应读集完整性**（机械）：`node hooks/lib/sources-manifest.js check --delivery-dir <本目录> --gate <gN>` 产 report——差集/降级项列入 Gate 决策问题（advisory）。
2. **引用忠实性**（sub-agent 抽查）：每切片产物抽 ≤ 3 条断言，比对"产物断言 ↔ 所引信源原文"，证据（file:line + 原文摘录）写入对应 `phases.{gate}.evidence`。
3. **复核卫**：main agent 抽验 evidence 摘录 ↔ 信源实际内容——摘录不符 → 该条 `verdict: voided`（作废，不计入通过依据）。
4. 全部 consistent（或不符项由 Human 修正/显式接受留痕）→ `state: done`；该 Gate 才放行。

## evidence 条目 schema

```yaml
- artifact: decisions.md                  # 被抽产物（deliveries/{slug}/ 相对路径）
  assertion: "订单支付前校验库存充足"                        # 被抽断言（原文摘句）
  source_ref: contracts.md:42                               # 所引信源 file:line
  excerpt: "POST /api/order/pay 前置：库存 ≥ 下单数量"       # 信源原文摘录（复核卫比对对象）
  verdict: consistent   # consistent | mismatch | unattributed | voided
                        # mismatch     = 断言与信源原文不符（列 Gate 决策问题）
                        # unattributed = 断言无法追溯到清单内任一条目且无 [AI推断-待确认] 类标注（与 mismatch 同级）
                        # voided       = 摘录本身与信源实际内容不符 → 证据作废
  note: null            # Human 处置留痕（修正说明 / 显式接受理由）
```

## 覆盖放行留痕（override）

Human 在存在未解决不符项时显式覆盖放行 → frontmatter `override: {gate, reason, by, at}`；对应 evidence 的 mismatch/unattributed 记录**保留不清除**（覆盖只改变放行判定，不改写校验事实）。

---

<!-- 模板版本：v1 -->
