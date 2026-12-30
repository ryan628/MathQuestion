package com.mathquestion.generator;

import com.mathquestion.model.Explanation;
import com.mathquestion.model.Grade;
import com.mathquestion.model.Question;
import com.mathquestion.model.QuestionType;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/**
 * 原生 DOCX (OpenXML) 试卷与答案生成引擎 (支持单页与多页批量出题)
 * <p>
 * 严格遵循国内中小学试卷印刷排版权威规范：
 * - 标题：黑体 (SimHei)
 * - 副标题与考生信息：宋体 (SimSun)
 * - 算式数字、西文字母与符号：Times New Roman，正文字符：宋体 (SimSun)
 * - 分数运算：采用 Office OpenXML 标准 OMML (m:oMath / m:f) 规范上下真分式排版
 * - 乘方运算：右上角标准数学上标 (如 (-1)³、x²、2⁻¹)
 * 完美支持 Microsoft Word、WPS Office 等办公软件高质量显示与打印。
 */
public class DocxGenerator {

    /** 年级综合模式的副标题固定文案 */
    private static final String MIXED_SUB_TITLE = "全册综合";

    /** 带题号表格每格可用宽度（磅）= (列宽 2409 - 左边距 30) / 20 */
    private static final double NUMBERED_CELL_WIDTH = 118.95;
    /** 带题号时放不下所用的最小字号（半磅） */
    private static final int MIN_FONT_SIZE = 18;

    /** 详解里的分数，分母可以有根号，如 1/√2 */
    private static final Pattern EXPLANATION_FRACTION_PATTERN = Pattern.compile("([\\d\\w√±²³⁴⁵⁶⁷⁸⁹⁺⁻]+)/([\\d\\w√²³⁴⁵⁶⁷⁸⁹⁺⁻]+)");

    private static final Pattern FRACTION_PATTERN = Pattern.compile("([\\d\\w√±²³⁴⁵⁶⁷⁸⁹⁺⁻]+)/([\\d\\w²³⁴⁵⁶⁷⁸⁹⁺⁻]+)");

    /**
     * 生成口算题目 DOCX 文档 (单页便利重载)
     */
    public static void generateQuestionDocx(File outputFile, Grade grade, QuestionType type, List<Question> questions) throws IOException {
        List<List<Question>> pages = new ArrayList<>();
        pages.add(questions);
        generateQuestionDocxPages(outputFile, grade, type, pages);
    }

    /**
     * 生成口算题答案 DOCX 文档 (单页便利重载)
     */
    public static void generateAnswerDocx(File outputFile, Grade grade, QuestionType type, List<Question> questions) throws IOException {
        List<List<Question>> pages = new ArrayList<>();
        pages.add(questions);
        generateAnswerDocxPages(outputFile, grade, type, pages);
    }

    /**
     * 生成口算题目 DOCX 文档 (支持多页，每页独立标题与分页符)
     *
     * @param outputFile 目标文件
     * @param grade      学期
     * @param type       题型
     * @param pages      按页划分的题目列表集合
     * @throws IOException IO 异常
     */
    public static void generateQuestionDocxPages(File outputFile, Grade grade, QuestionType type, List<List<Question>> pages) throws IOException {
        generateQuestionDocxPages(outputFile, grade, type, pages, false);
    }

    /**
     * 生成口算题目 DOCX 文档 (支持多页，可指定年级综合模式)
     *
     * @param gradeMixed true 时标题为「X年级综合口算题」、副标题为「全册综合」，不读取 type
     */
    public static void generateQuestionDocxPages(File outputFile, Grade grade, QuestionType type, List<List<Question>> pages, boolean gradeMixed) throws IOException {
        generateQuestionDocxPages(outputFile, grade, type, pages, gradeMixed, false);
    }

    /**
     * 生成口算题目 DOCX 文档 (可指定是否带详解)
     *
     * @param withExplanation true 时试卷带题号
     */
    public static void generateQuestionDocxPages(File outputFile, Grade grade, QuestionType type, List<List<Question>> pages, boolean gradeMixed, boolean withExplanation) throws IOException {
        String mainTitle = gradeMixed ? grade.getMixedName() + "口算题" : grade.getTitleName() + "口算题";
        String baseSubTitle = gradeMixed ? MIXED_SUB_TITLE : type.getName();
        String studentInfo = "班级：__________    学号：________    姓名：__________    成绩：__________";

        String documentXml = buildMultiPageDocumentXml(mainTitle, baseSubTitle, studentInfo, pages, false, withExplanation);
        writeDocxZip(outputFile, documentXml);
    }

