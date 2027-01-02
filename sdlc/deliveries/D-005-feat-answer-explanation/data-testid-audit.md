---
schema_version: 1
# 派生条件：sdlc/_index.md frontmatter testid_audit ≠ disabled
#           且本 Delivery 范围含 sdlc/specs/features/{feature}/ui/views/ 变更
#           （缺省视为 enabled；testid_audit: disabled 或非 UI Feature → 不派生本文件，
#            本文件缺失即不阻断老 Delivery / 低代码平台类豁免）
# 3 阶段状态机：define → design → implement；每阶段由 Gate 前派的 sub-agent 写证据 + 更新 state
phases:
  define:
    state: done          # todo | done（state ≠ done → 对应 Gate（G2）硬阻断）
    audited_at: "2026-12-26T22:00:43+08:00"     # ISO8601；sub-agent 完成审计的时间戳
    evidence:
      k_count: 0         # 「操作」表非 `-` 行数（实际标注数）
      j_count: 13        # 「操作」表标 `-` 行数（显式豁免数）
      empty_count: 0     # 留空行数（漏标信号）
      naming_violations: []   # 命名合规违规列表：{file, line, value, rule_violated}
      findings: []            # 漏点清单：{type, file, line, detail, fixable_by_ai}
      auto_fix_trace:         # AI 自动补漏轨迹：{round, fixed_files[], remaining_findings_count}
        - round: 1
          fixed_files: [specs/features/desktop-ui/ui/views/pc-preview-dialog.md]
          remaining_findings_count: 0
  design:
    state: done
    audited_at: "2026-12-30T09:41:09+08:00"
    evidence:
      naming_violations: []   # 命名合规深检：kebab-case / ASCII / 同作用域唯一性
      contract_entity_consistency:
        passed: true           # boolean；ui/views ↔ contracts 一致；entities 不存在，不适用
        violations: []         # 列具体页面 + 字段 + 不一致点
      findings: []
      auto_fix_trace: []
  implement:
    state: done
    audited_at: "2026-12-31T18:45:34+08:00"
    evidence:
      vue_landings: []         # Vue 元素 data-testid 落地清单：{file, line, testid, transparent_layer}
      transparent_layer_breakdown:
        native: 0              # 原生直写层
        self_attrs: 0          # 自研 $attrs 透传层
        wrapped: 0             # 第三方包裹/回退层
      playwright_consumption:
        testid_selectors: 0    # 按 testid 选择的断言数
        fallback_selectors: 30 # 按 role/text/business name 兜底的断言数；此处为 TestFX 定位调用处数：文字 26 + 样式类 4，口径见正文
      findings: []
      auto_fix_trace: []
---

# data-testid 全流程审计

<!-- Delivery 级审计产物：放在 deliveries/{slug}/data-testid-audit.md -->
<!-- 受众：Gate 机读校验（机读 frontmatter）+ G2/G3/G4 审查 Builder（人读漏点清单 + 收敛轨迹） -->
<!-- 派生时机：Define init 步骤（按上方 frontmatter 注释条件触发）；3 阶段 sub-agent 审计逐步翻 state→done -->

## Summary

本 Delivery 的 data-testid 全流程审计记录。3 阶段（define / design / implement）状态机：每阶段由 Gate 前派的 sub-agent 审计对应阶段产出，写证据 + 更新 `state`。

- `state: todo` → 对应 Gate（G2/G3/G4）**硬阻断**（未 done 不放行，报告含漏点）
- `state: done` → Gate 放行
- 漏点 → AI 自动补漏 loop（按 [implement SKILL.md AI 自动补漏指令] 4 边界）→ 复审 → 收敛即终止

**与既有三道软门关系**：既有软门（模板 schema + SKILL Read + Inline Digest 计数）保留不动，本审计在其上叠加机械验证层（strengthen 而非 supersedes）。

---

## 证据 schema 语义

### Define 阶段（G2 前 sub-agent 审计）

| 字段 | 语义 |
|------|------|
| `k_count` | `ui/views/*.md`「操作」表 data-testid 列非 `-` 行数（实际标注的可自动化覆盖元素数） |
| `j_count` | 「操作」表标 `-` 行数（显式豁免，由 Playwright 按 role/text/business name 兜底） |
| `empty_count` | 留空行数 = 漏标信号；**必须为 0** 才能 `state: done` |
| `naming_violations` | 命名合规初检违规列表（kebab-case / ASCII / 同作用域唯一性） |
| `findings` | 漏点清单（type / 位置 / 细节 / 是否可 AI 自动补） |
| `auto_fix_trace` | AI 自动补漏轨迹（每轮改动文件清单 + 剩余漏点数） |

**本次审计结果**（计数只含本次改动的两个页面；只数「操作」主表，不数「操作语义」表）：

| 页面 | 范围 | 非 `-` | 写 `-` | 留空 |
|------|------|--------|--------|------|
| `pc-count-input.md`（119~128 行） | 本次改动 | 0 | 10 | 0 |
| `pc-preview-dialog.md`（71~73 行） | 本次改动 | 0 | 3 | 0 |
| **本次合计** | — | **0** | **13** | **0** |
| `pc-home.md`（94~96 行） | 存量 | 0 | 3 | 0 |
| `pc-result.md`（79~83 行） | 存量 | 0 | 5 | 0 |
| `pc-type-selection.md`（62~64 行） | 存量 | 0 | 3 | 0 |
| **存量合计** | — | **0** | **11** | **0** |

- **豁免**：JavaFX 桌面软件没有网页 DOM，`-` 视为明确豁免。
- **命名**：没有实际标注值，无命名违规。
- **漏点**：无。上一轮发现预览弹窗缺「试卷题目 / 参考答案」页签切换一行，现已补上（72 行，写 `-`），复审通过。

