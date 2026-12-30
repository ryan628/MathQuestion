# -*- coding: utf-8 -*-
"""
paper-export / answer-explanation-export 分片的 TC-API 用例。
本项目没有 HTTP 接口，断言写在 JUnit 5 里；这里把 TC 编号对应到 Java 测试方法，通过 mvn 执行。

注意：本机没有 Python，本文件在本机未执行过；执行入口是 pytest tests/api/paper-export。
MaxSizeExportTest 里名字带 InWps 的方法需要本机装有 WPS，没有则失败。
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
    """TC-API-FUNCTIONAL-001 答案表在前、详解在后（answer-explanation-export）"""
    _check("ExplanationSectionTest#sectionFollowsSpec")


@pytest.mark.tc_api_functional_002
def test_tc_api_functional_002():
    """TC-API-FUNCTIONAL-002 仍是一个答案文件且文件名不变（answer-explanation-export）"""
    _check("ExportWithExplanationTest#fileNamesStayTheSame")


@pytest.mark.tc_api_functional_003
def test_tc_api_functional_003():
    """TC-API-FUNCTIONAL-003 WPS 中详解从新的一页开始（answer-explanation-export）"""
    _check("MaxSizeExportTest#explanationStartsOnNewPageInWps")


@pytest.mark.tc_api_functional_004
def test_tc_api_functional_004():
    """TC-API-FUNCTIONAL-004 每页题号都从 1 到 20（answer-explanation-export）"""
    _check("ExportWithExplanationTest#exportsPaperAndAnswerWithMatchingNumbers")


@pytest.mark.tc_api_functional_005
def test_tc_api_functional_005():
    """TC-API-FUNCTIONAL-005 三处都写明第几页（answer-explanation-export）"""
    _check("ExportWithExplanationTest#exportsPaperAndAnswerWithMatchingNumbers")


@pytest.mark.tc_api_functional_006
def test_tc_api_functional_006():
    """TC-API-FUNCTIONAL-006 凭页码和题号只能找到一道题（answer-explanation-export）"""
    _check("ExportWithExplanationTest#pageAndNumberFindOneQuestion")


@pytest.mark.tc_api_functional_007
def test_tc_api_functional_007():
    """TC-API-FUNCTIONAL-007 三页时按页分组（answer-explanation-export）"""
    _check("ExplanationSectionTest#groupedByPage")


@pytest.mark.tc_api_functional_008
def test_tc_api_functional_008():
    """TC-API-FUNCTIONAL-008 详解里的分数上下排（answer-explanation-export）"""
    _check("ExplanationSectionTest#fractionsAreStacked")


@pytest.mark.tc_api_functional_009
def test_tc_api_functional_009():
    """TC-API-FUNCTIONAL-009 详解里的乘方用上标（answer-explanation-export）"""
    _check("ExplanationSectionTest#powersUseSuperscript")


@pytest.mark.tc_api_functional_010
def test_tc_api_functional_010():
    """TC-API-FUNCTIONAL-010 只导试卷时与原来相同（answer-explanation-export）"""
    _check("NumberedTableTest#numberedAndPlainTablesFollowSpec")


@pytest.mark.tc_api_functional_011
def test_tc_api_functional_011():
    """TC-API-FUNCTIONAL-011 同时导答案时与原来相同（answer-explanation-export）"""
    _check("NumberedTableTest#numberedAndPlainTablesFollowSpec")


@pytest.mark.tc_api_functional_012
def test_tc_api_functional_012():
    """TC-API-FUNCTIONAL-012 一万道详解能生成（answer-explanation-export）"""
    _check("MaxSizeExportTest#tenThousandExplanationsExport")


@pytest.mark.tc_api_functional_013
def test_tc_api_functional_013():
    """TC-API-FUNCTIONAL-013 最大题量的文档能在 WPS 打开（answer-explanation-export）"""
    _check("MaxSizeExportTest#maxSizeDocumentsOpenInWps")


@pytest.mark.tc_api_functional_014
def test_tc_api_functional_014():
    """TC-API-FUNCTIONAL-014 一百题沿用紧凑排版（answer-explanation-export）"""
    _check("NumberedTableTest#hundredQuestionsStayCompact")


@pytest.mark.tc_api_functional_015
def test_tc_api_functional_015():
    """TC-API-FUNCTIONAL-015 等式、依据、步骤依次排列（answer-explanation-export）"""
    _check("ExplanationSectionTest#questionLayout")


@pytest.mark.tc_api_functional_016
def test_tc_api_functional_016():
    """TC-API-FUNCTIONAL-016 等式深红，依据和步骤黑色（answer-explanation-export）"""
    _check("ExplanationSectionTest#questionLayout")


@pytest.mark.tc_api_functional_017
def test_tc_api_functional_017():
    """TC-API-FUNCTIONAL-017 详解分两栏（answer-explanation-export）"""
    _check("ExplanationSectionTest#twoColumns")


@pytest.mark.tc_api_functional_018
def test_tc_api_functional_018():
    """TC-API-FUNCTIONAL-018 先左后右，一题不拆开（answer-explanation-export）"""
    _check("ExplanationSectionTest#questionLayout", "MaxSizeExportTest#questionsStayInOneColumnInWps")


@pytest.mark.tc_api_boundary_001
def test_tc_api_boundary_001():
    """TC-API-BOUNDARY-001 分数题的题号为正体并靠左（answer-explanation-export）"""
    _check("NumberedTableTest#fractionCellsKeepUprightNumber")


@pytest.mark.tc_api_boundary_002
def test_tc_api_boundary_002():
    """TC-API-BOUNDARY-002 只有一页时不写组标题（answer-explanation-export）"""
    _check("ExplanationSectionTest#singlePageHasNoGroupTitle")


@pytest.mark.tc_api_boundary_003
def test_tc_api_boundary_003():
    """TC-API-BOUNDARY-003 只传详解不导答案时没有题号（answer-explanation-export）"""
    _check("ExportWithExplanationTest#explanationNeedsAnswerExport")


@pytest.mark.tc_api_boundary_004
def test_tc_api_boundary_004():
    """TC-API-BOUNDARY-004 原签名等价于不带详解（answer-explanation-export）"""
    _check("ExportWithExplanationTest#oldSignaturesMeanNoExplanation")


@pytest.mark.tc_api_boundary_005
def test_tc_api_boundary_005():
    """TC-API-BOUNDARY-005 顶点坐标题只缩小答案表（answer-explanation-export）"""
    _check("NumberedTableTest#onlyWidePagesShrink")


@pytest.mark.tc_api_boundary_006
def test_tc_api_boundary_006():
    """TC-API-BOUNDARY-006 宽度刚好放得下和刚好放不下（answer-explanation-export）"""
    _check("NumberedTableTest#widthLimitIsExact")


@pytest.mark.tc_api_boundary_007
def test_tc_api_boundary_007():
    """TC-API-BOUNDARY-007 二百题仍是每行四题（answer-explanation-export）"""
    _check("NumberedTableTest#twoHundredQuestionsKeepFourColumns")


@pytest.mark.tc_api_boundary_008
def test_tc_api_boundary_008():
    """TC-API-BOUNDARY-008 其他最长的题型不缩小（answer-explanation-export）"""
    _check("NumberedTableTest#otherLongQuestionsKeepSize")


@pytest.mark.tc_api_boundary_009
def test_tc_api_boundary_009():
    """TC-API-BOUNDARY-009 二百题在 WPS 里不折行不裁切（answer-explanation-export）"""
    _check("MaxSizeExportTest#numberedCellsStayOnOneLineInWps")


@pytest.mark.tc_api_boundary_010
def test_tc_api_boundary_010():
    """TC-API-BOUNDARY-010 一百题的试卷正好一页（answer-explanation-export）"""
    _check("MaxSizeExportTest#hundredQuestionsFitOnePageInWps")


@pytest.mark.tc_api_boundary_011
def test_tc_api_boundary_011():
    """TC-API-BOUNDARY-011 字号按页分别判断（answer-explanation-export）"""
    _check("NumberedTableTest#onlyWidePagesShrink")


@pytest.mark.tc_api_boundary_012
def test_tc_api_boundary_012():
    """TC-API-BOUNDARY-012 不到 80 题时原字号也不折行（answer-explanation-export）"""
    _check("MaxSizeExportTest#smallPagesKeepBaseSizeInWps")


@pytest.mark.tc_api_exception_001
def test_tc_api_exception_001():
    """TC-API-EXCEPTION-001 某道题没有详解时仍能导出（answer-explanation-export）"""
    _check("ExplanationSectionTest#questionWithoutExplanationKeepsEquation")


@pytest.mark.tc_api_exception_002
def test_tc_api_exception_002():
    """TC-API-EXCEPTION-002 带详解导出时目录建不了（answer-explanation-export）"""
    _check("ExportWithExplanationTest#reportsDirectoryFailure")
