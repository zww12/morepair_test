package humaneval.buggy;

import java.util.HashSet;

public class COUNT_DISTINCT_CHARACTERS {
    public static int count_distinct_characters(String string) {
        HashSet<String> distinct = new HashSet<String>();

        for (char c : string.toCharArray()) {
            distinct.add(String.valueOf(c));
        }
        return distinct.size();
    }
}
