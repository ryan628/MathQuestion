package com.mathquestion.ui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.BooleanSupplier;
import java.util.prefs.Preferences;
import java.util.stream.Collectors;

import javafx.geometry.Bounds;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.DialogPane;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.testfx.api.FxRobot;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;

import com.mathquestion.model.Grade;
import com.mathquestion.model.QuestionType;

/**
 * 年级综合模式界面自动化测试（TestFX）。
 * <p>
 * 导出目录取自偏好设置键 custom_output_dir，只能靠原生文件选择框改，测试点不了；
 * 所以每个用例启动界面前先把该偏好设置指向临时目录，用例结束后恢复原值（ADR-04）。
 * covers: SC-50（首页入口）、SC-51 / SC-52 / SC-55（综合标签）；后续任务往本类追加其余界面场景的用例。
 */
@ExtendWith(ApplicationExtension.class)
class MainViewMixedModeUiTest {

    private static final String PREF_KEY_OUTPUT_DIR = "custom_output_dir";

    /** 偏好设置原值只在第一次启动前保存一次；null 表示原来没有这个键 */
    private static boolean prefSaved = false;
    private static String originalPref;

    private Path tempDir;

    /**
     * 注意：ApplicationExtension 的 @Start 先于 @BeforeEach 执行，
     * 所以偏好设置必须在这里、构造 MainView 之前改好（导出目录在构造时读取）。
     */
    @Start
    void start(Stage stage) throws Exception {
        Preferences prefs = Preferences.userNodeForPackage(MainView.class);
        if (!prefSaved) {
            originalPref = prefs.get(PREF_KEY_OUTPUT_DIR, null);
            prefSaved = true;
        }
        tempDir = Files.createTempDirectory("mq-ui-test");
        prefs.put(PREF_KEY_OUTPUT_DIR, tempDir.toString());
        prefs.flush();

        MainView view = new MainView(stage);
        Scene scene = new Scene(view, 880, 620);
        var cssUrl = MainView.class.getResource("/css/style.css");
        if (cssUrl != null) {
            scene.getStylesheets().add(cssUrl.toExternalForm());
        }
        stage.setScene(scene);
        // 显式定位并置顶：首次显示时窗口坐标可能和系统实际位置不一致，会导致鼠标点偏
        stage.setX(20);
        stage.setY(20);
        stage.setAlwaysOnTop(true);
        stage.show();
        stage.toFront();
        stage.requestFocus();
    }

    @AfterEach
    void cleanUp() {
        restorePref();
        deleteQuietly(tempDir);
    }

    @AfterAll
    static void restorePrefAtEnd() {
        restorePref();
    }

    private static void restorePref() {
        try {
            Preferences prefs = Preferences.userNodeForPackage(MainView.class);
            if (!prefSaved) return;
            if (originalPref == null) {
                prefs.remove(PREF_KEY_OUTPUT_DIR);
            } else {
                prefs.put(PREF_KEY_OUTPUT_DIR, originalPref);
            }
            prefs.flush();
        } catch (Exception e) {
            System.err.println("恢复导出目录偏好设置失败: " + e);
        }
    }

    private static void deleteQuietly(Path dir) {
        if (dir == null) return;
        try {
            File[] files = dir.toFile().listFiles();
            if (files != null) {
                for (File f : files) {
                    if (!f.delete()) f.deleteOnExit();
                }
            }
            if (!dir.toFile().delete()) dir.toFile().deleteOnExit();
        } catch (Exception e) {
            System.err.println("清理临时目录失败: " + e);
        }
    }

    // ---------- 公共辅助方法（后续任务的用例共用） ----------

    /** 当前场景里所有按钮 */
    private static List<Button> allButtons(FxRobot robot) {
        Set<Button> set = robot.lookup(".button").queryAllAs(Button.class);
        return set.stream().collect(Collectors.toList());
    }

    /** 当前场景里文字完全等于 text 的按钮 */
    private static List<Button> buttonsWithText(FxRobot robot, String text) {
        return allButtons(robot).stream().filter(b -> text.equals(b.getText())).collect(Collectors.toList());
    }

    /** 当前场景里文字完全等于 text 的标签 */
    private static List<Label> labelsWithText(FxRobot robot, String text) {
        Set<Label> set = robot.lookup(".label").queryAllAs(Label.class);
        return set.stream().filter(l -> text.equals(l.getText())).collect(Collectors.toList());
    }

    /** 当前屏幕上的标签与按钮文字清单，断言失败时附在信息里，便于看清停在哪一页 */
    private static String describeScreen(FxRobot robot) {
        String labels = robot.lookup(".label").queryAllAs(Label.class).stream()
                .map(Label::getText).filter(t -> t != null && !t.isEmpty()).collect(Collectors.joining(" | "));
        String buttons = allButtons(robot).stream()
                .map(Button::getText).filter(t -> t != null && !t.isEmpty()).collect(Collectors.joining(" | "));
        return "\n  当前标签: " + labels + "\n  当前按钮: " + buttons;
    }

    /** 当前页面里是否存在文字等于 text 的标签 */
    private static boolean hasLabel(FxRobot robot, String text) {
        return !labelsWithText(robot, text).isEmpty();
    }

    /** 轮询等待条件成立（每轮先冲刷界面线程事件），超时返回 false */
    private static boolean waitUntil(FxRobot robot, BooleanSupplier cond, long timeoutMs) {
        long end = System.currentTimeMillis() + timeoutMs;
        while (System.currentTimeMillis() < end) {
            robot.interact(() -> { });
            try {
                if (cond.getAsBoolean()) return true;
            } catch (Exception ignored) {
                // 页面切换瞬间查询可能失败，下一轮再试
            }
            robot.sleep(100);
        }
        return false;
    }

