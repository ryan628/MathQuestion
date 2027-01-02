package com.mathquestion.generator;

import com.mathquestion.model.Grade;
import com.mathquestion.model.Question;
import com.mathquestion.model.QuestionType;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * 试卷导出引擎 (仅保留并生成标准 Word 排版 口算题.docx)
 */
public class Exporter {

    public static final String DEFAULT_EXPORT_DIR = resolveDefaultExportDir();

    private static String resolveDefaultExportDir() {
        String os = System.getProperty("os.name", "").toLowerCase();
        if (os.contains("win")) {
            return "C:\\口算题";
        }
        return new File(System.getProperty("user.home"), "口算题").getAbsolutePath();
    }

    /**
     * 导出结果集封装
     */
    public record ExportResult(
            File questionDocx,
            File answerDocx,
            int totalPages,
            int totalQuestions
    ) {}

    /**
     * 单页题目导出便捷重载（默认不导出答案）
     */
    public static ExportResult export(File targetDir, Grade grade, QuestionType type, List<Question> questions) throws IOException {
        return export(targetDir, grade, type, questions, false);
    }

    /**
     * 单页题目导出便捷重载
     */
    public static ExportResult export(File targetDir, Grade grade, QuestionType type, List<Question> questions, boolean exportAnswer) throws IOException {
        List<List<Question>> pages = new ArrayList<>();
        pages.add(questions);
        return exportPages(targetDir, grade, type, pages, exportAnswer);
    }

    /**
     * 多页题目导出核心方法（默认不导出答案）
     */
    public static ExportResult exportPages(File targetDir, Grade grade, QuestionType type, List<List<Question>> pages) throws IOException {
        return exportPages(targetDir, grade, type, pages, false);
    }

    /**
     * 多页题目导出核心方法
     *
     * @param targetDir    目标目录
     * @param grade        学期
     * @param type         题型
     * @param pages        按页组织的题目列表集合
     * @param exportAnswer 是否同时导出答案文档
     * @return 导出的文件路径与统计数据
     * @throws IOException 文件写入异常
     */
    public static ExportResult exportPages(File targetDir, Grade grade, QuestionType type, List<List<Question>> pages, boolean exportAnswer) throws IOException {
        return exportPages(targetDir, grade, type, pages, exportAnswer, false);
    }

    /**
     * 多页题目导出核心方法（可指定年级综合模式）
     *
     * @param gradeMixed true 时文件名前缀与文档标题按「X年级综合」，不读取 type
     */
    public static ExportResult exportPages(File targetDir, Grade grade, QuestionType type, List<List<Question>> pages, boolean exportAnswer, boolean gradeMixed) throws IOException {
        return exportPages(targetDir, grade, type, pages, exportAnswer, gradeMixed, false);
    }

    /**
     * 多页题目导出核心方法（可指定是否带详解）
     *
     * @param withExplanation true 时试卷和答案带题号，答案表后面写详解；不导出答案时不起作用
     */
    public static ExportResult exportPages(File targetDir, Grade grade, QuestionType type, List<List<Question>> pages, boolean exportAnswer, boolean gradeMixed, boolean withExplanation) throws IOException {
        boolean explain = exportAnswer && withExplanation;
        if (!targetDir.exists()) {
            boolean created = targetDir.mkdirs();
            if (!created && !targetDir.exists()) {
                throw new IOException("无法创建输出目录: " + targetDir.getAbsolutePath());
            }
        }

        String prefix;
        if (gradeMixed && grade != null) {
            prefix = grade.getMixedName() + "_";
        } else {
            prefix = (grade != null && grade.getDisplayName() != null && !grade.getDisplayName().isEmpty())
                    ? grade.getDisplayName() + "_"
                    : "";
        }
        File questionDocx = new File(targetDir, prefix + "口算题.docx");
        DocxGenerator.generateQuestionDocxPages(questionDocx, grade, type, pages, gradeMixed, explain);

        File answerDocx = null;
        if (exportAnswer) {
            answerDocx = new File(targetDir, prefix + "答案.docx");
            DocxGenerator.generateAnswerDocxPages(answerDocx, grade, type, pages, gradeMixed, explain);
        }

        int totalCount = 0;
        for (List<Question> page : pages) {
            totalCount += page.size();
        }

        return new ExportResult(questionDocx, answerDocx, pages.size(), totalCount);
    }

    public static void main(String[] args) {
        try {
            File dir = new File(DEFAULT_EXPORT_DIR);
            QuestionGenerator gen = new QuestionGenerator();
            List<Question> qs = gen.generateBatch(QuestionType.G1T1_1, 100);
            ExportResult res = export(dir, Grade.GRADE1_TERM1, QuestionType.G1T1_1, qs);
            System.out.println("成功导出到: " + res.questionDocx().getAbsolutePath());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
