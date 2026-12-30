package searchengine;

import java.util.*;

public final class SearchQuery {
    private final Set<String> keywords;
    private final Set<String> tags;
    private final MatchType matchType;
    private final RankingStrategy rankingStrategy;
    private final int limit;

    private SearchQuery(Builder builder) {
        this.keywords = Collections.unmodifiableSet(
                new LinkedHashSet<>(TextProcessor.tokenize(builder.keywords)));
        this.tags = Collections.unmodifiableSet(
                TextProcessor.normalizeTags(builder.tags));
        this.matchType = builder.matchType;
        this.rankingStrategy = builder.rankingStrategy;
        this.limit = builder.limit;
    }

    public Set<String> getKeywords() { return keywords; }
    public Set<String> getTags() { return tags; }
    public MatchType getMatchType() { return matchType; }
    public RankingStrategy getRankingStrategy() { return rankingStrategy; }
    public int getLimit() { return limit; }

    public static class Builder {
        private final String keywords;
        private final Set<String> tags = new HashSet<>();
        private MatchType matchType = MatchType.AND;
        private RankingStrategy rankingStrategy = new KeywordFrequencyRanking();
        private int limit = 10;

        public Builder(String keywords) {
            if (keywords == null || TextProcessor.tokenize(keywords).isEmpty())
                throw new IllegalArgumentException("At least one keyword is required");
            this.keywords = keywords;
        }

        public Builder addTag(String tag) {
            tags.add(Objects.requireNonNull(tag));
            return this;
        }

        public Builder matchType(MatchType matchType) {
            this.matchType = Objects.requireNonNull(matchType);
            return this;
        }

        public Builder ranking(RankingStrategy rankingStrategy) {
            this.rankingStrategy = Objects.requireNonNull(rankingStrategy);
            return this;
        }

        public Builder limit(int limit) {
            if (limit <= 0) throw new IllegalArgumentException("Limit must be positive");
            this.limit = limit;
            return this;
        }

        public SearchQuery build() {
            return new SearchQuery(this);
        }
    }
}
