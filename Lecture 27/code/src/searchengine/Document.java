package searchengine;

import java.util.*;

public final class Document {
    private final String id, title, content;
    private final Set<String> tags;
    private final int views;

    public Document(String id, String title, String content,
                    Set<String> tags, int views) {

        if (id == null || id.trim().isEmpty())
            throw new IllegalArgumentException("Document ID is required");

        if (views < 0)
            throw new IllegalArgumentException("Views cannot be negative");

        this.id = id;
        this.title = Objects.requireNonNull(title);
        this.content = Objects.requireNonNull(content);
        this.tags = Collections.unmodifiableSet(
                TextProcessor.normalizeTags(tags));
        this.views = views;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getContent() { return content; }
    public Set<String> getTags() { return tags; }
    public int getViews() { return views; }
}
