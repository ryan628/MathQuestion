---
delivery: "D-001-fix-spec-semantic-drift"
created_at: "2026-12-16"
phases_appended: [define, design, implement, verify, deliver]
dimensions:
  verify_safety_net: N/A
  spec_gap_test_value: 已填
  flow_blockage: N/A
  experience: 已填
---

# 正向防护网复盘：D-001-fix-spec-semantic-drift

> 每个 Delivery 正向流程**贯穿累积**：Delivery 创建时种入本骨架，define/design/implement/verify/deliver 各阶段 skill 追加对应维度观察（增量、标来源阶段如 `[verify]`），G5 校验 4 维齐全（无"待累积"残留，否则阻断放行）。
>
> **填写约定**：
> - **说人话（贯穿全文）**：所有填写内容用大白话写清，让没参与本 Delivery 的人也读得懂——少堆术语缩写、不用黑话；非写不可的术语/代号首次出现配一句白话解释。现象/现状/期望/根因/经验都按这个标准，写完自检一遍"外人能不能看懂"。
> - 某维度本 Delivery 确无内容 → frontmatter 对应值改 `N/A` + 段内写一句显式声明（非静默留空）；有内容 → 改 `已填`。
> - **每条问题/缺口/阻塞按四项写清**（不许只写一句结论）：`现象`（带证据：文件/行号/commit）· `现状`（完全缺失还是部分缺失、目前什么样）· `期望`（应变成什么样；非缺陷写 —）· `根因`（为什么会这样），并标一个**状态**：`已修复` / `确认是真问题` / `疑似-还没实测` / `查过了-不是问题`。
> - **插件优化建议（条件填）**：仅当**防护网失职**（该拦没拦 / 误拦 / 插件设计有缺陷）才补一条；**插件成功兜住的**（如 dc 在 G2 拦下、guard 正常生效）不写。
> - 正面评价 / 价值记录 / 经验沉淀按原样写，**不套**上面格式。

## 维度① 执行 verify 遇到的问题（正向防护网）

<!-- 来源阶段：verify（流程阻塞同步看维度③）。frontmatter 键：verify_safety_net -->
<!-- 记 verify 暴露的问题 + 正向防护网是否拦住：起作用 / 该拦未拦 / 误拦。内容独立完整，不依赖 validation-report 引用即可读懂。-->
<!-- 无暴露问题则显式写"本 Delivery verify 无暴露问题"。-->

[verify] 本 Delivery verify 无暴露问题。重跑 T1 静态一致性核验 6/6 断言 PASS、T2 `mvn test` 8/8 PASS；无失败项、无 Flaky、loop_count=0。按流程完成 fusion 下发问询（答否，已回写 `fusion_inquiry`）与本地 UI 决策问询（答跳过，留痕于 validation-report），防护网未出现误拦或该拦未拦。

## 维度② specs 缺失的内容 + test-cases 是否提高 implement 质量

<!-- 来源阶段：define/design（早期 spec 缺口回填）→ implement（test 价值现场）。frontmatter 键：spec_gap_test_value -->

**spec 缺口**（每项可追溯到具体 Feature）：

**[已修复] 规格基线滞后于已合并代码（题型 130→133、默认导出目录按 OS、macOS 打开分支、打包说明） → Feature question-generation / paper-export / desktop-ui**
- 现象：[define] 展开 behaviors 时确认 `sdlc/specs` 仍写 130 题型、固定 `C:\口算题`、仅 Desktop API 打开行为，与已合并代码（133 题型、Exporter 按 OS 解析默认目录、MainView macOS `open` 分支、`package-mac.sh`）不符
- 现状：adopt 基线快照后代码继续演进，`/sdlc:resync` 自动语义层只落模板注记，未更新真实语义
- 期望：specs 各层追平代码现状并计数自洽（本 Delivery 已修订）
- 根因：adopt 冻结基线后代码漂移，resync 语义层未覆盖真实行为变化

[design] 复核：behaviors/contracts 与索引计数（62 / 22 / 49）与 G2 审查结论一致；design 阶段未发现新的 spec 缺口。流程无阻塞（Dimension③ 暂仍待累积）。

[implement] 本交付 test_surface: none，无 test-cases 四件套；T1 静态一致性核验 6 条机械断言全部 PASS（src 未改 / specs 27 文件 / 逐学期计数 133 / grep 旧值 / 索引计数 62/22/49 / 关键字），T2 `mvn test` 8/8 PASS。T1 首次运行因核验脚本自身的键映射笔误误报（非规格缺陷），修正脚本后通过，未发现规格/实现缺陷。code-review 报告已落盘（无 CRITICAL/HIGH/MEDIUM issue）。

**test-cases 质量贡献**（正面评价，不套格式）：
- 待累积

## 维度③ 正向流程是否阻塞

<!-- 来源阶段：全程。frontmatter 键：flow_blockage -->
<!-- 记哪里被阻塞 / 卡在哪个 Gate / 哪个阶段返工 + 原因；可标是否值得立 follow-up backlog。-->
<!-- 无阻塞则显式写"本 Delivery 正向流程无阻塞"。-->

[verify] 本 Delivery 正向流程无阻塞。verify 阶段仅有两项流程必问（fusion 下发确认、本地 UI 是否执行），均当场得到 Human 回答并留痕；无返工回环、无 Gate 卡顿。

## 维度④ 经验沉淀（对话中需遗留在项目中的）

<!-- 来源阶段：deliver 收口。frontmatter 键：experience -->
<!-- 本 Delivery 对话中产生的可复用经验 / 教训，直接落此处（不分流 sdlc/lessons/）。确无新经验须显式声明。-->

[deliver] 本 Delivery 沉淀的 2 条可复用经验：
- **规格追平类交付的机械核验要“逐文件断言 + 脚本归档”**：只检查关键词在整棵规格树里“存在”、或只 grep 旧字面量，会放过单文档局部语义回退（G4 冷审 F-001 构造的反例：把 `concepts/paper.md` 默认目录改回固定路径仍能通过旧 T1）。教训：把承载同一规则的文档列成白名单，逐文件断言新表述并做“白名单闭合”（全树出现旧线索的文件都必须在白名单内），脚本归档进交付目录可复跑。
- **旧值清理要覆盖中文数字与代码行号片段**：grep「130」会命中行号 `1300-1520` 这类非语义片段，中文计数「一百三十」也可能与「一百三十三」混在一起；断言要精确排除这两类噪声，避免误报与漏报。
- （流程经验）G4/G5 类门禁审核前先确认 gate-review 正文不链接 `_index.md`（否则 `_index.md` 被冻结为 evidence，随后写 Q&A/状态会自破哈希被拦）；子 agent 派发尽量明确范围并要求尽快收束，避免长耗时搜索。