    /** 找到某个年级卡片（如「七年级」）里文字为 btnText 的按钮，按卡片限定范围，避免 9 个同名按钮混淆 */
    private static Button cardButton(FxRobot robot, String gradeName, String btnText) {
        List<Label> names = labelsWithText(robot, gradeName);
        assertEquals(1, names.size(), "首页上应恰好有一个「" + gradeName + "」卡片标题" + describeScreen(robot));
        // 标题标签在 topBox 里，topBox 在卡片 VBox 里
        Node card = names.get(0).getParent().getParent();
        Set<Button> inCard = robot.from(card).lookup(".button").queryAllAs(Button.class);
        List<Button> found = inCard.stream().filter(b -> btnText.equals(b.getText())).collect(Collectors.toList());
        assertEquals(1, found.size(), "「" + gradeName + "」卡片里应恰好有一个「" + btnText + "」按钮");
        return found.get(0);
    }

    /**
     * 在界面线程里调整 ScrollPane，让目标节点进入可视区；
     * 返回 true 表示目标当前已完全在可视区内（或根本不在滚动容器里）。
     */
    private static boolean adjustScroll(Node target) {
        Node n = target.getParent();
        while (n != null && !(n instanceof ScrollPane)) {
            n = n.getParent();
        }
        if (n == null) return true;
        ScrollPane sp = (ScrollPane) n;
        Bounds viewScene = sp.localToScene(sp.getBoundsInLocal());
        Bounds targetScene = target.localToScene(target.getBoundsInLocal());
        if (viewScene == null || targetScene == null) return false;
        if (targetScene.getMinY() >= viewScene.getMinY() && targetScene.getMaxY() <= viewScene.getMaxY()) {
            return true;
        }
        Node content = sp.getContent();
        double extra = content.getLayoutBounds().getHeight() - sp.getViewportBounds().getHeight();
        if (extra <= 0) return false; // 布局还没完成，等下一轮
        Bounds targetInContent = content.sceneToLocal(targetScene);
        double v = (targetInContent.getMinY() - sp.getViewportBounds().getHeight() / 2) / extra;
        sp.setVvalue(Math.max(0, Math.min(1, v)));
        return false;
    }

    /** 首页内容在 ScrollPane 里，七至九年级卡片靠下；点击前先把目标节点滚进可视区并确认 */
    private static void scrollIntoView(FxRobot robot, Node target) {
        boolean ok = waitUntil(robot, () -> {
            AtomicBoolean visible = new AtomicBoolean(false);
            robot.interact(() -> visible.set(adjustScroll(target)));
            return visible.get();
        }, 5000);
        if (!ok) {
            fail("目标按钮始终没能滚进可视区" + describeScreen(robot));
        }
    }

    /**
     * 点击某个年级卡片里的按钮：先滚入可视区，再真点击；
     * 点击后等页面切走（卡片标题消失），没切走就重点，最多 3 次——
     * 只用于吸收窗口刚激活时第一下点击被吞的情况，3 次都没切走会明确报错。
     */
    private static void clickCardButton(FxRobot robot, String gradeName, String btnText) {
        for (int attempt = 1; attempt <= 3; attempt++) {
            Button b = cardButton(robot, gradeName, btnText);
            scrollIntoView(robot, b);
            robot.clickOn(b);
            if (waitUntil(robot, () -> labelsWithText(robot, gradeName).isEmpty(), 3000)) {
                return;
            }
        }
        fail("点击「" + gradeName + "」卡片的「" + btnText + "」3 次后页面仍没有切换" + describeScreen(robot));
    }

    /** 点击当前页上文字为 text 的唯一按钮（每次按当前页重新查找） */
    private static void clickButton(FxRobot robot, String text) {
        List<Button> found = buttonsWithText(robot, text);
        assertEquals(1, found.size(), "当前页应恰好有一个「" + text + "」按钮，实际 " + found.size() + describeScreen(robot));
        robot.clickOn(found.get(0));
        robot.interact(() -> { });
    }

    /** 当前是否在首页（九个年级卡片的标题都在） */
    private static boolean onHomePage(FxRobot robot) {
        return hasLabel(robot, "七年级") && buttonsWithText(robot, "年级综合").size() == 9;
    }

    /**
     * 断言「已退出综合模式」：从首页走一遍单学期（七年级上册 + 上册首个题型），
     * 输入页应是单学期标签、没有「关闭年级综合」按钮；再用单学期的「返  回」逐级退回首页（同时验证单学期返回不变）。
     */
    private static void assertExitedMixedMode(FxRobot robot) {
        assertTrue(waitUntil(robot, () -> onHomePage(robot), 5000), "应已回到首页" + describeScreen(robot));
        String firstType = QuestionType.getByGrade(Grade.GRADE7_TERM1).get(0).getName();
        clickCardButton(robot, "七年级", "上 册");
        clickButton(robot, firstType);
        assertTrue(hasLabel(robot, "七年级第一学期"), "退出综合后输入页应为单学期标签" + describeScreen(robot));
        assertTrue(!hasLabel(robot, "七年级综合"), "退出综合后不应再显示综合标签" + describeScreen(robot));
        assertTrue(buttonsWithText(robot, "关闭年级综合").isEmpty(), "单学期输入页不应有「关闭年级综合」按钮");
        clickButton(robot, "返  回");
        assertTrue(waitUntil(robot, () -> hasLabel(robot, "请选择题型 — 七年级上册"), 5000),
                "单学期输入页「返  回」应回到题型页" + describeScreen(robot));
        clickButton(robot, "返  回");
        assertTrue(waitUntil(robot, () -> onHomePage(robot), 5000), "题型页「返  回」应回到首页" + describeScreen(robot));
    }

