package com.mathquestion.generator;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilderFactory;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * 测试用：读出 docx 正文里的文字，分数还原成「分子/分母」
 */
public final class DocxReader {

    private DocxReader() {}

    /**
     * 一小段文字
     *
     * @param color 颜色，没写时为空串
     * @param size  字号（半磅）
     * @param math  是否在公式里
     * @param nor   是否标了正体
     */
    public record Run(String text, String color, int size, boolean math, boolean nor, Element element) {
        public boolean black() {
            return color.isEmpty() || color.equals("000000") || color.equals("auto");
        }
    }

    /** 详解里的一道题：等式段、依据段、步骤段 */
    public record Detail(int page, String equation, String bases, List<String> steps, List<Element> paragraphs) {
        /** 等式段开头的题号 */
        public int number() {
            return Integer.parseInt(equation.substring(0, equation.indexOf('.')));
        }
    }

    public static Document parse(File docx) throws Exception {
        byte[] xml = BaselineCompareTest.documentXml(docx).getBytes(StandardCharsets.UTF_8);
        return DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(new ByteArrayInputStream(xml));
    }

    /** 全部表格里有内容的单元格文字，按文档顺序 */
    public static List<String> cellTexts(File docx) throws Exception {
        List<String> list = new ArrayList<>();
        for (Element cell : all(parse(docx).getDocumentElement(), "w:tc")) {
            String text = text(cell);
            if (!text.isEmpty()) list.add(text);
        }
        return list;
    }

    public static String text(Node node) {
        String name = node.getNodeName();
        if ("w:t".equals(name) || "m:t".equals(name)) return node.getTextContent();
        if ("m:f".equals(name)) return text(first((Element) node, "m:num")) + "/" + text(first((Element) node, "m:den"));
        StringBuilder sb = new StringBuilder();
        for (Node c = node.getFirstChild(); c != null; c = c.getNextSibling()) sb.append(text(c));
        return sb.toString();
    }

    public static List<Element> all(Element e, String tag) {
        List<Element> list = new ArrayList<>();
        NodeList nodes = e.getElementsByTagName(tag);
        for (int i = 0; i < nodes.getLength(); i++) list.add((Element) nodes.item(i));
        return list;
    }

    public static Element first(Element e, String tag) {
        return (Element) e.getElementsByTagName(tag).item(0);
    }

    /** 第一个 tag 的属性值，没有时为空串 */
    public static String attr(Element e, String tag, String name) {
        Element found = first(e, tag);
        return found == null ? "" : found.getAttribute(name);
    }

    /** 正文里的段落、表格等，按顺序 */
    public static List<Element> body(Document doc) {
        List<Element> list = new ArrayList<>();
        for (Node c = first(doc.getDocumentElement(), "w:body").getFirstChild(); c != null; c = c.getNextSibling()) {
            if (c instanceof Element e) list.add(e);
        }
        return list;
    }

    /** 最后一个表格后面的段落；第一段是分节用的空段落 */
    public static List<Element> afterTables(Document doc) {
        List<Element> list = new ArrayList<>();
        for (Element e : body(doc)) {
            if (e.getNodeName().equals("w:tbl")) list.clear();
            else if (e.getNodeName().equals("w:p")) list.add(e);
        }
        return list;
    }

    public static List<String> groupTitles(Document doc) {
        return afterTables(doc).stream().map(DocxReader::text).filter(DocxReader::isGroupTitle).toList();
    }

    private static boolean isGroupTitle(String text) {
        return text.matches("第 \\d+ 页，第 1 ~ \\d+ 题");
    }

    public static List<Detail> details(Document doc) {
        List<Detail> list = new ArrayList<>();
        int page = 1;
        for (Element p : afterTables(doc)) {
            String t = text(p);
            if (t.isEmpty()) continue;
            if (isGroupTitle(t)) {
                page = Integer.parseInt(t.split(" ")[1]);
            } else if (t.matches("\\d+\\..*")) {
                list.add(new Detail(page, t, "", new ArrayList<>(), new ArrayList<>(List.of(p))));
            } else {
                Detail d = list.remove(list.size() - 1);
                d.paragraphs().add(p);
                if (t.startsWith("依据：")) d = new Detail(d.page(), d.equation(), t, d.steps(), d.paragraphs());
                else d.steps().add(t);
                list.add(d);
            }
        }
        return list;
    }

    public static List<Run> runs(Element e) {
        List<Run> list = new ArrayList<>();
        collect(e, list);
        return list;
    }

    private static void collect(Element e, List<Run> list) {
        boolean math = e.getNodeName().equals("m:r");
        if (math || e.getNodeName().equals("w:r")) {
            if (first(e, math ? "m:t" : "w:t") == null) return;
            String size = attr(e, "w:sz", "w:val");
            list.add(new Run(text(e), attr(e, "w:color", "w:val"), size.isEmpty() ? 0 : Integer.parseInt(size), math, first(e, "m:nor") != null, e));
            return;
        }
        for (Node c = e.getFirstChild(); c != null; c = c.getNextSibling()) if (c instanceof Element x) collect(x, list);
    }
}
