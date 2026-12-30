# -*- coding: utf-8 -*-
"""
question-generation / simplest-form-answers 分片的 TC-API 用例。
本项目没有 HTTP 接口，断言写在 JUnit 5 里；这里把 TC 编号对应到 Java 测试方法，通过 mvn 执行。

注意：本机没有 Python，本文件在本机未执行过；执行入口是 pytest tests/api/question-generation。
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
    """TC-API-FUNCTIONAL-001 核对化简比示例（simplest-form-answers）"""
    _check("SimplestAnswerTest#ratioExample")


@pytest.mark.tc_api_functional_002
def test_tc_api_functional_002():
    """TC-API-FUNCTIONAL-002 核对分数示例（simplest-form-answers）"""
    _check("SimplestAnswerTest#fractionExamples")


@pytest.mark.tc_api_functional_003
def test_tc_api_functional_003():
    """TC-API-FUNCTIONAL-003 核对合并同类项示例（simplest-form-answers）"""
    _check("SimplestAnswerTest#likeTermExamples")


@pytest.mark.tc_api_functional_004
def test_tc_api_functional_004():
    """TC-API-FUNCTIONAL-004 核对二次根式乘法示例（simplest-form-answers）"""
    _check("SimplestAnswerTest#radicalExamples")


@pytest.mark.tc_api_functional_005
def test_tc_api_functional_005():
    """TC-API-FUNCTIONAL-005 核对小数示例（simplest-form-answers）"""
    _check("SimplestAnswerTest#decimalExamples")


@pytest.mark.tc_api_functional_006
def test_tc_api_functional_006():
    """TC-API-FUNCTIONAL-006 独立验算 14 种题型的随机题（simplest-form-answers）"""
    _check("SimplestAnswerTest#randomQuestionsMatchIndependentResult")


@pytest.mark.tc_api_functional_007
def test_tc_api_functional_007():
    """TC-API-FUNCTIONAL-007 比较综合出题与单独练习的答案（simplest-form-answers）"""
    _check("SimplestAnswerTest#mixedPracticeUsesSameAnswers")


@pytest.mark.tc_api_functional_008
def test_tc_api_functional_008():
    """TC-API-FUNCTIONAL-008 核对答案文档中的等式（simplest-form-answers）"""
    _check("SimplestAnswerTest#answerDocumentShowsSimplestAnswers")


@pytest.mark.tc_api_functional_009
def test_tc_api_functional_009():
    """TC-API-FUNCTIONAL-009 比较算式与修改前的对照（simplest-form-answers）"""
    _check("BaselineCompareTest#expressionsMatchBaseline")


@pytest.mark.tc_api_functional_010
def test_tc_api_functional_010():
    """TC-API-FUNCTIONAL-010 比较带详解与不带详解的题目（simplest-form-answers）"""
    _check("BaselineCompareTest#explanationChoiceDoesNotChangeQuestions")


@pytest.mark.tc_api_boundary_001
def test_tc_api_boundary_001():
    """TC-API-BOUNDARY-001 抽查 133 种题型各 5000 道（simplest-form-answers）"""
    _check("SimplestAnswerTest#allTypesGiveSimplestAnswers")


@pytest.mark.tc_api_boundary_002
def test_tc_api_boundary_002():
    """TC-API-BOUNDARY-002 核对边界结果的写法（simplest-form-answers）"""
    _check("SimplestAnswerTest#boundaryResults")
