---
consumes: test-cases.md#TC-API-*
---

# api-test-procedure · paper-export / answer-export

> 每个 TC-API 两张表：TC 主表（tc_id / special_requirements / covers）+ step 明细表（step / name / action / input / observe / wait / assertion / cleanup）。字段结构见插件 `knowledge/test/test-procedure-schema.md` §12。
>
> 本项目是单机桌面应用：所有 step 都是进程内同步调用，没有 MQ、定时任务或 HTTP 端点触发，因此不带 trigger_id；wait 一律「无需等待」；observe 的证据出口前缀 api- 在这里指「进程内公开 API 的返回值与产出文件」。
>
> 表格单元格内刻意不使用半角逗号与分号（机械校验按它们拆分取值）。Extension TC（TC-API-EXCEPTION-001）不在本文件范围，见 test-cases.md。

## SC-23 · 勾选同时导出答案

### TC-API-FUNCTIONAL-001

| tc_id | special_requirements | covers |
|-------|----------------------|--------|
| TC-API-FUNCTIONAL-001 | 入参：空临时目录、三年级上册、该学期任一题型生成 12 道题放成 1 页、导出答案开、综合模式关 | SC-23 |

| step | name | action | input | observe | wait | assertion | cleanup |
|------|------|--------|-------|---------|------|-----------|---------|
| 1 | 调用导出 | 调用 Exporter 带综合模式开关的导出重载 | 入参：空临时目录、三年级上册、该学期任一题型生成 12 道题放成 1 页、导出答案开、综合模式关 | api-ExportResult 返回值 | 无需等待 | 期望结果：questionDocx 文件名等于 三年级上册_口算题.docx 且 answerDocx 文件名等于 三年级上册_答案.docx | 无 |
| 2 | 核对文件 | 读取导出目录内容 | 上一步返回的两个文件对象 | api-导出目录文件列表 | 无需等待 | 期望结果：两个文件均存在且长度大于 0 且目录内 docx 文件数等于 2 | 临时目录由测试框架清理 |
| 3 | 核对页数题数 | 读取 ExportResult 的数量字段 | 上一步的 ExportResult | api-ExportResult 返回值 | 无需等待 | 期望结果：totalPages 等于 1 且 totalQuestions 等于 12 | 无 |

### TC-API-FUNCTIONAL-002

| tc_id | special_requirements | covers |
|-------|----------------------|--------|
| TC-API-FUNCTIONAL-002 | 前置：沿用 TC-API-FUNCTIONAL-001 的试卷与答案两份导出文件 | SC-23 |

| step | name | action | input | observe | wait | assertion | cleanup |
|------|------|--------|-------|---------|------|-----------|---------|
| 1 | 解包答案文档 | 把答案 docx 当 ZIP 读取 word/document.xml | 前置：沿用 TC-API-FUNCTIONAL-001 的试卷与答案两份导出文件 | api-答案文档 document.xml 文本 | 无需等待 | 期望结果：文本包含 B22222 且不包含 班级： 学号： 姓名： 成绩： 四项学生信息栏文字 | 无 |
| 2 | 解包试卷文档 | 把试卷 docx 当 ZIP 读取 word/document.xml | 上一步使用的同一次导出的试卷文件 | api-试卷文档 document.xml 文本 | 无需等待 | 期望结果：文本包含 班级： 学号： 姓名： 成绩： 四项文字且不包含 B22222 | 临时目录由测试框架清理 |

## SC-24 · 未勾选同时导出答案

### TC-API-FUNCTIONAL-003

| tc_id | special_requirements | covers |
|-------|----------------------|--------|
| TC-API-FUNCTIONAL-003 | 入参：空临时目录、三年级上册、该学期任一题型生成 10 道题放成 1 页、导出答案关、综合模式关 | SC-24 |

