---
consumes: test-cases.md#TC-API-*
---

# api-test-procedure · paper-export / docx-math-rendering

> 每个 TC-API 两张表：TC 主表 + step 明细表。字段结构见插件 `knowledge/test/test-procedure-schema.md` §12。
>
> 所有 step 都是进程内同步调用，没有 MQ、定时任务或 HTTP 端点，因此不带 trigger_id，wait 一律「无需等待」。observe 的前缀 api- 指「进程内公开 API 产出的文件」。
>
> 样例题甲、乙、丙、丁、戊和「黑色」的判定见 test-cases.md「form=api 详细规格」的公共约定。表格单元格内不使用半角逗号与分号。

## 信源清单

<!-- sources-manifest:begin -->
### feat-answer-explanation @ 2026-12-29

- specs：`sdlc/specs/features/paper-export/behaviors/docx-math-rendering.gherkin#SC-17 ~ SC-21`
- specs：`sdlc/specs/features/paper-export/algorithms.md#ALG-002`、`#ALG-004`
- specs：`sdlc/specs/features/paper-export/contracts.md#DOCX 固定文本与版式常量`
- 同分片产物：`test/docx-math-rendering/test-cases.md`
<!-- sources-manifest:end -->

## SC-17 · 普通算式

### TC-API-FUNCTIONAL-001

| tc_id | special_requirements | covers |
|-------|----------------------|--------|
| TC-API-FUNCTIONAL-001 | 入参：空临时目录、1 页只有甲题、导出答案关、详解关 | SC-17 |

| step | name | action | input | observe | wait | assertion | cleanup |
|------|------|--------|-------|---------|------|-----------|---------|
| 1 | 导出试卷 | 调用 Exporter.exportPages | 入参：空临时目录、1 页只有甲题、导出答案关、详解关 | api-试卷文件 | 无需等待 | 期望结果：试卷文件存在且长度大于 0 | 无 |
| 2 | 核对写法 | 解压并读取甲题单元格 | 上一步的试卷文件 | api-试卷 document.xml | 无需等待 | 期望结果：文字等于 3＋5＝ 且西文字体 Times New Roman 中文字体 SimSun 字号 22 且没有 m:oMath 和 B22222 | 临时目录由测试框架清理 |

## SC-18 · 上下真分式

### TC-API-FUNCTIONAL-002

| tc_id | special_requirements | covers |
|-------|----------------------|--------|
| TC-API-FUNCTIONAL-002 | 入参：空临时目录、1 页只有乙题、导出答案关、详解关 | SC-18 |

| step | name | action | input | observe | wait | assertion | cleanup |
|------|------|--------|-------|---------|------|-----------|---------|
| 1 | 导出试卷 | 调用 Exporter.exportPages | 入参：空临时目录、1 页只有乙题、导出答案关、详解关 | api-试卷文件 | 无需等待 | 期望结果：试卷文件存在且长度大于 0 | 无 |
| 2 | 核对分式 | 解压并读取乙题单元格 | 上一步的试卷文件 | api-试卷 document.xml | 无需等待 | 期望结果：1 个 m:oMath 内有 2 个 bar 类型的 m:f 且分子分母依次等于 1 和 2、1 和 4 且文字不含斜杠 | 无 |
| 3 | 核对字号 | 读取各段文字的字号 | 上一步读取的单元格 | api-试卷 document.xml | 无需等待 | 期望结果：分子分母字号等于 21 且加号和等号字号等于 22 | 临时目录由测试框架清理 |

### TC-API-BOUNDARY-001

| tc_id | special_requirements | covers |
|-------|----------------------|--------|
| TC-API-BOUNDARY-001 | 入参：空临时目录、1 页共 80 道乙题、导出答案关、详解关 | SC-18 |

