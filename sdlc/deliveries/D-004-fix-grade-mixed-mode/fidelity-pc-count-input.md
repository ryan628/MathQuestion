# 原型还原度报告：综合模式 参数输入页 / 结果页 / 关闭后

- 原型：ui/pc-count-input.proposal.html
- 实现：src/main/java/com/mathquestion/ui/MainView.java（JavaFX，无 DOM）

## 比对方式（如实说明）

本项目是 JavaFX 桌面应用，没有网页，框架自带的 `prototype-fidelity-check.js`（按网页地址比对 DOM 结构）不适用，没有运行它。
本报告是**人工对照**：逐个红框改动点（MOD-1 ~ MOD-5）对照 MainView.java 源码与 TestFX 自动用例的断言。
没有做像素级或截图级比对（Verify 阶段未截图，已在 G4 问题 accept_residual 中披露）。

结构差异：1 处

## 差异表

| # | 原型位置 | 原型表现 | 实现表现 | 裁决 |
|---|----------|----------|----------|------|
| 1 | MOD-2 关闭按钮文字 | 「✕ 关闭年级综合」（带 ✕ 符号） | 按钮文字为「关闭年级综合」，不带 ✕（MainView.java:307） | 接受:✕ 只是原型里的装饰符号，规格与行为不依赖它；是否补上由 G4 问题 close_button_label 的 Human 回答裁定，若 Human 要求补则回退 Implement 修改 |

## 逐点对照（无差异项）

| 改动点 | 原型 | 实现依据 | 结论 |
|--------|------|----------|------|
| MOD-1 年级标签 | 左栏标签显示「七年级综合」，无题型标签 | MainView.java 综合模式不显示题型名（约 304 行注释与分支）；TestFX 用例断言标签文字 | 一致 |
| MOD-2 关闭开关位置 | 标签正下方、橙色描边按钮 | 加在 leftInfo 里年级标签之后（约 307-310 行），样式 #C05621 | 一致（文字见上表差异 1） |
| MOD-3 结果页标签 | 同步显示「七年级综合」 | TestFX 用例走到结果页断言 | 一致 |
| MOD-4 文件名与文档标题 | 「七年级综合_口算题.docx」「七年级综合_答案.docx」、主标题「七年级综合口算题」 | ExporterTest 解包 docx 断言文件名与标题 | 一致 |
| MOD-5 返回与 ESC | 综合模式下回首页并关闭综合 | MainView.java 约 453-481 行；TestFX 用例覆盖返回与 ESC | 一致 |