| step | name | action | input | observe | wait | assertion | cleanup |
|------|------|--------|-------|---------|------|-----------|---------|
| 1 | 调用导出 | 调用 Exporter 导出重载 | 入参：空临时目录、三年级上册、该学期任一题型生成 10 道题放成 1 页、导出答案关、综合模式关 | api-ExportResult 返回值 | 无需等待 | 期望结果：questionDocx 文件名等于 三年级上册_口算题.docx 且 answerDocx 为空 | 无 |
| 2 | 核对目录 | 列出导出目录内文件 | 上一步返回的 ExportResult | api-导出目录文件列表 | 无需等待 | 期望结果：目录内不存在 三年级上册_答案.docx 且 docx 文件数等于 1 | 临时目录由测试框架清理 |

## SC-25 · 综合模式文件名

### TC-API-FUNCTIONAL-004

| tc_id | special_requirements | covers |
|-------|----------------------|--------|
| TC-API-FUNCTIONAL-004 | 入参：空临时目录、七年级上册、该学期首个题型生成 10 道题放成 1 页、导出答案关、综合模式开 | SC-25 |

| step | name | action | input | observe | wait | assertion | cleanup |
|------|------|--------|-------|---------|------|-----------|---------|
| 1 | 调用导出 | 调用 Exporter 带 gradeMixed 的导出重载 | 入参：空临时目录、七年级上册、该学期首个题型生成 10 道题放成 1 页、导出答案关、综合模式开 | api-ExportResult 返回值 | 无需等待 | 期望结果：questionDocx 文件名等于 七年级综合_口算题.docx 且文件名不包含 上册 与 下册 | 无 |
| 2 | 核对文件 | 读取导出目录 | 上一步返回的 ExportResult | api-导出目录文件列表 | 无需等待 | 期望结果：试卷文件存在且长度大于 0 且 answerDocx 为空 | 临时目录由测试框架清理 |

### TC-API-BOUNDARY-001

| tc_id | special_requirements | covers |
|-------|----------------------|--------|
| TC-API-BOUNDARY-001 | 前置：枚举 Grade 的 18 个学期常量 无需导出目录 | SC-25 |

| step | name | action | input | observe | wait | assertion | cleanup |
|------|------|--------|-------|---------|------|-----------|---------|
| 1 | 逐个取名称 | 对 18 个学期逐个调用 Grade 的综合名称访问器 | 前置：枚举 Grade 的 18 个学期常量 | api-getMixedName 返回值 | 无需等待 | 期望结果：一年级两册均等于 一年级综合 且七年级两册均等于 七年级综合 且九年级两册均等于 九年级综合 | 无 |
| 2 | 核对全集 | 汇总 18 个返回值 | 上一步的 18 个返回值 | api-getMixedName 返回值 | 无需等待 | 期望结果：18 个值均非空且同一年级上下册的值相同 | 无 |

### TC-API-BOUNDARY-005

| tc_id | special_requirements | covers |
|-------|----------------------|--------|
| TC-API-BOUNDARY-005 | 入参：空临时目录、七年级上册、题型传空、10 道题放成 1 页、导出答案开、综合模式开 | SC-25 SC-26 SC-27 |

| step | name | action | input | observe | wait | assertion | cleanup |
|------|------|--------|-------|---------|------|-----------|---------|
| 1 | 调用导出 | 调用 Exporter 带 gradeMixed 的导出重载并捕获异常 | 入参：空临时目录、七年级上册、题型传空、10 道题放成 1 页、导出答案开、综合模式开 | api-调用是否抛异常 | 无需等待 | 期望结果：调用不抛任何异常且 questionDocx 文件名等于 七年级综合_口算题.docx 且 answerDocx 文件名等于 七年级综合_答案.docx | 无 |
| 2 | 解包两份文档 | 读取试卷与答案的 word/document.xml | 上一步返回的两个文件 | api-document.xml 文本 | 无需等待 | 期望结果：试卷包含 七年级综合口算题 与 全册综合 且答案包含 七年级综合口算题答案 与 全册综合 | 临时目录由测试框架清理 |

## SC-26 · 综合模式标题

