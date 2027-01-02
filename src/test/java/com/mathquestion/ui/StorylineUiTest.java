package com.mathquestion.ui;

import static com.mathquestion.ui.MainViewMixedModeUiTest.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

import java.awt.Desktop;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.prefs.Preferences;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

import com.mathquestion.generator.DocxReader;
import com.mathquestion.generator.DocxReader.Detail;
import com.mathquestion.generator.DocxReader.Run;
import com.mathquestion.generator.SimplestAnswerTest;
import com.mathquestion.model.Grade;
import com.mathquestion.model.QuestionType;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DialogPane;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TabPane;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.stage.Stage;
import javafx.stage.Window;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.testfx.api.FxRobot;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * 两条流程用例（paper-generation-flow、desktop-paper-flow）里界面可验的部分（TestFX 操作真实窗口）。
 * 每个用例用自己的临时目录作保存目录，结束后恢复偏好设置。
 * 「打开试卷 / 文件夹」不真的启动 Word：把目标临时移走再点按钮，从软件的提示里核对它要打开的是哪个路径。
 */
@ExtendWith(ApplicationExtension.class)
class StorylineUiTest {

    private static final String PREF_KEY = "custom_output_dir";
    private static final String HINT = "五年级起支持";
    private static final String COUNT_RANGE = "每页题目数请输入 1 到 200 之间的正整数！";
    private static final String PAGE_RANGE = "出题页数请输入 1 到 50 之间的正整数！";
    private static final String NOT_NUMBER = "请输入合法的数字！";
    private static final String TENS = "整十整百数乘一位数";
    private static final String OPEN_PAPER = "📄 在 Word 中打开试卷 (DOCX)";
    private static final String OPEN_FOLDER = "📂 打开文件所在文件夹";

    private Stage stage;
    private Path tempDir;
    private String originalPref;

    /** @Start 先于 @BeforeEach 执行，保存目录要在构造 MainView 之前改好 */
    @Start
    void start(Stage stage) throws Exception {
        this.stage = stage;
        originalPref = prefs().get(PREF_KEY, null);
        tempDir = Files.createTempDirectory("mq-ui-story");
        saveDirPref(tempDir);

        Scene scene = new Scene(new MainView(stage), 880, 620);
        scene.getStylesheets().add(MainView.class.getResource("/css/style.css").toExternalForm());
        stage.setScene(scene);
        stage.setX(20);
        stage.setY(20);
        stage.setAlwaysOnTop(true);
        stage.show();
        stage.toFront();
        stage.requestFocus();
    }

    @AfterEach
    void cleanUp() throws Exception {
        if (originalPref == null) prefs().remove(PREF_KEY);
        else prefs().put(PREF_KEY, originalPref);
        prefs().flush();
        // 可能有子目录，从里往外删
        try (Stream<Path> all = Files.walk(tempDir)) {
            for (Path p : all.sorted(Comparator.reverseOrder()).toList()) {
                if (!p.toFile().delete()) p.toFile().deleteOnExit();
            }
        }
    }

    private static Preferences prefs() {
        return Preferences.userNodeForPackage(MainView.class);
    }

    private static void saveDirPref(Path dir) throws Exception {
        prefs().put(PREF_KEY, dir.toString());
        prefs().flush();
    }

    // ---------- 操作 ----------

    /** 重新构造界面，代表关掉软件再打开 */
    private void restart(FxRobot robot) {
        robot.interact(() -> stage.getScene().setRoot(new MainView(stage)));
        assertHome(robot);
    }

    private static void assertHome(FxRobot robot) {
        assertTrue(waitUntil(robot, () -> onHomePage(robot), 5000), "应在首页" + describeScreen(robot));
    }

    private static void assertTypePage(FxRobot robot, String term) {
        assertTrue(waitUntil(robot, () -> hasLabel(robot, "请选择题型 — " + term), 5000), "应在题型页 " + term + describeScreen(robot));
    }

    private static void open(FxRobot robot, String grade, String term, String type) {
        assertHome(robot);
        clickCardButton(robot, grade, term);
        // 首页消失后题型页可能还没显示出来，先等按钮出现
        assertTrue(waitUntil(robot, () -> !buttonsWithText(robot, type).isEmpty(), 5000), "没有题型 " + type + describeScreen(robot));
        clickButton(robot, type);
        assertInputPage(robot);
    }

    private static void openMixed(FxRobot robot, String grade) {
        assertHome(robot);
        clickCardButton(robot, grade, "年级综合");
        assertInputPage(robot);
        assertTrue(hasLabel(robot, grade + "综合"), describeScreen(robot));
    }

    private static void openGrade3(FxRobot robot) {
        open(robot, "三年级", "上 册", TENS);
    }

    private static void openGrade5(FxRobot robot) {
        open(robot, "五年级", "上 册", "两位小数加法口算");
    }

    private static void assertInputPage(FxRobot robot) {
        assertTrue(waitUntil(robot, () -> !buttonsWithText(robot, "确  定").isEmpty(), 5000), "应在参数输入页" + describeScreen(robot));
    }

    /** 单学期的输入页或结果页：显示学期和题型，没有综合的痕迹 */
    private static void assertSingle(FxRobot robot, String term, String type) {
        assertTrue(hasLabel(robot, term) && hasLabel(robot, type), "应显示 " + term + " " + type + describeScreen(robot));
        assertTrue(buttonsWithText(robot, "关闭年级综合").isEmpty(), "单学期不应有「关闭年级综合」");
        assertFalse(anyLabelContains(robot, "综合"), "不应出现「综合」" + describeScreen(robot));
    }

    private static boolean anyLabelContains(FxRobot robot, String part) {
        return robot.lookup(".label").queryAllAs(Label.class).stream().anyMatch(l -> l.getText() != null && l.getText().contains(part));
    }

    private static CheckBox check(FxRobot robot, String text) {
        List<CheckBox> found = robot.lookup(".check-box").queryAllAs(CheckBox.class).stream().filter(c -> text.equals(c.getText())).toList();
        assertEquals(1, found.size(), "应有一个「" + text + "」勾选框" + describeScreen(robot));
        return found.get(0);
    }

    private static CheckBox answer(FxRobot robot) {
        return check(robot, "同时导出答案");
    }

    private static CheckBox explanation(FxRobot robot) {
        return check(robot, "详解");
    }

    private static void click(FxRobot robot, Node node) {
        robot.clickOn(node);
        robot.interact(() -> { });
    }

    private static void setAnswer(FxRobot robot, boolean on) {
        if (answer(robot).isSelected() != on) click(robot, answer(robot));
        assertEquals(on, answer(robot).isSelected(), "「同时导出答案」是否勾选");
    }

    private static void checkBoth(FxRobot robot) {
        setAnswer(robot, true);
        if (!explanation(robot).isSelected()) click(robot, explanation(robot));
        assertChoices(robot, true, true, true);
    }

    private static void assertChoices(FxRobot robot, boolean answerOn, boolean enabled, boolean selected) {
        assertEquals(answerOn, answer(robot).isSelected(), "「同时导出答案」是否勾选");
        assertEquals(!enabled, explanation(robot).isDisabled(), "「详解」是否灰色");
        assertEquals(selected, explanation(robot).isSelected(), "「详解」是否勾选");
    }

    /** 题量框在上，页数框在下 */
    private static List<TextField> fields(FxRobot robot) {
        List<TextField> list = new ArrayList<>(robot.lookup(".text-field-classic").queryAllAs(TextField.class));
        assertEquals(2, list.size(), describeScreen(robot));
        list.sort(Comparator.comparingDouble(f -> f.localToScene(0, 0).getY()));
        return list;
    }

