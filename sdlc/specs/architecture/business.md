# 业务架构

<!-- 回答：业务端到端怎么运转、有哪些跨功能的铁律 -->

## 角色

| 角色 | 职责 | 涉及 Feature |
|------|------|-------------|
| 教师 | 按教学的学期与题型生成口算练习并导出 Word 试卷打印 | question-generation, paper-export, desktop-ui |
| 家长 | 按孩子的学期与题型出题、屏幕预览答案并导出打印 | question-generation, paper-export, desktop-ui |

## 端到端业务流程

<!-- 跨 Feature 的主链路，单 Feature 内的流程在各自 behaviors 中 -->

### 出卷并导出试卷（主链路）

```
用户: 首页选择年级学期
        │
        ▼
用户: 题型选择页选择题型
        │
        ▼
用户: 参数输入页设置每页题量(1~200)、页数(1~50)、保存目录
        │
        ├─ 校验失败（越界/非数字）──→ 弹窗提示，停留输入页
        │
        ▼ 点击确定
系统(question-generation): 按题型分发生成随机题目（算式 + 答案）
        │
        ▼
系统(paper-export): 按页排版，生成 口算题.docx（A4 四列 / OMML 真分式 / 多页分页）
        │
        ├─ 导出异常 ──→ 弹窗提示「导出文件失败」
        ▼
用户: 生成结果页查看摘要与文件路径
        ├──→ 实时预览题目（题目/参考答案页签，多页切换，分数上下结构）
        ├──→ 在 Word 中打开 / 打开所在文件夹
        └──→ 再出一组题 / 返回主菜单
```

→ 业务主线详情：[storylines/](../storylines/_index.md)

## 跨功能业务约束

<!-- 跨 Feature 的业务铁律，单 Feature 内的约束在各自 behaviors 中 -->

| 约束 | 涉及 Feature | 违反后果 |
|------|-------------|---------|
| 题面与答案以规范 Unicode 数学符号表达，不含 `^` | question-generation, paper-export, desktop-ui | 幂运算题出现 `^` 破坏试卷规范；单测 `testNoCaretInExponentsAndSuperscriptFormat` 失败 |
| 试卷主标题取学期 titleName、副标题取题型 name（年级综合模式：主标题「{X}年级综合口算题」、副标题「全册综合」） | question-generation, paper-export | 试卷标题/副标题与所选学期题型不符 |
| 一、二年级口算题答案均为非负整数 | question-generation | 超出小学口算范围；单测 `testOriginalGrade1And2TypesAnswerNonNegative` 失败 |
| 一页试卷固定 4 列无边框表格、A4 纸型；分数以真分式呈现 | paper-export, desktop-ui | 试卷排版错乱 / 预览与导出不一致 |
| 导出默认仅生成 `口算题.docx`；勾选「同时导出答案」时另生成配套 `答案.docx`；不生成 `.doc` / `.htm` 等废弃格式 | paper-export, desktop-ui | 目标目录出现多余文件，违背既定导出契约 |
| 题量 1~200、页数 1~50 校验在界面拦截 | desktop-ui | 非法输入进入生成/导出流程 |