### TC-API-FUNCTIONAL-005

| tc_id | special_requirements | covers |
|-------|----------------------|--------|
| TC-API-FUNCTIONAL-005 | 入参：空临时目录、七年级上册、该学期首个题型生成题目放成 2 页、导出答案关、综合模式开 | SC-26 |

| step | name | action | input | observe | wait | assertion | cleanup |
|------|------|--------|-------|---------|------|-----------|---------|
| 1 | 调用导出 | 调用 Exporter 带 gradeMixed 的导出重载 | 入参：空临时目录、七年级上册、该学期首个题型生成题目放成 2 页、导出答案关、综合模式开 | api-ExportResult 返回值 | 无需等待 | 期望结果：调用成功且 totalPages 等于 2 | 无 |
| 2 | 解包试卷 | 读取试卷 word/document.xml | 上一步返回的试卷文件 | api-试卷 document.xml 文本 | 无需等待 | 期望结果：包含 七年级综合口算题 与 全册综合 且不包含 七年级第一学期 且不包含传入题型的名称 | 临时目录由测试框架清理 |

### TC-API-BOUNDARY-002

| tc_id | special_requirements | covers |
|-------|----------------------|--------|
| TC-API-BOUNDARY-002 | 入参：空临时目录、七年级上册、该学期首个题型生成题目放成 2 页、导出答案开、综合模式开 | SC-26 SC-27 |

| step | name | action | input | observe | wait | assertion | cleanup |
|------|------|--------|-------|---------|------|-----------|---------|
| 1 | 调用导出 | 调用 Exporter 带 gradeMixed 的导出重载 | 入参：空临时目录、七年级上册、该学期首个题型生成题目放成 2 页、导出答案开、综合模式开 | api-ExportResult 返回值 | 无需等待 | 期望结果：totalPages 等于 2 | 无 |
| 2 | 解包试卷与答案 | 读取两份文档的 word/document.xml | 上一步返回的两个文件 | api-document.xml 文本 | 无需等待 | 期望结果：两份文档均包含 全册综合（第 1 页 / 共 2 页）与 全册综合（第 2 页 / 共 2 页） | 临时目录由测试框架清理 |

### TC-API-BOUNDARY-004

| tc_id | special_requirements | covers |
|-------|----------------------|--------|
| TC-API-BOUNDARY-004 | 入参：空临时目录、七年级上册、该学期首个题型生成题目放成 1 页、导出答案关、综合模式开 | SC-26 |

| step | name | action | input | observe | wait | assertion | cleanup |
|------|------|--------|-------|---------|------|-----------|---------|
| 1 | 调用导出 | 调用 Exporter 带 gradeMixed 的导出重载 | 入参：空临时目录、七年级上册、该学期首个题型生成题目放成 1 页、导出答案关、综合模式开 | api-ExportResult 返回值 | 无需等待 | 期望结果：totalPages 等于 1 | 无 |
| 2 | 解包试卷 | 读取试卷 word/document.xml | 上一步返回的试卷文件 | api-试卷 document.xml 文本 | 无需等待 | 期望结果：包含 全册综合 且不包含 共 1 页 | 临时目录由测试框架清理 |

## SC-27 · 综合模式勾选答案

### TC-API-FUNCTIONAL-006

| tc_id | special_requirements | covers |
|-------|----------------------|--------|
| TC-API-FUNCTIONAL-006 | 入参：空临时目录、七年级上册、该学期首个题型生成 10 道题放成 1 页、导出答案开、综合模式开 | SC-27 |

| step | name | action | input | observe | wait | assertion | cleanup |
|------|------|--------|-------|---------|------|-----------|---------|
| 1 | 调用导出 | 调用 Exporter 带 gradeMixed 的导出重载 | 入参：空临时目录、七年级上册、该学期首个题型生成 10 道题放成 1 页、导出答案开、综合模式开 | api-ExportResult 返回值 | 无需等待 | 期望结果：questionDocx 文件名等于 七年级综合_口算题.docx 且 answerDocx 文件名等于 七年级综合_答案.docx | 无 |
| 2 | 核对文件 | 读取导出目录 | 上一步返回的 ExportResult | api-导出目录文件列表 | 无需等待 | 期望结果：两个文件均存在且长度大于 0 且目录内 docx 文件数等于 2 | 临时目录由测试框架清理 |

