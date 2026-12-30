package searchengine;

import java.util.*;

public class SearchEngineTest {
    public static void main(String[] args) {
        SearchEngine engine = new SearchEngine();
        engine.addDocument(doc("D1", "Java design patterns. Java programming.", 1200, "java", "programming"));
        engine.addDocument(doc("D2", "Java programming fundamentals. Java Java.", 2500, "java", "beginner"));
        engine.addDocument(doc("D3", "Python design patterns. Python.", 800, "python", "programming"));
        engine.addDocument(doc("D4", "Java design patterns. Java design patterns.", 500, "java", "programming"));
        engine.addDocument(doc("D5", "JavaScript only", 900, "web"));

        SearchQuery and = new SearchQuery.Builder("JAVA, patterns!")
                .addTag(" Programming ").matchType(MatchType.AND).build();
        expect(engine.search(and), "D4:4", "D1:3");
        expect(engine.search(new SearchQuery.Builder("java patterns java").build()), "D4:4", "D1:3");
        expect(engine.search(new SearchQuery.Builder("java patterns").matchType(MatchType.OR).build()), "D4:4", "D1:3", "D2:3", "D3:1");
        expect(engine.search(new SearchQuery.Builder("java patterns").ranking(new PopularityRanking()).limit(1).build()), "D1:3");
        expect(engine.search(new SearchQuery.Builder("java").addTag("java").addTag("beginner").build()), "D2:3");
        expect(engine.search(new SearchQuery.Builder("java missing").build()));
        expect(engine.search(new SearchQuery.Builder("missing java").matchType(MatchType.OR).build()), "D2:3", "D1:2", "D4:2");
        if (!engine.removeDocument("D4") || engine.removeDocument("D4")) throw new AssertionError("Deletion");
        expect(engine.search(and), "D1:3");
        try {
            engine.addDocument(doc("D1", "unindexed", 0));
            throw new AssertionError("Duplicate ID allowed");
        } catch (IllegalArgumentException expected) { }
        expect(engine.search(new SearchQuery.Builder("unindexed").build()));
        try {
            new SearchQuery.Builder("!!!");
            throw new AssertionError("Empty keyword query allowed");
        } catch (IllegalArgumentException expected) { }
        try {
            new SearchQuery.Builder("java").limit(0);
            throw new AssertionError("Invalid limit accepted");
        } catch (IllegalArgumentException expected) { }
        System.out.println("All search engine tests passed.");
    }

    private static Document doc(String id, String text, int views, String... tags) {
        return new Document(id, id, text, new HashSet<>(Arrays.asList(tags)), views);
    }

    private static void expect(List<SearchResult> results, String... expected) {
        List<String> actual = new ArrayList<>();
        for (SearchResult result : results)
            actual.add(result.getDocument().getId() + ":" + result.getKeywordScore());
        if (!actual.equals(Arrays.asList(expected)))
            throw new AssertionError("Expected " + Arrays.toString(expected) + ", got " + actual);
    }
}