    /** 清空导出临时目录里的文件（每步生成前调用，保证只看到本步产出） */
    private void clearExportDir() {
        File[] files = tempDir.toFile().listFiles();
        if (files != null) {
            for (File f : files) {
                assertTrue(f.delete(), "清理导出目录失败: " + f);
            }
        }
    }

    /** 导出目录里现有的文件名清单（排序），断言失败时附上 */
    private String exportDirListing() {
        String[] names = tempDir.toFile().list();
        if (names == null) return "[]";
        java.util.Arrays.sort(names);
        return java.util.Arrays.toString(names);
    }

    /** 找「同时导出答案」勾选框 */
    private static javafx.scene.control.CheckBox exportAnswerCheck(FxRobot robot) {
        List<javafx.scene.control.CheckBox> found = robot.lookup(".check-box")
                .queryAllAs(javafx.scene.control.CheckBox.class).stream()
                .filter(c -> "同时导出答案".equals(c.getText())).collect(Collectors.toList());
        assertEquals(1, found.size(), "输入页应有一个「同时导出答案」勾选框" + describeScreen(robot));
        return found.get(0);
    }

    /** 点「确  定」生成并等结果页出现 */
    private static void generateAndWaitResult(FxRobot robot) {
        clickButton(robot, "确  定");
        assertTrue(waitUntil(robot, () -> !buttonsWithText(robot, "🏠 返回主菜单").isEmpty(), 10000),
                "点「确  定」后应进入结果页" + describeScreen(robot));
    }

    /**
     * 点「实时预览题目」，取出弹窗标题后关闭弹窗。
     * 弹窗是 showAndWait 模态，必须在界面线程里 hide 掉，否则会阻塞后续操作；
     * 标题经 listWindows 过滤出显示中且标题以「题目与答案实时预览」开头的窗口取得。
     */
    private static String openPreviewAndGetTitle(FxRobot robot) {
        List<Button> found = allButtons(robot).stream()
                .filter(b -> b.getText() != null && b.getText().contains("实时预览题目")).collect(Collectors.toList());
        assertEquals(1, found.size(), "结果页应有一个「实时预览题目」按钮" + describeScreen(robot));
        robot.clickOn(found.get(0));

        java.util.concurrent.atomic.AtomicReference<javafx.stage.Window> dialogRef = new java.util.concurrent.atomic.AtomicReference<>();
        boolean opened = waitUntil(robot, () -> {
            for (javafx.stage.Window w : robot.listWindows()) {
                if (w instanceof Stage s && s.isShowing() && s.getTitle() != null
                        && s.getTitle().startsWith("题目与答案实时预览")) {
                    dialogRef.set(s);
                    return true;
                }
            }
            return false;
        }, 5000);
        assertTrue(opened, "点击后应弹出预览窗口");
        String title = ((Stage) dialogRef.get()).getTitle();
        robot.interact(() -> dialogRef.get().hide());
        assertTrue(waitUntil(robot, () -> !dialogRef.get().isShowing(), 3000), "预览窗口应已关闭");
        return title;
    }

    // ---------- 用例 ----------

    /** covers: SC-50；同时验证底座：偏好设置隔离生效、卡片可点 */
    @Test
    @DisplayName("TC-UI-FUNCTIONAL-001 点击七年级年级综合直达输入页/desktop-ui/grade-mixed-mode")
    void testHomeShowsGradeMixedEntry(FxRobot robot) {
        List<Button> mixed = buttonsWithText(robot, "年级综合");
        assertEquals(9, mixed.size(), "首页每个年级卡片都应有一个「年级综合」按钮");

        clickCardButton(robot, "七年级", "年级综合");

        List<Label> pathLabels = robot.lookup(".label").queryAllAs(Label.class).stream()
                .filter(l -> l.getText() != null && l.getText().startsWith("保存路径: "))
                .collect(Collectors.toList());
        assertEquals(1, pathLabels.size(), "进入输入页后应有一个保存路径标签" + describeScreen(robot));
        assertNotNull(tempDir);
        assertTrue(pathLabels.get(0).getText().contains(tempDir.toString()),
                "保存路径应指向临时目录（隔离生效），实际: " + pathLabels.get(0).getText());
    }

    /** covers: SC-51, SC-52, SC-55：综合模式只显示「七年级综合」，不出现题型名；单学期摘要不变 */
    void testMixedLabels(FxRobot robot) {
        String firstType = QuestionType.getByGrade(Grade.GRADE7_TERM1).get(0).getName();

        // ① 综合模式：输入页
        clickCardButton(robot, "七年级", "年级综合");
        assertTrue(hasLabel(robot, "七年级综合"), "输入页年级标签应为「七年级综合」" + describeScreen(robot));
        assertTrue(!hasLabel(robot, firstType), "综合模式输入页不应出现题型名「" + firstType + "」" + describeScreen(robot));

        // ① 综合模式：结果页
        clickButton(robot, "确  定");
        assertTrue(waitUntil(robot, () -> !buttonsWithText(robot, "🏠 返回主菜单").isEmpty(), 10000),
                "点「确  定」后应进入结果页" + describeScreen(robot));
        assertTrue(hasLabel(robot, "七年级综合"), "结果页年级标签应为「七年级综合」" + describeScreen(robot));
        assertTrue(!hasLabel(robot, firstType), "综合模式结果页不应出现题型名「" + firstType + "」" + describeScreen(robot));

        // ② 单学期：三年级上册 + 整十整百数乘一位数，摘要不变
        clickButton(robot, "🏠 返回主菜单");
        clickCardButton(robot, "三年级", "上 册");
        clickButton(robot, "整十整百数乘一位数");
        assertTrue(hasLabel(robot, "三年级第一学期"), "单学期输入页年级标签应为「三年级第一学期」" + describeScreen(robot));
        assertTrue(hasLabel(robot, "整十整百数乘一位数"), "单学期输入页应显示题型标签" + describeScreen(robot));
    }

