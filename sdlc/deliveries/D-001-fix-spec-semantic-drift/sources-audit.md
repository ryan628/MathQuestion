---
schema_version: 1
phases:
  g1:
    state: todo
    audited_at: null
    evidence: []
  g2:
    state: done
    audited_at: "2026-12-16T13:47:18+08:00"
    evidence:
      - artifact: scope.md
        assertion: 'US-01 题型计数与目录 130→133（含 G7T2_7 / G8T1_6 / G8T2_6 三个综合练习题型）'
        source_ref: src/main/java/com/mathquestion/model/QuestionType.java:179
        excerpt: 'G7T2_7(Grade.GRADE7_TERM2, "七年级下学期综合练习"),'
        verdict: consistent
        note: '同文件 189 行 G8T1_6(Grade.GRADE8_TERM1, "八年级上学期综合练习")、199 行 G8T2_6(Grade.GRADE8_TERM2, "八年级下学期综合练习") 均在位；枚举常量全量计数 133'
      - artifact: scope.md
        assertion: 'US-02 默认导出目录按 OS 解析（Windows → `C:\口算题`；其他 → `${user.home}/口算题`）'
        source_ref: src/main/java/com/mathquestion/generator/Exporter.java:17-25
        excerpt: |-
          String os = System.getProperty("os.name", "").toLowerCase();
          if (os.contains("win")) {
              return "C:\\口算题";
          }
          return new File(System.getProperty("user.home"), "口算题").getAbsolutePath();
        verdict: consistent
        note: null
      - artifact: scope.md
        assertion: 'US-03 macOS 打开文件行为（`os.name` 含 mac → `ProcessBuilder("open", path)`）'
        source_ref: src/main/java/com/mathquestion/ui/MainView.java:724-737
        excerpt: |-
          String os = System.getProperty("os.name", "").toLowerCase();
          if (os.contains("mac")) {
              new ProcessBuilder("open", file.getAbsolutePath()).start();
        verdict: consistent
        note: '同文件 729-730 行仅在非 mac 且 Desktop.isDesktopSupported() 时走 Desktop API；package-mac.sh 与仓库根 app.icns 均存在'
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
override: null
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
  note: null
```

---

<!-- 模板版本：v1 -->
