package searchengine;

import java.util.Set;

final class TagFilter {

    boolean matches(Document document, Set<String> requiredTags) {
        return document.getTags().containsAll(requiredTags);
    }
}
