package com.mathquestion.ui;

import static com.mathquestion.ui.MainViewMixedModeUiTest.*;
import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import java.util.prefs.Preferences;

import com.mathquestion.generator.DocxReader;
import com.mathquestion.generator.DocxReader.Detail;
import com.mathquestion.generator.DocxReader.Run;
import com.mathquestion.generator.SimplestAnswerTest;
import com.mathquestion.generator.WpsMeasure;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DialogPane;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TabPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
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
 * 「详解」勾选框和勾选后导出文件的界面测试（TestFX 操作真实窗口）。
 * 每个用例用自己的临时目录作保存目录，结束后恢复偏好设置。
 */
@ExtendWith(ApplicationExtension.class)
class MainViewExplanationUiTest {

    private static final String PREF_KEY = "custom_output_dir";
    private static final String HINT = "五年级起支持";

    private Stage stage;
    private Path tempDir;
    private String originalPref;

    /** @Start 先于 @BeforeEach 执行，保存目录要在构造 MainView 之前改好 */
    @Start
    void start(Stage stage) throws Exception {
        this.stage = stage;
        Preferences prefs = Preferences.userNodeForPackage(MainView.class);
        originalPref = prefs.get(PREF_KEY, null);
        tempDir = Files.createTempDirectory("mq-ui-explain");
        prefs.put(PREF_KEY, tempDir.toString());
        prefs.flush();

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
        Preferences prefs = Preferences.userNodeForPackage(MainView.class);
        if (originalPref == null) prefs.remove(PREF_KEY);
        else prefs.put(PREF_KEY, originalPref);
        prefs.flush();
        deleteQuietly(tempDir);
    }

    // ---------- 操作 ----------

    private static void open(FxRobot robot, String grade, String term, String type) {
        clickCardButton(robot, grade, term);
        // 首页消失后题型页可能还没显示出来，先等按钮出现
        waitUntil(robot, () -> !buttonsWithText(robot, type).isEmpty(), 5000);
        clickButton(robot, type);
    }

    private static void openGrade5(FxRobot robot) {
        open(robot, "五年级", "上 册", "两位小数加法口算");
    }

