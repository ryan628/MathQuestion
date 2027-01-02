---
consumes: test-cases.md#TC-UI-*
---

# ui-test-procedure · paper-export / answer-explanation-export

> 每个 TC-UI 两张表：TC 主表 + step 明细。操作的是 JavaFX 真实窗口（TestFX），不是网页。每条用例都用专用的空临时目录作保存目录。「勾两项」= 勾选「同时导出答案」和「详解」。

## SC-29 · TC-UI-FUNCTIONAL-001

| tc_id | special_requirements | covers |
|-------|----------------------|--------|
| TC-UI-FUNCTIONAL-001 | 五年级上册「两位小数加法口算」，每页 20 题、1 页 | SC-29 |

| step | proceed | measure |
|------|---------|---------|
| 1 | 从首页进入五年级上册，选「两位小数加法口算」，到参数输入页 | path-reachability |
| 2 | 勾两项，点「确 定」，等结果页出现 | path-reachability |
| 3 | 导出目录恰有一个试卷和一个答案文件，文件名与不勾详解时相同；答案文档先是每行 4 题的答案表，再另起一页写 20 道详解 | user-visible-outcome |

## SC-30 · TC-UI-FUNCTIONAL-002

| tc_id | special_requirements | covers |
|-------|----------------------|--------|
| TC-UI-FUNCTIONAL-002 | 五年级上册「两位小数加法口算」，每页 20 题、3 页 | SC-30 |

| step | proceed | measure |
|------|---------|---------|
| 1 | 进入参数输入页，题量填 20、页数填 3，勾两项，点「确 定」，等结果页出现 | path-reachability |
| 2 | 试卷、答案表、详解三处每页题号都是 1. 到 20.，题号后都空一格（算式都以数字开头），都写明第几页，同页同号是同一道题 | user-visible-outcome |

## SC-31 · TC-UI-FUNCTIONAL-003

| tc_id | special_requirements | covers |
|-------|----------------------|--------|
| TC-UI-FUNCTIONAL-003 | 五年级上册「两位小数加法口算」，每页 20 题，先 3 页后 1 页 | SC-31 |

| step | proceed | measure |
|------|---------|---------|
| 1 | 页数填 3，勾两项，点「确 定」，等结果页出现 | path-reachability |
| 2 | 详解共 60 道，有 3 个组标题，第 2 个是「第 2 页，第 1 ~ 20 题」 | user-visible-outcome |
| 3 | 清空导出目录，返回主菜单重新进入，页数填 1，确认两项已勾，点「确 定」 | path-reachability |
| 4 | 详解共 20 道，没有组标题 | user-visible-outcome |

## SC-32 · TC-UI-FUNCTIONAL-004

| tc_id | special_requirements | covers |
|-------|----------------------|--------|
| TC-UI-FUNCTIONAL-004 | 五年级下册「异分母分数加法口算」和七年级上册「有理数乘方口算」各导出一次 | SC-32 |

| step | proceed | measure |
|------|---------|---------|
| 1 | 选「异分母分数加法口算」，勾两项，点「确 定」，等结果页出现 | path-reachability |
| 2 | 详解的依据和步骤里分数都是上下分式，没有斜杠分数 | user-visible-outcome |
| 3 | 返回主菜单，选「有理数乘方口算」，勾两项，点「确 定」 | path-reachability |
| 4 | 详解步骤里乘方的指数是上标，没有 ^ | user-visible-outcome |

## SC-33 · TC-UI-FUNCTIONAL-005

| tc_id | special_requirements | covers |
|-------|----------------------|--------|
| TC-UI-FUNCTIONAL-005 | 五年级上册「两位小数加法口算」，每页 20 题、1 页，始终不勾「详解」 | SC-33 |

| step | proceed | measure |
|------|---------|---------|
| 1 | 不勾任何项，点「确 定」，等结果页出现 | path-reachability |
| 2 | 只有试卷，题目前没有题号，表宽 9026、字号 22 半磅 | user-visible-outcome |
| 3 | 清空导出目录，重新进入，只勾「同时导出答案」，点「确 定」 | path-reachability |
| 4 | 有试卷和答案，都没有题号；答案没有依据和步骤，也不分栏 | user-visible-outcome |

## SC-34 · TC-UI-BOUNDARY-001

| tc_id | special_requirements | covers |
|-------|----------------------|--------|
| TC-UI-BOUNDARY-001 | 九年级「年级综合」，每页 200 题、50 页；等待上限 10 分钟只防卡死；在 WPS 中打开由 TC-API-FUNCTIONAL-013 自动检查，MTC-UI-006 手工走查 | SC-34 |

| step | proceed | measure |
|------|---------|---------|
| 1 | 从首页点九年级的「年级综合」，题量填 200、页数填 50，勾两项，点「确 定」 | path-reachability |
| 2 | 结果页出现，没有错误弹窗，显示共计 10000 道题目 | ui-contract |
| 3 | 导出目录有试卷和答案两个文件，详解共 10000 道 | user-visible-outcome |

## SC-35 · TC-UI-BOUNDARY-002

| tc_id | special_requirements | covers |
|-------|----------------------|--------|
| TC-UI-BOUNDARY-002 | 六年级下册「小学总复习数与代数计算」和九年级下册「二次函数顶点坐标口算」，每页 200 题；本机装有 WPS，用测量脚本检查 | SC-35 |

| step | proceed | measure |
|------|---------|---------|
| 1 | 选「小学总复习数与代数计算」，题量填 200，勾两项，点「确 定」，等结果页出现 | path-reachability |
| 2 | 试卷和答案表每行 4 题，最后一题是 200.，每题在 WPS 里不折行、不裁切 | user-visible-outcome |
| 3 | 返回主菜单，选「二次函数顶点坐标口算」，题量填 200，勾两项，点「确 定」 | path-reachability |
| 4 | 试卷和答案表每行 4 题，最后一题是 200.，每题在 WPS 里不折行、不裁切 | user-visible-outcome |

## SC-36 · TC-UI-BOUNDARY-003

| tc_id | special_requirements | covers |
|-------|----------------------|--------|
| TC-UI-BOUNDARY-003 | 七年级下册「完全平方公式口算展开」，每页 100 题、2 页；本机装有 WPS，用测量脚本检查 | SC-36 |

| step | proceed | measure |
|------|---------|---------|
| 1 | 题量填 100、页数填 2，勾两项，点「确 定」，等结果页出现 | path-reachability |
| 2 | 试卷在 WPS 里共 2 页，每页的标题、学生信息栏和 100 题都在同一页 | user-visible-outcome |

## SC-37 · TC-UI-FUNCTIONAL-006

| tc_id | special_requirements | covers |
|-------|----------------------|--------|
| TC-UI-FUNCTIONAL-006 | 九年级上册「特殊角三角函数口算」，每页 20 题、1 页 | SC-37 |

| step | proceed | measure |
|------|---------|---------|
| 1 | 选「特殊角三角函数口算」，勾两项，点「确 定」，等结果页出现 | path-reachability |
| 2 | 每道详解依次是题号和完整等式、依据、按 ① ② ③ 编号的步骤，每步末尾的括号里有依据 | user-visible-outcome |
| 3 | 详解分左右两栏；题号和等式为深红色，依据和步骤为黑色 | user-visible-outcome |