    private static void fill(FxRobot robot, String count, String pages) {
        List<TextField> list = fields(robot);
        robot.interact(() -> {
            list.get(0).setText(count);
            list.get(1).setText(pages);
        });
    }

    private static void assertFilled(FxRobot robot, String count, String pages) {
        assertEquals(List.of(count, pages), fields(robot).stream().map(TextField::getText).toList(), "题量、页数应保留上次填的值");
    }

    private static boolean onResultPage(FxRobot robot) {
        return !buttonsWithText(robot, "🏠 返回主菜单").isEmpty();
    }

    private static void generate(FxRobot robot, int count, int pages) {
        fill(robot, "" + count, "" + pages);
        clickButton(robot, "确  定");
        assertTrue(waitUntil(robot, () -> onResultPage(robot), 60_000), "应进入结果页" + describeScreen(robot));
        assertSpec(robot, count, pages);
    }

    private static void assertSpec(FxRobot robot, int count, int pages) {
        assertTrue(hasLabel(robot, "每页 " + count + " 题 × 共 " + pages + " 页"), describeScreen(robot));
        assertTrue(hasLabel(robot, "共计: " + count * pages + " 道题目"), describeScreen(robot));
    }

    private static void backHome(FxRobot robot) {
        clickButton(robot, "🏠 返回主菜单");
        assertHome(robot);
    }

    private void pressEscape(FxRobot robot) {
        // 换页后旧按钮可能还占着焦点，等焦点落到当前页
        assertTrue(waitUntil(robot, () -> {
            Node owner = stage.getScene().getFocusOwner();
            return owner != null && owner.getScene() == stage.getScene();
        }, 3000), "页面没有焦点，收不到按键");
        robot.type(KeyCode.ESCAPE);
        robot.interact(() -> { });
    }

    private static Window dialog(FxRobot robot) {
        for (Window w : robot.listWindows()) {
            if (w.isShowing() && w.getScene() != null && w.getScene().getRoot() instanceof DialogPane) return w;
        }
        return null;
    }

    /** 读出提示文字并关掉 */
    private static String closeAlert(FxRobot robot) {
        AtomicReference<Window> ref = new AtomicReference<>();
        assertTrue(waitUntil(robot, () -> {
            ref.set(dialog(robot));
            return ref.get() != null;
        }, 10_000), "应弹出提示" + describeScreen(robot));
        String text = ((DialogPane) ref.get().getScene().getRoot()).getContentText();
        robot.interact(() -> ref.get().hide());
        assertTrue(waitUntil(robot, () -> dialog(robot) == null, 3000), "提示应已关闭");
        return text;
    }

    /** 填错后点「确 定」：有提示，关掉后仍在输入页，没有新文件 */
    private void assertRejected(FxRobot robot, String count, String pages, String message) {
        List<String> before = files();
        fill(robot, count, pages);
        clickButton(robot, "确  定");
        assertEquals(message, closeAlert(robot), count + " 题 " + pages + " 页");
        assertInputPage(robot);
        assertFalse(onResultPage(robot));
        assertEquals(before, files(), "不应生成文件");
    }

    /**
     * 核对按钮要打开的路径：先把目标移走，点按钮后软件提示打不开并写出路径，再移回来。
     * 没有验证系统真的把文件打开。
     */
    private static void assertOpens(FxRobot robot, String button, File target) throws Exception {
        assertTrue(target.exists(), "目标应存在: " + target);
        Path moved = target.toPath().resolveSibling(target.getName() + ".moved");
        Files.move(target.toPath(), moved);
        try {
            clickButton(robot, button);
            String text = closeAlert(robot);
            assertTrue(text.startsWith("打开失败: "), text);
            assertTrue(text.endsWith("\n请手动访问: " + target.getAbsolutePath()), text);
            assertTrue(onResultPage(robot), "关掉提示后应仍在结果页");
        } finally {
            Files.move(moved, target.toPath());
        }
    }

    // ---------- 文件 ----------

    private List<String> files() {
        String[] names = tempDir.toFile().list();
        Arrays.sort(names);
        return List.of(names);
    }

    private void clearDir() {
        for (File f : tempDir.toFile().listFiles()) assertTrue(f.delete(), "清理失败: " + f);
    }

    private File paper(String prefix) {
        return file(prefix + "_口算题.docx");
    }

    private File answerDoc(String prefix) {
        return file(prefix + "_答案.docx");
    }

    private File file(String name) {
        File f = tempDir.resolve(name).toFile();
        assertTrue(f.exists(), "缺少文件 " + name + "，现有 " + files());
        return f;
    }

    /** 目录里恰好是这些学期的试卷和答案 */
    private void assertPaperAndAnswer(String... prefixes) {
        assertEquals(Stream.of(prefixes).flatMap(p -> Stream.of(p + "_口算题.docx", p + "_答案.docx")).sorted().toList(), files());
    }

    private void assertPaperOnly(String prefix) {
        assertEquals(List.of(prefix + "_口算题.docx"), files());
    }

    /** 结果页写出的文件名和路径与实际文件一致 */
    private static void assertShownPath(FxRobot robot, File f) {
        assertTrue(f.exists(), "文件不存在: " + f);
        assertTrue(anyLabelContains(robot, f.getName()), describeScreen(robot));
        assertTrue(hasLabel(robot, "保存路径: " + f.getAbsolutePath()), "结果页应显示 " + f + describeScreen(robot));
    }

    private static String docText(File f) throws Exception {
        return DocxReader.text(DocxReader.parse(f).getDocumentElement());
    }

    /** 主标题、副标题各占一段，逐字比较 */
    private static void assertTitles(File f, String title, String... subtitles) throws Exception {
        List<String> paragraphs = DocxReader.all(DocxReader.parse(f).getDocumentElement(), "w:p").stream().map(DocxReader::text).toList();
        assertTrue(paragraphs.contains(title), f.getName() + " 缺主标题 " + title);
        for (String s : subtitles) assertTrue(paragraphs.contains(s), f.getName() + " 缺副标题 " + s);
    }

    private static boolean numbered(String text) {
        return text.matches("(?s)\\d+\\.(?!\\d).*");
    }

    private static void assertPlain(File f, int count) throws Exception {
        List<String> cells = DocxReader.cellTexts(f);
        assertEquals(count, cells.size(), f.getName());
        assertTrue(cells.stream().noneMatch(StorylineUiTest::numbered), "不应带题号: " + f.getName());
        assertFalse(docText(f).contains("依据："), "不应带详解: " + f.getName());
    }

    /** 带详解的试卷和答案：三处题号、题目一致，按页分组，最后一步就是答案 */
    private List<Detail> assertExplained(String prefix, int count, int pages) throws Exception {
        List<String> questions = DocxReader.cellTexts(paper(prefix)), table = DocxReader.cellTexts(answerDoc(prefix));
        Document doc = DocxReader.parse(answerDoc(prefix));
        List<Detail> details = DocxReader.details(doc);
        assertEquals(count * pages, questions.size());
        assertEquals(count * pages, table.size());
        assertEquals(count * pages, details.size());
        for (int i = 0; i < details.size(); i++) {
            Detail d = details.get(i);
            assertTrue(questions.get(i).startsWith((i % count + 1) + "."), questions.get(i));
            assertTrue(table.get(i).startsWith(questions.get(i)) && table.get(i).length() > questions.get(i).length(), table.get(i));
            assertEquals(table.get(i), d.equation());
            assertEquals(i / count + 1, d.page());
            assertTrue(d.bases().length() > 3 && !d.steps().isEmpty(), "没有详解: " + d.equation());
            assertTrue(d.steps().get(d.steps().size() - 1).contains("＝" + result(d.equation()) + "（"), "最后一步应得出答案: " + d.equation() + " " + d.steps());
        }
        List<String> groups = new ArrayList<>();
        for (int p = 1; pages > 1 && p <= pages; p++) groups.add("第 " + p + " 页，第 1 ~ " + count + " 题");
        assertEquals(groups, DocxReader.groupTitles(doc));
        assertEquals("nextPage", DocxReader.attr(doc.getDocumentElement(), "w:type", "w:val"), "详解应另起一页");
        return details;
    }