    /**
     * covers: SC-53, SC-54, SC-56, SC-64（SC-64 出题行为本交付不改，见 decisions.md 豁免，由 Verify 人工抽查）
     * 关闭开关、「返  回」、ESC 三种方式都回首页并退出综合模式；单学期不显示开关且返回逐级不变。
     */
    void testCloseSwitchAndBack(FxRobot robot) {
        // ① 点「关闭年级综合」：按钮在年级标签正下方
        clickCardButton(robot, "七年级", "年级综合");
        List<Label> gradeLabels = labelsWithText(robot, "七年级综合");
        assertEquals(1, gradeLabels.size(), "综合输入页应有年级标签「七年级综合」" + describeScreen(robot));
        List<Button> closeBtns = buttonsWithText(robot, "关闭年级综合");
        assertEquals(1, closeBtns.size(), "综合输入页应有一个「关闭年级综合」按钮" + describeScreen(robot));
        var siblings = gradeLabels.get(0).getParent().getChildrenUnmodifiable();
        assertEquals(siblings.indexOf(gradeLabels.get(0)) + 1, siblings.indexOf(closeBtns.get(0)),
                "「关闭年级综合」应紧贴在年级标签正下方");
        clickButton(robot, "关闭年级综合");
        assertExitedMixedMode(robot);

        // ② 再进综合，点「返  回」回首页
        clickCardButton(robot, "七年级", "年级综合");
        clickButton(robot, "返  回");
        assertExitedMixedMode(robot);

        // ③ 再进综合，先点预设「20 题」按钮拿到焦点（文本框可能先消费 ESC），再按 ESC
        clickCardButton(robot, "七年级", "年级综合");
        clickButton(robot, "20 题");
        robot.type(javafx.scene.input.KeyCode.ESCAPE);
        assertExitedMixedMode(robot);

        // ⑤ 关闭后重选三年级上册 + 整十整百数乘一位数，输入页与结果页都是单学期标签（SC-54）
        clickCardButton(robot, "七年级", "年级综合");
        clickButton(robot, "关闭年级综合");
        assertTrue(waitUntil(robot, () -> onHomePage(robot), 5000), "关闭后应回到首页" + describeScreen(robot));
        clickCardButton(robot, "三年级", "上 册");
        clickButton(robot, "整十整百数乘一位数");
        assertTrue(hasLabel(robot, "三年级第一学期"), "输入页应为单学期标签" + describeScreen(robot));
        clickButton(robot, "确  定");
        assertTrue(waitUntil(robot, () -> !buttonsWithText(robot, "🏠 返回主菜单").isEmpty(), 10000),
                "应进入结果页" + describeScreen(robot));
        assertTrue(hasLabel(robot, "三年级第一学期"), "结果页应为单学期标签" + describeScreen(robot));
        assertTrue(hasLabel(robot, "整十整百数乘一位数"), "结果页应显示题型标签" + describeScreen(robot));
    }

    /**
     * covers: SC-25, SC-27（docx 内标题与副标题由 ExporterTest.testMixedModeDocxTitles 覆盖）
     * 综合模式点「确  定」生成后，磁盘上的文件名是「七年级综合」，不再是「七年级上册」；单学期文件名不变。
     */
    void testGenerateUsesMixedName(FxRobot robot) {
        // ① 综合模式勾选「同时导出答案」生成：口算题与答案两个文件
        clearExportDir();
        clickCardButton(robot, "七年级", "年级综合");
        assertTrue(!exportAnswerCheck(robot).isSelected(), "默认不勾选「同时导出答案」");
        robot.clickOn(exportAnswerCheck(robot));
        robot.interact(() -> { });
        assertTrue(exportAnswerCheck(robot).isSelected(), "点击后应勾选");
        generateAndWaitResult(robot);
        assertTrue(new File(tempDir.toFile(), "七年级综合_口算题.docx").exists(),
                "应生成「七年级综合_口算题.docx」，实际目录: " + exportDirListing());
        assertTrue(new File(tempDir.toFile(), "七年级综合_答案.docx").exists(),
                "应生成「七年级综合_答案.docx」，实际目录: " + exportDirListing());
        assertTrue(!new File(tempDir.toFile(), "七年级上册_口算题.docx").exists(), "不应再出现单学期文件名");

        // ② 返回后重进综合，取消勾选再生成：只有口算题
        clickButton(robot, "🏠 返回主菜单");
        clearExportDir();
        clickCardButton(robot, "七年级", "年级综合");
        assertTrue(exportAnswerCheck(robot).isSelected(), "勾选状态应沿用上次");
        robot.clickOn(exportAnswerCheck(robot));
        robot.interact(() -> { });
        assertTrue(!exportAnswerCheck(robot).isSelected(), "再点一次应取消勾选");
        generateAndWaitResult(robot);
        assertTrue(new File(tempDir.toFile(), "七年级综合_口算题.docx").exists(),
                "应生成「七年级综合_口算题.docx」，实际目录: " + exportDirListing());
        assertTrue(!new File(tempDir.toFile(), "七年级综合_答案.docx").exists(),
                "未勾选答案时不应生成答案文件，实际目录: " + exportDirListing());

        // ③ 回首页走单学期（此时不再勾选答案）：文件名不变
        clickButton(robot, "🏠 返回主菜单");
        clearExportDir();
        clickCardButton(robot, "三年级", "上 册");
        clickButton(robot, "整十整百数乘一位数");
        assertTrue(!exportAnswerCheck(robot).isSelected(), "单学期输入页应沿用「不勾选」");
        generateAndWaitResult(robot);
        assertTrue(new File(tempDir.toFile(), "三年级上册_口算题.docx").exists(),
                "单学期应生成「三年级上册_口算题.docx」，实际目录: " + exportDirListing());
    }

