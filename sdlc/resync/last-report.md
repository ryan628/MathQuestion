# resync 报告

- **模式（mode）**：apply
- **区间**：baseline `72bcfa88faeca7e51d483c3e27d3a7db06925364` → target `c3b99950d1686a5cc4370e4f5c1f4a43189efd5f`
- **生成时间**：2026-12-15T10:11:25.185Z
- **JSON 报告（SSoT）**：`sdlc/resync/last-report.json`
- **可信度note**：⚠ entry-only 对照：entry 命中 4 个方法级未承接；call-chain 已 target-fresh——本轮不重抽（后段新鲜度复核仍已执行）

## trigger 漏斗
total 13 → affected 3 → refreshed 3 → landed 3

## per-feature 明细
| feature | affected | refreshed | landed | pending |
|---------|----------|-----------|--------|---------|
| paper-export | 1 | 1 | 1 | 0 |
| question-generation | 2 | 2 | 2 | 0 |

## orphan（0）与 _unassigned（0）
（无）

## 门禁退出（三栏分列）
运行模式：apply
### usage-error（调用缺参类，0——不计入本轮新增）
### 存量债（本轮不可得：生产装配路径尚无基线失败集合来源（上一轮报告已持久化但无读回逻辑，且当前时序是算完新结论直接覆写、无先读后写的留白）——该栏结构性为空，不得读作「没有存量债」，0——不计入本轮新增）
### 本轮新增（0）

## staged-path 对账
staged 3 / landed 3 / mismatch 0

## 代码文件改动
- `src/main/java/com/mathquestion/generator/Exporter.java`（backend）
- `src/main/java/com/mathquestion/generator/QuestionGenerator.java`（backend）
- `src/main/java/com/mathquestion/model/QuestionType.java`（backend）
- `src/main/java/com/mathquestion/ui/MainView.java`（backend）

## 涉及需求
（无引用）
- 无需求引用的提交：4 个（8a73fc37, 94e38c3a, 990fd97a, c3b99950）

## specs 更新与新增
- 更新 `sdlc/specs/features/paper-export/contracts.md`
- 更新 `sdlc/specs/features/question-generation/contracts.md`

## ontology 更新与新增
（无）

## 归属反查未解析的后端路径
（无）

## 归属反查未解析的 Mapper XML
（无）