    /** 最后一个「＝」后面的答案 */
    private static String result(String equation) {
        return equation.substring(equation.lastIndexOf('＝') + 1);
    }

    // ---------- 预览 ----------

    /**
     * 预览里的一道题
     *
     * @param text      文字，分数读成「分子/分母」
     * @param fractions 分数个数
     * @param stacked   每个分数都是分子在上、分母在下
     * @param fills     各段文字的颜色
     * @param parts     各段文字
     */
    private record Item(String text, int fractions, boolean stacked, List<Paint> fills, List<String> parts) {}

    private record Preview(String title, List<String> tabs, List<List<Item>> questions, List<List<Item>> answers) {
        List<String> questionTexts() {
            return questions.stream().flatMap(List::stream).map(Item::text).toList();
        }

        List<String> answerTexts() {
            return answers.stream().flatMap(List::stream).map(Item::text).toList();
        }
    }

    /** 打开预览，逐页读两个页签，再关掉 */
    private static Preview preview(FxRobot robot, int count, int pages) {
        clickButton(robot, "👁 实时预览题目");
        AtomicReference<Stage> ref = new AtomicReference<>();
        assertTrue(waitUntil(robot, () -> {
            if (dialog(robot) instanceof Stage s && s.getTitle() != null && s.getTitle().startsWith("题目与答案实时预览")) ref.set(s);
            return ref.get() != null;
        }, 10_000), "应弹出预览窗口");
        try {
            Parent root = ref.get().getScene().getRoot();
            TabPane tabs = (TabPane) root.lookup(".tab-pane");
            ComboBox<?> pager = (ComboBox<?>) root.lookup(".combo-box");
            assertEquals(pages > 1, pager != null, "多页时才有页码选择");
            if (pager != null) assertEquals(pages, pager.getItems().size());
            List<List<Item>> questions = new ArrayList<>(), answers = new ArrayList<>();
            for (int p = 0; p < pages; p++) {
                int page = p;
                if (pager != null) robot.interact(() -> pager.getSelectionModel().select(page));
                questions.add(readTab(robot, root, tabs, 0));
                answers.add(readTab(robot, root, tabs, 1));
                assertEquals(count, questions.get(p).size());
                assertEquals(count, answers.get(p).size());
                for (int i = 0; i < count; i++) {
                    String q = questions.get(p).get(i).text(), a = answers.get(p).get(i).text();
                    assertTrue(a.startsWith(q) && a.length() > q.length(), "参考答案应是完整等式: " + q + " | " + a);
                    assertFalse(numbered(q) || numbered(a), "预览不应有题号: " + a);
                }
            }
            assertTrue(root.lookupAll(".label").stream().noneMatch(n -> n instanceof Label l && l.getText() != null && l.getText().contains("依据：")), "预览不应有详解");
            return new Preview(ref.get().getTitle(), tabs.getTabs().stream().map(t -> t.getText()).toList(), questions, answers);
        } finally {
            robot.interact(() -> ref.get().hide());
        }
    }

    private static List<Item> readTab(FxRobot robot, Parent root, TabPane tabs, int tab) {
        robot.interact(() -> tabs.getSelectionModel().select(tab));
        List<Item> list = new ArrayList<>();
        robot.interact(() -> {
            root.applyCss();
            root.layout();
            Parent grid = (Parent) ((ScrollPane) tabs.getTabs().get(tab).getContent()).getContent();
            for (Node n : grid.getChildrenUnmodifiable()) list.add(readItem(n));
        });
        return list;
    }

    private static Item readItem(Node node) {
        List<Paint> fills = new ArrayList<>();
        List<String> parts = new ArrayList<>();
        StringBuilder text = new StringBuilder();
        int fractions = 0;
        boolean stacked = true;
        for (Node n : node instanceof HBox box ? box.getChildren() : List.of(node)) {
            if (n instanceof VBox f) {
                Label top = (Label) f.getChildren().get(0), bottom = (Label) f.getChildren().get(f.getChildren().size() - 1);
                fractions++;
                stacked &= bottom.getBoundsInParent().getMinY() >= top.getBoundsInParent().getMaxY();
                text.append(top.getText()).append('/').append(bottom.getText());
                for (Label l : List.of(top, bottom)) {
                    fills.add(l.getTextFill());
                    parts.add(l.getText());
                }
            } else {
                Label l = (Label) n;
                text.append(l.getText());
                fills.add(l.getTextFill());
                parts.add(l.getText());
            }
        }
        return new Item(text.toString(), fractions, stacked, fills, parts);
    }

    /** 分数都上下排，没有用斜杠写的分数 */
    private static void assertStacked(Item item) {
        assertTrue(item.fractions() > 0 && item.stacked(), "分数应上下排: " + item.text());
        assertTrue(item.parts().stream().noneMatch(s -> s.contains("/")), "不应有斜杠: " + item.parts());
    }

    private static void assertRed(Item item) {
        assertFalse(item.fills().isEmpty());
        for (Paint p : item.fills()) assertEquals(Color.web("#C00000"), p, item.text());
    }

    /** 预览与文档逐题相同；withNumber 时文档每页从 1 编号 */
    private static void assertSameAsDocument(List<String> shown, File docx, int count, boolean withNumber) throws Exception {
        List<String> cells = DocxReader.cellTexts(docx);
        assertEquals(shown.size(), cells.size(), docx.getName());
        for (int i = 0; i < cells.size(); i++) {
            String cell = cells.get(i);
            if (withNumber) {
                String number = (i % count + 1) + ".";
                assertTrue(cell.startsWith(number), cell);
                cell = cell.substring(number.length()).stripLeading();
            }
            assertEquals(shown.get(i), cell, docx.getName() + " 第 " + (i + 1) + " 题");
        }
    }

    /** 都是整十整百数乘一位数 */
    private static void assertTens(List<String> questions) {
        for (String q : questions) {
            Matcher m = Pattern.compile("(\\d+)×([1-9])＝").matcher(q);
            assertTrue(m.matches() && Integer.parseInt(m.group(1)) % 10 == 0, "不属于" + TENS + ": " + q);
        }
    }

    // ---------- 综合模式 ----------

    /** 屏幕上没有该年级的任何题型名 */
    private static void assertNoTypeName(FxRobot robot, Grade term1, Grade term2) {
        for (String name : typeNames(term1, term2)) assertFalse(anyLabelContains(robot, name), "不应出现题型名 " + name + describeScreen(robot));
    }

    private static List<String> typeNames(Grade... terms) {
        List<String> names = Stream.of(terms).flatMap(g -> QuestionType.getByGrade(g).stream()).map(QuestionType::getName).toList();
        assertTrue(names.size() >= 3, "题型名单不应为空");
        return names;
    }

    /** 七年级上册的题只有数字，或是「3a＋-2a＝」这样的合并同类项；下册的题都带其他字母式 */
    private static boolean grade7Term1(String question) {
        return !question.matches(".*[a-z].*") || question.matches("-?\\d+a＋-?\\d+a＝");
    }

