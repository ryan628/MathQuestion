# -*- coding: utf-8 -*-
"""
paper-export / docx-math-rendering 分片的 TC-API 用例。
本项目没有 HTTP 接口，断言写在 JUnit 5 里；这里把 TC 编号对应到 Java 测试方法，通过 mvn 执行。

注意：本机没有 Python，本文件在本机未执行过；执行入口是 pytest tests/api/paper-export。
"""
import functools
import shutil
import subprocess
from pathlib import Path

import pytest

ROOT = Path(__file__).resolve().parents[3]
PKG = "com.mathquestion.generator."


@functools.lru_cache(maxsize=None)
def _run_mvn(test_method):
    """跑一个「类#方法」，返回退出码（同一方法只跑一次）。"""
    code = -1
    try:
        mvn = shutil.which("mvn.cmd") or shutil.which("mvn")
        r = subprocess.run([mvn, "-o", "-q", "test", "-Dtest=" + test_method, "-Dsurefire.failIfNoSpecifiedTests=true"],
                           cwd=str(ROOT), capture_output=True, text=True, encoding="utf-8", errors="replace")
        code = r.returncode
        print(test_method, "退出码:", code)
        print(r.stdout[-2000:])
        print(r.stderr[-2000:])
    except Exception as e:  # 不抛异常，降级为失败码
        print("调用 mvn 失败:", test_method, repr(e))
    return code


def _check(*test_methods):
    for m in test_methods:
        assert _run_mvn(PKG + m) == 0, m + " 没有通过"


@pytest.mark.tc_api_functional_001
def test_tc_api_functional_001():
    """TC-API-FUNCTIONAL-001 普通算式写成普通文本（docx-math-rendering）
    第二个方法核对整份试卷与改动前逐字相同，试卷里因此没有答案的深红色。"""
    _check("ExportWithExplanationTest#paperMath", "NumberedTableTest#numberedAndPlainTablesFollowSpec")


@pytest.mark.tc_api_functional_002
def test_tc_api_functional_002():
    """TC-API-FUNCTIONAL-002 分数写成上下分式（docx-math-rendering）"""
    _check("ExportWithExplanationTest#paperMath")


@pytest.mark.tc_api_functional_003
def test_tc_api_functional_003():
    """TC-API-FUNCTIONAL-003 分数前后的文字顺序不变（docx-math-rendering）"""
    _check("ExportWithExplanationTest#paperMath")


@pytest.mark.tc_api_functional_004
def test_tc_api_functional_004():
    """TC-API-FUNCTIONAL-004 答案表的普通等式为深红（docx-math-rendering）"""
    _check("ExportWithExplanationTest#plainEquationColors")


@pytest.mark.tc_api_functional_005
def test_tc_api_functional_005():
    """TC-API-FUNCTIONAL-005 详解的普通等式为深红且依据和步骤为黑色（docx-math-rendering）"""
    _check("ExportWithExplanationTest#plainEquationColors")


@pytest.mark.tc_api_functional_006
def test_tc_api_functional_006():
    """TC-API-FUNCTIONAL-006 答案表的分子分母为深红（docx-math-rendering）"""
    _check("ExportWithExplanationTest#fractionColors")


@pytest.mark.tc_api_functional_007
def test_tc_api_functional_007():
    """TC-API-FUNCTIONAL-007 详解等式的分子分母为深红且步骤的为黑色（docx-math-rendering）"""
    _check("ExportWithExplanationTest#fractionColors")


@pytest.mark.tc_api_boundary_001
def test_tc_api_boundary_001():
    """TC-API-BOUNDARY-001 紧凑排版下一题两个分数（docx-math-rendering）"""
    _check("ExportWithExplanationTest#compactFractions")


@pytest.mark.tc_api_boundary_002
def test_tc_api_boundary_002():
    """TC-API-BOUNDARY-002 同一页混排时颜色互不影响（docx-math-rendering）"""
    _check("ExportWithExplanationTest#fractionColors")
