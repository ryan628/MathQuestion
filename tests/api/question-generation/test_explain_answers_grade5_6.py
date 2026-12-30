# -*- coding: utf-8 -*-
"""
question-generation / explain-answers-grade5-6 分片的 TC-API 用例。
本项目没有 HTTP 接口，断言写在 JUnit 5 里；这里把 TC 编号对应到 Java 测试方法，通过 mvn 执行。

注意：本机没有 Python，本文件在本机未执行过；执行入口是 pytest tests/api/question-generation。
"""
import functools
import shutil
import subprocess
from pathlib import Path

import pytest

ROOT = Path(__file__).resolve().parents[3]
G56 = "com.mathquestion.generator.ExplainGrade5To6Test#"
MODEL = "com.mathquestion.model.ExplanationModelTest#"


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
        assert _run_mvn(m) == 0, m + " 没有通过"


@pytest.mark.tc_api_functional_001
def test_tc_api_functional_001():
    """TC-API-FUNCTIONAL-001 核对 24 种题型每道题都有详解（explain-answers-grade5-6）"""
    _check(G56 + "everyQuestionHasCorrectExplanation")


@pytest.mark.tc_api_functional_002
def test_tc_api_functional_002():
    """TC-API-FUNCTIONAL-002 核对 0.3×0.4 的详解（explain-answers-grade5-6）"""
    _check(G56 + "decimalMultiplication")


@pytest.mark.tc_api_functional_003
def test_tc_api_functional_003():
    """TC-API-FUNCTIONAL-003 核对步骤从本题出发并步步相接（explain-answers-grade5-6）"""
    _check(G56 + "everyQuestionHasCorrectExplanation")


@pytest.mark.tc_api_functional_004
def test_tc_api_functional_004():
    """TC-API-FUNCTIONAL-004 核对最后一步与答案相同且算得对（explain-answers-grade5-6）"""
    _check(G56 + "everyQuestionHasCorrectExplanation")


@pytest.mark.tc_api_functional_005
def test_tc_api_functional_005():
    """TC-API-FUNCTIONAL-005 核对 1/6＋1/3 的详解（explain-answers-grade5-6）
    每步的依据由第二个方法核对。"""
    _check(G56 + "fractionAddition", G56 + "fixedQuestionsMatchSpec")


@pytest.mark.tc_api_functional_006
def test_tc_api_functional_006():
    """TC-API-FUNCTIONAL-006 核对 20 种题型固定题目的依据和步骤（explain-answers-grade5-6）"""
    _check(G56 + "fixedQuestionsMatchSpec")


@pytest.mark.tc_api_functional_007
def test_tc_api_functional_007():
    """TC-API-FUNCTIONAL-007 核对依据列表与每步依据一致（explain-answers-grade5-6）"""
    _check(G56 + "everyQuestionHasCorrectExplanation")


@pytest.mark.tc_api_functional_008
def test_tc_api_functional_008():
    """TC-API-FUNCTIONAL-008 核对 x＋5＝20 的详解（explain-answers-grade5-6）"""
    _check(G56 + "oneStepEquation")


@pytest.mark.tc_api_functional_009
def test_tc_api_functional_009():
    """TC-API-FUNCTIONAL-009 核对随机方程两边的变化（explain-answers-grade5-6）
    第二个方法核对两种形式的方程都出现过。"""
    _check(G56 + "everyQuestionHasCorrectExplanation", G56 + "oneStepEquation")


@pytest.mark.tc_api_functional_010
def test_tc_api_functional_010():
    """TC-API-FUNCTIONAL-010 核对详解内容不能被外部改动（explain-answers-grade5-6）"""
    _check(MODEL + "explanationCannotBeChangedFromOutside")


@pytest.mark.tc_api_boundary_001
def test_tc_api_boundary_001():
    """TC-API-BOUNDARY-001 核对五道特殊数字题（explain-answers-grade5-6）"""
    _check(G56 + "specialNumbers")


@pytest.mark.tc_api_boundary_002
def test_tc_api_boundary_002():
    """TC-API-BOUNDARY-002 用独立计算器核对每一步（explain-answers-grade5-6）
    第一个方法先证明计算器能分出对错。"""
    _check(G56 + "checkerTellsRightFromWrong", G56 + "everyQuestionHasCorrectExplanation")


@pytest.mark.tc_api_boundary_003
def test_tc_api_boundary_003():
    """TC-API-BOUNDARY-003 核对化简步和去 0 步该有才有（explain-answers-grade5-6）"""
    _check(G56 + "simplifyStepsOnlyWhenNeeded")


@pytest.mark.tc_api_boundary_004
def test_tc_api_boundary_004():
    """TC-API-BOUNDARY-004 核对一到四年级题目没有详解（explain-answers-grade5-6）"""
    _check(G56 + "lowerGradesHaveNoExplanation", MODEL + "questionKeepsExplanation")


@pytest.mark.tc_api_idempotent_001
def test_tc_api_idempotent_001():
    """TC-API-IDEMPOTENT-001 核对同一种子两次的详解相同（explain-answers-grade5-6）"""
    _check(G56 + "sameSeedGivesSameExplanation")
