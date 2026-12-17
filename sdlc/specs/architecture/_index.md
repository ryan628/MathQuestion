# 架构

中小学数学口算题出题系统（苏教版 1-9 年级，JavaFX 桌面单机应用）

| 文件 | 内容 |
|------|------|
| [business.md](business.md) | 角色、跨功能业务约束、端到端流程 ASCII 图（详细规格→[storylines/](../storylines/_index.md)） |
| [system.md](system.md) | 技术栈、系统结构、模块、异步事件、数据架构、外部依赖 |

## 架构决策记录（ADR）

<!-- 全局架构决策；Feature 级决策在 deliveries/D-xxx/design.md 中 -->
<!-- superseded 的 ADR 保留并链接到替代 ADR -->

| ADR | 决策摘要 | 状态 | 日期 |
|-----|---------|------|------|
| ADR-001 | 单机桌面单进程架构：JavaFX UI 与出题/导出逻辑同进程直接调用，不引入网络服务、数据库与外部服务 | active | 2026-12-15 |
| ADR-002 | 题型字典驱动：`QuestionType` 枚举（133 题型 × 18 学期）为单一字典；`QuestionGenerator.generateSingle` 以单个 switch 穷尽分发生成 | active | 2026-12-15 |
| ADR-003 | 原生 OpenXML 生成 DOCX：`DocxGenerator` 手写 ECMA-376 包（Content_Types / rels / document.xml / styles.xml / settings.xml），不依赖第三方 DOCX 库 | active | 2026-12-15 |
| ADR-004 | 规范 Unicode 数学符号：幂次用上标字符（`²`、`ⁿ`、`⁻`）表达，`toSuperscript` 滤除 `^`，禁止程序员字符出现在题面与答案 | active | 2026-12-15 |
| ADR-005 | 用户导出目录偏好经 `java.util.prefs.Preferences`（key `custom_output_dir`）持久化，读取失败静默回退默认目录（按 OS 解析：Windows `C:\口算题`，其他 `${user.home}/口算题`） | active | 2026-12-15 |
| ADR-006 | 桌面界面单文件承载：`MainView extends BorderPane` 内以 `showXxxPage()` 方法切换 `contentStack` 子视图（无 FXML，样式为 `style.css` 17 个 CSS 类） | active | 2026-12-15 |
