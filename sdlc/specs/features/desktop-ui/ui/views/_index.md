# 桌面出卷界面（desktop-ui） 页面规格 — 索引

> 条件文件：JavaFX 桌面界面（单窗口内视图切换，非 Web 路由；所有页面由 `MainView` 单文件承载，`contentStack` 切换子视图）。
> 每个页面单独一个 `.md` 文件（命名约定：`pc-{viewName}.md` — 桌面 PC 界面）。

## 页面索引

| 页面 | 文件 | 路由 | 描述 | 功能点数 |
|------|------|------|------|---------|
| 首页（学期选择） | [pc-home.md](pc-home.md) | view=showHomePage() | 按小学/初中学段展示 9 张年级卡片（上册/下册/年级综合入口） | 4 |
| 题型选择页 | [pc-type-selection.md](pc-type-selection.md) | view=showTypeSelectionPage() | 三列按钮列出所选学期全部题型，点击进入题量输入 | 3 |
| 参数输入页 | [pc-count-input.md](pc-count-input.md) | view=showCountInputPage() | 输入每页题量/页数/保存目录，选择是否导出答案和详解，确认生成（综合模式可关闭） | 9 |
| 生成结果页 | [pc-result.md](pc-result.md) | view=showResultPage() | 展示选择摘要、导出文件与打开/预览/重生成操作 | 5 |
| 预览弹窗 | [pc-preview-dialog.md](pc-preview-dialog.md) | dialog=showPreviewDialog() | 题目/参考答案两页签 + 多页切换 + 分数上下渲染 | 4 |

## 跳转关系矩阵

### 主路径图

```mermaid
graph LR
  home["首页 (pc-home)"] -->|"点击 上册/下册"| typeSel["题型选择页 (pc-type-selection)"]
  typeSel -->|"点击题型按钮"| countIn["参数输入页 (pc-count-input)"]
  countIn -->|"点击确定 / 回车（生成导出成功）"| result["生成结果页 (pc-result)"]
  result -->|"点击 实时预览题目"| preview["预览弹窗 (pc-preview-dialog)"]
  typeSel -->|"返回按钮 / ESC"| home
  countIn -->|"返回按钮 / ESC"| typeSel
  result -->|"点击 再出一组题"| result
  result -->|"点击 返回主菜单"| home
```

### 跨 Feature 跳出

无（本 Feature 为唯一 JavaFX 界面 Feature；页面操作调用 question-generation / paper-export 的进程内 API，不发生页面跳转）。

## 组件类型速查

| type | 含义 | 需要详情块？ |
|------|------|-------------|
| form | 表单（带验证） | 是 — 字段表 + 联动 |
| table | 数据表格（可排序/筛选） | 是 — 分页/排序/筛选/行操作 |
| list | 列表（带分页） | 是 — 同 table |
| card | 卡片（信息展示） | 可选 |
| modal | 弹窗 | 可选 |
| tabs | 标签页 | 可选 |
| tree | 树形结构 | 可选 |
| cascader | 级联选择器 | 可选 — 联动 |
| upload | 文件上传 | 可选 |
| search | 搜索框（带筛选条件） | 可选 |
| chart | 图表（柱/线/饼） | 可选 |
| editor | 富文本编辑器 | 可选 |
| timer | 倒计时/计时器 | 可选 |
| button | 独立按钮 | 否 |
| player | 媒体播放器（视频/音频） | 可选 |

## 验证规则速查

| 写法 | 含义 |
|------|------|
| `required` | 必填 |
| `max:N` / `min:N` | 最大/最小值或长度 |
| `between:N,M` | 范围 |
| `pattern:/regex/` | 正则匹配 |
| `enum(A,B,C)` | 枚举值限定 |
| `after:field` / `before:field` | 日期/数值必须大于/小于另一字段 |
| `same:field` | 与另一字段相同（如密码确认） |
| `unique:GET /api/path` | 异步唯一性校验 |

多条规则用 `;` 分隔。

## 生成目标

JavaFX 视图（本仓为手写 JavaFX 代码，非模板生成）：页面组件结构、事件处理、状态字段与校验规则以本目录页面规格为准。

## 信源清单

<!-- sources-manifest:begin -->
### adopt @ 2026-12-15

- code: `src/main/java/com/mathquestion/ui/MainView.java`, `src/main/java/com/mathquestion/App.java`, `src/main/resources/css/style.css`

### feat-answer-explanation @ 2026-12-26

- backlog：`sdlc/backlog/feat-answer-explanation/stories.md#US-01`
<!-- sources-manifest:end -->