    /**
     * 生成口算题答案 DOCX 文档 (支持多页)
     *
     * @param outputFile 目标文件
     * @param grade      学期
     * @param type       题型
     * @param pages      按页划分的题目列表集合
     * @throws IOException IO 异常
     */
    public static void generateAnswerDocxPages(File outputFile, Grade grade, QuestionType type, List<List<Question>> pages) throws IOException {
        generateAnswerDocxPages(outputFile, grade, type, pages, false);
    }

    /**
     * 生成口算题答案 DOCX 文档 (支持多页，可指定年级综合模式)
     *
     * @param gradeMixed true 时标题为「X年级综合口算题答案」、副标题为「全册综合」，不读取 type
     */
    public static void generateAnswerDocxPages(File outputFile, Grade grade, QuestionType type, List<List<Question>> pages, boolean gradeMixed) throws IOException {
        generateAnswerDocxPages(outputFile, grade, type, pages, gradeMixed, false);
    }

    /**
     * 生成口算题答案 DOCX 文档 (可指定是否带详解)
     *
     * @param withExplanation true 时答案表带题号，表后写详解
     */
    public static void generateAnswerDocxPages(File outputFile, Grade grade, QuestionType type, List<List<Question>> pages, boolean gradeMixed, boolean withExplanation) throws IOException {
        String mainTitle = gradeMixed ? grade.getMixedName() + "口算题答案" : grade.getTitleName() + "口算题答案";
        String baseSubTitle = gradeMixed ? MIXED_SUB_TITLE : type.getName();

        String documentXml = buildMultiPageDocumentXml(mainTitle, baseSubTitle, null, pages, true, withExplanation);
        writeDocxZip(outputFile, documentXml);
    }

    /**
     * 写入标准 DOCX ZIP 包
     */
    private static void writeDocxZip(File outputFile, String documentXml) throws IOException {
        try (ZipOutputStream zos = new ZipOutputStream(new FileOutputStream(outputFile))) {
            // 1. [Content_Types].xml
            addZipEntry(zos, "[Content_Types].xml", buildContentTypesXml());

            // 2. _rels/.rels
            addZipEntry(zos, "_rels/.rels", buildPackageRelsXml());

            // 3. word/_rels/document.xml.rels
            addZipEntry(zos, "word/_rels/document.xml.rels", buildDocumentRelsXml());

            // 4. word/styles.xml
            addZipEntry(zos, "word/styles.xml", buildStylesXml());

            // 5. word/settings.xml
            addZipEntry(zos, "word/settings.xml", buildSettingsXml());

            // 6. word/document.xml
            addZipEntry(zos, "word/document.xml", documentXml);
        }
    }

    private static void addZipEntry(ZipOutputStream zos, String name, String content) throws IOException {
        ZipEntry entry = new ZipEntry(name);
        zos.putNextEntry(entry);
        zos.write(content.getBytes(StandardCharsets.UTF_8));
        zos.closeEntry();
    }

    /**
     * 构建多页 word/document.xml
     */
    public static String buildMultiPageDocumentXml(String mainTitle, String baseSubTitle, String studentInfo, List<List<Question>> pages, boolean isAnswer) {
        return buildMultiPageDocumentXml(mainTitle, baseSubTitle, studentInfo, pages, isAnswer, false);
    }