    /**
     * covers: SC-55, SC-57
     * 综合模式预览弹窗标题是「…实时预览 - 七年级综合」，不再显示上册第一个题型名；单学期仍显示所选题型名。
     */
    void testPreviewTitle(FxRobot robot) {
        // ① 综合模式
        clickCardButton(robot, "七年级", "年级综合");
        generateAndWaitResult(robot);
        assertEquals("题目与答案实时预览 - 七年级综合", openPreviewAndGetTitle(robot),
                "综合模式预览弹窗标题不对" + describeScreen(robot));

        // ② 回首页重走单学期生成：标题仍为所选题型名
        clickButton(robot, "🏠 返回主菜单");
        clickCardButton(robot, "三年级", "上 册");
        clickButton(robot, "整十整百数乘一位数");
        generateAndWaitResult(robot);
        assertEquals("题目与答案实时预览 - 整十整百数乘一位数", openPreviewAndGetTitle(robot),
                "单学期预览弹窗标题不对" + describeScreen(robot));
    }

    // ---------- 补充辅助方法（TC 缺口用例共用） ----------

    private static final String LABEL_COUNT = "输入题目数 (每页):";
    private static final String LABEL_PAGES = "出多少页:";

    /** 输入页里紧跟在提示标签后面的输入框（题量框、页数框都是「提示标签 + 输入框」排列） */
    private static TextField fieldAfterLabel(FxRobot robot, String labelText) {
        List<Label> ls = labelsWithText(robot, labelText);
        assertEquals(1, ls.size(), "输入页应恰好有一个「" + labelText + "」标签" + describeScreen(robot));
        var siblings = ls.get(0).getParent().getChildrenUnmodifiable();
        Node n = siblings.get(siblings.indexOf(ls.get(0)) + 1);
        assertTrue(n instanceof TextField, "「" + labelText + "」后面应是输入框");
        return (TextField) n;
    }

    private static void setFieldText(FxRobot robot, TextField field, String text) {
        robot.interact(() -> field.setText(text));
    }

    /** 等错误弹窗出现，取出提示文字并关闭（弹窗是 showAndWait 模态，必须在界面线程里 hide） */
    private static String closeAlertAndGetText(FxRobot robot) {
        java.util.concurrent.atomic.AtomicReference<javafx.stage.Window> ref = new java.util.concurrent.atomic.AtomicReference<>();
        java.util.concurrent.atomic.AtomicReference<String> msg = new java.util.concurrent.atomic.AtomicReference<>();
        boolean opened = waitUntil(robot, () -> {
            for (javafx.stage.Window w : robot.listWindows()) {
                if (w.isShowing() && w.getScene() != null && w.getScene().getRoot() instanceof DialogPane dp) {
                    ref.set(w);
                    msg.set(dp.getContentText());
                    return true;
                }
            }
            return false;
        }, 5000);
        assertTrue(opened, "应弹出提示框");
        robot.interact(() -> ref.get().hide());
        assertTrue(waitUntil(robot, () -> !ref.get().isShowing(), 3000), "提示框应已关闭");
        return msg.get();
    }

    /** 读出 docx 里 word/document.xml 的全部文字 */
    private static String docXml(File docx) throws Exception {
        try (java.util.zip.ZipFile zip = new java.util.zip.ZipFile(docx)) {
            java.util.zip.ZipEntry entry = zip.getEntry("word/document.xml");
            assertNotNull(entry, "docx 里没有 word/document.xml: " + docx);
            try (java.io.InputStream in = zip.getInputStream(entry)) {
                return new String(in.readAllBytes(), java.nio.charset.StandardCharsets.UTF_8);
            }
        }
    }

    /** 综合模式输入页上不应出现上册首个题型名 */
    private static void assertNoTypeLabel(FxRobot robot, Grade grade) {
        String firstType = QuestionType.getByGrade(grade).get(0).getName();
        assertTrue(!hasLabel(robot, firstType), "综合模式不应出现题型名「" + firstType + "」" + describeScreen(robot));
    }

    // ---------- 补充用例：测试设计里有、但此前没有自动化的 TC ----------

    /** covers: SC-51, SC-52（边界年级：一年级与九年级，中文数字写法） */
    @Test
    @DisplayName("TC-UI-BOUNDARY-001 一年级与九年级综合标签/desktop-ui/grade-mixed-mode")
    void testGradeEdgeLabels(FxRobot robot) {
        Object[][] cases = {{"一年级", "一年级综合", Grade.GRADE1_TERM1}, {"九年级", "九年级综合", Grade.GRADE9_TERM1}};
        for (Object[] c : cases) {
            String card = (String) c[0];
            String label = (String) c[1];
            Grade g = (Grade) c[2];
            clickCardButton(robot, card, "年级综合");
            assertTrue(hasLabel(robot, label), card + "输入页年级标签应为「" + label + "」" + describeScreen(robot));
            assertTrue(!hasLabel(robot, g.getYear() + "年级综合"), "不应出现阿拉伯数字写法" + describeScreen(robot));
            assertNoTypeLabel(robot, g);
            generateAndWaitResult(robot);
            assertTrue(hasLabel(robot, label), card + "结果页年级标签应为「" + label + "」" + describeScreen(robot));
            assertTrue(!hasLabel(robot, g.getYear() + "年级综合"), "结果页不应出现阿拉伯数字写法" + describeScreen(robot));
            assertNoTypeLabel(robot, g);
            clickButton(robot, "🏠 返回主菜单");
            assertTrue(waitUntil(robot, () -> onHomePage(robot), 5000), "应回到首页" + describeScreen(robot));
        }
    }

