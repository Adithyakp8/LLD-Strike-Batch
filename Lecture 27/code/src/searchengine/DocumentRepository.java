package searchengine;

import java.util.*;

final class DocumentRepository {
    private final Map<String, Document> documents = new HashMap<>();

    void add(Document document) {
        if (documents.containsKey(document.getId()))
            throw new IllegalArgumentException("Duplicate document ID");
        documents.put(document.getId(), document);
    }

    Document get(String id) { return documents.get(id); }

    Document remove(String id) { return documents.remove(id); }
}
