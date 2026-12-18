package com.mathquestion.ui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.prefs.Preferences;

import javafx.geometry.Bounds;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.stage.Stage;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.testfx.api.FxRobot;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;

/**
 * 年级综合模式界面自动化测试（TestFX）。
 * <p>
 * 导出目录取自偏好设置键 custom_output_dir，只能靠原生文件选择框改，测试点不了；
 * 所以每个用例启动界面前先把该偏好设置指向临时目录，用例结束后恢复原值（ADR-04）。
 * covers: SC-50（首页入口）；后续任务往本类追加 SC-51 ~ SC-57 的用例。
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
        stage.show();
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

    /** 找到某个年级卡片（如「七年级」）里文字为 btnText 的按钮，按卡片限定范围，避免 9 个同名按钮混淆 */
    private static Button cardButton(FxRobot robot, String gradeName, String btnText) {
        List<Label> names = labelsWithText(robot, gradeName);
        assertEquals(1, names.size(), "首页上应恰好有一个「" + gradeName + "」卡片标题");
        // 标题标签在 topBox 里，topBox 在卡片 VBox 里
        Node card = names.get(0).getParent().getParent();
        Set<Button> inCard = robot.from(card).lookup(".button").queryAllAs(Button.class);
        List<Button> found = inCard.stream().filter(b -> btnText.equals(b.getText())).collect(Collectors.toList());
        assertEquals(1, found.size(), "「" + gradeName + "」卡片里应恰好有一个「" + btnText + "」按钮");
        return found.get(0);
    }

    /** 首页内容在 ScrollPane 里，七至九年级卡片靠下；点击前先把目标节点滚进可视区 */
    private static void scrollIntoView(FxRobot robot, Node target) {
        robot.interact(() -> {
            Node n = target.getParent();
            while (n != null && !(n instanceof ScrollPane)) {
                n = n.getParent();
            }
            if (n == null) return;
            ScrollPane sp = (ScrollPane) n;
            Node content = sp.getContent();
            Bounds contentBounds = content.getLayoutBounds();
            Bounds targetInContent = content.sceneToLocal(target.localToScene(target.getBoundsInLocal()));
            double extra = contentBounds.getHeight() - sp.getViewportBounds().getHeight();
            if (extra > 0 && targetInContent != null) {
                double v = (targetInContent.getMinY() - sp.getViewportBounds().getHeight() / 2) / extra;
                sp.setVvalue(Math.max(0, Math.min(1, v)));
            }
        });
        robot.interact(() -> { /* 等一次布局 */ });
    }

    /** 点击某个年级卡片里的按钮：先滚入可视区，再真点击 */
    private static void clickCardButton(FxRobot robot, String gradeName, String btnText) {
        Button b = cardButton(robot, gradeName, btnText);
        scrollIntoView(robot, b);
        robot.clickOn(b);
        robot.interact(() -> { });
    }

    // ---------- 用例 ----------

    /** covers: SC-50；同时验证底座：偏好设置隔离生效、卡片可点 */
    @Test
    void testHomeShowsGradeMixedEntry(FxRobot robot) {
        List<Button> mixed = buttonsWithText(robot, "年级综合");
        assertEquals(9, mixed.size(), "首页每个年级卡片都应有一个「年级综合」按钮");

        clickCardButton(robot, "七年级", "年级综合");

        List<Label> pathLabels = robot.lookup(".label").queryAllAs(Label.class).stream()
                .filter(l -> l.getText() != null && l.getText().startsWith("保存路径: "))
                .collect(Collectors.toList());
        assertEquals(1, pathLabels.size(), "进入输入页后应有一个保存路径标签");
        assertNotNull(tempDir);
        assertTrue(pathLabels.get(0).getText().contains(tempDir.toString()),
                "保存路径应指向临时目录（隔离生效），实际: " + pathLabels.get(0).getText());
    }
}
