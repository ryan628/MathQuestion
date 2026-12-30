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
final class DocxReader {

    private DocxReader() {}

    static Document parse(File docx) throws Exception {
        byte[] xml = BaselineCompareTest.documentXml(docx).getBytes(StandardCharsets.UTF_8);
        return DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(new ByteArrayInputStream(xml));
    }

    /** 全部表格里有内容的单元格文字，按文档顺序 */
    static List<String> cellTexts(File docx) throws Exception {
        List<String> list = new ArrayList<>();
        NodeList cells = parse(docx).getElementsByTagName("w:tc");
        for (int i = 0; i < cells.getLength(); i++) {
            String text = text(cells.item(i));
            if (!text.isEmpty()) list.add(text);
        }
        return list;
    }

    static String text(Node node) {
        String name = node.getNodeName();
        if ("w:t".equals(name) || "m:t".equals(name)) return node.getTextContent();
        if ("m:f".equals(name)) {
            Element f = (Element) node;
            return text(f.getElementsByTagName("m:num").item(0)) + "/" + text(f.getElementsByTagName("m:den").item(0));
        }
        StringBuilder sb = new StringBuilder();
        for (Node c = node.getFirstChild(); c != null; c = c.getNextSibling()) sb.append(text(c));
        return sb.toString();
    }
}