    /** covers: SC-50, SC-53（两轮进入关闭表现一致；题量页数回填上次填的值，Human 对 GAP-001 的决定） */
    @Test
    @DisplayName("TC-UI-IDEMPOTENT-001 两轮进入关闭综合模式表现一致且回填上次题量页数/desktop-ui/grade-mixed-mode")
    void testReenterRefillsCountAndPages(FxRobot robot) {
        clickCardButton(robot, "七年级", "年级综合");
        assertTrue(hasLabel(robot, "七年级综合"), "第一轮输入页年级标签" + describeScreen(robot));
        assertNoTypeLabel(robot, Grade.GRADE7_TERM1);
        setFieldText(robot, fieldAfterLabel(robot, LABEL_COUNT), "50");
        setFieldText(robot, fieldAfterLabel(robot, LABEL_PAGES), "2");
        clickButton(robot, "关闭年级综合");
        assertTrue(waitUntil(robot, () -> onHomePage(robot), 5000), "第一轮关闭应回首页" + describeScreen(robot));

        clickCardButton(robot, "七年级", "年级综合");
        assertTrue(hasLabel(robot, "七年级综合"), "第二轮输入页年级标签" + describeScreen(robot));
        assertNoTypeLabel(robot, Grade.GRADE7_TERM1);
        assertEquals(1, buttonsWithText(robot, "关闭年级综合").size(), "第二轮应只有一个关闭按钮");
        assertEquals("50", fieldAfterLabel(robot, LABEL_COUNT).getText(), "题量框应回填上次值 50");
        assertEquals("2", fieldAfterLabel(robot, LABEL_PAGES).getText(), "页数框应回填上次值 2");
        clickButton(robot, "关闭年级综合");
        assertTrue(waitUntil(robot, () -> onHomePage(robot), 5000), "第二轮关闭应回首页" + describeScreen(robot));
    }

    /** covers: （EXT）综合结果页「再出一组题」保持综合 */
    @Test
    @DisplayName("TC-UI-FUNCTIONAL-010 综合结果页再出一组题保持综合/desktop-ui/grade-mixed-mode")
    void testRegenerateKeepsMixed(FxRobot robot) {
        clickCardButton(robot, "七年级", "年级综合");
        generateAndWaitResult(robot);
        clearExportDir();
        clickButton(robot, "🔄 再出一组题");
        File q = new File(tempDir.toFile(), "七年级综合_口算题.docx");
        assertTrue(waitUntil(robot, q::exists, 10000), "再出一组题后应重新生成「七年级综合_口算题.docx」，实际目录: " + exportDirListing());
        assertTrue(hasLabel(robot, "七年级综合"), "再出一组题后年级标签仍应为综合" + describeScreen(robot));
        assertNoTypeLabel(robot, Grade.GRADE7_TERM1);
        assertTrue(robot.lookup(".label").queryAllAs(Label.class).stream()
                        .anyMatch(l -> l.getText() != null && l.getText().contains("七年级综合_口算题.docx")),
                "结果页文件名应以「七年级综合_」开头" + describeScreen(robot));
    }

    /** covers: （EXT）综合输入页非法题量弹提示，不破坏综合状态 */
    @Test
    @DisplayName("TC-UI-EXCEPTION-001 综合输入页非法题量不破坏综合状态/desktop-ui/grade-mixed-mode")
    void testInvalidCountKeepsMixedState(FxRobot robot) {
        clickCardButton(robot, "七年级", "年级综合");
        String[][] cases = {
                {"0", "每页题目数请输入 1 到 200 之间的正整数！"},
                {"201", "每页题目数请输入 1 到 200 之间的正整数！"},
                {"abc", "请输入合法的数字！"}};
        for (String[] c : cases) {
            setFieldText(robot, fieldAfterLabel(robot, LABEL_COUNT), c[0]);
            clickButton(robot, "确  定");
            assertEquals(c[1], closeAlertAndGetText(robot), "题量 " + c[0] + " 的提示不对");
            assertTrue(hasLabel(robot, "七年级综合"), "弹窗关闭后年级标签应仍为综合" + describeScreen(robot));
            assertNoTypeLabel(robot, Grade.GRADE7_TERM1);
            assertEquals(1, buttonsWithText(robot, "关闭年级综合").size(), "弹窗关闭后关闭按钮应仍在");
        }
    }