    /** 退出综合后按三年级上册单题型出题，处处是单学期写法 */
    private Preview generateGrade3AfterMixed(FxRobot robot) throws Exception {
        openGrade3(robot);
        assertSingle(robot, "三年级第一学期", TENS);
        List<String> before = files();
        generate(robot, 20, 1);
        assertSingle(robot, "三年级第一学期", TENS);
        List<String> added = files().stream().filter(f -> !before.contains(f)).toList();
        assertFalse(added.isEmpty());
        assertTrue(added.stream().allMatch(f -> f.startsWith("三年级上册_")), "不应有综合文件: " + added);
        assertShownPath(robot, paper("三年级上册"));
        Preview p = preview(robot, 20, 1);
        assertTens(p.questionTexts());
        return p;
    }

    /** 保存目录换成一个建不出来的位置：上一级是普通文件 */
    private Path blockOutputDir(FxRobot robot) throws Exception {
        Path dir = tempDir.resolve("blocked").resolve("out");
        Files.createDirectories(dir);
        saveDirPref(dir);
        restart(robot);
        Files.delete(dir);
        Files.delete(dir.getParent());
        Files.createFile(dir.getParent());
        return dir;
    }

    private void assertExportFails(FxRobot robot, Path dir) {
        fill(robot, "20", "1");
        clickButton(robot, "确  定");
        assertEquals("导出文件失败: 无法创建输出目录: " + dir.toFile().getAbsolutePath(), closeAlert(robot));
        assertInputPage(robot);
        assertFalse(onResultPage(robot));
        assertEquals(List.of("blocked"), files(), "不应有残留文件");
        assertTrue(Files.isRegularFile(dir.getParent()));
    }

    // ========== 中小学口算试卷出卷与导出主线（paper-generation-flow） ==========

    /** covers: S1 ~ S7；「更改目录」的系统选择框和真正打开 Word 不在本用例内 */
    @Test
    @DisplayName("STC-MAIN-001 单学期全程走通/paper-generation-flow")
    void paperFlowSingleTerm(FxRobot robot) throws Exception {
        // S1 首页 9 张卡片
        List<Integer> counts = new ArrayList<>();
        for (String g : List.of("一年级", "二年级", "三年级", "四年级", "五年级", "六年级", "七年级", "八年级", "九年级")) {
            List<Label> name = labelsWithText(robot, g);
            assertEquals(1, name.size(), g);
            List<String> texts = name.get(0).getParent().getChildrenUnmodifiable().stream().map(n -> ((Label) n).getText()).toList();
            Matcher m = Pattern.compile("\\((\\d+) 种题型\\)").matcher(texts.get(1));
            assertTrue(m.matches(), texts.toString());
            counts.add(Integer.parseInt(m.group(1)));
        }
        assertEquals(List.of(17 + 15, 12 + 7), counts.subList(0, 2));
        assertEquals(133, counts.stream().mapToInt(i -> i).sum(), "题型总数");
        clickCardButton(robot, "三年级", "上 册");
        assertTypePage(robot, "三年级上册");

        // S2 三列题型，没有其他学期的
        List<Button> types = new ArrayList<>(robot.lookup(".type-button").queryAllAs(Button.class));
        assertEquals(new HashSet<>(typeNames(Grade.GRADE3_TERM1)), new HashSet<>(types.stream().map(Button::getText).toList()));
        assertEquals(typeNames(Grade.GRADE3_TERM1).size(), types.size());
        assertEquals(Set.of(0, 1, 2), new HashSet<>(types.stream().map(GridPane::getColumnIndex).toList()), "应为三列");
        clickButton(robot, TENS);
        assertInputPage(robot);

        // S3
        assertSingle(robot, "三年级第一学期", TENS);
        fill(robot, "20", "2");
        assertTrue(hasLabel(robot, "📊 共计: 40 道题（共 2 页，每页 20 题）"), describeScreen(robot));
        setAnswer(robot, true);

        // S4
        generate(robot, 20, 2);
        assertNull(dialog(robot), "不应有弹窗");

        // S5
        assertPaperAndAnswer("三年级上册");
        File paper = paper("三年级上册"), answer = answerDoc("三年级上册");
        String[] subtitles = {TENS + "（第 1 页 / 共 2 页）", TENS + "（第 2 页 / 共 2 页）"};
        assertTitles(paper, "三年级第一学期口算题", subtitles);
        assertTitles(answer, "三年级第一学期口算题答案", subtitles);
        assertTrue(docText(paper).contains("班级："));
        assertFalse(docText(answer).contains("班级："));
        for (File f : List.of(paper, answer)) {
            Element root = DocxReader.parse(f).getDocumentElement();
            assertFalse(DocxReader.text(root).contains("综合"));
            assertEquals("11906", DocxReader.attr(root, "w:pgSz", "w:w"));
            assertEquals("16838", DocxReader.attr(root, "w:pgSz", "w:h"));
            List<Element> rows = DocxReader.all(root, "w:tr");
            assertEquals(10, rows.size());
            for (Element row : rows) assertEquals(4, DocxReader.all(row, "w:tc").size());
            List<Element> borders = DocxReader.all(root, "w:tblBorders");
            assertEquals(2, borders.size());
            for (Element b : borders) {
                List<Element> sides = DocxReader.all(b, "*");
                assertEquals(6, sides.size());
                for (Element side : sides) assertEquals("none", side.getAttribute("w:val"));
            }
        }
        List<Element> cells = DocxReader.all(DocxReader.parse(answer).getDocumentElement(), "w:tc");
        assertEquals(40, cells.size());
        for (Element cell : cells) {
            List<Run> runs = DocxReader.runs(cell);
            assertFalse(runs.isEmpty());
            for (Run r : runs) assertEquals("B22222", r.color());
        }

        // S6，以及 S5→S6：路径、题目与文件一致
        assertSingle(robot, "三年级第一学期", TENS);
        assertShownPath(robot, paper);
        assertShownPath(robot, answer);
        Preview p = preview(robot, 20, 2);
        assertEquals("题目与答案实时预览 - " + TENS, p.title());
        assertEquals(2, p.tabs().size());
        assertTrue(p.tabs().get(0).startsWith("试卷题目") && p.tabs().get(1).startsWith("参考答案"), p.tabs().toString());
        assertNotEquals(p.questionTexts().subList(0, 20), p.questionTexts().subList(20, 40), "切页后内容应刷新");
        assertTens(p.questionTexts());
        for (String s : p.answerTexts()) {
            String[] n = s.split("[×＝]");
            assertEquals(Integer.parseInt(n[0]) * Integer.parseInt(n[1]), Integer.parseInt(n[2]), s);
        }
        assertSameAsDocument(p.questionTexts(), paper, 20, false);
        assertSameAsDocument(p.answerTexts(), answer, 20, false);

        // S7，以及 S6→S7：要打开的就是结果页显示的路径
        assertOpens(robot, OPEN_PAPER, paper);
        assertOpens(robot, OPEN_FOLDER, tempDir.toFile());
        assertPaperAndAnswer("三年级上册");
        assertSingle(robot, "三年级第一学期", TENS);
    }

