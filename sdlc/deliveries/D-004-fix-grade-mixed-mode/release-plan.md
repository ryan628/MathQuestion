# 年级综合模式名实不符修复：发布计划

## Summary

**变更摘要**：选「年级综合」出题和导出时，文件名、试卷标题、界面标签、预览弹窗标题都改成「N年级综合」（不再显示成某个单学期或单题型）；综合模式新增「关闭年级综合」开关，返回键和 ESC 同样退出综合模式。
**风险等级**：低 — 没有数据库、没有对外接口、没有配置变化；只改本机桌面程序的出题、导出和界面代码，单学期的原有行为由用例守住；本机 54 个自动用例全过。
**回滚方案**：发布前备份旧 jar，出问题先换回备份；再 `git revert -m 1` 本次合并提交，需要时重新打包。没演练过。
**预计影响**：使用「年级综合」出题的老师和家长；其他模式的文件名、标题和界面不变。

---

## 变更内容

- 年级综合导出的试卷和答案文件名带「N年级综合」，试卷主标题「N年级综合口算题」、副标题固定为「全册综合」，页码也按综合命名；单学期导出的名字和标题不变。
- 综合模式的题量页、结果页标签显示「N年级综合」，不再显示成单个学期；预览弹窗标题同样改正。
- 综合模式有「关闭年级综合」按钮；返回和 ESC 都会退出综合，退出和再进入时保留上次填的题量与页数。
- 测试：新增 35 条自动用例（出题、导出、界面各一批）并保留在仓库；`pom.xml` 加了让用例名带编号的测试配置和 TestFX 测试依赖；另新增 5 个「薄包装」脚本（`tests/api` 下 2 个 Python、`tests/browser` 下 3 个 node），只用来把 42 条测试用例对应到 Java 测试类，不影响程序运行。
- 规格：同步更新了出题、导出、桌面界面三个功能的行为规格和测试设计。

**受影响的系统组件**：桌面程序的出题生成、Word 导出、主界面三处代码（`Grade`、`Exporter`、`DocxGenerator`、`MainView`）。
**数据库变更**：无
**配置变更**：无（仅构建配置 `pom.xml` 增加测试依赖和测试命名配置，不影响运行时）

---

## 风险评估

| 风险 | 可能性 | 影响 | 缓解措施 |
|------|--------|------|---------|
| 导出方法多了两个相邻的布尔参数，调用处传反 | 低 | 中 | 4 种组合用例逐一断言文件名，本次未出现传反 |
| 界面用例需要有桌面的机器，无桌面的构建机预计跑不了（未实测） | 中 | 低 | 项目暂无 CI，本机可跑；接 CI 时再拆分测试分组 |
| Word 排版、字体没有用真实 Word 打开检查，没有真机截图 | 低 | 低 | docx 内部 XML 断言覆盖标题和文件名；出题和排版既有部分本次没改 |
| 综合出题「抽到的题都属于所选题型」（SC-64）证据偏弱 | 低 | 低 | 既有逻辑本次没改；已有 20 题抽样断言，后续可补全量断言 |

---

## 已知实施限制

| 限制 ID | Spec 描述 | 实施实际覆盖 | 客户体感 | 根治路径 |
|---------|---------|-------------|---------|---------|
| LIM-001 | 手画示意图里按钮是「✕ 关闭年级综合」 | 按规格文字，按钮写「关闭年级综合」，不带 ✕ | 按钮少一个装饰符，功能一致 | 接受边界（G4 已由你确认） |
| LIM-002 | `tests/api` 下 17 条用例有 Python 包装脚本 | 本机没有 Python，这些脚本没执行过，只证明存在与对应关系 | 无（不影响程序运行） | 接 CI 或装 Python 后实跑 |
| LIM-003 | `tests/browser` 下 25 条界面用例有 3 个 node 包装脚本 | 只真实执行了 `question-generation` 那一份（25 个界面用例全绿，约 222 秒），另两份内容同构、没单独跑 | 无（不影响程序运行） | 接 CI 时一并实跑 |