    /**
     * 构建多页 word/document.xml (可指定是否带详解)
     *
     * @param withExplanation true 时表格带题号，答案卷在表格后写详解；false 时表宽、列宽、字号与原来相同
     */
    public static String buildMultiPageDocumentXml(String mainTitle, String baseSubTitle, String studentInfo, List<List<Question>> pages, boolean isAnswer, boolean withExplanation) {
        StringBuilder sb = new StringBuilder();
        sb.append("<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>\n");
        sb.append("<w:document xmlns:w=\"http://schemas.openxmlformats.org/wordprocessingml/2006/main\"\n");
        sb.append("            xmlns:m=\"http://schemas.openxmlformats.org/officeDocument/2006/math\"\n");
        sb.append("            xmlns:r=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships\">\n");
        sb.append("  <w:body>\n");

        int totalPages = pages.size();

        for (int pIdx = 0; pIdx < totalPages; pIdx++) {
            List<Question> pageQuestions = pages.get(pIdx);
            int qCount = pageQuestions.size();

            // 如果不是第一页，插入标准分页符
            if (pIdx > 0) {
                sb.append("    <w:p>\n");
                sb.append("      <w:r><w:br w:type=\"page\"/></w:r>\n");
                sb.append("    </w:p>\n");
            }

            // 副标题文字 (多页时显示 "第 X 页")
            String subTitle = baseSubTitle;
            if (totalPages > 1) {
                subTitle = baseSubTitle + "（第 " + (pIdx + 1) + " 页 / 共 " + totalPages + " 页）";
            }

            // 根据每页题目数自适应排版高度与字号
            boolean isDense = qCount >= 80; // 80~100 题启用紧凑精美排版，确保 25 行优雅容纳在整整 1 页 A4 内
            int titleBefore = isDense ? 40 : 100;
            int titleAfter = isDense ? 30 : 60;
            int subBefore = isDense ? 20 : 40;
            int subAfter = isDense ? 30 : 80;
            int infoAfter = isDense ? 50 : 120;
            int trHeight = isDense ? 500 : 540;
            // 题目标题字号与算式字号适配 (19 half-points = 9.5pt 五号字，确保初中与小学较长算式 4 列绝不折行)
            int fontSize = isDense ? 19 : 22;
            if (withExplanation) fontSize = fitFontSize(pageQuestions, fontSize, isAnswer);
            int colWidth = withExplanation ? 2409 : 2256;

            // 1. 主标题 (SimHei)
            sb.append("    <w:p>\n");
            sb.append("      <w:pPr>\n");
            sb.append("        <w:jc w:val=\"center\"/>\n");
            sb.append("        <w:spacing w:before=\"").append(titleBefore).append("\" w:after=\"").append(titleAfter).append("\"/>\n");
            sb.append("      </w:pPr>\n");
            sb.append("      <w:r>\n");
            sb.append("        <w:rPr>\n");
            sb.append("          <w:rFonts w:ascii=\"SimHei\" w:eastAsia=\"SimHei\" w:hAnsi=\"SimHei\"/>\n");
            sb.append("          <w:b/>\n");
            sb.append("          <w:sz w:val=\"32\"/>\n");
            sb.append("          <w:szCs w:val=\"32\"/>\n");
            sb.append("        </w:rPr>\n");
            sb.append("        <w:t>").append(escapeXml(mainTitle)).append("</w:t>\n");
            sb.append("      </w:r>\n");
            sb.append("    </w:p>\n");

            // 2. 副标题 (SimSun)
            if (subTitle != null && !subTitle.isEmpty()) {
                sb.append("    <w:p>\n");
                sb.append("      <w:pPr>\n");
                sb.append("        <w:jc w:val=\"center\"/>\n");
                sb.append("        <w:spacing w:before=\"").append(subBefore).append("\" w:after=\"").append(subAfter).append("\"/>\n");
                sb.append("      </w:pPr>\n");
                sb.append("      <w:r>\n");
                sb.append("        <w:rPr>\n");
                sb.append("          <w:rFonts w:ascii=\"SimSun\" w:eastAsia=\"SimSun\" w:hAnsi=\"SimSun\"/>\n");
                sb.append("          <w:b/>\n");
                sb.append("          <w:sz w:val=\"22\"/>\n");
                sb.append("          <w:szCs w:val=\"22\"/>\n");
                sb.append("        </w:rPr>\n");
                sb.append("        <w:t>").append(escapeXml(subTitle)).append("</w:t>\n");
                sb.append("      </w:r>\n");
                sb.append("    </w:p>\n");
            }

            // 3. 学生信息栏 (SimSun)
            if (studentInfo != null && !studentInfo.isEmpty()) {
                sb.append("    <w:p>\n");
                sb.append("      <w:pPr>\n");
                sb.append("        <w:jc w:val=\"center\"/>\n");
                sb.append("        <w:spacing w:before=\"20\" w:after=\"").append(infoAfter).append("\"/>\n");
                sb.append("      </w:pPr>\n");
                sb.append("      <w:r>\n");
                sb.append("        <w:rPr>\n");
                sb.append("          <w:rFonts w:ascii=\"SimSun\" w:eastAsia=\"SimSun\" w:hAnsi=\"SimSun\"/>\n");
                sb.append("          <w:sz w:val=\"18\"/>\n");
                sb.append("          <w:szCs w:val=\"18\"/>\n");
                sb.append("        </w:rPr>\n");
                sb.append("        <w:t xml:space=\"preserve\">").append(escapeXml(studentInfo)).append("</w:t>\n");
                sb.append("      </w:r>\n");
                sb.append("    </w:p>\n");
            } else {
                sb.append("    <w:p>\n");
                sb.append("      <w:pPr><w:spacing w:before=\"20\" w:after=\"50\"/></w:pPr>\n");
                sb.append("    </w:p>\n");
            }

            // 4. 4 列表格主体
            sb.append("    <w:tbl>\n");
            sb.append("      <w:tblPr>\n");
            sb.append("        <w:tblW w:w=\"").append(withExplanation ? 9636 : 9026).append("\" w:type=\"dxa\"/>\n");
            sb.append("        <w:jc w:val=\"center\"/>\n");
            sb.append("        <w:tblBorders>\n");
            sb.append("          <w:top w:val=\"none\"/>\n");
            sb.append("          <w:left w:val=\"none\"/>\n");
            sb.append("          <w:bottom w:val=\"none\"/>\n");
            sb.append("          <w:right w:val=\"none\"/>\n");
            sb.append("          <w:insideH w:val=\"none\"/>\n");
            sb.append("          <w:insideV w:val=\"none\"/>\n");
            sb.append("        </w:tblBorders>\n");
            if (withExplanation) sb.append("        <w:tblLayout w:type=\"fixed\"/>\n");
            sb.append("        <w:tblCellMar>\n");
            sb.append("          <w:top w:w=\"10\" w:type=\"dxa\"/>\n");
            sb.append("          <w:bottom w:w=\"10\" w:type=\"dxa\"/>\n");
            sb.append("          <w:left w:w=\"30\" w:type=\"dxa\"/>\n");
            sb.append("          <w:right w:w=\"").append(withExplanation ? 0 : 30).append("\" w:type=\"dxa\"/>\n");
            sb.append("        </w:tblCellMar>\n");
            sb.append("      </w:tblPr>\n");
            sb.append("      <w:tblGrid>\n");
            for (int c = 0; c < 4; c++) {
                sb.append("        <w:gridCol w:w=\"").append(colWidth).append("\"/>\n");
            }
            sb.append("      </w:tblGrid>\n");

            int colCount = 4;
            for (int i = 0; i < qCount; i++) {
                if (i % colCount == 0) {
                    sb.append("      <w:tr>\n");
                    sb.append("        <w:trPr>\n");
                    sb.append("          <w:trHeight w:val=\"").append(trHeight).append("\" w:hRule=\"exact\"/>\n");
                    sb.append("        </w:trPr>\n");
                }

                Question q = pageQuestions.get(i);
                String text = isAnswer ? q.getFullEquation() : q.getExpression();

                sb.append("        <w:tc>\n");
                sb.append("          <w:tcPr>\n");
                sb.append("            <w:tcW w:w=\"").append(colWidth).append("\" w:type=\"dxa\"/>\n");
                if (withExplanation) {
                    sb.append("            <w:noWrap/>\n");
                    sb.append("            <w:vAlign w:val=\"center\"/>\n");
                } else {
                    sb.append("            <w:vAlign w:val=\"center\"/>\n");
                    sb.append("            <w:noWrap/>\n");
                }
                sb.append("          </w:tcPr>\n");
                sb.append("          <w:p>\n");
                sb.append("            <w:pPr>\n");
                sb.append("              <w:spacing w:before=\"0\" w:after=\"0\" w:line=\"240\" w:lineRule=\"auto\"/>\n");
                sb.append("            </w:pPr>\n");

                // 规范排版：分数渲染为上下真分式 (OMML)，其余算式采用 Times New Roman + 宋体
                if (withExplanation) appendNumberedCell(sb, numberText(i + 1, q), text, fontSize, isAnswer);
                else buildCellMathXml(sb, text, fontSize, isAnswer);

                sb.append("          </w:p>\n");
                sb.append("        </w:tc>\n");

                if (i % colCount == colCount - 1 || i == qCount - 1) {
                    if (i == qCount - 1 && i % colCount != colCount - 1) {
                        for (int fill = 0; fill < (colCount - 1 - (i % colCount)); fill++) {
                            sb.append("        <w:tc>\n");
                            sb.append("          <w:tcPr><w:tcW w:w=\"" + colWidth + "\" w:type=\"dxa\"/><w:noWrap/></w:tcPr>\n");
                            sb.append("          <w:p/>\n");
                            sb.append("        </w:tc>\n");
                        }
                    }
                    sb.append("      </w:tr>\n");
                }
            }

            sb.append("    </w:tbl>\n");
        }

        boolean hasSection = isAnswer && withExplanation;
        if (hasSection) appendExplanations(sb, pages);

        // 5. 页面设置：标准 A4 (11906 x 16838 twip)，上下 800 twip (约 14mm)，左右 1134 twip (约 20mm)
        sb.append("    <w:sectPr>\n");
        if (hasSection) sb.append("      <w:type w:val=\"nextPage\"/>\n");
        sb.append("      <w:pgSz w:w=\"11906\" w:h=\"16838\"/>\n");
        sb.append("      <w:pgMar w:top=\"800\" w:right=\"1134\" w:bottom=\"800\" w:left=\"1134\" w:header=\"720\" w:footer=\"720\" w:gutter=\"0\"/>\n");
        if (hasSection) sb.append("      <w:cols w:num=\"2\" w:space=\"400\" w:sep=\"1\"/>\n");
        sb.append("    </w:sectPr>\n");

        sb.append("  </w:body>\n");
        sb.append("</w:document>\n");
        return sb.toString();
    }

