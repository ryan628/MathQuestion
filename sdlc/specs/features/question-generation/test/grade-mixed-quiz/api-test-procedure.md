---
consumes: test-cases.md#TC-API-*
---

# api-test-procedure · question-generation / grade-mixed-quiz

> API 消费者实例（结构化 9 字段，SSoT：`knowledge/test/test-procedure-schema.md` §12）。
> 本项目的 api = 进程内方法调用（JUnit 5），无 HTTP 端点，因此所有 step 均省略 `trigger_id`（该字段仅触发类 step 携带，值域为 endpoint- / scheduler- / mq-consumer- 三种，本项目都不适用）；`wait` 一律为「无需等待」（同步调用）；`observe` 以 `api-` 前缀标明证据出口为方法返回值或抛出的异常。

## SC-63 · TC-API-FUNCTIONAL-001

### TC 主表

| tc_id | special_requirements | covers |
|-------|----------------------|--------|
| TC-API-FUNCTIONAL-001 | 默认随机源的生成器；无外部依赖与造数；入参为年级数字 3，题量 60；既有单测 testGenerateGradeMixedBatch 已守护数量与非空，本 TC 补「无 ^」断言 | SC-63 |

### step 明细

| step | name | action | input | observe | wait | assertion | cleanup |
|------|------|--------|-------|---------|------|-----------|---------|
| 1 | 生成综合题目 | 调用年级综合批量出题方法 | 年级数字 3，题量 60 | api-方法返回的题目列表 | 无需等待 | 期望结果：列表长度等于 60 | 无 |
| 2 | 校验题目有效性 | 遍历上一步返回的列表逐题检查 | 上一步返回的题目列表 | api-每题的 expression 与 answer | 无需等待 | 期望结果：每题 expression、answer 非空，二者均不包含字符 ^，且 getFullEquation() 等于 expression 与 answer 直接拼接 | 无 |

## SC-63 · TC-API-BOUNDARY-001

### TC 主表

| tc_id | special_requirements | covers |
|-------|----------------------|--------|
| TC-API-BOUNDARY-001 | [AI推断-待确认] 期望来自既有单测而非 spec，待 review-report GAP-003 确认；默认随机源的生成器；分两次调用，入参分别为非法年级数字 0，题量 10 与非法年级数字 10，题量 10 | SC-63 |

### step 明细

| step | name | action | input | observe | wait | assertion | cleanup |
|------|------|--------|-------|---------|------|-----------|---------|
| 1 | 传入年级 0 | 调用年级综合批量出题方法 | 非法年级数字 0，题量 10 | api-方法抛出的异常类型 | 无需等待 | 期望结果：抛出 IllegalArgumentException | 无 |
| 2 | 传入年级 10 | 调用年级综合批量出题方法 | 非法年级数字 10，题量 10 | api-方法抛出的异常类型 | 无需等待 | 期望结果：抛出 IllegalArgumentException | 无 |

## SC-64 · TC-API-FUNCTIONAL-002

### TC 主表

| tc_id | special_requirements | covers |
|-------|----------------------|--------|
| TC-API-FUNCTIONAL-002 | 学期为三年级上册，题型名为整十整百数乘一位数；随机种子在脚本内取固定 long 值；不含综合池其他题型的断言待 GAP-002 确认，不在本 TC 断言 | SC-64 |

### step 明细

| step | name | action | input | observe | wait | assertion | cleanup |
|------|------|--------|-------|---------|------|-----------|---------|
| 1 | 取得所选题型 | 按学期查询题型列表并按名称选取 | 学期为三年级上册，题型名为整十整百数乘一位数 | api-题型列表中的匹配项 | 无需等待 | 期望结果：列表中恰好包含一个该名称的题型 | 无 |
| 2 | 生成器 A 出题 | 用固定种子构造生成器并按上一步取得的题型批量出题 | 上一步取得的题型，固定种子，题量 20 | api-方法返回的题目列表 A | 无需等待 | 期望结果：列表 A 长度等于 20，每题 expression、answer 非空 | 无 |
| 3 | 生成器 B 出题 | 用同一固定种子另构造生成器，按 Step 1 取得的题型批量出题 | Step 1 取得的题型，同一固定种子，题量 20 | api-方法返回的题目列表 B | 无需等待 | 期望结果：列表 B 长度等于 20 | 无 |
| 4 | 对比可复现性 | 逐题比较列表 A 与列表 B | 上一步之前得到的列表 A 与列表 B | api-每题的 getFullEquation() | 无需等待 | 期望结果：任一下标 i，A[i] 与 B[i] 的完整等式字符串相等 | 无 |

---

<!-- consumes: test-cases.md#TC-API-* · SSoT: knowledge/test/test-procedure-schema.md §12 -->