---

## 发布步骤

> **运维侧待办清单**：见 [`ops-checklist.md`](ops-checklist.md)（本交付没有运维侧上线动作）。

1. 合入主线：本地 `git merge D-004-fix-grade-mixed-mode --no-ff`，推送 `main`。
2. 重新打包：`mvn clean package -DskipTests`，得到 `target/math-question-1.0.0.jar`。
3. **先把现在在用的旧 jar 复制一份备份**（回滚要用），再用新 jar 替换（`java -jar target/math-question-1.0.0.jar` 启动）。

**发布窗口**：无限制，桌面单机程序，自行替换即可。
**预计停机时间**：无

---

## 回滚计划

**触发条件与决定人**：使用「年级综合」或单学期出题、导出时，发现文件名或标题错误，或界面异常、无法关闭综合模式。由项目负责人（你）判断是否回滚，由开发者执行。

**回滚步骤**：
1. 马上止血：把发布前备份的旧 jar 换回去，不需要重新打包。
2. 在主线 `git revert -m 1 <本次合并提交>` 并推送，让主线代码和线上版本一致。
3. 之后要出新版时，再 `mvn clean package -DskipTests` 重新打包。已导出的文件不受影响，需要的话重新导出。

**回滚时间预估**：换回备份的旧 jar 约几分钟，`git revert` 加重新打包再约 10 分钟；这些都是按步骤推演的估计，没有实测，也没有演练过（审核页第一题就是问你接不接受这一点）。数据影响：无，程序不保存业务数据，已导出的 docx 不受影响。若没有备份旧 jar，只能走第 2、3 步，恢复会慢一些。

---

## 上线监控

桌面单机程序，没有线上监控；上线后让老师抽一次「年级综合」出题并导出，核对文件名和试卷标题。

| 指标 | 正常范围 | 告警阈值 | 观察时长 |
|------|---------|---------|---------|
| 综合导出文件名 | 含「N年级综合」 | 仍是单学期名 | 首次使用时 |
| 综合模式「关闭」/返回/ESC | 都能回到单学期选择 | 卡住或崩溃 | 首次使用时 |

---

<!-- 关联验收报告：validation-report-local-20261219-1503.md；G4 重新签收于 2026-12-21 -->

## 信源清单

<!-- sources-manifest:begin -->
### D-004-fix-grade-mixed-mode @ 2026-12-21

- specs：`sdlc/deliveries/D-004-fix-grade-mixed-mode/validation-report-local-20261219-1503.md#执行台账`（验证结果与披露）
- specs：`sdlc/deliveries/D-004-fix-grade-mixed-mode/test-report.md#五态对账表`（54 个用例、42 条对账）
- specs：`sdlc/deliveries/D-004-fix-grade-mixed-mode/design-digest.md#7-验证结论`（未验证范围）
- specs：`sdlc/specs/features/desktop-ui/behaviors/grade-mixed-mode.gherkin#SC-50..SC-57`
- specs：`sdlc/specs/features/paper-export/behaviors/answer-export.gherkin#SC-23..SC-28`
- code：`src/main/java/com/mathquestion/ui/MainView.java`
- code：`src/main/java/com/mathquestion/generator/Exporter.java`
- code：`src/main/java/com/mathquestion/generator/DocxGenerator.java`
- code：`src/main/java/com/mathquestion/model/Grade.java`
- code：`pom.xml`
- code：`tests/api/paper-export/test_paper_export_mvn.py`、`tests/api/question-generation/test_question_generation_mvn.py`、`tests/browser/desktop-ui/desktop-ui-mvn.js`、`tests/browser/paper-export/paper-export-mvn.js`、`tests/browser/question-generation/question-generation-mvn.js`（薄包装脚本）
<!-- sources-manifest:end -->