    /**
     * 构建表格单元格数学内容：支持分数上下真分式 (OMML) 与标准中考规范字体
     */
    public static void buildCellMathXml(StringBuilder sb, String text, int fontSize, boolean isAnswer) {
        if (!text.contains("/")) {
            // 普通算式，使用标准规范宋体 + Times New Roman (非加粗，工整清爽)
            sb.append("            <w:r>\n");
            sb.append("              <w:rPr>\n");
            sb.append("                <w:rFonts w:ascii=\"Times New Roman\" w:eastAsia=\"SimSun\" w:hAnsi=\"Times New Roman\" w:cs=\"Times New Roman\"/>\n");
            sb.append("                <w:sz w:val=\"").append(fontSize).append("\"/>\n");
            sb.append("                <w:szCs w:val=\"").append(fontSize).append("\"/>\n");
            if (isAnswer) {
                sb.append("                <w:color w:val=\"B22222\"/>\n");
            }
            sb.append("              </w:rPr>\n");
            sb.append("              <w:t xml:space=\"preserve\">").append(escapeXml(text)).append("</w:t>\n");
            sb.append("            </w:r>\n");
        } else {
            // 包含分数的算式，构建 OMML 数学对象，真上下分式排版
            sb.append("            <m:oMath>\n");
            Matcher m = FRACTION_PATTERN.matcher(text);
            int lastIdx = 0;
            while (m.find()) {
                if (m.start() > lastIdx) {
                    String part = text.substring(lastIdx, m.start());
                    appendOmmlRun(sb, part, fontSize, isAnswer);
                }
                String num = m.group(1);
                String den = m.group(2);
                sb.append("              <m:f>\n");
                sb.append("                <m:fPr><m:type m:val=\"bar\"/></m:fPr>\n");
                sb.append("                <m:num>\n");
                appendOmmlRun(sb, num, fontSize - 1, isAnswer);
                sb.append("                </m:num>\n");
                sb.append("                <m:den>\n");
                appendOmmlRun(sb, den, fontSize - 1, isAnswer);
                sb.append("                </m:den>\n");
                sb.append("              </m:f>\n");
                lastIdx = m.end();
            }
            if (lastIdx < text.length()) {
                String part = text.substring(lastIdx);
                appendOmmlRun(sb, part, fontSize, isAnswer);
            }
            sb.append("            </m:oMath>\n");
        }
    }

