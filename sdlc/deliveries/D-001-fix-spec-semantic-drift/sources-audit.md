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
    state: done
    audited_at: "2026-12-16T19:11:53+08:00"
    evidence:
      - artifact: decisions.md
        assertion: 'desktop-ui 新增 `SC-49 打开文件过程抛出异常时提示打开失败`（desktop-ui 场景 48→49），并在 storyline 步骤 7 补挂 behavior 引用、scope.md 注明计数变化'
        source_ref: sdlc/specs/features/desktop-ui/behaviors/generate-result-page.gherkin:50
        excerpt: 'Scenario: SC-49 打开文件过程抛出异常时提示打开失败'
        verdict: consistent
        note: 'desktop-ui/behaviors/_index.md:17 显示「**总计**: 7 Rules, 49 Scenarios」，与 48→49 一致；同 gherkin 文件 44 行存在 SC-48'
      - artifact: decisions.md
        assertion: '新增场景延续 Feature 最大序号并使用 `SC-NN` 前缀（question-generation SC-60~SC-62、paper-export SC-22、desktop-ui SC-48 / SC-49）'
        source_ref: sdlc/specs/features/question-generation/behaviors/junior-high-random-variants.gherkin:40
        excerpt: 'Scenario: SC-60 七年级下学期综合练习随机抽取本学期子题型'
        verdict: consistent
        note: '同文件 45/50 行存在 SC-61/SC-62；paper-export/behaviors/export-paper-docx.gherkin:45 存在 SC-22；desktop-ui/behaviors/generate-result-page.gherkin:44/50 存在 SC-48/SC-49'
      - artifact: tasks.md
        assertion: '各学期分布在 `contracts.md` / `concepts/question-type.md` 合计 133、三 Feature behaviors 计数与索引自洽（62 / 22 / 49）'
        source_ref: sdlc/specs/concepts/question-type.md:15
        excerpt: '各学期题型数量：一年级上册 17、一年级下册 15、二年级上册 12、二年级下册 7、三年级上册 7、三年级下册 6、四年级上册 6、四年级下册 6、五年级上册 7、五年级下册 6、六年级上册 6、六年级下册 5、七年级上册 6、七年级下册 7、八年级上册 6、八年级下册 6、九年级上册 4、九年级下册 4（合计 133）。'
        verdict: consistent
        note: '三份 behaviors/_index.md 总计分别为 8 Rules, 62 Scenarios（question-generation:18）、3 Rules, 22 Scenarios（paper-export:13）、7 Rules, 49 Scenarios（desktop-ui:17）'
      - artifact: tasks.md
        assertion: '运行 `mvn test` 确认既有 8 个 JUnit 5 用例全绿，证明本次纯规格文档交付未影响代码回归基线'
        source_ref: src/test/java/com/mathquestion/generator/QuestionGeneratorTest.java:20
        excerpt: |-
          @Test
          public void testAllQuestionTypesGenerateValidQuestions() {
        verdict: consistent
        note: 'QuestionGeneratorTest 含 6 个 @Test（20/41/56/73/95/115 行），AllFeaturesVerificationTest 含 2 个 @Test（22/49 行），合计 8 个 JUnit 5 用例'
  g4:
    state: done
    audited_at: "2026-12-17T11:00:33+08:00"
    evidence:
      - artifact: validation-report-df-20261217-1013.md
        assertion: 'T1 断言③：逐学期题型计数与 sdlc/specs/concepts/question-type.md 分布行逐项一致，枚举合计 133'
        source_ref: sdlc/specs/concepts/question-type.md:15
        excerpt: '各学期题型数量：一年级上册 17、一年级下册 15、二年级上册 12、二年级下册 7、三年级上册 7、三年级下册 6、四年级上册 6、四年级下册 6、五年级上册 7、五年级下册 6、六年级上册 6、六年级下册 5、七年级上册 6、七年级下册 7、八年级上册 6、八年级下册 6、九年级上册 4、九年级下册 4（合计 133）。'
        verdict: consistent
        note: 'QuestionType.java 枚举 Grade.GRADE* 常量按学期实计 17/15/12/7/7/6/6/6/7/6/6/5/6/7/6/6/4/4，合计 133，与分布行逐项一致；三个新增综合练习题型在 179/189/199 行'
      - artifact: validation-report-df-20261217-1013.md
        assertion: 'T1 断言⑤ 5-os-default：OS 默认导出目录新表述（Windows `C:\口算题`，其他 `${user.home}/口算题`）已落入规格承载文档且 T1 全 PASS'
        source_ref: sdlc/specs/concepts/paper.md:16
        excerpt: '目标目录（默认按 OS 解析：Windows `C:\口算题`，其他 `${user.home}/口算题`；用户可更改并经 Preferences 记忆）'
        verdict: consistent
        note: '实现侧 Exporter.java:17-25 resolveDefaultExportDir 与规格表述一致（Windows 分支返回 C:\口算题，其余 user.home/口算题）'
      - artifact: validation-report-df-20261217-1013.md
        assertion: 'T2 回归基线 mvn test 8/8 PASS（Tests run: 8, Failures: 0, Errors: 0, Skipped: 0）'
        source_ref: target/surefire-reports/com.mathquestion.generator.QuestionGeneratorTest.txt:4
        excerpt: 'Tests run: 6, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.479 s -- in com.mathquestion.generator.QuestionGeneratorTest'
        verdict: consistent
        note: 'AllFeaturesVerificationTest.txt:4 为 Tests run: 2, Failures: 0, Errors: 0, Skipped: 0（6+2=8），两份报告写于 2026-12-17 10:13；@Test 计数 QuestionGeneratorTest 6 个（20/41/56/73/95/115 行）+ AllFeaturesVerificationTest 2 个（22/49 行）吻合'
  g5:
    state: done
    audited_at: "2026-12-17T11:55:30+08:00"
    evidence:
      - artifact: release-plan.md
        assertion: '题型总数 130→133：规格补入 3 个综合练习题型（G7T2_7 / G8T1_6 / G8T2_6），question-generation 新增 SC-60~SC-62'
        source_ref: src/main/java/com/mathquestion/model/QuestionType.java:179
        excerpt: 'G7T2_7(Grade.GRADE7_TERM2, "七年级下学期综合练习"),'
        verdict: consistent
        note: '同文件 189 行 G8T1_6(Grade.GRADE8_TERM1, "八年级上学期综合练习")、199 行 G8T2_6(Grade.GRADE8_TERM2, "八年级下学期综合练习")；SC-60/SC-61/SC-62 在 sdlc/specs/features/question-generation/behaviors/junior-high-random-variants.gherkin:40/45/50；sdlc/specs/concepts/question-type.md:15 合计 133'
      - artifact: release-plan.md
        assertion: '默认导出目录按操作系统解析：Windows → `C:\口算题`，其他系统 → `${user.home}/口算题`'
        source_ref: sdlc/specs/concepts/paper.md:16
        excerpt: '目标目录（默认按 OS 解析：Windows `C:\口算题`，其他 `${user.home}/口算题`；用户可更改并经 Preferences 记忆）'
        verdict: consistent
        note: '实现侧 Exporter.java:17-25 resolveDefaultExportDir 与之一致（Windows 分支返回 C:\口算题，其余 user.home/口算题）'
      - artifact: release-plan.md
        assertion: 'desktop-ui 补 SC-48（macOS 用 open 命令调用系统默认程序打开文档）与 SC-49（打开异常提示打开失败）'
        source_ref: sdlc/specs/features/desktop-ui/behaviors/generate-result-page.gherkin:50
        excerpt: |-
              Scenario: SC-48 macOS 下点击在 Word 中打开试卷
                Given 当前系统为 macOS
                When 用户点击在 Word 中打开试卷按钮
                Then 通过 open 命令调用系统默认程序打开口算题文档

              @exception
              Scenario: SC-49 打开文件过程抛出异常时提示打开失败
                Given 用户位于结果页
                When 用户点击在 Word 中打开试卷按钮且打开过程抛出异常
                Then 弹窗提示打开失败原因并给出手动访问路径
        verdict: consistent
        note: '摘录为 44-53 行，source_ref 锚定 SC-49 起始行 50；SC-48 表述为「通过 open 命令」，实现侧 MainView.java:724-737 为 ProcessBuilder("open", ...)，语义一致'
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
