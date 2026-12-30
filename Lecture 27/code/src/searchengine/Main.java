package searchengine;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        SearchEngine engine = new SearchEngine();

        engine.addDocument(new Document("D1", "Java Design Patterns",
                "Java design patterns. Java programming.",
                tags("java", "programming"), 1200));

        engine.addDocument(new Document("D2", "Java Fundamentals",
                "Java programming fundamentals. Java Java.",
                tags("java", "beginner"), 2500));

        engine.addDocument(new Document("D3", "Python Design Patterns",
                "Python design patterns. Python.",
                tags("python", "programming"), 800));

        engine.addDocument(new Document("D4", "Advanced Java Patterns",
                "Java design patterns. Java design patterns.",
                tags("java", "programming"), 500));

        SearchQuery frequencyQuery = new SearchQuery.Builder("java patterns")
                .matchType(MatchType.AND)
                .addTag("programming")
                .ranking(new KeywordFrequencyRanking())
                .limit(5)
                .build();

        print("AND + programming tag + frequency ranking",
                engine.search(frequencyQuery));

        SearchQuery popularityQuery = new SearchQuery.Builder("java patterns")
                .matchType(MatchType.AND)
                .addTag("programming")
                .ranking(new PopularityRanking())
                .build();

        print("AND + programming tag + popularity ranking",
                engine.search(popularityQuery));

        SearchQuery orQuery = new SearchQuery.Builder("java patterns")
                .matchType(MatchType.OR)
                .build();

        print("OR search (all tags)", engine.search(orQuery));

        engine.removeDocument("D4");

        print("After removing D4", engine.search(frequencyQuery));
    }

    private static Set<String> tags(String... values) {
        return new HashSet<>(Arrays.asList(values));
    }

    private static void print(String label, List<SearchResult> results) {
        System.out.println("\n" + label);
        for (SearchResult result : results) System.out.println(result);
    }
}