    private static void appendOmmlRun(StringBuilder sb, String text, int fontSize, boolean isAnswer) {
        sb.append("              <m:r>\n");
        sb.append("                <w:rPr>\n");
        sb.append("                  <w:rFonts w:ascii=\"Times New Roman\" w:eastAsia=\"SimSun\" w:hAnsi=\"Times New Roman\" w:cs=\"Times New Roman\"/>\n");
        sb.append("                  <w:sz w:val=\"").append(fontSize).append("\"/>\n");
        sb.append("                  <w:szCs w:val=\"").append(fontSize).append("\"/>\n");
        if (isAnswer) {
            sb.append("                  <w:color w:val=\"B22222\"/>\n");
        }
        sb.append("                </w:rPr>\n");
        sb.append("                <m:t xml:space=\"preserve\">").append(escapeXml(text)).append("</m:t>\n");
        sb.append("              </m:r>\n");
    }

    /** 题号，如 "12."；算式以数字开头时后面空一格，免得和算式连在一起 */
    private static String numberText(int number, Question q) {
        String expression = q.getExpression();
        boolean digit = !expression.isEmpty() && expression.charAt(0) >= '0' && expression.charAt(0) <= '9';
        return number + (digit ? ". " : ".");
    }

    /** 带题号的单元格：题号和算式靠左，题号为正体 */
    private static void appendNumberedCell(StringBuilder sb, String number, String text, int fontSize, boolean isAnswer) {
        if (!text.contains("/")) {
            appendTextRun(sb, number + text, fontSize, isAnswer, false);
            return;
        }
        sb.append("            <m:oMathPara><m:oMathParaPr><m:jc m:val=\"left\"/></m:oMathParaPr><m:oMath>\n");
        appendMathRun(sb, number, fontSize, isAnswer, true);
        Matcher m = FRACTION_PATTERN.matcher(text);
        int lastIdx = 0;
        while (m.find()) {
            if (m.start() > lastIdx) appendMathRun(sb, text.substring(lastIdx, m.start()), fontSize, isAnswer, false);
            appendFraction(sb, m.group(1), m.group(2), fontSize - 1, isAnswer, false);
            lastIdx = m.end();
        }
        if (lastIdx < text.length()) appendMathRun(sb, text.substring(lastIdx), fontSize, isAnswer, false);
        sb.append("            </m:oMath></m:oMathPara>\n");
    }

