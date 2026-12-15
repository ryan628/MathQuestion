# UI 架构

> 条件目录：项目涉及前端 UI 时创建。本项目为 **JavaFX 17 桌面单机应用**（PC 桌面窗口，单窗口内视图切换，非 Web / 非移动端）。

| 文件 | 内容 |
|------|------|
| [sitemap.md](sitemap.md) | 站点地图、全局导航结构、页面层级 |

## UI 决策记录

<!-- 全局 UI 决策；Feature 级 UI 规格在 features/{name}/ui/ 中 -->

| 决策 | 摘要 | 状态 | 日期 |
|------|------|------|------|
| UI-001 | 采用 JavaFX 标准控件（openjfx 17.0.2）+ `style.css` 样式表（17 个 CSS 类），无第三方 UI 组件库、无 FXML | active | 2026-12-15 |
| UI-002 | 单文件 `MainView extends BorderPane` 承载 4 个页面视图 + 1 个预览弹窗，`showXxxPage()` 方法切换 `contentStack` | active | 2026-12-15 |
| UI-003 | 页面规格文件命名统一 `pc-{viewName}.md`（PC 桌面界面），页面详情在 [features/desktop-ui/ui/views/](../features/desktop-ui/ui/views/_index.md) | active | 2026-12-15 |
