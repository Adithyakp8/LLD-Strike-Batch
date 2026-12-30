package searchengine;

import java.util.*;

public final class TextProcessor {
    private TextProcessor() { }

    public static List<String> tokenize(String text) {
        List<String> tokens = new ArrayList<>();
        for (String word : text.toLowerCase(Locale.ROOT)
                .split("[^\\p{L}\\p{N}]+")) {
            if (!word.isEmpty()) tokens.add(word);
        }
        return tokens;
    }

    public static Set<String> normalizeTags(Collection<String> tags) {
        Set<String> normalized = new HashSet<>();

        for (String tag : Objects.requireNonNull(tags)) {
            String value = Objects.requireNonNull(tag)
                    .trim().toLowerCase(Locale.ROOT);
            if (!value.isEmpty()) normalized.add(value);
        }
        return normalized;
    }
}