    /**
     * 详解段：先用一个很矮的空段落结束答案表那一节，再逐题写等式、依据和步骤
     */
    private static void appendExplanations(StringBuilder sb, List<List<Question>> pages) {
        sb.append("    <w:p><w:pPr><w:spacing w:before=\"0\" w:after=\"0\" w:line=\"20\" w:lineRule=\"exact\"/><w:sectPr>");
        sb.append("<w:pgSz w:w=\"11906\" w:h=\"16838\"/>");
        sb.append("<w:pgMar w:top=\"800\" w:right=\"1134\" w:bottom=\"800\" w:left=\"1134\" w:header=\"720\" w:footer=\"720\" w:gutter=\"0\"/>");
        sb.append("</w:sectPr></w:pPr></w:p>\n");
        for (int p = 0; p < pages.size(); p++) {
            List<Question> questions = pages.get(p);
            if (pages.size() > 1 && !questions.isEmpty()) {
                startParagraph(sb, true, 60, 0);
                appendTextRun(sb, "第 " + (p + 1) + " 页，第 1 ~ " + questions.size() + " 题", 21, false, true);
                sb.append("    </w:p>\n");
            }
            for (int i = 0; i < questions.size(); i++) {
                appendExplanation(sb, numberText(i + 1, questions.get(i)), questions.get(i));
            }
        }
    }

    /** 一道题的详解；除最后一段外都与下段同页，整题不拆开 */
    private static void appendExplanation(StringBuilder sb, String number, Question q) {
        Explanation e = q.getExplanation();
        startParagraph(sb, e != null, 60, 0);
        appendMixedText(sb, number + q.getFullEquation(), 19, true);
        sb.append("    </w:p>\n");
        if (e == null) {
            System.err.println("这道题没有详解，只写等式: " + q.getExpression());
            return;
        }
        startParagraph(sb, !e.steps().isEmpty(), 0, 200);
        appendMixedText(sb, "依据：" + String.join("；", e.bases()), 18, false);
        sb.append("    </w:p>\n");
        for (int i = 0; i < e.steps().size(); i++) {
            Explanation.Step step = e.steps().get(i);
            startParagraph(sb, i < e.steps().size() - 1, 0, 200);
            appendMixedText(sb, (char) ('①' + i) + " " + step.text() + "（" + step.basis() + "）", 18, false);
            sb.append("    </w:p>\n");
        }
    }

