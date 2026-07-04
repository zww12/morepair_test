package humaneval.buggy;

import java.util.HashSet;

public class COUNT_DISTINCT_CHARACTERS {
    // Return the number of distinct lowercase characters in a string
    public static int count_distinct_characters(String string) {
        // Initialize a set to store unique characters
        HashSet<Character> uniqueChars = new HashSet<>();

        // Iterate over the characters of the string
        for (char c : string.toLowerCase().toCharArray()) {
            // Add lowercase characters to the set
            uniqueChars.add(c);
        }

        return uniqueChars.size();
    }
}