### TC-API-FUNCTIONAL-007

| tc_id | special_requirements | covers |
|-------|----------------------|--------|
| TC-API-FUNCTIONAL-007 | 入参：空临时目录、七年级上册、该学期首个题型生成题目放成 2 页、导出答案开、综合模式开 | SC-27 |

| step | name | action | input | observe | wait | assertion | cleanup |
|------|------|--------|-------|---------|------|-----------|---------|
| 1 | 调用导出 | 调用 Exporter 带 gradeMixed 的导出重载 | 入参：空临时目录、七年级上册、该学期首个题型生成题目放成 2 页、导出答案开、综合模式开 | api-ExportResult 返回值 | 无需等待 | 期望结果：answerDocx 非空 | 无 |
| 2 | 解包答案文档 | 读取答案 word/document.xml | 上一步返回的答案文件 | api-答案 document.xml 文本 | 无需等待 | 期望结果：包含 七年级综合口算题答案 与 全册综合 与 B22222 且不包含 七年级第一学期 与 班级： | 临时目录由测试框架清理 |

## SC-28 · 单学期回归

### TC-API-FUNCTIONAL-008

| tc_id | special_requirements | covers |
|-------|----------------------|--------|
| TC-API-FUNCTIONAL-008 | 入参：空临时目录、三年级上册、题型整十整百数乘一位数生成 10 道题放成 1 页、导出答案关、综合模式关 | SC-28 |

| step | name | action | input | observe | wait | assertion | cleanup |
|------|------|--------|-------|---------|------|-----------|---------|
| 1 | 调用导出 | 调用 Exporter 导出重载 | 入参：空临时目录、三年级上册、题型整十整百数乘一位数生成 10 道题放成 1 页、导出答案关、综合模式关 | api-ExportResult 返回值 | 无需等待 | 期望结果：questionDocx 文件名等于 三年级上册_口算题.docx | 无 |
| 2 | 解包试卷 | 读取试卷 word/document.xml | 上一步返回的试卷文件 | api-试卷 document.xml 文本 | 无需等待 | 期望结果：包含 三年级第一学期口算题 与 整十整百数乘一位数 且不包含 全册综合 与 三年级综合 | 临时目录由测试框架清理 |

### TC-API-BOUNDARY-003

| tc_id | special_requirements | covers |
|-------|----------------------|--------|
| TC-API-BOUNDARY-003 | 入参：两个空临时目录 A 与 B、同一份三年级上册题目对象、导出答案开 | SC-28 |

| step | name | action | input | observe | wait | assertion | cleanup |
|------|------|--------|-------|---------|------|-----------|---------|
| 1 | 旧签名导出 | 在目录 A 调用不带 gradeMixed 的旧签名 | 入参：两个空临时目录 A 与 B、同一份三年级上册题目对象、导出答案开 | api-目录 A 的 ExportResult | 无需等待 | 期望结果：产出 三年级上册_口算题.docx 与 三年级上册_答案.docx | 无 |
| 2 | 新重载导出 | 在目录 B 调用传 gradeMixed 为 false 的新重载 | 上一步使用的同一份题目对象 | api-目录 B 的 ExportResult | 无需等待 | 期望结果：产出的两个文件名与上一步完全相同 | 无 |
| 3 | 对比标题 | 解包 A 与 B 的试卷和答案 word/document.xml | 上一步和 Step 1 各自产出的文件 | api-document.xml 文本 | 无需等待 | 期望结果：A 与 B 的试卷主副标题文本相同且答案主副标题文本相同 | 临时目录由测试框架清理 |