    /** covers: SC-23, SC-24, SC-28（导出：单学期勾选与不勾选答案；单学期标题不变） */
    void testSingleTermAnswerExport(FxRobot robot) throws Exception {
        // ① 勾选「同时导出答案」
        clearExportDir();
        clickCardButton(robot, "三年级", "上 册");
        clickButton(robot, "整十整百数乘一位数");
        setFieldText(robot, fieldAfterLabel(robot, LABEL_COUNT), "12");
        robot.clickOn(exportAnswerCheck(robot));
        robot.interact(() -> { });
        assertTrue(exportAnswerCheck(robot).isSelected(), "应已勾选");
        generateAndWaitResult(robot);
        File q = new File(tempDir.toFile(), "三年级上册_口算题.docx");
        File a = new File(tempDir.toFile(), "三年级上册_答案.docx");
        assertTrue(q.exists() && a.exists(), "应同时生成试卷与答案，实际目录: " + exportDirListing());
        assertTrue(hasLabel(robot, "三年级第一学期") && hasLabel(robot, "整十整百数乘一位数"), "结果页摘要" + describeScreen(robot));
        String qXml = docXml(q);
        String aXml = docXml(a);
        assertTrue(aXml.contains("B22222"), "答案文档应为深红色");
        assertTrue(!aXml.contains("班级："), "答案文档不应有学生信息栏");
        assertTrue(qXml.contains("班级："), "试卷文档应有学生信息栏");
        assertTrue(qXml.contains("三年级第一学期口算题") && qXml.contains("整十整百数乘一位数"), "单学期试卷标题不变");
        assertTrue(aXml.contains("三年级第一学期口算题答案"), "单学期答案标题不变");

        // ② 不勾选：只有试卷
        clickButton(robot, "🏠 返回主菜单");
        clearExportDir();
        clickCardButton(robot, "三年级", "上 册");
        clickButton(robot, "整十整百数乘一位数");
        robot.clickOn(exportAnswerCheck(robot));
        robot.interact(() -> { });
        assertTrue(!exportAnswerCheck(robot).isSelected(), "应已取消勾选");
        generateAndWaitResult(robot);
        assertTrue(q.exists(), "应生成试卷，实际目录: " + exportDirListing());
        assertTrue(!a.exists(), "不勾选时不应生成答案文件，实际目录: " + exportDirListing());
    }

    /** covers: SC-26, SC-27（综合模式 2 页：试卷与答案文档标题、副标题页码；等价于在 Word 里看标题） */
    void testMixedDocxTitlesViaUi(FxRobot robot) throws Exception {
        clearExportDir();
        clickCardButton(robot, "七年级", "年级综合");
        setFieldText(robot, fieldAfterLabel(robot, LABEL_COUNT), "6");
        setFieldText(robot, fieldAfterLabel(robot, LABEL_PAGES), "2");
        robot.clickOn(exportAnswerCheck(robot));
        robot.interact(() -> { });
        generateAndWaitResult(robot);
        File q = new File(tempDir.toFile(), "七年级综合_口算题.docx");
        File a = new File(tempDir.toFile(), "七年级综合_答案.docx");
        assertTrue(q.exists() && a.exists(), "应同时生成试卷与答案，实际目录: " + exportDirListing());
        String qXml = docXml(q);
        String aXml = docXml(a);
        assertTrue(qXml.contains("七年级综合口算题"), "试卷主标题");
        assertTrue(aXml.contains("七年级综合口算题答案"), "答案主标题");
        for (String xml : List.of(qXml, aXml)) {
            assertTrue(xml.contains("全册综合（第 1 页 / 共 2 页）"), "副标题第 1 页");
            assertTrue(xml.contains("全册综合（第 2 页 / 共 2 页）"), "副标题第 2 页");
            assertTrue(!xml.contains("七年级第一学期"), "不应出现单学期名称");
        }
    }

    /** covers: SC-63（三年级综合：题量 60、页数 1，汇总提示与生成成功） */
    @Test
    @DisplayName("TC-UI-FUNCTIONAL-001 首页进入三年级综合并生成 60 题/question-generation/grade-mixed-quiz")
    void testMixed60Generate(FxRobot robot) {
        clickCardButton(robot, "三年级", "年级综合");
        assertTrue(hasLabel(robot, "三年级综合"), "输入页年级标签" + describeScreen(robot));
        assertNoTypeLabel(robot, Grade.GRADE3_TERM1);
        setFieldText(robot, fieldAfterLabel(robot, LABEL_COUNT), "60");
        setFieldText(robot, fieldAfterLabel(robot, LABEL_PAGES), "1");
        assertTrue(hasLabel(robot, "📊 共计: 60 道题（共 1 页，每页 60 题）"), "汇总提示应为共计 60 道题" + describeScreen(robot));
        generateAndWaitResult(robot);
        assertTrue(hasLabel(robot, "共计: 60 道题目"), "结果页应显示共计 60 道题目" + describeScreen(robot));
        assertTrue(hasLabel(robot, "三年级综合"), "结果页年级标签" + describeScreen(robot));
    }

    /** covers: SC-64（关闭综合后重选单学期单题型生成 20 题，并抽检导出题面都属该题型） */
    void testSingleTypeAfterCloseSample(FxRobot robot) throws Exception {
        clickCardButton(robot, "七年级", "年级综合");
        clickButton(robot, "关闭年级综合");
        assertTrue(waitUntil(robot, () -> onHomePage(robot), 5000), "关闭后应回首页" + describeScreen(robot));

        clearExportDir();
        clickCardButton(robot, "三年级", "上 册");
        clickButton(robot, "整十整百数乘一位数");
        assertTrue(hasLabel(robot, "三年级第一学期") && hasLabel(robot, "整十整百数乘一位数"), "输入页标签" + describeScreen(robot));
        assertTrue(buttonsWithText(robot, "关闭年级综合").isEmpty(), "单学期不应有关闭按钮");
        setFieldText(robot, fieldAfterLabel(robot, LABEL_COUNT), "20");
        setFieldText(robot, fieldAfterLabel(robot, LABEL_PAGES), "1");
        generateAndWaitResult(robot);

        String xml = docXml(new File(tempDir.toFile(), "三年级上册_口算题.docx"));
        StringBuilder text = new StringBuilder();
        java.util.regex.Matcher t = java.util.regex.Pattern.compile("<w:t[^>]*>([^<]*)</w:t>").matcher(xml);
        while (t.find()) text.append(t.group(1));
        java.util.regex.Matcher m = java.util.regex.Pattern.compile("(\\d+)\\s*×\\s*(\\d+)\\s*[＝=]").matcher(text);
        int n = 0;
        while (m.find()) {
            n++;
            long a = Long.parseLong(m.group(1));
            long b = Long.parseLong(m.group(2));
            assertTrue(a % 10 == 0 && b >= 1 && b <= 9, "题面不属于整十整百数乘一位数: " + m.group());
        }
        assertEquals(20, n, "应抽到 20 道题，文档文字: " + text);
    }