| step | name | action | input | observe | wait | assertion | cleanup |
|------|------|--------|-------|---------|------|-----------|---------|
| 1 | 导出试卷 | 调用 Exporter.exportPages | 入参：空临时目录、1 页共 80 道乙题、导出答案关、详解关 | api-试卷文件 | 无需等待 | 期望结果：试卷文件存在且长度大于 0 | 无 |
| 2 | 核对内容 | 解压并按顺序读取每个单元格 | 上一步的试卷文件 | api-试卷 document.xml | 无需等待 | 期望结果：m:f 总数等于 160 且每题依次为分式 1/2、加号、分式 1/4、等号且第一个分式前没有空文字 | 无 |
| 3 | 核对字号 | 读取各段文字的字号 | 上一步读取的单元格 | api-试卷 document.xml | 无需等待 | 期望结果：加号和等号字号等于 19 且分子分母字号等于 18 | 临时目录由测试框架清理 |

## SC-19 · 分数前后的文字

### TC-API-FUNCTIONAL-003

| tc_id | special_requirements | covers |
|-------|----------------------|--------|
| TC-API-FUNCTIONAL-003 | 入参：空临时目录、1 页只有丙题、导出答案关、详解关 | SC-19 |

| step | name | action | input | observe | wait | assertion | cleanup |
|------|------|--------|-------|---------|------|-----------|---------|
| 1 | 导出试卷 | 调用 Exporter.exportPages | 入参：空临时目录、1 页只有丙题、导出答案关、详解关 | api-试卷文件 | 无需等待 | 期望结果：试卷文件存在且长度大于 0 | 无 |
| 2 | 核对顺序 | 解压并按顺序读取丙题单元格 | 上一步的试卷文件 | api-试卷 document.xml | 无需等待 | 期望结果：内容恰好三项且依次等于 2＋、分子 1 分母 2 的分式、×3＝ | 临时目录由测试框架清理 |

## SC-20 · 普通等式的颜色

### TC-API-FUNCTIONAL-004

| tc_id | special_requirements | covers |
|-------|----------------------|--------|
| TC-API-FUNCTIONAL-004 | 入参：两个空临时目录、1 页只有甲题、导出答案开、详解先关后开各导出一次 | SC-20 |

| step | name | action | input | observe | wait | assertion | cleanup |
|------|------|--------|-------|---------|------|-----------|---------|
| 1 | 导出两次 | 调用 Exporter.exportPages 两次 | 入参：两个空临时目录、1 页只有甲题、导出答案开、详解先关后开各导出一次 | api-两份答案文件 | 无需等待 | 期望结果：两份答案文件都存在且长度大于 0 | 无 |
| 2 | 核对不带详解的答案表 | 解压第一份答案并读取单元格 | 上一步的第一份答案文件 | api-答案 document.xml | 无需等待 | 期望结果：文字等于 3＋5＝8 且颜色等于 B22222 | 无 |
| 3 | 核对带详解的答案表 | 解压第二份答案并读取答案表单元格 | Step 1 的第二份答案文件 | api-答案 document.xml | 无需等待 | 期望结果：题号之后的文字等于 3＋5＝8 且颜色等于 B22222 | 临时目录由测试框架清理 |

### TC-API-FUNCTIONAL-005

| tc_id | special_requirements | covers |
|-------|----------------------|--------|
| TC-API-FUNCTIONAL-005 | 入参：空临时目录、1 页只有甲题、导出答案开、详解开 | SC-20 |

| step | name | action | input | observe | wait | assertion | cleanup |
|------|------|--------|-------|---------|------|-----------|---------|
| 1 | 导出答案 | 调用 Exporter.exportPages | 入参：空临时目录、1 页只有甲题、导出答案开、详解开 | api-答案文件 | 无需等待 | 期望结果：答案文件存在且长度大于 0 | 无 |
| 2 | 核对等式段 | 解压并读取详解的等式段 | 上一步的答案文件 | api-答案 document.xml | 无需等待 | 期望结果：题号之后的文字等于 3＋5＝8 且颜色等于 B22222 | 无 |
| 3 | 核对依据和步骤 | 读取依据段和步骤段 | Step 1 的答案文件 | api-答案 document.xml | 无需等待 | 期望结果：依据段包含 加法的意义 且步骤段包含 3＋5＝8 且两段全部文字应为黑色 | 临时目录由测试框架清理 |