    private static void startParagraph(StringBuilder sb, boolean keepNext, int before, int indent) {
        sb.append("    <w:p><w:pPr>");
        if (keepNext) sb.append("<w:keepNext/>");
        sb.append("<w:keepLines/><w:spacing w:before=\"").append(before).append("\" w:after=\"0\"/>");
        if (indent > 0) sb.append("<w:ind w:left=\"").append(indent).append("\"/>");
        sb.append("</w:pPr>\n");
    }

    /** 中文夹算式：文字照常换行，只把每个分数做成小公式；分子分母写大一些，WPS 会缩小行内分数 */
    private static void appendMixedText(StringBuilder sb, String text, int fontSize, boolean red) {
        Matcher m = EXPLANATION_FRACTION_PATTERN.matcher(text);
        int lastIdx = 0;
        while (m.find()) {
            if (m.start() > lastIdx) appendTextRun(sb, text.substring(lastIdx, m.start()), fontSize, red, false);
            sb.append("            <m:oMath>\n");
            appendFraction(sb, m.group(1), m.group(2), 24, red, true);
            sb.append("            </m:oMath>\n");
            lastIdx = m.end();
        }
        if (lastIdx < text.length()) appendTextRun(sb, text.substring(lastIdx), fontSize, red, false);
    }

    private static void appendFraction(StringBuilder sb, String num, String den, int fontSize, boolean red, boolean upright) {
        sb.append("              <m:f><m:fPr><m:type m:val=\"bar\"/></m:fPr><m:num>\n");
        appendMathRun(sb, num, fontSize, red, upright);
        sb.append("              </m:num><m:den>\n");
        appendMathRun(sb, den, fontSize, red, upright);
        sb.append("              </m:den></m:f>\n");
    }

    /** 普通文字 */
    private static void appendTextRun(StringBuilder sb, String text, int fontSize, boolean red, boolean bold) {
        sb.append("            <w:r>");
        appendRunProperties(sb, fontSize, red, bold);
        sb.append("<w:t xml:space=\"preserve\">").append(escapeXml(text)).append("</w:t></w:r>\n");
    }

    /** 公式里的文字，upright 为 true 时用正体 */
    private static void appendMathRun(StringBuilder sb, String text, int fontSize, boolean red, boolean upright) {
        sb.append("                <m:r>");
        if (upright) sb.append("<m:rPr><m:nor/></m:rPr>");
        appendRunProperties(sb, fontSize, red, false);
        sb.append("<m:t xml:space=\"preserve\">").append(escapeXml(text)).append("</m:t></m:r>\n");
    }

    private static void appendRunProperties(StringBuilder sb, int fontSize, boolean red, boolean bold) {
        sb.append("<w:rPr><w:rFonts w:ascii=\"Times New Roman\" w:eastAsia=\"SimSun\" w:hAnsi=\"Times New Roman\" w:cs=\"Times New Roman\"/>");
        if (bold) sb.append("<w:b/>");
        if (red) sb.append("<w:color w:val=\"B22222\"/>");
        sb.append("<w:sz w:val=\"").append(fontSize).append("\"/><w:szCs w:val=\"").append(fontSize).append("\"/></w:rPr>");
    }

