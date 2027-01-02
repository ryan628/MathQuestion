package com.mathquestion.generator;

import com.mathquestion.model.Grade;
import com.mathquestion.model.Question;
import com.mathquestion.model.QuestionType;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipFile;

import static org.junit.jupiter.api.Assertions.*;

/**
 * 与增加详解前的版本作对照：算式不变、不带详解的文档不变。
 * <p>
 * 对照文件由没改过答案写法的代码生成，不能用改后的代码重新生成。
 * 只有带 -Dbaseline.write=true 且文件不存在时才写，已有的文件从不覆盖。
 */
class BaselineCompareTest {

    static final Path DIR = Path.of("src", "test", "resources", "baseline");
    private static final Path EXPRESSIONS = DIR.resolve("expressions.tsv");
    private static final long SEED = 20261230L;
    private static final int COUNT = 200;

    /** 三组固定题目：{每页题数, 页数} */
    static final int[][] DOC_GROUPS = {{20, 1}, {20, 3}, {100, 1}};

    /** 算式和答案写死，不受出题和答案写法改动的影响 */
    private static final String[][] FIXED = {
            {"3＋5＝", "8"}, {"3.82－2.07＝", "1.75"}, {"1/6＋1/3＝", "1/2"}, {"(-7)＋3＝", "-4"},
            {"a³·a⁴＝", "a⁷"}, {"(x＋5)²＝", "x²＋10x＋25"}, {"√12＝", "2√3"}, {"2⁻¹＝", "1/2"},
            {"4 : 8 化简＝", "1:2"}, {"tan30°＝", "√3/3"}, {"y＝(x－1)²＋3 顶点＝", "(1,3)"}, {"3/4×12＝", "9"},
            {"(-2)³＝", "-8"}, {"±√121＝", "±11"}, {"x＋5＝20", "x＝15"}, {"(1/2＋1/4)×12＝", "9"},
            {"200的50%＝", "100"}, {"63÷9＝", "7"}, {"(a²/b)÷(a/b)＝", "a"}, {"45＋30－12＝", "63"}
    };

    @BeforeAll
    static void writeBaselineWhenAsked() throws IOException {
        if (!Boolean.getBoolean("baseline.write")) return;
        Files.createDirectories(DIR);
        if (Files.notExists(EXPRESSIONS)) {
            StringBuilder sb = new StringBuilder("#\t" + SEED + "\t" + COUNT + "\n");
            for (QuestionType type : QuestionType.values()) {
                for (Question q : new QuestionGenerator(SEED).generateBatch(type, COUNT)) {
                    sb.append(type.name()).append('\t').append(q.getExpression()).append('\n');
                }
            }
            Files.writeString(EXPRESSIONS, sb, StandardCharsets.UTF_8);
        }
        for (int[] g : DOC_GROUPS) {
            Path tmp = Files.createTempDirectory("baseline");
            Exporter.ExportResult r = Exporter.exportPages(tmp.toFile(), Grade.GRADE5_TERM1, QuestionType.G5T1_2, fixedPages(g[0], g[1]), true);
            writeIfAbsent(docFile(g, "paper"), documentXml(r.questionDocx()));
            writeIfAbsent(docFile(g, "answer"), documentXml(r.answerDocx()));
            Files.delete(r.questionDocx().toPath());
            Files.delete(r.answerDocx().toPath());
            Files.delete(tmp);
        }
    }

    @Test
    @DisplayName("固定题目导出的文档与改动前的对照相同/paper-export")
    void baselineFilesMatchCurrentCode(@TempDir Path tempDir) throws IOException {
        for (int[] g : DOC_GROUPS) {
            File dir = tempDir.resolve(g[0] + "x" + g[1]).toFile();
            Exporter.ExportResult r = Exporter.exportPages(dir, Grade.GRADE5_TERM1, QuestionType.G5T1_2, fixedPages(g[0], g[1]), true);
            assertEquals(readBaseline(docFile(g, "paper")), documentXml(r.questionDocx()), "试卷与对照不同: " + docFile(g, "paper"));
            assertEquals(readBaseline(docFile(g, "answer")), documentXml(r.answerDocx()), "答案与对照不同: " + docFile(g, "answer"));
        }
    }

