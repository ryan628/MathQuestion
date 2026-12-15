# 外部参考

<!-- 存放 AI 开发时需要参考、但不在本项目控制范围内的外部知识快照 -->
<!-- 原则：只快照关键内容，不复制完整文档；标注来源 URL + 快照日期 -->

## 第三方 API

<!-- 公司外部的服务接口文档（微信支付、钉钉 SDK、阿里云 OSS 等） -->
<!-- 内部团队的 Facade API 不放这里——应将对应 Facade 项目拉到本地，AI 直接读源码 -->

| 文档 | 来源 | 快照日期 | 备注 |
|------|------|---------|------|
| 无 | — | — | 本产品无外部服务 API 调用（单机桌面应用，无网络依赖） |

## 合规标准

<!-- 行业标准/法规中与本项目相关的关键条款摘录 -->

| 文档 | 来源 | 快照日期 | 备注 |
|------|------|---------|------|
| ECMA-376 (OpenXML) | DOCX 生成所遵循的文档格式标准（`DocxGenerator` 产出 OOXML 包） | — | `word/document.xml` / `styles.xml` / `settings.xml`、OMML 数学公式（`m:oMath` / `m:f`） |
| SIL Open Font License 1.1 | 字体许可（README 声明内置 STIX Two Math 字体遵循 OFL 1.1；当前字体资源缺失，待补入） | — | 见 `sdlc/specs/brief.md` 约束 |
| MIT License | 项目代码许可证（README 声明） | — | — |
