# 站点地图

> 描述全局页面层级和导航结构。Feature 级页面详情在 [features/desktop-ui/ui/views/](../features/desktop-ui/ui/views/_index.md) 中。

## 导航结构

```
MathQuestion 主窗口（App / MainView · 880×620）
├── 首页（学期选择）
│   └── 点击年级卡片「上册」/「下册」
├── 题型选择页
│   ├── 点击题型按钮
│   └── 返回 / ESC → 首页
├── 参数输入页（题量 / 页数 / 保存目录）
│   ├── 确定（校验通过并生成导出）
│   └── 返回 / ESC → 题型选择页
├── 生成结果页
│   ├── 实时预览题目 → 预览弹窗
│   ├── 在 Word 中打开 / 打开所在文件夹
│   ├── 再出一组题 → 刷新结果页
│   └── 返回主菜单 → 首页
└── 预览弹窗（题目 / 参考答案 页签 + 多页页码选择）
```

## 页面索引

<!-- 每个页面只出现一次，Feature 级 views.md 通过路由关联到这里 -->

| 页面 | 路由 | 所属功能 | 权限 | 说明 |
|------|------|---------|------|------|
| [首页（学期选择）](../features/desktop-ui/ui/views/pc-home.md) | view=showHomePage() | [desktop-ui](../features/desktop-ui/) | public | 按学段展示 9 张年级卡片（上/下册入口） |
| [题型选择页](../features/desktop-ui/ui/views/pc-type-selection.md) | view=showTypeSelectionPage() | [desktop-ui](../features/desktop-ui/) | public | 三列列出所选学期全部题型 |
| [参数输入页](../features/desktop-ui/ui/views/pc-count-input.md) | view=showCountInputPage() | [desktop-ui](../features/desktop-ui/) | public | 题量（1~200）/页数（1~50）/保存目录输入与校验 |
| [生成结果页](../features/desktop-ui/ui/views/pc-result.md) | view=showResultPage() | [desktop-ui](../features/desktop-ui/) | public | 摘要、导出文件与打开/预览/重生成 |
| [预览弹窗](../features/desktop-ui/ui/views/pc-preview-dialog.md) | dialog=showPreviewDialog() | [desktop-ui](../features/desktop-ui/) | public | 题目/参考答案页签、多页切换、分数上下渲染 |

## 全局入口

<!-- 不属于任何 Feature 的全局页面：登录、404、首页 Dashboard 等 -->

| 页面 | 路由 | 权限 | 说明 |
|------|------|------|------|
| 应用主窗口 | `App.start(Stage)`（Launcher → App） | public | 启动初始化窗口/图标/CSS，默认进入首页 |
