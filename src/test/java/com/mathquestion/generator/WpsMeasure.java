package com.mathquestion.generator;

import com.mathquestion.model.Question;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

/**
 * 测试用：调用 measure-docx-wps.ps1，在 WPS 里打开导出的文档并读出位置。
 * 本机没有 WPS、打不开或超时都算失败，不跳过。
 */
public final class WpsMeasure {

    private static final Path SCRIPT = Path.of("tests/api/paper-export/measure-docx-wps.ps1");
    /** 带题号表格的列宽和左边距（磅） */
    private static final double COLUMN = 120.45, LEFT_MARGIN = 1.5;
    private static final double ROW_HEIGHT = 25;

    private WpsMeasure() {}

    /** 返回脚本输出的各行，按制表符拆开 */
    public static List<String[]> run(File docx, String mode, int timeoutMinutes) throws Exception {
        Path out = Files.createTempFile("mq-wps", ".tsv");
        List<Long> before = wpsProcesses();
        try {
            Process p = new ProcessBuilder("powershell", "-NoProfile", "-ExecutionPolicy", "Bypass", "-File", SCRIPT.toAbsolutePath().toString(),
                    "-Path", docx.getAbsolutePath(), "-Mode", mode, "-Out", out.toString())
                    .redirectErrorStream(true).redirectOutput(ProcessBuilder.Redirect.DISCARD).start();
            boolean done = p.waitFor(timeoutMinutes, TimeUnit.MINUTES);
            if (!done) p.destroy();
            // 不自动结束 WPS，免得误关别人正在用的窗口，只报出可能残留的进程号
            assertTrue(done, () -> timeoutMinutes + " 分钟内没有测完，可能有弹窗挡住: " + docx
                    + "，可能残留的 WPS 进程: " + wpsProcesses().stream().filter(id -> !before.contains(id)).toList());
            List<String> lines = Files.readAllLines(out, StandardCharsets.UTF_8);
            assertEquals(0, p.exitValue(), "WPS 测量失败: " + lines);
            List<String[]> rows = lines.stream().map(l -> l.split("\t", -1)).toList();
            // 启动重试的记录排在最前面，去掉后第一行是文档信息
            rows = rows.stream().filter(r -> !r[0].equals("retry")).toList();
            System.out.println("[WPS] " + docx.getName() + " " + mode + " 页数=" + rows.get(0)[1] + " 打开用时=" + rows.get(0)[2] + "秒");
            return rows;
        } finally {
            Files.deleteIfExists(out);
        }
    }

    private static List<Long> wpsProcesses() {
        return ProcessHandle.allProcesses().filter(h -> h.info().command().orElse("").toLowerCase().endsWith("\\wps.exe")).map(ProcessHandle::pid).toList();
    }

    public static List<String[]> rows(List<String[]> all, String kind) {
        return all.stream().filter(r -> r[0].equals(kind)).toList();
    }

    /** 检查每个单元格：不折行、不超出右边、不超过行高；返回有问题的格子 */
    public static List<String> badCells(List<String[]> all) {
        List<String[]> cells = rows(all, "cell");
        double left = Double.parseDouble(cells.get(0)[5]) - LEFT_MARGIN;
        List<String> bad = new ArrayList<>();
        for (String[] c : cells) {
            double y1 = Double.parseDouble(c[6]), x2 = Double.parseDouble(c[7]), y2 = Double.parseDouble(c[8]), height = Double.parseDouble(c[9]);
            String problem = "";
            if (Math.abs(y1 - y2) > 1) problem += " 折行";
            if (x2 > left + COLUMN * Integer.parseInt(c[3]) + 0.1) problem += " 超出右边";
            if (height > ROW_HEIGHT) problem += " 超过行高 " + height;
            if (!problem.isEmpty()) bad.add(c[10] + problem);
        }
        return bad;
    }

    /** WPS 把公式里的字母读成数学斜体（𝑚、ℎ），还原成普通字母；上标等其他符号不变 */
    private static String plainLetters(String text) {
        StringBuilder sb = new StringBuilder();
        text.codePoints().forEach(c -> {
            String s = Character.toString(c);
            sb.append(c >= 0x1D400 && c <= 0x1D7FF || c == 0x210E ? Normalizer.normalize(s, Normalizer.Form.NFKC) : s);
        });
        return sb.toString();
    }

    /** 每行 4 题、题目齐全，并且没有有问题的格子 */
    public static void assertCellsFit(File docx, List<Question> page, boolean answer) throws Exception {
        List<String[]> all = run(docx, "cells", 15);
        List<String[]> cells = rows(all, "cell");
        assertEquals(page.size(), cells.size(), docx.getName());
        for (int i = 0; i < cells.size(); i++) {
            assertEquals(String.valueOf(i / 4 + 1), cells.get(i)[2]);
            assertEquals(String.valueOf(i % 4 + 1), cells.get(i)[3]);
            Question q = page.get(i);
            // WPS 读公式时不带分数线
            String expected = NumberedTableTest.number(i + 1, q.getExpression()) + (answer ? q.getFullEquation() : q.getExpression()).replace("/", "");
            assertEquals(expected.replace(" ", ""), plainLetters(cells.get(i)[10]).replace(" ", ""));
        }
        assertEquals(List.of(), badCells(all), docx.getName());
    }

    /** 每页试卷的主标题、学生信息栏、第 1 题和最后一题都在同一张纸上，总页数等于试卷页数 */
    public static void assertOnePageEach(File paper, int pages, String title) throws Exception {
        List<String[]> all = run(paper, "pages", 15);
        assertEquals(String.valueOf(pages), all.get(0)[1], "总页数");
        assertEquals(595.3, Double.parseDouble(all.get(0)[3]), 0.2);
        assertEquals(841.9, Double.parseDouble(all.get(0)[4]), 0.2);
        for (int p = 1; p <= pages; p++) {
            String n = String.valueOf(p);
            List<String[]> before = rows(all, "para").stream().filter(r -> r[1].equals(n)).toList();
            assertTrue(before.stream().anyMatch(r -> r[3].equals(title)), "缺主标题");
            assertTrue(before.stream().anyMatch(r -> r[3].startsWith("班级：")), "缺学生信息栏");
            for (String[] r : before) assertEquals(n, r[2], "不在第 " + n + " 张: " + r[3]);
            String[] table = rows(all, "table").get(p - 1);
            assertEquals(List.of(n, n), List.of(table[2], table[3]), "第 1 题和最后一题所在的页");
            assertEquals("100", table[4]);
        }
    }
}