### Design 阶段（G3 前 sub-agent 审计）

| 字段 | 语义 |
|------|------|
| `naming_violations` | 命名合规深检（在 Define 初检基础上跨页/跨 feature 唯一性 + 与 contracts/entities 字段名映射合理性） |
| `contract_entity_consistency` | `ui/views/` 标注的 data-testid 与 contracts.md endpoint / entities.md 字段映射一致性（如 testid 暗含的字段名 ≠ entities 字段 → 标违规） |
| `findings` | 漏点清单 + 一致性违规清单 |
| `auto_fix_trace` | 同 Define |

**本次审计结果**（只数两个页面的「操作」主表）：

| 页面 | 非 `-` | 写 `-` | 留空 |
|------|--------|--------|------|
| `pc-count-input.md`（119~128 行） | 0 | 10 | 0 |
| `pc-preview-dialog.md`（71~73 行） | 0 | 3 | 0 |
| **合计** | **0** | **13** | **0** |

- **命名**：没有实际标注值，无命名违规。
- **与 contracts.md 的一致性**：通过。「同时导出答案」「详解」「五年级起支持」的文字、`exportAnswer` 和 `exportExplanation` 的默认值与保留清除规则、可勾选条件、预览弹窗标题和页签文字都一致；`withExplanation` 两边都是「五到九年级，且 `exportAnswer` 与 `exportExplanation` 都为 true」。
- **与 entities 的一致性**：不适用，desktop-ui 没有 entities 文件。
- **测试定位方式**：`test/choose-answer-explanation/` 的用例按控件文字定位，所用文字都能在页面规格里找到（首页、题型选择页、结果页的控件在各自页面规格里）。测试代码尚未编写，这里只核对了用例文档。
- **漏点**：无。

### Implement 阶段（G4 前 sub-agent 审计）

| 字段 | 语义 |
|------|------|
| `vue_landings` | Vue 元素 data-testid 落地清单（按文件 + 行 + testid 值 + 所属透传层归档） |
| `transparent_layer_breakdown` | 三层透传分布：原生直写 / 自研 `$attrs` 透传 / 第三方包裹或回退 |
| `playwright_consumption` | playwright 选择器对 data-testid 的消费率（按 testid 选择 vs 按 role/text/business name 兜底） |
| `findings` | 漏点清单（Vue 元素漏 data-testid / 透传层断链 / playwright 选择器漂移） |
| `auto_fix_trace` | 同 Define |

**本次审计结果**（只数两个页面的「操作」主表；落地看 `MainView.java`）：

| 页面 | 非 `-` | 写 `-` | 留空 | 代码中有对应控件或按键处理 |
|------|--------|--------|------|------|
| `pc-count-input.md`（119~128 行） | 0 | 10 | 0 | 10 |
| `pc-preview-dialog.md`（71~73 行） | 0 | 3 | 0 | 3 |
| **合计** | **0** | **13** | **0** | **13** |

- **豁免**：没有 Vue、FXML 或内嵌网页控件，也没有 playwright 配置；13 行都写 `-`，所以没有标识需要落地，`vue_landings` 和三层透传计数为空或 0。
- **测试定位方式**：只数 `MainViewExplanationUiTest.java` 里的定位调用处，不数循环次数，公用方法内部的查找不重复计。按标识 0 处；按文字 26 处（按钮 19、勾选框 2、标签 4、窗口标题 1）；只按样式类 4 处（136、345、505、531 行）。另有 1 处按弹窗类型找提示框（467 行），不计入。
- **文字一致性**：测试所用文字与代码一致，没有选择器漂移。「确定」「返回」两个按钮，代码和测试的两字之间是 2 个空格，页面规格写 1 个空格；测试按代码的写法定位，不影响运行，不算标识漏点，页面规格未改。
- **测试没有直接操作的行**：「更改目录...」（系统选择框）和键盘 ENTER 没有界面测试操作；预览弹窗的页码、页签和关闭由测试直接调用控件或窗口完成，没有模拟鼠标点击。这属于测试覆盖情况，不算标识漏点。
- **漏点**：无。

---

## 漏点 finding schema

每条 finding 形如：

```yaml
- type: empty_row                          # empty_row | naming_violation | vue_missing_testid | transparent_break | playwright_drift
  file: specs/features/{name}/ui/views/pc-CourseMgmt.md  # 漏点位置文件
  line: 42                                 # 行号（若适用）
  detail: 「操作」表第 3 行 data-testid 列留空 # 人读描述
  fixable_by_ai: true                      # 是否在 AI 自动补漏 4 边界内
```

---

## 自动补漏轨迹

每轮 AI 自动补漏写一条 trace：

```yaml
- round: 1
  fixed_at: 2026-06-30T10:30:00Z
  fixed_files:
    - specs/features/{name}/ui/views/pc-CourseMgmt.md     # 填留空行
    - src/views/CourseMgmt.vue                            # 加 data-testid 属性
  remaining_findings_count: 2                              # 复审后剩余漏点数
```

收敛终止条件（按 [implement SKILL.md AI 自动补漏指令]）：

- 收敛即终止（`remaining_findings_count == 0` → state: done）
- 连续 N 轮（N 见 decisions.md ADR-03，默认 5）未收敛 → 升级 Builder 介入，Gate 仍阻断

---

<!-- 模板版本：v1 -->


## 信源清单

<!-- sources-manifest:begin -->
### D-005-feat-answer-explanation @ 2026-12-26

- specs：`sdlc/specs/features/desktop-ui/ui/views/pc-count-input.md#操作`
- specs：`sdlc/specs/features/desktop-ui/ui/views/pc-preview-dialog.md#操作`
<!-- sources-manifest:end -->