    /** 这一页最宽的一题放得下就用原字号，放不下整页用最小字号 */
    private static int fitFontSize(List<Question> questions, int baseSize, boolean isAnswer) {
        double widest = 0;
        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            widest = Math.max(widest, textWidth(numberText(i + 1, q) + (isAnswer ? q.getFullEquation() : q.getExpression())));
        }
        // 0.0001 用来抵消小数相加的误差
        return widest * baseSize / 2 <= NUMBERED_CELL_WIDTH + 0.0001 ? baseSize : MIN_FONT_SIZE;
    }

    /** 估算文字宽度，单位是一个汉字宽；分数按分子、分母中较宽的一个算 */
    private static double textWidth(String text) {
        Matcher m = FRACTION_PATTERN.matcher(text);
        double width = 0;
        int lastIdx = 0;
        while (m.find()) {
            width += plainWidth(text.substring(lastIdx, m.start())) + Math.max(plainWidth(m.group(1)), plainWidth(m.group(2)));
            lastIdx = m.end();
        }
        width += plainWidth(text.substring(lastIdx));
        if (text.contains("/")) {
            // 公式里运算符两侧有间隔
            for (int i = 0; i < text.length(); i++) {
                if ("＋－×÷＝·".indexOf(text.charAt(i)) >= 0) width += 0.5;
            }
        }
        return width;
    }

    private static double plainWidth(String text) {
        double width = 0;
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c >= 0x2E80) width += 1;
            else if (" .,:|it".indexOf(c) >= 0) width += 0.28;
            else if ("()[]s⁰¹²³⁴⁵⁶⁷⁸⁹⁺⁻⁽⁾ᵐⁿˣʸ".indexOf(c) >= 0) width += 0.34;
            else if ("×÷±√∛·°".indexOf(c) >= 0) width += 0.6;
            else if (c == 'm' || c == '%') width += 0.84;
            else width += 0.5;
        }
        return width;
    }

    private static String buildContentTypesXml() {
        return "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>\n" +
                "<Types xmlns=\"http://schemas.openxmlformats.org/package/2006/content-types\">\n" +
                "  <Default Extension=\"rels\" ContentType=\"application/vnd.openxmlformats-package.relationships+xml\"/>\n" +
                "  <Default Extension=\"xml\" ContentType=\"application/xml\"/>\n" +
                "  <Override PartName=\"/word/document.xml\" ContentType=\"application/vnd.openxmlformats-officedocument.wordprocessingml.document.main+xml\"/>\n" +
                "  <Override PartName=\"/word/styles.xml\" ContentType=\"application/vnd.openxmlformats-officedocument.wordprocessingml.styles+xml\"/>\n" +
                "  <Override PartName=\"/word/settings.xml\" ContentType=\"application/vnd.openxmlformats-officedocument.wordprocessingml.settings+xml\"/>\n" +
                "</Types>";
    }

    private static String buildPackageRelsXml() {
        return "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>\n" +
                "<Relationships xmlns=\"http://schemas.openxmlformats.org/package/2006/relationships\">\n" +
                "  <Relationship Id=\"rId1\" Type=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships/officeDocument\" Target=\"word/document.xml\"/>\n" +
                "</Relationships>";
    }

    private static String buildDocumentRelsXml() {
        return "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>\n" +
                "<Relationships xmlns=\"http://schemas.openxmlformats.org/package/2006/relationships\">\n" +
                "  <Relationship Id=\"rId1\" Type=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships/styles\" Target=\"styles.xml\"/>\n" +
                "  <Relationship Id=\"rId2\" Type=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships/settings\" Target=\"settings.xml\"/>\n" +
                "</Relationships>";
    }

    private static String buildSettingsXml() {
        return "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>\n" +
                "<w:settings xmlns:w=\"http://schemas.openxmlformats.org/wordprocessingml/2006/main\">\n" +
                "  <w:defaultTabStop w:val=\"720\"/>\n" +
                "  <w:characterSpacingControl w:val=\"doNotCompress\"/>\n" +
                "</w:settings>";
    }

    private static String buildStylesXml() {
        return "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>\n" +
                "<w:styles xmlns:w=\"http://schemas.openxmlformats.org/wordprocessingml/2006/main\">\n" +
                "  <w:docDefaults>\n" +
                "    <w:rPrDefault>\n" +
                "      <w:rPr>\n" +
                "        <w:rFonts w:ascii=\"Times New Roman\" w:eastAsia=\"SimSun\" w:hAnsi=\"Times New Roman\" w:cs=\"Times New Roman\"/>\n" +
                "        <w:sz w:val=\"20\"/>\n" +
                "        <w:szCs w:val=\"20\"/>\n" +
                "        <w:lang w:val=\"en-US\" w:eastAsia=\"zh-CN\" w:bidi=\"ar-SA\"/>\n" +
                "      </w:rPr>\n" +
                "    </w:rPrDefault>\n" +
                "    <w:pPrDefault>\n" +
                "      <w:pPr>\n" +
                "        <w:spacing w:line=\"240\" w:lineRule=\"auto\"/>\n" +
                "      </w:pPr>\n" +
                "    </w:pPrDefault>\n" +
                "  </w:docDefaults>\n" +
                "</w:styles>";
    }

    private static String escapeXml(String text) {
        if (text == null) return "";
        return text.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&apos;");
    }
}
