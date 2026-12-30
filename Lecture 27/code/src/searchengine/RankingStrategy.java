package searchengine;

import java.util.List;

public interface RankingStrategy {
    void rank(List<SearchResult> results);
}
