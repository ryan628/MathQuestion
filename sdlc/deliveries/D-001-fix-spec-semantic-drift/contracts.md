# D-001-fix-spec-semantic-drift：契约增量

> 本交付为纯规格文档追平，无新增运行时 API / 端点 / 字段；以下为与已合并代码对齐后的进程内契约差异摘要（详细契约以各 Feature 的 `contracts.md` 为准）。

## 契约变更总览

| Feature | 契约位置 | 变更 |
|---------|---------|------|
| question-generation | `sdlc/specs/features/question-generation/contracts.md` | `QuestionType` 常量数 130→133（新增 G7T2_7 / G8T1_6 / G8T2_6）；`generateSingle` 覆盖 133 分支并 covers SC-60~SC-62；各学期数量与求和式更新 |
| paper-export | `sdlc/specs/features/paper-export/contracts.md` | `Exporter.DEFAULT_EXPORT_DIR` 由固定 `C:\口算题` 改为按 `os.name` 解析（Windows → `C:\口算题`；其他 → `${user.home}/口算题`），covers BH-06, SC-22 |
| desktop-ui | `sdlc/specs/features/desktop-ui/contracts.md` | `outputDirectory` 默认值按 OS 解析；「打开失败提示」明确触发条件（`ProcessBuilder.start()` 或 `Desktop.open` 抛异常时） |

## 外部接口 / 错误码

无变化（单机桌面应用，无 HTTP/RPC 端点，无统一错误码体系）。

## 信源清单

<!-- sources-manifest:begin -->
### D-001 @ 2026-12-16

- specs：`sdlc/specs/features/question-generation/contracts.md#公共数据结构`、`sdlc/specs/features/paper-export/contracts.md#数据传递契约`、`sdlc/specs/features/desktop-ui/contracts.md#公共数据结构`
- code：`src/main/java/com/mathquestion/model/QuestionType.java:179`、`src/main/java/com/mathquestion/generator/Exporter.java:17-25`、`src/main/java/com/mathquestion/ui/MainView.java:724-737`
<!-- sources-manifest:end -->
