package com.lxp.utility;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

public class QueryUtil {
    private static final String XML_FILE_PATH = "queries.xml";

    private static final Map<String, String> queries = new HashMap<>();

    static {
        loadQueries();
    }

    public static String getQuery(String key) {
        return queries.get(key);
    }

    private static void loadQueries() {
        try (InputStream inputStream = QueryUtil.class.getClassLoader()
                .getResourceAsStream(XML_FILE_PATH)) {
            Objects.requireNonNull(inputStream,
                    String.format("Resource '%s' not found!", XML_FILE_PATH));

            Document document =
                    DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(inputStream);
            document.getDocumentElement().normalize();

            NodeList nodeList = document.getElementsByTagName("query");
            for (int i = 0; i < nodeList.getLength(); i++) {
                Element queryElement = (Element) nodeList.item(i);

                String id = queryElement.getAttribute("key");
                String sql = queryElement.getTextContent().trim();

                queries.put(id, sql);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