    private static void openGrade4(FxRobot robot) {
        open(robot, "四年级", "下 册", "整百数乘整十数口算");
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

    private static void checkBoth(FxRobot robot) {
        if (!answer(robot).isSelected()) click(robot, answer(robot));
        if (!explanation(robot).isSelected()) click(robot, explanation(robot));
        assertExplanation(robot, true, true);
    }

    private static void assertExplanation(FxRobot robot, boolean enabled, boolean selected) {
        assertEquals(!enabled, explanation(robot).isDisabled(), "「详解」是否灰色");
        assertEquals(selected, explanation(robot).isSelected(), "「详解」是否勾选");
    }

    private static void fill(FxRobot robot, String count, String pages) {
        List<TextField> fields = new ArrayList<>(robot.lookup(".text-field-classic").queryAllAs(TextField.class));
        assertEquals(2, fields.size());
        fields.sort((a, b) -> Double.compare(a.localToScene(0, 0).getY(), b.localToScene(0, 0).getY()));
        robot.interact(() -> {
            fields.get(0).setText(count);
            fields.get(1).setText(pages);
        });
    }

    private static void generate(FxRobot robot, String count, String pages) {
        fill(robot, count, pages);
        generate(robot, 30_000);
    }

    private static void generate(FxRobot robot, long timeoutMs) {
        clickButton(robot, "确  定");
        assertTrue(waitUntil(robot, () -> onResultPage(robot), timeoutMs), "应进入结果页" + describeScreen(robot));
    }

    private static boolean onResultPage(FxRobot robot) {
        return !buttonsWithText(robot, "🏠 返回主菜单").isEmpty();
    }

    private static void backHome(FxRobot robot) {
        clickButton(robot, "🏠 返回主菜单");
        assertTrue(waitUntil(robot, () -> onHomePage(robot), 5000));
    }

    /** 从单题型输入页逐级返回首页 */
    private static void backHomeFromInput(FxRobot robot) {
        clickButton(robot, "返  回");
        clickButton(robot, "返  回");
        assertTrue(waitUntil(robot, () -> onHomePage(robot), 5000));
    }

    private void clearDir() {
        for (File f : tempDir.toFile().listFiles()) assertTrue(f.delete(), "清理失败: " + f);
    }

    private List<String> files() {
        String[] names = tempDir.toFile().list();
        Arrays.sort(names);
        return List.of(names);
    }

    private File file(String name) {
        File f = tempDir.resolve(name).toFile();
        assertTrue(f.exists(), "缺少文件 " + name + "，现有 " + files());
        return f;
    }

    // ---------- 核对文件 ----------

    private static boolean numbered(String cell) {
        return cell.matches("\\d+\\.(?!\\d).*");
    }

    private void assertExplained(String prefix, int count) throws Exception {
        assertEquals(List.of(prefix + "_口算题.docx", prefix + "_答案.docx").stream().sorted().toList(), files());
        List<String> paper = DocxReader.cellTexts(file(prefix + "_口算题.docx")), table = DocxReader.cellTexts(file(prefix + "_答案.docx"));
        assertEquals(count, paper.size());
        assertEquals(count, table.size());
        assertTrue(paper.stream().allMatch(MainViewExplanationUiTest::numbered) && table.stream().allMatch(MainViewExplanationUiTest::numbered), "应带题号");
        List<Detail> details = DocxReader.details(DocxReader.parse(file(prefix + "_答案.docx")));
        assertEquals(count, details.size());
        for (Detail d : details) assertTrue(d.bases().length() > 3 && !d.steps().isEmpty(), "没有详解: " + d.equation());
    }

    private void assertPlain(String prefix, int count) throws Exception {
        assertEquals(List.of(prefix + "_口算题.docx", prefix + "_答案.docx").stream().sorted().toList(), files());
        for (String name : files()) {
            List<String> cells = DocxReader.cellTexts(file(name));
            assertEquals(count, cells.size());
            assertTrue(cells.stream().noneMatch(MainViewExplanationUiTest::numbered), "不应带题号: " + name);
            assertFalse(DocxReader.text(DocxReader.parse(file(name)).getDocumentElement()).contains("依据："), "不应带详解: " + name);
        }
    }

    // ---------- 勾选框 ----------

    /** covers: SC-58, SC-59 */
    @Test
    @DisplayName("TC-UI-FUNCTIONAL-001 002 首次未勾选，勾选后答案文档带详解/desktop-ui/choose-answer-explanation")
    void explanationCheckboxFollowsRules(FxRobot robot) throws Exception {
        openGrade5(robot);
        CheckBox a = answer(robot), e = explanation(robot);
        assertTrue(a.isVisible() && e.isVisible());
        assertSame(a.getParent(), e.getParent(), "两个勾选框应在同一行");
        assertTrue(e.localToScene(0, 0).getX() > a.localToScene(0, 0).getX() + a.getWidth(), "「详解」应在右边");
        assertExplanation(robot, false, false);
        assertFalse(hasLabel(robot, HINT));

        click(robot, a);
        assertExplanation(robot, true, false);
        click(robot, e);
        assertExplanation(robot, true, true);
        generate(robot, "20", "1");
        assertExplained("五年级上册", 20);
    }

    /** covers: SC-59 */
    @Test
    @DisplayName("TC-UI-FUNCTIONAL-003 九年级综合勾选详解后答案文档带详解/desktop-ui/choose-answer-explanation")
    void mixedGradeExplanation(FxRobot robot) throws Exception {
        clickCardButton(robot, "九年级", "年级综合");
        assertExplanation(robot, false, false);
        click(robot, answer(robot));
        assertExplanation(robot, true, false);
        click(robot, explanation(robot));
        generate(robot, "20", "1");
        assertExplained("九年级综合", 20);
    }

    /** covers: SC-61 */
    @Test
    @DisplayName("TC-UI-FUNCTIONAL-004 取消答案后详解变灰且只生成试卷/desktop-ui/choose-answer-explanation")
    void uncheckingAnswerClearsExplanation(FxRobot robot) {
        openGrade5(robot);
        checkBoth(robot);
        click(robot, answer(robot));
        assertExplanation(robot, false, false);
        generate(robot, "20", "1");
        assertEquals(List.of("五年级上册_口算题.docx"), files());
    }

    /** covers: SC-61 */
    @Test
    @DisplayName("TC-UI-FUNCTIONAL-005 IDEMPOTENT-001 重新勾选答案后详解仍未勾选，反复操作结果相同/desktop-ui/choose-answer-explanation")
    void recheckingAnswerKeepsExplanationOff(FxRobot robot) {
        openGrade5(robot);
        for (int round = 0; round < 2; round++) {
            click(robot, answer(robot));
            assertExplanation(robot, true, false);
            click(robot, explanation(robot));
            assertExplanation(robot, true, true);
            click(robot, answer(robot));
            assertExplanation(robot, false, false);
        }
        click(robot, answer(robot));
        assertExplanation(robot, true, false);
    }

    /** covers: SC-63 */
    @Test
    @DisplayName("TC-UI-FUNCTIONAL-006 007 换题型、换年级仍记住勾选/desktop-ui/choose-answer-explanation")
    void choiceIsRemembered(FxRobot robot) {
        openGrade5(robot);
        checkBoth(robot);
        clickButton(robot, "返  回");
        clickButton(robot, "两位小数减法口算");
        assertTrue(answer(robot).isSelected());
        assertExplanation(robot, true, true);

        generate(robot, "20", "1");
        backHome(robot);
        open(robot, "九年级", "上 册", "一元二次方程直接开平方");
        assertTrue(answer(robot).isSelected());
        assertExplanation(robot, true, true);
    }

    /** covers: SC-64；重新构造界面代表重新打开软件 */
    @Test
    @DisplayName("TC-UI-FUNCTIONAL-008 重新构造界面后详解未勾选/desktop-ui/choose-answer-explanation")
    void choiceIsNotSaved(FxRobot robot) throws Exception {
        Preferences prefs = Preferences.userNodeForPackage(MainView.class);
        List<String> before = Arrays.stream(prefs.keys()).sorted().toList();
        openGrade5(robot);
        checkBoth(robot);
        generate(robot, "20", "1");
        assertEquals(before, Arrays.stream(prefs.keys()).sorted().toList());

        robot.interact(() -> stage.getScene().setRoot(new MainView(stage)));
        assertTrue(waitUntil(robot, () -> onHomePage(robot), 5000));
        openGrade5(robot);
        assertFalse(answer(robot).isSelected());
        assertExplanation(robot, false, false);
        click(robot, answer(robot));
        assertExplanation(robot, true, false);
    }

    /** covers: SC-65 */
    @Test
    @DisplayName("TC-UI-FUNCTIONAL-009 010 改选四年级不带详解，改回后恢复/desktop-ui/choose-answer-explanation")
    void grade4IgnoresAndGrade5Restores(FxRobot robot) throws Exception {
        openGrade5(robot);
        checkBoth(robot);
        backHomeFromInput(robot);
        openGrade4(robot);
        assertTrue(answer(robot).isSelected());
        assertExplanation(robot, false, false);
        generate(robot, "20", "1");
        assertPlain("四年级下册", 20);

        clearDir();
        backHome(robot);
        openGrade5(robot);
        assertTrue(answer(robot).isSelected());
        assertExplanation(robot, true, true);
        generate(robot, 30_000);
        assertExplained("五年级上册", 20);
    }

    /** covers: SC-60 */
    @Test
    @DisplayName("TC-UI-BOUNDARY-001 未勾选答案时点详解没有反应/desktop-ui/choose-answer-explanation")
    void disabledExplanationIgnoresClicks(FxRobot robot) {
        openGrade5(robot);
        CheckBox e = explanation(robot);
        for (String part : List.of(".box", ".text")) {
            Node target = robot.from(e).lookup(part).query();
            click(robot, target);
            assertExplanation(robot, false, false);
            assertFalse(answer(robot).isSelected());
        }
    }

    /** covers: SC-62 */
    @Test
    @DisplayName("TC-UI-BOUNDARY-002 四年级始终不能勾选详解/desktop-ui/choose-answer-explanation")
    void grade4NeverSupports(FxRobot robot) {
        openGrade4(robot);
        for (boolean answerOn : new boolean[]{false, true, false}) {
            if (answer(robot).isSelected() != answerOn) click(robot, answer(robot));
            assertEquals(answerOn, answer(robot).isSelected());
            click(robot, explanation(robot));
            assertExplanation(robot, false, false);
            List<Label> hint = labelsWithText(robot, HINT);
            assertEquals(1, hint.size());
            assertTrue(hint.get(0).localToScene(0, 0).getX() > explanation(robot).localToScene(0, 0).getX(), "说明应在「详解」右边");
        }
    }

    /** covers: SC-59, SC-62 */
    @Test
    @DisplayName("TC-UI-BOUNDARY-003 一到九年级综合逐个核对能否勾选/desktop-ui/choose-answer-explanation")
    void everyGradeMixed(FxRobot robot) {
        String[] grades = {"一年级", "二年级", "三年级", "四年级", "五年级", "六年级", "七年级", "八年级", "九年级"};
        openGrade5(robot);
        click(robot, answer(robot));
        backHomeFromInput(robot);
        for (int i = 0; i < grades.length; i++) {
            clickCardButton(robot, grades[i], "年级综合");
            assertTrue(answer(robot).isSelected());
            assertExplanation(robot, i >= 4, false);
            assertEquals(i < 4, hasLabel(robot, HINT), grades[i]);
            clickButton(robot, "返  回");
            assertTrue(waitUntil(robot, () -> onHomePage(robot), 5000));
        }
    }

    /** covers: SC-66 */
    @Test
    @DisplayName("TC-UI-BOUNDARY-004 在四年级取消答案会清除详解勾选/desktop-ui/choose-answer-explanation")
    void uncheckingAnswerInGrade4Clears(FxRobot robot) {
        openGrade5(robot);
        checkBoth(robot);
        backHomeFromInput(robot);
        openGrade4(robot);
        click(robot, answer(robot));
        click(robot, answer(robot));
        backHomeFromInput(robot);
        openGrade5(robot);
        assertTrue(answer(robot).isSelected());
        assertExplanation(robot, true, false);
    }

    /** covers: (EXT), SC-29 */
    @Test
    @DisplayName("TC-UI-FUNCTIONAL-012 再出一组题仍带详解/desktop-ui/choose-answer-explanation")
    void regenerateKeepsExplanation(FxRobot robot) throws Exception {
        openGrade5(robot);
        checkBoth(robot);
        generate(robot, "20", "1");
        clearDir();
        clickButton(robot, "🔄 再出一组题");
        assertTrue(waitUntil(robot, () -> files().size() == 2, 30_000));
        assertTrue(onResultPage(robot));
        assertExplained("五年级上册", 20);
    }

    /** covers: (EXT), SC-33 */
    @Test
    @DisplayName("TC-UI-FUNCTIONAL-013 只勾答案时没有题号和详解/desktop-ui/choose-answer-explanation；TC-UI-FUNCTIONAL-005 不勾详解导出/paper-export/answer-explanation-export")
    void withoutExplanation(FxRobot robot) throws Exception {
        openGrade5(robot);
        generate(robot, "20", "1");
        assertEquals(List.of("五年级上册_口算题.docx"), files());
        assertOldLayout("五年级上册_口算题.docx");

        clearDir();
        backHome(robot);
        openGrade5(robot);
        click(robot, answer(robot));
        generate(robot, 30_000);
        assertPlain("五年级上册", 20);
        assertOldLayout("五年级上册_口算题.docx");
        assertOldLayout("五年级上册_答案.docx");
    }

    private void assertOldLayout(String name) throws Exception {
        Element root = DocxReader.parse(file(name)).getDocumentElement();
        assertTrue(DocxReader.cellTexts(file(name)).stream().noneMatch(MainViewExplanationUiTest::numbered));
        assertEquals(1, DocxReader.all(root, "w:sectPr").size());
        assertNull(DocxReader.first(root, "w:cols"));
        assertEquals("9026", DocxReader.attr(root, "w:tblW", "w:w"));
        for (Element col : DocxReader.all(root, "w:gridCol")) assertEquals("2256", col.getAttribute("w:w"));
        for (Run r : DocxReader.runs(DocxReader.first(root, "w:tbl"))) assertEquals(22, r.size());
    }

    /** covers: (EXT) */
    @Test
    @DisplayName("TC-UI-EXCEPTION-001 题量填错后两项勾选不变/desktop-ui/choose-answer-explanation")
    void wrongCountKeepsChoices(FxRobot robot) {
        openGrade5(robot);
        checkBoth(robot);
        String range = "每页题目数请输入 1 到 200 之间的正整数！";
        String[][] cases = {{"0", range}, {"201", range}, {"abc", "请输入合法的数字！"}};
        for (String[] c : cases) {
            fill(robot, c[0], "1");
            clickButton(robot, "确  定");
            assertEquals(c[1], closeAlert(robot));
            assertTrue(answer(robot).isSelected());
            assertExplanation(robot, true, true);
            assertEquals(List.of(), files());
        }
    }

    private static String closeAlert(FxRobot robot) {
        AtomicReference<DialogPane> pane = new AtomicReference<>();
        assertTrue(waitUntil(robot, () -> {
            for (var w : robot.listWindows()) {
                if (w.isShowing() && w.getScene() != null && w.getScene().getRoot() instanceof DialogPane p) {
                    pane.set(p);
                    return true;
                }
            }
            return false;
        }, 5000), "应弹出提示");
        String text = pane.get().getContentText();
        robot.interact(() -> pane.get().getScene().getWindow().hide());
        return text;
    }

    // ---------- 预览弹窗 ----------

    /** 打开预览，交给 body 读取，再关掉 */
    private static void withPreview(FxRobot robot, Consumer<Parent> body) {
        clickButton(robot, "👁 实时预览题目");
        AtomicReference<Stage> ref = new AtomicReference<>();
        assertTrue(waitUntil(robot, () -> {
            for (var w : robot.listWindows()) {
                if (w instanceof Stage s && s.isShowing() && s.getTitle() != null && s.getTitle().startsWith("题目与答案实时预览")) {
                    ref.set(s);
                    return true;
                }
            }
            return false;
        }, 10_000), "应弹出预览窗口");
        try {
            body.accept(ref.get().getScene().getRoot());
        } finally {
            robot.interact(() -> ref.get().hide());
        }
    }

    /** 切到第 tab 个页签，读出每道题的文字；分数读成「分子/分母」 */
    private static List<String> readTab(FxRobot robot, Parent root, int tab) {
        List<String> list = new ArrayList<>();
        robot.interact(() -> {
            TabPane tabs = (TabPane) root.lookup(".tab-pane");
            tabs.getSelectionModel().select(tab);
            Parent grid = (Parent) ((ScrollPane) tabs.getTabs().get(tab).getContent()).getContent();
            for (Node n : grid.getChildrenUnmodifiable()) list.add(previewText(n));
        });
        return list;
    }

    private static String previewText(Node n) {
        if (n instanceof Label l) return l.getText();
        if (n instanceof VBox f) return previewText(f.getChildren().get(0)) + "/" + previewText(f.getChildren().get(2));
        StringBuilder sb = new StringBuilder();
        for (Node c : ((HBox) n).getChildren()) sb.append(previewText(c));
        return sb.toString();
    }

    /** covers: SC-67 */
    @Test
    @DisplayName("TC-UI-FUNCTIONAL-011 预览只显示完整等式和最简答案/desktop-ui/choose-answer-explanation")
    void previewHasNoNumberOrExplanation(FxRobot robot) {
        open(robot, "五年级", "下 册", "分数加减混合运算口算");
        checkBoth(robot);
        generate(robot, "100", "2");
        withPreview(robot, root -> {
            for (int page = 0; page < 2; page++) {
                int p = page;
                robot.interact(() -> ((ComboBox<?>) root.lookup(".combo-box")).getSelectionModel().select(p));
                List<String> questions = readTab(robot, root, 0), answers = readTab(robot, root, 1);
                assertEquals(100, questions.size());
                assertEquals(100, answers.size());
                for (int i = 0; i < 100; i++) {
                    String q = questions.get(i), a = answers.get(i);
                    assertTrue(a.startsWith(q) && a.length() > q.length(), q + " | " + a);
                    assertFalse(q.contains(".") || a.contains("."), "不应有题号: " + a);
                    assertEquals("", SimplestAnswerTest.notSimplest(a.substring(q.length())), a);
                }
            }
        });
    }

    /** 参考答案页签的等式：能独立验算的核对结果，全部检查是否最简 */
    private static List<String> checkedAnswers(FxRobot robot, int count, boolean allSolvable) {
        List<String> answers = new ArrayList<>();
        withPreview(robot, root -> answers.addAll(readTab(robot, root, 1)));
        assertEquals(count, answers.size());
        for (String s : answers) {
            int eq = s.indexOf('＝');
            String expected = SimplestAnswerTest.solve(s.substring(0, eq + 1));
            if (allSolvable) assertNotNull(expected, "无法验算: " + s);
            if (expected != null) assertEquals(expected, s.substring(eq + 1), s);
            assertEquals("", SimplestAnswerTest.notSimplest(s.substring(eq + 1)), s);
        }
        return answers;
    }

    /** covers: SC-81, SC-82, SC-83, SC-84, SC-85 */
    @Test
    @DisplayName("TC-UI-FUNCTIONAL-001 查看单独练习的预览答案/question-generation/simplest-form-answers")
    void previewSimplestAnswers(FxRobot robot) {
        String[][] types = {{"六年级", "上 册", "化简比与求比值口算"}, {"三年级", "上 册", "同分母分数减法口算"}, {"七年级", "上 册", "合并同类项口算"},
                {"八年级", "下 册", "二次根式乘除法口算"}, {"五年级", "上 册", "小数移动小数点乘除法"}};
        for (String[] t : types) {
            open(robot, t[0], t[1], t[2]);
            generate(robot, "100", "1");
            checkedAnswers(robot, 100, true);
            backHome(robot);
        }
    }

    /** covers: SC-86 */
    @Test
    @DisplayName("TC-UI-FUNCTIONAL-002 查看综合出题的预览答案/question-generation/simplest-form-answers")
    void previewMixedSimplestAnswers(FxRobot robot) {
        open(robot, "六年级", "上 册", "六年级上学期综合练习");
        generate(robot, "200", "1");
        previewUntil(robot, "\\d+ : \\d+ 化简＝.*");
        backHome(robot);
        clickCardButton(robot, "八年级", "年级综合");
        generate(robot, "200", "1");
        previewUntil(robot, "√\\d+×√\\d+＝.*");
    }

    /** 没抽到要看的题就重新生成，最多 5 次 */
    private static void previewUntil(FxRobot robot, String pattern) {
        for (int i = 0; i < 5; i++) {
            if (checkedAnswers(robot, 200, false).stream().anyMatch(s -> s.matches(pattern))) return;
            clickButton(robot, "🔄 再出一组题");
            assertTrue(waitUntil(robot, () -> onResultPage(robot), 30_000));
        }
        fail("5 次都没抽到: " + pattern);
    }

    // ---------- 导出文件 ----------

    /** covers: SC-29, SC-30, SC-31 */
    @Test
    @DisplayName("TC-UI-FUNCTIONAL-001 002 003 界面导出三页和一页的详解/paper-export/answer-explanation-export")
    void exportedPagesAndNumbers(FxRobot robot) throws Exception {
        openGrade5(robot);
        checkBoth(robot);
        generate(robot, "20", "3");
        assertExplained("五年级上册", 60);
        Document answer = DocxReader.parse(file("五年级上册_答案.docx"));
        List<String> paper = DocxReader.cellTexts(file("五年级上册_口算题.docx")), table = DocxReader.cellTexts(file("五年级上册_答案.docx"));
        List<Detail> details = DocxReader.details(answer);
        for (int i = 0; i < 60; i++) {
            assertTrue(paper.get(i).startsWith((i % 20 + 1) + ". "), paper.get(i));
            assertTrue(table.get(i).startsWith(paper.get(i)), table.get(i));
            assertEquals(table.get(i), details.get(i).equation());
            assertEquals(i / 20 + 1, details.get(i).page());
        }
        List<String> titles = new ArrayList<>(), marks = new ArrayList<>();
        for (int p = 1; p <= 3; p++) {
            titles.add("第 " + p + " 页，第 1 ~ 20 题");
            marks.add("（第 " + p + " 页 / 共 3 页）");
        }
        assertEquals(titles, DocxReader.groupTitles(answer));
        for (String name : files()) {
            String text = DocxReader.text(DocxReader.parse(file(name)).getDocumentElement());
            for (String mark : marks) assertTrue(text.contains(mark), name + " 缺 " + mark);
        }

        clearDir();
        backHome(robot);
        openGrade5(robot);
        assertTrue(answer(robot).isSelected());
        assertExplanation(robot, true, true);
        generate(robot, "20", "1");
        assertExplained("五年级上册", 20);
        answer = DocxReader.parse(file("五年级上册_答案.docx"));
        assertEquals(List.of(), DocxReader.groupTitles(answer));
        assertEquals("nextPage", DocxReader.attr(answer.getDocumentElement(), "w:type", "w:val"));
        for (Element row : DocxReader.all(answer.getDocumentElement(), "w:tr")) assertEquals(4, DocxReader.all(row, "w:tc").size());
    }

    /** covers: SC-32 */
    @Test
    @DisplayName("TC-UI-FUNCTIONAL-004 界面导出分数题和乘方题/paper-export/answer-explanation-export")
    void exportedFractionsAndPowers(FxRobot robot) throws Exception {
        open(robot, "五年级", "下 册", "异分母分数加法口算");
        checkBoth(robot);
        generate(robot, "20", "1");
        List<Detail> fractions = DocxReader.details(DocxReader.parse(file("五年级下册_答案.docx")));
        assertEquals(20, fractions.size());
        for (Detail d : fractions) {
            assertTrue(d.paragraphs().stream().skip(1).anyMatch(p -> DocxReader.first(p, "m:f") != null), d.equation());
            for (Element p : d.paragraphs()) {
                for (Run r : DocxReader.runs(p)) assertFalse(!r.math() && r.text().matches(".*\\d/\\d.*"), r.text());
            }
        }
        backHome(robot);
        open(robot, "七年级", "上 册", "有理数乘方口算");
        generate(robot, 30_000);
        List<Detail> powers = DocxReader.details(DocxReader.parse(file("七年级上册_答案.docx")));
        assertEquals(20, powers.size());
        for (Detail d : powers) {
            String steps = String.join("", d.steps());
            assertTrue(steps.matches(".*[²³⁴⁵⁶⁷⁸⁹].*"), d.equation() + steps);
            assertFalse(steps.contains("^"));
        }
    }

    /** covers: SC-37 */
    @Test
    @DisplayName("TC-UI-FUNCTIONAL-006 界面导出后查看详解/paper-export/answer-explanation-export")
    void exportedExplanationLayout(FxRobot robot) throws Exception {
        open(robot, "九年级", "上 册", "特殊角三角函数口算");
        checkBoth(robot);
        generate(robot, "20", "1");
        Document doc = DocxReader.parse(file("九年级上册_答案.docx"));
        List<Detail> details = DocxReader.details(doc);
        assertEquals(20, details.size());
        for (Detail d : details) {
            assertTrue(d.bases().startsWith("依据：") && d.bases().length() > 3);
            assertFalse(d.steps().isEmpty());
            for (int i = 0; i < d.steps().size(); i++) assertTrue(d.steps().get(i).matches((char) ('①' + i) + " .+（[^（）]+.*）"), d.steps().get(i));
            assertColors(d);
        }
        List<Element> sections = DocxReader.all(doc.getDocumentElement(), "w:sectPr");
        assertEquals("2", DocxReader.attr(sections.get(sections.size() - 1), "w:cols", "w:num"));
    }

    private static void assertColors(Detail d) {
        assertTrue(d.paragraphs().size() >= 3, "应有等式、依据和步骤: " + d.equation());
        for (Run r : DocxReader.runs(d.paragraphs().get(0))) assertEquals("B22222", r.color());
        for (Element p : d.paragraphs().subList(1, d.paragraphs().size())) {
            for (Run r : DocxReader.runs(p)) assertTrue(r.black(), r.text());
        }
    }

    /** covers: SC-34 */
    @Test
    @DisplayName("TC-UI-BOUNDARY-001 界面按最大题量导出/paper-export/answer-explanation-export")
    void exportsMaxSize(FxRobot robot) throws Exception {
        clickCardButton(robot, "九年级", "年级综合");
        checkBoth(robot);
        fill(robot, "200", "50");
        generate(robot, 600_000);
        assertTrue(hasLabel(robot, "共计: 10000 道题目"), describeScreen(robot));
        file("九年级综合_口算题.docx");
        assertEquals(10000, DocxReader.details(DocxReader.parse(file("九年级综合_答案.docx"))).size());
    }

    /** covers: SC-35 */
    @Test
    @DisplayName("TC-UI-BOUNDARY-002 界面导出最长题型/paper-export/answer-explanation-export")
    void uiExportedCellsStayOnOneLineInWps(FxRobot robot) throws Exception {
        String[][] types = {{"六年级", "小学总复习数与代数计算"}, {"九年级", "二次函数顶点坐标口算"}};
        for (String[] t : types) {
            open(robot, t[0], "下 册", t[1]);
            checkBoth(robot);
            generate(robot, "200", "1");
            for (String kind : List.of("_口算题.docx", "_答案.docx")) {
                List<String[]> all = WpsMeasure.run(file(t[0] + "下册" + kind), "cells", 15);
                List<String[]> cells = WpsMeasure.rows(all, "cell");
                assertEquals(200, cells.size());
                assertEquals("50", cells.get(199)[2]);
                assertEquals("4", cells.get(199)[3]);
                assertTrue(cells.get(199)[10].startsWith("200."), cells.get(199)[10]);
                assertEquals(List.of(), WpsMeasure.badCells(all));
            }
            backHome(robot);
        }
    }

    /** covers: SC-36 */
    @Test
    @DisplayName("TC-UI-BOUNDARY-003 界面导出一百题/paper-export/answer-explanation-export")
    void uiExportedHundredQuestionsFitOnePageInWps(FxRobot robot) throws Exception {
        open(robot, "七年级", "下 册", "完全平方公式口算展开");
        checkBoth(robot);
        generate(robot, "100", "2");
        WpsMeasure.assertOnePageEach(file("七年级下册_口算题.docx"), 2, "七年级第二学期口算题");
    }

    // ---------- 普通题、分数题和颜色 ----------

    /** covers: SC-17, SC-18, SC-19 */
    @Test
    @DisplayName("TC-UI-FUNCTIONAL-001 002 003 界面导出普通题型和分数题型/paper-export/docx-math-rendering")
    void exportedMath(FxRobot robot) throws Exception {
        open(robot, "三年级", "上 册", "整十整百数乘一位数");
        generate(robot, "12", "1");
        Element root = DocxReader.parse(file("三年级上册_口算题.docx")).getDocumentElement();
        assertEquals(12, DocxReader.cellTexts(file("三年级上册_口算题.docx")).size());
        assertNull(DocxReader.first(root, "m:oMath"));
        for (Run r : DocxReader.runs(DocxReader.first(root, "w:tbl"))) {
            assertEquals("Times New Roman", DocxReader.attr(r.element(), "w:rFonts", "w:ascii"));
            assertEquals("SimSun", DocxReader.attr(r.element(), "w:rFonts", "w:eastAsia"));
        }

        backHome(robot);
        open(robot, "六年级", "上 册", "分数乘整数口算");
        click(robot, answer(robot));
        generate(robot, 30_000);
        root = DocxReader.parse(file("六年级上册_口算题.docx")).getDocumentElement();
        List<Element> cells = DocxReader.all(root, "w:tc");
        assertEquals(12, cells.size());
        for (Element cell : cells) {
            assertEquals("bar", DocxReader.attr(DocxReader.first(cell, "m:f"), "m:type", "m:val"));
            for (Run r : DocxReader.runs(cell)) assertFalse(r.text().contains("/"));
        }
        List<String> paper = DocxReader.cellTexts(file("六年级上册_口算题.docx")), answer = DocxReader.cellTexts(file("六年级上册_答案.docx"));
        assertEquals(12, answer.size());
        for (int i = 0; i < 12; i++) assertTrue(answer.get(i).startsWith(paper.get(i)) && answer.get(i).length() > paper.get(i).length());
    }

    /** covers: SC-20, SC-21 */
    @Test
    @DisplayName("TC-UI-FUNCTIONAL-004 005 界面勾选详解后的颜色/paper-export/docx-math-rendering")
    void exportedColors(FxRobot robot) throws Exception {
        openGrade5(robot);
        checkBoth(robot);
        generate(robot, "12", "1");
        checkColors("五年级上册_答案.docx");

        backHome(robot);
        open(robot, "六年级", "上 册", "分数乘整数口算");
        generate(robot, 30_000);
        List<Detail> details = checkColors("六年级上册_答案.docx");
        for (Element cell : DocxReader.all(DocxReader.parse(file("六年级上册_答案.docx")).getDocumentElement(), "w:tc")) {
            assertNotNull(DocxReader.first(cell, "m:f"));
        }
        for (Detail d : details) assertNotNull(DocxReader.first(d.paragraphs().get(0), "m:f"));
        assertTrue(details.stream().anyMatch(d -> d.paragraphs().stream().skip(2).anyMatch(p -> DocxReader.first(p, "m:f") != null)));
    }

    private List<Detail> checkColors(String name) throws Exception {
        Document doc = DocxReader.parse(file(name));
        List<Element> cells = DocxReader.all(doc.getDocumentElement(), "w:tc");
        assertEquals(12, cells.size());
        for (Element cell : cells) for (Run r : DocxReader.runs(cell)) assertEquals("B22222", r.color());
        List<Detail> details = DocxReader.details(doc);
        assertEquals(12, details.size());
        details.forEach(MainViewExplanationUiTest::assertColors);
        return details;
    }
}
