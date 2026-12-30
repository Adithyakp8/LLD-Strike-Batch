package searchengine;

import java.util.*;

public final class SearchEngine {
    private final DocumentRepository repository = new DocumentRepository();
    private final InvertedIndex invertedIndex = new InvertedIndex();
    private final TagFilter tagFilter = new TagFilter();

    public void addDocument(Document document) {
        Objects.requireNonNull(document);
        repository.add(document);
        invertedIndex.add(document);
    }

    public boolean removeDocument(String id) {
        Document document = repository.remove(id);
        if (document == null) return false;
        invertedIndex.remove(document);
        return true;
    }

    public List<SearchResult> search(SearchQuery query) {
        Objects.requireNonNull(query);

        Set<String> ids = invertedIndex.search(
                query.getKeywords(), query.getMatchType());

        List<SearchResult> results = new ArrayList<>();

        for (String id : ids) {
            Document document = repository.get(id);

            if (tagFilter.matches(document, query.getTags())) {
                int score = invertedIndex.getScore(id, query.getKeywords());
                results.add(new SearchResult(document, score));
            }
        }

        query.getRankingStrategy().rank(results);

        return new ArrayList<>(
                results.subList(0, Math.min(query.getLimit(), results.size())));
    }
}
