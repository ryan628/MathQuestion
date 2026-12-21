# Gate 事件账本

> 每次 gate 结论产生或刷新恰好留一行（正向行由机械层自动追加，回退向行沿承"先记账再动手"纪律）。
> 本账本随首次 gate 事件创建（近乎必然产出）；仅新代际交付适用（frontmatter `ledger_generation: 2` 为归类单一权威——账本文件存在性不参与归类，同一交付不双写两代账本）。
> 首次事件创建本文件时，同步注册进交付 `_index.md` 的 artifacts 段（正向首建由机械层注册；回退向首建由落笔方同批注册）。

<!-- 列值域（写入即受机械校验）：
  时间戳（timestamp）      : ISO8601 秒级 UTC（YYYY-MM-DDTHH:mm:ssZ）——全部行统一秒级（含回退向，同日多事件可排绝对序）；正向行由机械层当场盖，回退向行由落笔方填
  gate                     : G2 / G3 / G4 / G5（大写精确匹配；G1 级与交付级回退归 Supply 侧留痕，不写本账本）
  from→to（transition）    : gate status 转移形态（如 pending→passed）；reaffirm 行为 passed→passed
  事件（event）            : 六值闭集——pass（首过）/ repass（回退后重过，关联列引用被回退行）/ reaffirm（delta 重审重确认，关联列引用触发重审的上游回退行）/ reject（Gate 审查打回）/ rollback（已 passed 被作废重过）/ correction（纠正既有行的追加记录，不计回退统计）
  发生阶段（occurred_phase）: Define / Design / Implement / Verify / Deliver 或 "GX 审查"（reject 特例）；正向行由机械层从交付账面 phases 派生、派生不出填 —
  触发方（trigger）        : 回退向行必填——human-reject / human-directive / ai-self / defect-reentry；正向行 —
  原因类别（reason_category）: 回退向行必填——spec-gap / requirement-change / design-infeasible / impl-reveals-design-flaw / verify-fail / post-deploy-defect / other（other 时原因摘要受机械判据：去空白长度 ≥6 且非填充词且禁复述类别名）；正向行 —
  原因摘要（reason_summary）: 回退向行一句话原因；机械层写入的正向行恒 —；唯一受控例外 = 补记通道产生的正向行恒为固定 token backfill（漏行补记——event 与关联列由漏记态机械重推，补记者只能补机械层本会写出的那一行）
  作废重做产物             : 可空（—）；禁含半角竖线与换行（写入前转义为全角｜）
  关联行（ref_lines）      : repass 行必填 = 被闭环的本 gate 未闭环回退向行行序号（多行逗号分隔）；reaffirm 行必填 = 触发本次重审的上游回退向行行序号（跨 gate 合法）；correction 行 = 被纠正行序号；其余 —
  行序号基准：数据行物理序号——表头与分隔行之后第 1 个数据行 = 第 1 行，依次递增；append-only 保证序号终身稳定
  纯 append-only：任何既有行的任何单元格不可后改（无旧账本 repass_date 回填例外）；纠错唯一路径 = 追加 correction 行；闭环由行间引用承载 -->

| 时间戳 | gate | from→to | 事件 | 发生阶段 | 触发方 | 原因类别 | 原因摘要 | 作废重做产物 | 关联行 |
|--------|------|---------|------|----------|--------|----------|----------|--------------|--------|
| 2026-12-18T08:03:59Z | G2 | pending→passed | pass | Design | — | — | — | — | — |
| 2026-12-18T08:43:30Z | G2 | passed→pending | rollback | Design | human-directive | spec-gap | 预览弹窗标题在综合模式仍显示单题型名，Human 确认纳入本次修复，需补行为规格与页面规格 | grade-mixed-mode 行为文件；预览弹窗页面规格；scope；G2 签收 | — |
| 2026-12-18T09:13:15Z | G2 | pending→passed | repass | Design | — | — | — | — | 2 |
| 2026-12-18T14:41:00Z | G3 | pending→passed | pass | Implement | — | — | — | — | — |
| 2026-12-21T04:12:09Z | G4 | pending→passed | pass | Deliver | — | — | — | — | — |
| 2026-12-21T04:24:44Z | G4 | passed→pending | rollback | Verify | ai-self | verify-fail | 验收报告里 4 条用例写成「001 / 005」式简写，G5 前检查脚本识别不出，需补完整编号并重签 G4 | 验收报告；G4 检查指纹；G4 签收 | — |
| 2026-12-21T09:07:04Z | G4 | pending→passed | repass | Deliver | — | — | — | — | 6 |
| 2026-12-21T10:57:12Z | G5 | pending→passed | pass | Deliver | — | — | — | — | — |