    /** covers: S1 ~ S7；真正打开 Word 不在本用例内 */
    @Test
    @DisplayName("STC-MAIN-002 六年级和九年级各出一份带详解的试卷/paper-generation-flow")
    void paperFlowWithExplanation(FxRobot robot) throws Exception {
        String ratio = "化简比与求比值口算", trig = "特殊角三角函数口算";
        clickCardButton(robot, "六年级", "上 册");
        assertTypePage(robot, "六年级上册");
        clickButton(robot, ratio);
        assertInputPage(robot);
        assertSingle(robot, "六年级第一学期", ratio);
        assertChoices(robot, false, false, false);
        assertFalse(hasLabel(robot, HINT));
        click(robot, answer(robot));
        assertChoices(robot, true, true, false);
        click(robot, explanation(robot));
        assertChoices(robot, true, true, true);
        generate(robot, 20, 2);
        assertPaperAndAnswer("六年级上册");
        for (Detail d : assertExplainedRound(robot, "六年级上册", ratio)) {
            String equation = d.equation().substring(d.equation().indexOf('.') + 1).stripLeading();
            int eq = equation.lastIndexOf('＝');
            assertEquals(SimplestAnswerTest.solve(equation.substring(0, eq + 1)), equation.substring(eq + 1), equation);
        }

        // 第二轮：勾选仍在
        backHome(robot);
        open(robot, "九年级", "上 册", trig);
        assertSingle(robot, "九年级第一学期", trig);
        assertChoices(robot, true, true, true);
        generate(robot, 20, 2);
        Map<String, String> origins = Map.of(
                "sin30°", "直角三角形中，30° 角所对的直角边是斜边的一半，所以 sin30°＝1/2",
                "cos60°", "60° 角的邻边就是 30° 角的对边，是斜边的一半，所以 cos60°＝1/2",
                "tan45°", "等腰直角三角形的两条直角边相等，所以 tan45°＝1",
                "sin45°", "等腰直角三角形两条直角边为 1 时，斜边为 √2，所以 sin45°＝1/√2＝√2/2",
                "cos45°", "等腰直角三角形两条直角边为 1 时，斜边为 √2，所以 cos45°＝1/√2＝√2/2",
                "cos30°", "30° 角的对边为 1 时，斜边为 2，邻边为 √3，所以 cos30°＝√3/2",
                "tan60°", "60° 角的邻边为 1 时，斜边为 2，对边为 √3，所以 tan60°＝√3",
                "tan30°", "30° 角的对边为 1 时，斜边为 2，邻边为 √3，所以 tan30°＝1/√3＝√3/3");
        int fractions = 0;
        for (Detail d : assertExplainedRound(robot, "九年级上册", trig)) {
            String name = d.equation().substring(d.equation().indexOf('.') + 1, d.equation().indexOf('＝')).strip();
            assertTrue(origins.containsKey(name), d.equation());
            assertTrue(String.join("", d.steps()).contains(origins.get(name)), name + " 应写明来历: " + d.steps());
            for (Element para : d.paragraphs()) {
                fractions += DocxReader.all(para, "m:f").size();
                for (Run r : DocxReader.runs(para)) assertFalse(r.text().contains("/"), "分数应上下排: " + r.text());
            }
        }
        assertTrue(fractions > 0, "40 道题里应有分数");
        assertPaperAndAnswer("六年级上册", "九年级上册");
    }

    /** 带详解时核对文档、预览和要打开的路径 */
    private List<Detail> assertExplainedRound(FxRobot robot, String prefix, String type) throws Exception {
        List<Detail> details = assertExplained(prefix, 20, 2);
        for (File f : List.of(paper(prefix), answerDoc(prefix))) {
            for (int p = 1; p <= 2; p++) assertTrue(docText(f).contains(type + "（第 " + p + " 页 / 共 2 页）"), f.getName());
            assertShownPath(robot, f);
        }
        Preview p = preview(robot, 20, 2);
        assertSameAsDocument(p.questionTexts(), paper(prefix), 20, true);
        assertSameAsDocument(p.answerTexts(), answerDoc(prefix), 20, true);
        assertOpens(robot, OPEN_PAPER, paper(prefix));
        return details;
    }

    @Test
    @DisplayName("STC-ALT-001 题量超过 200 弹窗并停留在输入页/paper-generation-flow")
    void paperFlowTooManyQuestions(FxRobot robot) throws Exception {
        openGrade3(robot);
        assertRejected(robot, "201", "1", COUNT_RANGE);
        assertRecovers(robot);
    }

    @Test
    @DisplayName("STC-ALT-002 页数超过 50 弹窗并停留在输入页/paper-generation-flow")
    void paperFlowTooManyPages(FxRobot robot) throws Exception {
        openGrade3(robot);
        assertRejected(robot, "20", "51", PAGE_RANGE);
        assertRecovers(robot);
    }

    @Test
    @DisplayName("STC-ALT-003 输入非数字弹窗并停留在输入页/paper-generation-flow")
    void paperFlowNotNumber(FxRobot robot) throws Exception {
        openGrade3(robot);
        assertRejected(robot, "abc", "1", NOT_NUMBER);
        assertRejected(robot, "20", "abc", NOT_NUMBER);
        assertRecovers(robot);
    }

    /** 标签不变，改回合法数字后能走完生成、导出和预览 */
    private void assertRecovers(FxRobot robot) throws Exception {
        assertSingle(robot, "三年级第一学期", TENS);
        generate(robot, 20, 1);
        assertPaperOnly("三年级上册");
        assertShownPath(robot, paper("三年级上册"));
        assertSameAsDocument(preview(robot, 20, 1).questionTexts(), paper("三年级上册"), 20, false);
    }

    @Test
    @DisplayName("STC-ALT-004 导出目录无法创建时提示导出失败/paper-generation-flow")
    void paperFlowDirectoryFails(FxRobot robot) throws Exception {
        Path dir = blockOutputDir(robot);
        openGrade3(robot);
        assertExportFails(robot, dir);
        clickButton(robot, "返  回");
        assertTypePage(robot, "三年级上册");
        clickButton(robot, TENS);

        // 障碍去掉后能自动建目录并导出
        Files.delete(dir.getParent());
        generate(robot, 20, 1);
        assertShownPath(robot, dir.resolve("三年级上册_口算题.docx").toFile());
    }

    @Test
    @DisplayName("STC-ALT-005 再出一组题重新生成/paper-generation-flow")
    void paperFlowRegenerate(FxRobot robot) throws Exception {
        openGrade3(robot);
        generate(robot, 20, 2);
        List<String> before = preview(robot, 20, 2).questionTexts();
        clearDir();
        clickButton(robot, "🔄 再出一组题");
        assertTrue(waitUntil(robot, () -> files().size() == 1, 30_000), "应重新导出");
        assertTrue(onResultPage(robot));
        assertSingle(robot, "三年级第一学期", TENS);
        assertSpec(robot, 20, 2);
        assertPaperOnly("三年级上册");
        assertShownPath(robot, paper("三年级上册"));
        List<String> after = preview(robot, 20, 2).questionTexts();
        assertNotEquals(before, after, "题目应与上一组不同");
        assertSameAsDocument(after, paper("三年级上册"), 20, false);
    }

    @Test
    @DisplayName("STC-ALT-006 返回主菜单后改选没有残留/paper-generation-flow")
    void paperFlowBackToMenu(FxRobot robot) {
        openGrade3(robot);
        generate(robot, 20, 1);
        backHome(robot);
        open(robot, "四年级", "下 册", "整百数乘整十数口算");
        assertSingle(robot, "四年级第二学期", "整百数乘整十数口算");
        assertFalse(hasLabel(robot, "三年级第一学期") || hasLabel(robot, TENS), "不应残留上次的选择" + describeScreen(robot));
    }

    @Test
    @DisplayName("STC-ALT-007 单学期各页返回和 ESC 逐级回上一级/paper-generation-flow")
    void paperFlowStepBack(FxRobot robot) {
        for (boolean escape : new boolean[]{false, true}) {
            openGrade3(robot);
            assertTrue(buttonsWithText(robot, "关闭年级综合").isEmpty());
            if (escape) {
                clickButton(robot, "20 题"); // 焦点离开输入框
                pressEscape(robot);
            } else {
                clickButton(robot, "返  回");
            }
            assertTypePage(robot, "三年级上册");
            assertEquals(1, buttonsWithText(robot, TENS).size());
            if (escape) pressEscape(robot);
            else clickButton(robot, "返  回");
            assertHome(robot);
        }
    }

