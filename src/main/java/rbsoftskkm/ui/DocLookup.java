package rbsoftskkm.ui;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.Map;

/**
 * Описания методов, типов и полей коннектора для всплывающих подсказок.
 */
public final class DocLookup {

    private static final Map<String, String> METHOD_DOCS = load("methodDocs.json");
    private static final Map<String, String> TYPE_DOCS = load("typeDocs.json");
    private static final Map<String, String> FIELD_DOCS = load("fieldDocs.json");

    private DocLookup() {
    }

    /**
     * Описание идентификатора.
     */
    public static String find(String identifier, boolean call, boolean type, boolean afterDot) {
        String doc = null;
        if (call) {
            doc = METHOD_DOCS.get(identifier);
        }
        if (doc == null && type) {
            doc = TYPE_DOCS.get(identifier);
        }
        if (doc == null && afterDot) {
            doc = FIELD_DOCS.get(identifier);
        }
        if (doc == null) {
            doc = FIELD_DOCS.get(identifier);
        }
        return doc;
    }

    private static Map<String, String> load(String name) {
        try (InputStream in = DocLookup.class.getResourceAsStream("/docs/" + name)) {
            if (in == null) {
                return Map.of();
            }
            return new ObjectMapper().readValue(in, new TypeReference<Map<String, String>>() {});
        } catch (Exception e) {
            return Map.of();
        }
    }
}
