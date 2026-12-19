package com.mathquestion.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Grade 年级综合名称测试。
 * covers: SC-25, SC-27（综合名称来源）
 */
class GradeTest {

    private static final String[] YEAR_NAMES = {"一", "二", "三", "四", "五", "六", "七", "八", "九"};

    @Test
    @DisplayName("TC-API-BOUNDARY-001 十八个学期综合名称与上下册一致/paper-export/answer-export")
    void testMixedNameCoversAllEighteenTerms() {
        for (Grade g : Grade.values()) {
            String expected = YEAR_NAMES[g.getYear() - 1] + "年级综合";
            assertEquals(expected, g.getMixedName(), g.name() + " 的综合名称不对");
        }
        // 上册、下册同一年级结果相同
        assertEquals("七年级综合", Grade.GRADE7_TERM1.getMixedName());
        assertEquals("七年级综合", Grade.GRADE7_TERM2.getMixedName());
        assertEquals(18, Grade.values().length);
    }
}