    /** covers: S1, S3 ~ S7；真正打开 Word 不在本用例内 */
    @Test
    @DisplayName("STC-ALT-008 年级综合全程按综合呈现/paper-generation-flow")
    void paperFlowMixed(FxRobot robot) throws Exception {
        // S1、S3
        openMixed(robot, "七年级");
        assertFalse(anyLabelContains(robot, "请选择题型"));
        assertFalse(anyLabelContains(robot, "七年级第一学期") || anyLabelContains(robot, "7年级"));
        assertNoTypeName(robot, Grade.GRADE7_TERM1, Grade.GRADE7_TERM2);
        List<Label> label = labelsWithText(robot, "七年级综合");
        List<Button> close = buttonsWithText(robot, "关闭年级综合");
        assertEquals(1, label.size());
        assertEquals(1, close.size());
        List<Node> siblings = label.get(0).getParent().getChildrenUnmodifiable();
        assertEquals(siblings.indexOf(label.get(0)) + 1, siblings.indexOf(close.get(0)), "关闭按钮应在年级标签正下方");
        setAnswer(robot, true);

        // S4、S5
        generate(robot, 20, 2);
        assertPaperAndAnswer("七年级综合");
        File paper = paper("七年级综合"), answer = answerDoc("七年级综合");
        String[] subtitles = {"全册综合（第 1 页 / 共 2 页）", "全册综合（第 2 页 / 共 2 页）"};
        assertTitles(paper, "七年级综合口算题", subtitles);
        assertTitles(answer, "七年级综合口算题答案", subtitles);
        for (File f : List.of(paper, answer)) {
            String text = docText(f);
            assertFalse(text.contains("七年级第一学期"), f.getName());
            for (String name : typeNames(Grade.GRADE7_TERM1, Grade.GRADE7_TERM2)) assertFalse(text.contains(name), f.getName() + " 不应有 " + name);
        }

        // S6
        assertTrue(hasLabel(robot, "七年级综合"));
        assertNoTypeName(robot, Grade.GRADE7_TERM1, Grade.GRADE7_TERM2);
        assertShownPath(robot, paper);
        Preview p = preview(robot, 20, 2);
        assertEquals("题目与答案实时预览 - 七年级综合", p.title());
        assertTrue(p.questionTexts().stream().anyMatch(StorylineUiTest::grade7Term1), "应有上册的题");
        assertTrue(p.questionTexts().stream().anyMatch(q -> !grade7Term1(q)), "应有下册的题");
        assertSameAsDocument(p.questionTexts(), paper, 20, false);
        assertSameAsDocument(p.answerTexts(), answer, 20, false);

        // S7
        assertOpens(robot, OPEN_PAPER, paper);

        // 题量、页数保留上次填的值
        backHome(robot);
        openMixed(robot, "七年级");
        assertFilled(robot, "20", "2");
        clickButton(robot, "返  回");

        // 首尾年级
        for (String g : List.of("一年级", "九年级")) {
            openMixed(robot, g);
            assertFalse(anyLabelContains(robot, "1年级") || anyLabelContains(robot, "9年级"), describeScreen(robot));
            generate(robot, 20, 1);
            assertTrue(hasLabel(robot, g + "综合"));
            assertEquals("题目与答案实时预览 - " + g + "综合", preview(robot, 20, 1).title());
            backHome(robot);
        }
    }

    @Test
    @DisplayName("STC-ALT-009 关闭年级综合后按单学期单题型出题/paper-generation-flow")
    void paperFlowCloseMixed(FxRobot robot) throws Exception {
        openMixed(robot, "七年级");
        clickButton(robot, "关闭年级综合");
        assertHome(robot);
        generateGrade3AfterMixed(robot);
        assertPaperOnly("三年级上册");
    }

    @Test
    @DisplayName("STC-ALT-010 综合输入页返回或 ESC 回首页并关闭综合/paper-generation-flow")
    void paperFlowLeaveMixed(FxRobot robot) throws Exception {
        for (boolean escape : new boolean[]{false, true}) {
            openMixed(robot, "七年级");
            if (escape) {
                clickButton(robot, "20 题"); // 焦点离开输入框
                pressEscape(robot);
            } else {
                clickButton(robot, "返  回");
            }
            assertHome(robot);
            generateGrade3AfterMixed(robot);
            assertPaperOnly("三年级上册");
            clearDir();
            backHome(robot);
        }

        openMixed(robot, "七年级");
        fill(robot, "30", "3");
        clickButton(robot, "返  回");
        openMixed(robot, "七年级");
        assertFilled(robot, "30", "3");
    }

    @Test
    @DisplayName("STC-ALT-011 做过综合后单学期写法不变/paper-generation-flow")
    void paperFlowSingleAfterMixed(FxRobot robot) throws Exception {
        openMixed(robot, "七年级");
        generate(robot, 20, 1);
        backHome(robot);
        openMixed(robot, "七年级");
        clickButton(robot, "关闭年级综合");
        assertEquals("题目与答案实时预览 - " + TENS, generateGrade3AfterMixed(robot).title());
        File paper = paper("三年级上册");
        assertTitles(paper, "三年级第一学期口算题", TENS);
        assertFalse(docText(paper).contains("综合"));
    }

    @Test
    @DisplayName("STC-ALT-012 没勾答案或三年级时不带详解/paper-generation-flow")
    void paperFlowWithoutExplanation(FxRobot robot) throws Exception {
        // ① 没勾答案
        openGrade5(robot);
        click(robot, explanation(robot));
        assertChoices(robot, false, false, false);
        generate(robot, 20, 1);
        assertPaperOnly("五年级上册");
        assertPlain(paper("五年级上册"), 20);

        // ② 勾了两项后改选三年级
        clearDir();
        backHome(robot);
        openGrade5(robot);
        checkBoth(robot);
        clickButton(robot, "返  回");
        clickButton(robot, "返  回");
        openGrade3(robot);
        assertChoices(robot, true, false, false);
        assertTrue(hasLabel(robot, HINT));
        generate(robot, 20, 1);
        assertPaperAndAnswer("三年级上册");
        assertPlain(paper("三年级上册"), 20);
        assertPlain(answerDoc("三年级上册"), 20);

        backHome(robot);
        openGrade5(robot);
        assertChoices(robot, true, true, true);
    }

