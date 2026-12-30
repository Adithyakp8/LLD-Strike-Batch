package searchengine;

import java.util.*;

public final class KeywordFrequencyRanking implements RankingStrategy {
    @Override
    public void rank(List<SearchResult> results) {
        results.sort(Comparator.comparingInt(SearchResult::getKeywordScore)
                .reversed()
                .thenComparing(result -> result.getDocument().getId()));
    }
}
