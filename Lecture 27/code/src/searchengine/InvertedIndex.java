package searchengine;

import java.util.*;

final class InvertedIndex {
    // term -> (document ID -> term frequency)
    private final Map<String, Map<String, Integer>> index = new HashMap<>();

    void add(Document document) {
        for (String word : TextProcessor.tokenize(document.getContent())) {
            if (!index.containsKey(word)) {
                index.put(word, new HashMap<>());
            }

            Map<String, Integer> postings = index.get(word);

            int frequency = postings.getOrDefault(
                    document.getId(), 0
            );

            postings.put(document.getId(), frequency + 1);
        }
    }

    void remove(Document document) {
        Set<String> words = new HashSet<>(
                TextProcessor.tokenize(document.getContent()));

        for (String word : words) {
            Map<String, Integer> postings = index.get(word);

            if (postings == null)
                continue;

            postings.remove(document.getId());

            if (postings.isEmpty())
                index.remove(word);
        }
    }

    Set<String> search(Set<String> keywords, MatchType matchType) {
        Set<String> candidates = new HashSet<>();

        boolean first = true;

        for (String keyword : keywords) {

            Map<String, Integer> postings = index.getOrDefault(
                    keyword, Collections.emptyMap());

            if (first || matchType == MatchType.OR) {
                candidates.addAll(postings.keySet());
            } else {
                candidates.retainAll(postings.keySet());
            }

            first = false;

            if (matchType == MatchType.AND && candidates.isEmpty())
                break;
        }

        return candidates;
    }

    int getScore(String documentId, Set<String> keywords) {
        int score = 0;

        for (String keyword : keywords) {
            score += index.getOrDefault(keyword, Collections.emptyMap())
                          .getOrDefault(documentId, 0);
        }

        return score;
    }
}