    /** covers: R1；answer-explanation-export 分片「界面导出分数题和乘方题」的题数也在这里核对 */
    @Test
    @DisplayName("STC-RULE-001 没有 ^ 且分数上下排/paper-generation-flow")
    void paperFlowMathSymbols(FxRobot robot) throws Exception {
        // 分数
        open(robot, "五年级", "下 册", "异分母分数加法口算");
        checkBoth(robot);
        generate(robot, 20, 1);
        for (Detail d : assertExplained("五年级下册", 20, 1)) {
            assertTrue(d.paragraphs().stream().skip(1).anyMatch(e -> DocxReader.first(e, "m:f") != null), d.equation());
        }
        for (File f : List.of(paper("五年级下册"), answerDoc("五年级下册"))) {
            Element root = DocxReader.parse(f).getDocumentElement();
            List<Element> cells = DocxReader.all(root, "w:tc");
            assertEquals(20, cells.size());
            for (Element cell : cells) assertEquals("bar", DocxReader.attr(DocxReader.first(cell, "m:f"), "m:type", "m:val"));
            for (Run r : DocxReader.runs(root)) assertFalse(r.text().matches("(?s).*\\d/\\d.*"), f.getName() + " " + r.text());
            assertFalse(DocxReader.text(root).contains("^"));
        }
        Preview p = preview(robot, 20, 1);
        p.questions().get(0).forEach(StorylineUiTest::assertStacked);
        p.answers().get(0).forEach(StorylineUiTest::assertStacked);

        // 乘方
        backHome(robot);
        open(robot, "七年级", "上 册", "有理数乘方口算");
        generate(robot, 20, 1);
        String power = ".*[²³⁴⁵⁶⁷⁸⁹].*";
        for (Detail d : assertExplained("七年级上册", 20, 1)) assertTrue(String.join("", d.steps()).matches(power), d.equation() + d.steps());
        for (File f : List.of(paper("七年级上册"), answerDoc("七年级上册"))) {
            assertTrue(DocxReader.cellTexts(f).stream().allMatch(s -> s.matches(power)), f.getName());
            assertFalse(docText(f).contains("^"));
        }
        p = preview(robot, 20, 1);
        for (String s : p.answerTexts()) assertTrue(s.matches(power) && !s.contains("^"), s);
    }

    @Test
    @DisplayName("STC-RULE-002 主副标题跟随当前模式/paper-generation-flow")
    void paperFlowTitles(FxRobot robot) throws Exception {
        // 单学期 → 综合 → 关闭 → 单学期
        openGrade3(robot);
        setAnswer(robot, true);
        generate(robot, 20, 1);
        assertGrade3Titles();

        clearDir();
        backHome(robot);
        openMixed(robot, "七年级");
        generate(robot, 20, 1);
        assertPaperAndAnswer("七年级综合");
        assertTitles(paper("七年级综合"), "七年级综合口算题", "全册综合");
        assertTitles(answerDoc("七年级综合"), "七年级综合口算题答案", "全册综合");

        clearDir();
        backHome(robot);
        openMixed(robot, "七年级");
        clickButton(robot, "关闭年级综合");
        openGrade3(robot);
        generate(robot, 20, 1);
        assertGrade3Titles();
    }

    private void assertGrade3Titles() throws Exception {
        assertPaperAndAnswer("三年级上册");
        assertTitles(paper("三年级上册"), "三年级第一学期口算题", TENS);
        assertTitles(answerDoc("三年级上册"), "三年级第一学期口算题答案", TENS);
        assertFalse(docText(paper("三年级上册")).contains("综合") || docText(answerDoc("三年级上册")).contains("综合"));
    }

    @Test
    @DisplayName("STC-RULE-003 一二年级答案为非负整数/paper-generation-flow")
    void paperFlowNonNegativeAnswers(FxRobot robot) throws Exception {
        String[][] types = {
                {"一年级", "上 册", "20以内退位减法"}, {"一年级", "上 册", "一年级第一学期综合练习"},
                {"一年级", "下 册", "100以内退位减（一位数）"}, {"一年级", "下 册", "一年级第二学期综合练习"},
                {"二年级", "上 册", "二年级第一学期综合练习"}, {"二年级", "下 册", "整百整十数减法（退位）"},
                {"二年级", "下 册", "二年级第二学期综合练习"}};
        for (String[] t : types) {
            open(robot, t[0], t[1], t[2]);
            setAnswer(robot, true);
            assertNonNegative(robot, t[0] + t[1].replace(" ", ""));
        }
        for (String g : List.of("一年级", "二年级")) {
            openMixed(robot, g);
            assertNonNegative(robot, g + "综合");
        }
    }

    private void assertNonNegative(FxRobot robot, String prefix) throws Exception {
        generate(robot, 100, 1);
        Preview p = preview(robot, 100, 1);
        for (String s : p.answerTexts()) assertTrue(result(s).matches("\\d+"), prefix + " 答案应为非负整数: " + s);
        assertSameAsDocument(p.answerTexts(), answerDoc(prefix), 100, false);
        backHome(robot);
    }

    @Test
    @DisplayName("STC-RULE-004 勾选答案才有答案文件且预览不受影响/paper-generation-flow")
    void paperFlowAnswerFile(FxRobot robot) throws Exception {
        for (boolean mixed : new boolean[]{false, true}) {
            String prefix = mixed ? "七年级综合" : "三年级上册";
            for (boolean withAnswer : new boolean[]{true, false}) {
                if (mixed) openMixed(robot, "七年级");
                else openGrade3(robot);
                setAnswer(robot, withAnswer);
                generate(robot, 20, 1);
                if (withAnswer) assertPaperAndAnswer(prefix);
                else assertPaperOnly(prefix);
                // preview 里已核对每道参考答案都有内容
                assertEquals(20, preview(robot, 20, 1).answerTexts().size());
                clearDir();
                backHome(robot);
            }
        }
    }

    @Test
    @DisplayName("STC-RULE-005 详解只写进答案文档/paper-generation-flow")
    void paperFlowExplanationInAnswerOnly(FxRobot robot) throws Exception {
        openMixed(robot, "八年级");
        checkBoth(robot);
        generate(robot, 40, 1);
        assertPaperAndAnswer("八年级综合");
        List<Detail> details = DocxReader.details(DocxReader.parse(answerDoc("八年级综合")));
        assertEquals(40, details.size());
        for (Detail d : details) assertTrue(d.bases().length() > 3 && !d.steps().isEmpty(), d.equation());
        assertFalse(docText(paper("八年级综合")).contains("依据："));
        // preview 里已核对没有题号和「依据：」
        Preview p = preview(robot, 40, 1);
        assertSameAsDocument(p.questionTexts(), paper("八年级综合"), 40, true);
        assertSameAsDocument(p.answerTexts(), answerDoc("八年级综合"), 40, true);
    }

    // ========== 桌面出卷流程（desktop-paper-flow） ==========

    /** covers: S1 ~ S7；真正打开 Word 和文件夹不在本用例内 */
    @Test
    @DisplayName("STC-MAIN-001 五年级勾选详解走到打开试卷/desktop-paper-flow")
    void desktopFlowMain(FxRobot robot) throws Exception {
        String type = "异分母分数加法口算";
        clickCardButton(robot, "五年级", "下 册");
        assertTypePage(robot, "五年级下册");
        clickButton(robot, type);
        assertInputPage(robot);
        assertSingle(robot, "五年级第二学期", type);

        // S3
        fill(robot, "20", "2");
        assertTrue(hasLabel(robot, "📊 共计: 40 道题（共 2 页，每页 20 题）"), describeScreen(robot));
        assertChoices(robot, false, false, false);
        click(robot, answer(robot));
        assertChoices(robot, true, true, false);
        click(robot, explanation(robot));
        assertChoices(robot, true, true, true);

        // S4
        generate(robot, 20, 2);
        assertNull(dialog(robot), "不应有弹窗");
        assertPaperAndAnswer("五年级下册");
        assertExplained("五年级下册", 20, 2);

        // S5
        assertSingle(robot, "五年级第二学期", type);
        List<String> before = DocxReader.cellTexts(paper("五年级下册"));
        clearDir();
        clickButton(robot, "🔄 再出一组题");
        assertTrue(waitUntil(robot, () -> files().size() == 2, 30_000), "应重新导出");
        assertTrue(onResultPage(robot));
        assertSingle(robot, "五年级第二学期", type);
        assertSpec(robot, 20, 2);
        assertPaperAndAnswer("五年级下册");
        assertExplained("五年级下册", 20, 2);
        assertNotEquals(before, DocxReader.cellTexts(paper("五年级下册")), "应是新的一组题");
        assertShownPath(robot, paper("五年级下册"));
        assertShownPath(robot, answerDoc("五年级下册"));

        // S6，题号和「依据：」在 preview 里核对
        Preview p = preview(robot, 20, 2);
        p.questions().forEach(page -> page.forEach(StorylineUiTest::assertStacked));
        p.answers().forEach(page -> page.forEach(i -> {
            assertStacked(i);
            assertRed(i);
        }));

        // S7，预览与要打开的新试卷逐题相同
        assertSameAsDocument(p.questionTexts(), paper("五年级下册"), 20, true);
        assertOpens(robot, OPEN_PAPER, paper("五年级下册"));
        assertOpens(robot, OPEN_FOLDER, tempDir.toFile());
        assertPaperAndAnswer("五年级下册");
        backHome(robot);
    }

