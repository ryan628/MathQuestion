# -*- coding: utf-8 -*-
"""question-generation 的 API 层验收包装：每条 TC 一个函数，真实调用 mvn 跑对应的 Java 测试类（JUnit 5）。
本项目是 Java 桌面应用，没有 HTTP 接口，API 层 = Exporter / QuestionGenerator / Grade 的方法级契约，
由 JUnit 实现；这里只是把 TC 编号与 Java 测试类对应起来并可重复执行。
注意：本机没有 Python，本文件在本机未执行过；执行入口是 pytest tests/api/question-generation。
"""
import subprocess
import functools
import pytest


@functools.lru_cache(maxsize=None)
def _run_mvn(test_class):
    """跑一个 Java 测试类，返回退出码（同一类只跑一次）。"""
    try:
        r = subprocess.run(["mvn", "-o", "-q", "test", "-Dtest=" + test_class], capture_output=True, text=True)
        print(r.stdout[-2000:])
        return r.returncode
    except Exception as e:  # 不抛异常，降级为失败码
        print("调用 mvn 失败:", e)
        return -1


@pytest.mark.tc_api_functional_001
def test_tc_api_functional_001():
    """TC-API-FUNCTIONAL-001 -> com.mathquestion.generator.GradeMixedQuizTest"""
    assert _run_mvn("com.mathquestion.generator.GradeMixedQuizTest") == 0

@pytest.mark.tc_api_functional_002
def test_tc_api_functional_002():
    """TC-API-FUNCTIONAL-002 -> com.mathquestion.generator.GradeMixedQuizTest"""
    assert _run_mvn("com.mathquestion.generator.GradeMixedQuizTest") == 0

@pytest.mark.tc_api_boundary_001
def test_tc_api_boundary_001():
    """TC-API-BOUNDARY-001 -> com.mathquestion.generator.QuestionGeneratorTest"""
    assert _run_mvn("com.mathquestion.generator.QuestionGeneratorTest") == 0