    // ---------- 一个 TC 一个用例：同一场景覆盖多个 TC 时各挂一个入口（聚合器按用例名里的 TC 编号一对一对账） ----------

    @Test
    @DisplayName("TC-UI-FUNCTIONAL-002 综合模式输入页只显示七年级综合/desktop-ui/grade-mixed-mode")
    void tcUi1(FxRobot robot) {
        testMixedLabels(robot);
    }

    @Test
    @DisplayName("TC-UI-FUNCTIONAL-003 综合模式结果页只显示七年级综合/desktop-ui/grade-mixed-mode")
    void tcUi2(FxRobot robot) {
        testMixedLabels(robot);
    }

    @Test
    @DisplayName("TC-UI-FUNCTIONAL-006 单学期输入页与结果页标签不变/desktop-ui/grade-mixed-mode")
    void tcUi3(FxRobot robot) {
        testMixedLabels(robot);
    }

    @Test
    @DisplayName("TC-UI-FUNCTIONAL-004 关闭年级综合回首页并退出综合模式/desktop-ui/grade-mixed-mode")
    void tcUi4(FxRobot robot) {
        testCloseSwitchAndBack(robot);
    }

    @Test
    @DisplayName("TC-UI-FUNCTIONAL-007 综合模式点返回回首页并关闭综合/desktop-ui/grade-mixed-mode")
    void tcUi5(FxRobot robot) {
        testCloseSwitchAndBack(robot);
    }

    @Test
    @DisplayName("TC-UI-FUNCTIONAL-008 综合模式按 ESC 回首页并关闭综合/desktop-ui/grade-mixed-mode")
    void tcUi6(FxRobot robot) {
        testCloseSwitchAndBack(robot);
    }

    @Test
    @DisplayName("TC-UI-FUNCTIONAL-009 单学期输入页无关闭开关且返回仍回题型页/desktop-ui/grade-mixed-mode")
    void tcUi7(FxRobot robot) {
        testCloseSwitchAndBack(robot);
    }

    @Test
    @DisplayName("TC-UI-FUNCTIONAL-005 关闭综合后按三年级上册单题型出题/desktop-ui/grade-mixed-mode")
    void tcUi8(FxRobot robot) {
        testGenerateUsesMixedName(robot);
    }

    @Test
    @DisplayName("TC-UI-FUNCTIONAL-011 综合结果页返回主菜单后改选单学期/desktop-ui/grade-mixed-mode")
    void tcUi9(FxRobot robot) {
        testGenerateUsesMixedName(robot);
    }

    @Test
    @DisplayName("TC-UI-FUNCTIONAL-012 综合模式预览弹窗标题只显示七年级综合/desktop-ui/grade-mixed-mode")
    void tcUi10(FxRobot robot) {
        testPreviewTitle(robot);
    }

    @Test
    @DisplayName("TC-UI-FUNCTIONAL-001 界面勾选后导出两份文件/paper-export/answer-export")
    void tcUi11(FxRobot robot) throws Exception {
        testSingleTermAnswerExport(robot);
    }

    @Test
    @DisplayName("TC-UI-FUNCTIONAL-002 界面不勾选仅得到试卷/paper-export/answer-export")
    void tcUi12(FxRobot robot) throws Exception {
        testSingleTermAnswerExport(robot);
    }

    @Test
    @DisplayName("TC-UI-FUNCTIONAL-006 界面单学期流程回归/paper-export/answer-export")
    void tcUi13(FxRobot robot) throws Exception {
        testSingleTermAnswerExport(robot);
    }

    @Test
    @DisplayName("TC-UI-FUNCTIONAL-003 界面综合模式结果页文件名/paper-export/answer-export")
    void tcUi14(FxRobot robot) {
        testGenerateUsesMixedName(robot);
    }

    @Test
    @DisplayName("TC-UI-FUNCTIONAL-004 Word 中查看综合试卷标题/paper-export/answer-export")
    void tcUi15(FxRobot robot) throws Exception {
        testMixedDocxTitlesViaUi(robot);
    }

    @Test
    @DisplayName("TC-UI-FUNCTIONAL-005 界面综合模式勾选答案/paper-export/answer-export")
    void tcUi16(FxRobot robot) throws Exception {
        testMixedDocxTitlesViaUi(robot);
    }

    @Test
    @DisplayName("TC-UI-FUNCTIONAL-002 关闭年级综合回首页/question-generation/grade-mixed-quiz")
    void tcUi17(FxRobot robot) {
        testCloseSwitchAndBack(robot);
    }

    @Test
    @DisplayName("TC-UI-FUNCTIONAL-003 关闭后重选单学期单题型并生成/question-generation/grade-mixed-quiz")
    void tcUi18(FxRobot robot) throws Exception {
        testSingleTypeAfterCloseSample(robot);
    }

    @Test
    @DisplayName("TC-UI-FUNCTIONAL-004 抽检导出题面属于所选题型/question-generation/grade-mixed-quiz")
    void tcUi19(FxRobot robot) throws Exception {
        testSingleTypeAfterCloseSample(robot);
    }
}
