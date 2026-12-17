# D-001-fix-spec-semantic-drift：任务计划

## 任务 DAG

```
T1 静态一致性核验（specs 旧值与计数）
T2 回归基线执行（mvn test）
```

两条任务无依赖，可并行执行；均为文档型交付的验收执行任务（规格修订已在 Define 完成并 G2 锁定）。

---

## 任务列表

### T1: 静态一致性核验（specs 旧值与计数）

- **层级**：INFRA
- **变更点**：核验 `sdlc/specs/**` 无旧计数残留（`130` 题型语境、非「一百三十三」的「一百三十」）、逐学期分布与 `QuestionType` 枚举逐学期实际计数逐项相等且合计 133、三 Feature behaviors 计数与索引自洽（62 / 22 / 49）；确认默认导出目录按 OS 解析、macOS 打开分支与异常提示、macOS 打包说明已在 specs 同步；确认 `src/**` 与 `src/test/**` 相对基准 7b0fe6b 无改动、specs 变更文件数 27 与变更清单一致
- **落点依据**：
    - 规格来源：`sdlc/backlog/fix-spec-semantic-drift/stories.md#US-01` ~ `#US-03`；`sdlc/specs/features/question-generation/_index.md#不变量`（INV-002 / INV-004）；`sdlc/specs/architecture/system.md#外部依赖`（打开分支/异常提示、打包说明）；`sdlc/specs/features/desktop-ui/contracts.md#公共数据结构`（打开失败提示）
    - 代码落点：`src/main/java/com/mathquestion/model/QuestionType.java:179,189,199`、`src/main/java/com/mathquestion/generator/Exporter.java:17-25`、`src/main/java/com/mathquestion/ui/MainView.java:724-737`、`package-mac.sh`、`app.icns`
    - 定位方式：US-01 AC-2 → QuestionType.java:179,189,199 枚举逐学期计数 133 → 追踪闭合；US-02 AC-1~AC-3 → Exporter.java:17-25 resolveDefaultExportDir → 默认目录规格同步 → 追踪闭合；US-03 AC-1/AC-4 → MainView.java:724-737 openFileInDesktop（macOS open / Desktop API / catch 异常提示）→ behaviors/contracts/pc-result 同步 → 追踪闭合；US-03 AC-3 → package-mac.sh:17-58（sips/iconutil 生成 app.icns + jpackage）→ architecture/system.md 技术栈行 → 追踪闭合
- **覆盖场景**：新增 SC-60, SC-61, SC-62, SC-22, SC-48, SC-49；修改 BH-03, BH-06, BH-10, BH-25, BH-26, BH-39；其余历史场景（未列者）本次未改动行为，其 covers 归属与既有实现不变，不属本交付回归范围
- **验证**：① `git diff --name-only 7b0fe6b..HEAD -- src src/test` 输出为空；② `git diff --name-only 7b0fe6b..HEAD -- sdlc/specs` 为 27 个文件（与变更清单一致）；③ 逐学期分布：按 `QuestionType.java` 枚举逐学期统计常量数，与 `question-generation/contracts.md` 与 `concepts/question-type.md` 的 18 个学期数字逐项相等、合计 133；④ grep：`130` 仅命中行号 `1300-1520`（非计数）、非「一百三十三」的「一百三十」零命中；⑤ 三 Feature `behaviors/_index.md` 总数 62 / 22 / 49 与各 feature `_index.md` 一致；⑥ 逐文件规则断言：11 个 OS 默认目录承载文档逐一含双 OS 新表述且全树含 `C:\口算题` 的文件闭合于该白名单、6 个 macOS 打开分支/异常提示承载文档逐一断言、`architecture/system.md` 含 `package-mac.sh` / `app.icns` / `jpackage`、16 个计数类文档逐文件含 `133` 或 `一百三十三`；脚本归档 `t1-static-verify.js`
- **影响范围回归**：无（纯文档核验）
- **依赖**：无
- **地基验证**：已验证（本机 JDK 17 + Maven 可用，`mvn test` 可执行）
- **复杂度信号**：文件数=0（核验任务），跨层=否，决策可逆=是，外部澄清=否

---

### T2: 回归基线执行（mvn test）

- **层级**：INFRA
- **变更点**：运行 `mvn test` 确认既有 8 个 JUnit 5 用例全绿，证明本次纯规格文档交付未影响代码回归基线
- **落点依据**：
    - 规格来源：`sdlc/deliveries/D-001-fix-spec-semantic-drift/scope.md#问题陈述`（成功标准：`mvn test` 回归基线保持全绿）
    - 代码落点：`src/test/java/com/mathquestion/generator/QuestionGeneratorTest.java`、`src/test/java/com/mathquestion/generator/AllFeaturesVerificationTest.java`
    - 定位方式：scope.md#成功标准 → `pom.xml` surefire 配置（`mvn test`）→ 追踪闭合
- **覆盖场景**：不适用：纯回归基线验证，无行为契约变更
- **验证**：`mvn test` 退出码 0、Tests run: 8, Failures: 0, Errors: 0
- **影响范围回归**：`mvn test` 全量（8 用例）
- **依赖**：无
- **地基验证**：已验证（本轮已实际跑通 `mvn test` 退出码 0）
- **复杂度信号**：文件数=0，跨层=否，决策可逆=是，外部澄清=否

---

## 总览

| 指标 | 值 |
|------|-----|
| 任务总数 | 2 |
| Gate 数量 | 0 |
| 关键路径 | T1、T2 并行（无依赖） |

---

<!-- Feature：question-generation / paper-export / desktop-ui | 由 /sdlc:design 生成于 2026-12-16 -->
<!-- 执行状态由 deliveries/D-001-fix-spec-semantic-drift/_index.md implementation 字段追踪 -->


## 信源清单

<!-- sources-manifest:begin -->
### D-001 @ 2026-12-16

- specs：`sdlc/backlog/fix-spec-semantic-drift/stories.md#US-01`、`sdlc/backlog/fix-spec-semantic-drift/stories.md#US-02`、`sdlc/backlog/fix-spec-semantic-drift/stories.md#US-03`、`sdlc/deliveries/D-001-fix-spec-semantic-drift/scope.md#问题陈述`、`sdlc/specs/features/question-generation/_index.md#不变量`
- code：`src/main/java/com/mathquestion/model/QuestionType.java:179`、`src/main/java/com/mathquestion/generator/Exporter.java:17-25`、`src/main/java/com/mathquestion/ui/MainView.java:724-737`、`src/test/java/com/mathquestion/generator/QuestionGeneratorTest.java`、`src/test/java/com/mathquestion/generator/AllFeaturesVerificationTest.java`
<!-- sources-manifest:end -->