    @Test
    @DisplayName("STC-ALT-001 逐级返回再进入勾选仍在/desktop-paper-flow")
    void desktopFlowStepBack(FxRobot robot) {
        openGrade5(robot);
        checkBoth(robot);
        clickButton(robot, "返  回");
        assertTypePage(robot, "五年级上册");
        clickButton(robot, "返  回");
        assertHome(robot);
        open(robot, "七年级", "上 册", "合并同类项口算");
        assertChoices(robot, true, true, true);
        generate(robot, 20, 1);
        backHome(robot);
    }

    @Test
    @DisplayName("STC-ALT-002 输入非法时停在输入页勾选不丢/desktop-paper-flow")
    void desktopFlowInvalidInput(FxRobot robot) throws Exception {
        openGrade5(robot);
        checkBoth(robot);
        String[][] cases = {{"201", "1", COUNT_RANGE}, {"20", "51", PAGE_RANGE}, {"abc", "1", NOT_NUMBER}};
        for (String[] c : cases) {
            assertRejected(robot, c[0], c[1], c[2]);
            assertChoices(robot, true, true, true);
            assertEquals(List.of(), files());
        }
        generate(robot, 20, 1);
        assertPaperAndAnswer("五年级上册");
        assertExplained("五年级上册", 20, 1);
    }

    @Test
    @DisplayName("STC-ALT-003 勾选详解时导出失败有提示/desktop-paper-flow")
    void desktopFlowExportFails(FxRobot robot) throws Exception {
        Path dir = blockOutputDir(robot);
        openGrade5(robot);
        checkBoth(robot);
        assertExportFails(robot, dir);
        assertChoices(robot, true, true, true);
        assertTrue(stage.isShowing(), "应用不应退出");
    }

    /** 要用 -Djava.awt.headless=true 单独运行，让系统的打开功能不可用；js 里已带上这个参数，平时整体跑测试时跳过 */
    @Test
    @DisplayName("STC-ALT-004 系统不能自动打开时提示手动访问/desktop-paper-flow")
    void desktopFlowOpenUnsupported(FxRobot robot) {
        assumeTrue(Boolean.getBoolean("java.awt.headless"), "需要加 -Djava.awt.headless=true 单独运行");
        assertFalse(Desktop.isDesktopSupported(), "当前环境仍能自动打开，条件没有满足");
        openGrade5(robot);
        generate(robot, 20, 1);
        clickButton(robot, OPEN_PAPER);
        assertEquals("系统不支持自动打开，请手动访问: " + paper("五年级上册").getAbsolutePath(), closeAlert(robot));
        assertTrue(onResultPage(robot));
    }

    @Test
    @DisplayName("STC-RULE-001 勾选详解时题量和页数上限仍有效/desktop-paper-flow")
    void desktopFlowLimits(FxRobot robot) throws Exception {
        openGrade5(robot);
        checkBoth(robot);
        assertRejected(robot, "201", "1", COUNT_RANGE);
        assertRejected(robot, "200", "51", PAGE_RANGE);
        generate(robot, 200, 1);
        assertPaperAndAnswer("五年级上册");
        assertExplained("五年级上册", 200, 1);
    }

    @Test
    @DisplayName("STC-RULE-002 勾选决定导出内容预览不受影响/desktop-paper-flow")
    void desktopFlowChoices(FxRobot robot) throws Exception {
        String prefix = "五年级上册";
        // 都不勾
        openGrade5(robot);
        assertChoices(robot, false, false, false);
        generate(robot, 20, 1);
        assertPaperOnly(prefix);
        assertPlain(paper(prefix), 20);
        nextRound(robot, false);

        // 只勾答案
        setAnswer(robot, true);
        assertChoices(robot, true, true, false);
        generate(robot, 20, 1);
        assertPaperAndAnswer(prefix);
        assertPlain(paper(prefix), 20);
        assertPlain(answerDoc(prefix), 20);
        nextRound(robot, false);

        // 两个都勾
        checkBoth(robot);
        generate(robot, 20, 1);
        assertPaperAndAnswer(prefix);
        assertExplained(prefix, 20, 1);
        nextRound(robot, true);

        // 取消答案
        setAnswer(robot, false);
        assertChoices(robot, false, false, false);
        generate(robot, 20, 1);
        assertPaperOnly(prefix);
        assertPlain(paper(prefix), 20);
        assertSameAsDocument(preview(robot, 20, 1).questionTexts(), paper(prefix), 20, false);
    }

    /** 预览能看答案（题号、详解在 preview 里核对），再清空目录回到五年级输入页 */
    private void nextRound(FxRobot robot, boolean withNumber) throws Exception {
        assertSameAsDocument(preview(robot, 20, 1).questionTexts(), paper("五年级上册"), 20, withNumber);
        clearDir();
        backHome(robot);
        openGrade5(robot);
    }

    /** 「更改目录」是系统选择框，测试点不了，这里直接改偏好设置代替，只验证重开后的结果 */
    @Test
    @DisplayName("STC-RULE-003 重开后用上次的目录且详解未勾选/desktop-paper-flow")
    void desktopFlowRestart(FxRobot robot) throws Exception {
        openGrade5(robot);
        assertTrue(hasLabel(robot, "保存路径: " + tempDir), describeScreen(robot));
        checkBoth(robot);

        Path chosen = Files.createDirectory(tempDir.resolve("chosen"));
        saveDirPref(chosen);
        restart(robot);
        openGrade5(robot);
        assertTrue(hasLabel(robot, "保存路径: " + chosen), describeScreen(robot));
        assertFalse(explanation(robot).isSelected());
        click(robot, answer(robot));
        assertChoices(robot, true, true, false);
        generate(robot, 20, 1);
        assertShownPath(robot, chosen.resolve("五年级上册_口算题.docx").toFile());
    }

    @Test
    @DisplayName("STC-RULE-004 预览的分数上下排且答案深红/desktop-paper-flow")
    void desktopFlowPreviewStyle(FxRobot robot) {
        open(robot, "五年级", "下 册", "异分母分数加法口算");
        generate(robot, 100, 1);
        int reduced = 0;
        for (Item item : preview(robot, 100, 1).answers().get(0)) {
            assertStacked(item);
            assertRed(item);
            assertEquals("", SimplestAnswerTest.notSimplest(result(item.text())), item.text());
            Matcher m = Pattern.compile("\\d+/(\\d+)＋\\d+/(\\d+)＝\\d+/(\\d+)").matcher(item.text());
            if (!m.matches()) continue; // 答案是整数
            assertEquals(3, item.fractions(), "答案的分数也应上下排: " + item.text());
            int a = Integer.parseInt(m.group(1)), b = Integer.parseInt(m.group(2)), common = a;
            while (common % b != 0) common += a;
            if (Integer.parseInt(m.group(3)) < common) reduced++;
        }
        assertTrue(reduced > 0, "100 道题里应有约分过的答案");
    }
}
