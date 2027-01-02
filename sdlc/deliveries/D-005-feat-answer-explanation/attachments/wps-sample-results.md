# 临时样张在 WPS 里的实测记录

> 2026-12-28 和 29 日在本机用临时程序生成样张，再用脚本驱动 WPS 只读打开后测量。样张和脚本不入库；下面的输出从当天的会话记录里原样摘出。
> 样张只用来选排版做法，不能代替最终程序的验收；最终结果由任务 `export-max-size` 用真实导出的文件重新检查。

## 软件版本

```
app: Microsoft Word 12.0 D:\Program Files\WPS Office\12.1.0.30321\office6
```

「Microsoft Word 12.0」是 WPS 对外报的兼容名称，实际打开文件的是 WPS Office 12.1.0.30321。

## 题号、空格和字号（最终选定的列宽和边距）

`79`、`200` 是题号；`plain` 是各题型的长题，`vertex` 是顶点坐标题的答案，`vertexq` 是顶点坐标题的试卷。`wrapped` 是折行的格数。

```
gap-200-plain 题数=62 估算最宽=107.0/119.0 选用=9.5磅(此时107.0)
gap-79-plain 题数=62 估算最宽=118.4/119.0 选用=11.0磅(此时118.4)
gap-200-vertex 题数=12 估算最宽=123.9/119.0 选用=9.0磅(此时117.4)
gap-79-vertex 题数=12 估算最宽=137.9/119.0 选用=9.0磅(此时112.9)
gap-200-vertexq 题数=12 估算最宽=105.3/119.0 选用=9.5磅(此时105.3)
gap-79-vertexq 题数=12 估算最宽=116.4/119.0 选用=11.0磅(此时116.4)

gap-200-plain pages=1 open=2s cells=64 wrapped=0 sample=[] tableEndPage=1
gap-79-plain pages=1 open=1s cells=64 wrapped=0 sample=[] tableEndPage=1
gap-200-vertex pages=1 open=0s cells=12 wrapped=0 sample=[] tableEndPage=1
gap-79-vertex pages=1 open=0s cells=12 wrapped=0 sample=[] tableEndPage=1
gap-200-vertexq pages=1 open=0s cells=12 wrapped=0 sample=[] tableEndPage=1
gap-79-vertexq pages=1 open=0s cells=12 wrapped=0 sample=[] tableEndPage=1
```

结论：6 份都是 1 页，没有折行；只有顶点坐标题的答案要缩到 9 磅。

## 旧列宽加题号会折行（12 月 28 日）

200 题的答案表，用原来的列宽、9.5 磅，题号统一按三位数的 200 写：

```
a200 pages=2 open=38s cells=200 wrapped=6 sample=[200.y＝(x－1)²＋3 顶点＝(1,3) ; 200.y＝(x－3)²＋5 顶点＝(3,5) ; 200.y＝(x－1)²＋3 顶点＝(1,3) ; 200.y＝(x－3)²＋5 顶点＝(3,5)] tableEndPage=2
```

结论：6 处折行，脚本列出的 4 条样例都是顶点坐标题（另外 2 条没有列出），所以要加宽表格。

## 100 题的答案文档

```
final100 pages=7 open=2s cells=100 wrapped=2 sample=[55.y＝(x－1)²＋3 顶点＝(1,3) ; 57.y＝(x－3)²＋5 顶点＝(3,5)] tableEndPage=1
```

答案表 1 页，详解 6 页。**答案表沿用了旧列宽**，所以有 2 处折行；这份样张只用来看详解的两栏、分数大小和页数，列宽以「题号、空格和字号」一节为准。

## 最大题量的答案文档（每页 200 题、50 页）

```
finalbig pages=620 open=258s
```

- WPS 能打开，共 620 页，用了 258 秒。
- 当时电脑很忙，但没有同时记下处理器占用率；空闲时要多久没有测。
- **答案表沿用旧列宽，也没有题号**，和最终版式不完全相同，页数和用时只能参考。

## 行内分数的显示大小

从样张 `frac.pdf` 里读出：

| 文档里设置的字号 | WPS 实际显示 |
|---|---|
| 8.5 磅 | 6 磅 |
| 9 磅 | 6.5 磅 |
| 12 磅 | 8.5 磅 |

结论：详解里的分子分母设为 12 磅，显示出来接近 9 磅的正文。
