package searchengine;

public final class SearchResult {
    private final Document document;
    private final int keywordScore;

    public SearchResult(Document document, int keywordScore) {
        this.document = document;
        this.keywordScore = keywordScore;
    }

    public Document getDocument() { return document; }
    public int getKeywordScore() { return keywordScore; }

    @Override
    public String toString() {
        return document.getId() + " | " + document.getTitle()
                + " | Keyword score: " + keywordScore
                + " | Views: " + document.getViews();
    }
}