    /** covers: SC-87 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-009 比较算式与修改前的对照/question-generation/simplest-form-answers")
    void expressionsMatchBaseline() throws IOException {
        String[] lines = readBaseline(EXPRESSIONS).split("\n");
        String[] head = lines[0].split("\t");
        long seed = Long.parseLong(head[1]);
        int count = Integer.parseInt(head[2]);
        assertTrue(count > 0, "对照的题数应大于 0");

        Map<String, List<String>> expected = new LinkedHashMap<>();
        for (int i = 1; i < lines.length; i++) {
            int tab = lines[i].indexOf('\t');
            expected.computeIfAbsent(lines[i].substring(0, tab), k -> new ArrayList<>()).add(lines[i].substring(tab + 1));
        }
        assertEquals(133, expected.size(), "对照应含 133 种题型");
        assertEquals(133, QuestionType.values().length);

        for (QuestionType type : QuestionType.values()) {
            List<String> old = expected.get(type.name());
            assertNotNull(old, "对照里没有题型: " + type);
            assertEquals(count, old.size(), "对照题数不对: " + type);
            List<Question> now = new QuestionGenerator(seed).generateBatch(type, count);
            assertEquals(count, now.size(), "题数不对: " + type);
            for (int i = 0; i < count; i++) {
                assertEquals(old.get(i), now.get(i).getExpression(), type + " 第 " + (i + 1) + " 题的算式变了");
            }
        }
    }

    /** covers: SC-87；出题没有「详解」开关，勾选只在导出时传入，所以每次出题后接着导出 */
    @Test
    @DisplayName("TC-API-FUNCTIONAL-010 比较带详解与不带详解的题目/question-generation/simplest-form-answers")
    void explanationChoiceDoesNotChangeQuestions(@TempDir Path tmp) throws Exception {
        int types = 0;
        for (QuestionType type : QuestionType.values()) {
            if (type.getGrade().getYear() < 5) continue;
            types++;
            List<List<String>> with = questionsAroundExport(tmp, type, true), without = questionsAroundExport(tmp, type, false);
            assertEquals(with, without, type.name());
        }
        assertEquals(57, types);
    }

    /** 出 100 道、导出、再出 100 道；返回导出前、导出后、再出的三组完整等式 */
    private static List<List<String>> questionsAroundExport(Path tmp, QuestionType type, boolean explanation) throws Exception {
        QuestionGenerator gen = new QuestionGenerator(87L);
        List<Question> questions = gen.generateBatch(type, 100);
        List<String> before = questions.stream().map(q -> q.getExpression() + "|" + q.getAnswer()).toList();
        Exporter.exportPages(tmp.toFile(), type.getGrade(), type, List.of(questions), true, false, explanation);
        List<String> after = questions.stream().map(q -> q.getExpression() + "|" + q.getAnswer()).toList();
        assertEquals(before, after, type + " 导出后题目变了");
        return List.of(before, after, gen.generateBatch(type, 100).stream().map(q -> q.getExpression() + "|" + q.getAnswer()).toList());
    }

    /** 按页循环使用固定题目 */
    static List<List<Question>> fixedPages(int perPage, int pageCount) {
        List<List<Question>> pages = new ArrayList<>();
        for (int p = 0; p < pageCount; p++) {
            List<Question> page = new ArrayList<>();
            for (int i = 0; i < perPage; i++) {
                String[] f = FIXED[(p + i) % FIXED.length];
                page.add(new Question(f[0], f[1]));
            }
            pages.add(page);
        }
        return pages;
    }

    static Path docFile(int[] group, String kind) {
        return DIR.resolve("doc-" + group[0] + "x" + group[1] + "-" + kind + ".xml");
    }

    /** 检出时换行可能被 git 换成 CRLF，比较前统一成 LF */
    static String readBaseline(Path file) throws IOException {
        assertTrue(Files.exists(file), "缺少对照文件: " + file);
        return Files.readString(file, StandardCharsets.UTF_8).replace("\r\n", "\n");
    }

    static String documentXml(File docx) throws IOException {
        try (ZipFile zip = new ZipFile(docx); InputStream in = zip.getInputStream(zip.getEntry("word/document.xml"))) {
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        }
    }

    private static void writeIfAbsent(Path file, String content) throws IOException {
        if (Files.notExists(file)) Files.writeString(file, content, StandardCharsets.UTF_8);
    }
}
