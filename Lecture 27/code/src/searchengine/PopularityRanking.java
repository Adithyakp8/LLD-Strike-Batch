package searchengine;

import java.util.*;

public final class PopularityRanking implements RankingStrategy {
    @Override
    public void rank(List<SearchResult> results) {
        results.sort(Comparator.comparingInt(
                    (SearchResult result) -> result.getDocument().getViews())
                .reversed()
                .thenComparing(result -> result.getDocument().getId()));
    }
}