## SC-21 · 分子分母的颜色

### TC-API-FUNCTIONAL-006

| tc_id | special_requirements | covers |
|-------|----------------------|--------|
| TC-API-FUNCTIONAL-006 | 入参：两个空临时目录、1 页只有乙题、导出答案开、详解先关后开各导出一次 | SC-21 |

| step | name | action | input | observe | wait | assertion | cleanup |
|------|------|--------|-------|---------|------|-----------|---------|
| 1 | 导出两次 | 调用 Exporter.exportPages 两次 | 入参：两个空临时目录、1 页只有乙题、导出答案开、详解先关后开各导出一次 | api-两份答案文件 | 无需等待 | 期望结果：两份答案文件都存在且长度大于 0 | 无 |
| 2 | 核对答案表 | 分别解压并读取答案表单元格 | 上一步的两份答案文件 | api-答案 document.xml | 无需等待 | 期望结果：两份都有 3 个分式且依次等于 1/2、1/4、3/4 且分子分母和加号等号颜色都等于 B22222 | 临时目录由测试框架清理 |

### TC-API-FUNCTIONAL-007

| tc_id | special_requirements | covers |
|-------|----------------------|--------|
| TC-API-FUNCTIONAL-007 | 入参：空临时目录、1 页只有丁题、导出答案开、详解开 | SC-21 |

| step | name | action | input | observe | wait | assertion | cleanup |
|------|------|--------|-------|---------|------|-----------|---------|
| 1 | 导出答案 | 调用 Exporter.exportPages | 入参：空临时目录、1 页只有丁题、导出答案开、详解开 | api-答案文件 | 无需等待 | 期望结果：答案文件存在且长度大于 0 | 无 |
| 2 | 核对等式段 | 解压并读取详解的等式段 | 上一步的答案文件 | api-答案 document.xml | 无需等待 | 期望结果：1 个分式且分子等于 √3 分母等于 3 且分子分母和 tan30°＝ 颜色都等于 B22222 | 无 |
| 3 | 核对步骤段 | 读取详解的步骤段 | Step 1 的答案文件 | api-答案 document.xml | 无需等待 | 期望结果：2 个分式依次等于 1/√3 和 √3/3 且分子分母和其余文字应为黑色 | 临时目录由测试框架清理 |

## SC-20 与 SC-21 · 同页混排

### TC-API-BOUNDARY-002

| tc_id | special_requirements | covers |
|-------|----------------------|--------|
| TC-API-BOUNDARY-002 | 入参：空临时目录、1 页依次为丁题和戊题、导出答案开、详解开 | SC-20, SC-21 |

| step | name | action | input | observe | wait | assertion | cleanup |
|------|------|--------|-------|---------|------|-----------|---------|
| 1 | 导出答案 | 调用 Exporter.exportPages | 入参：空临时目录、1 页依次为丁题和戊题、导出答案开、详解开 | api-答案文件 | 无需等待 | 期望结果：答案文件存在且长度大于 0 | 无 |
| 2 | 核对等式 | 解压并读取答案表和详解的等式段 | 上一步的答案文件 | api-答案 document.xml | 无需等待 | 期望结果：两题在两处的完整等式颜色都等于 B22222 且包括丁题的分子分母 | 无 |
| 3 | 核对依据和步骤 | 读取两题的依据段和步骤段 | Step 1 的答案文件 | api-答案 document.xml | 无需等待 | 期望结果：全部文字应为黑色且包括戊题步骤里 1/2 的分子和分母 | 临时目录由测试框架清理 |
