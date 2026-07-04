package humaneval.buggy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;

// Write a function that accepts a list of strings.
// The list contains different words. Return the word
// with maximum number of unique characters.

// If multiple strings have maximum number of unique characters,
// return the one which comes first in lexicographical order.

// find_max(["name", "of", "string"]) == "string"
// find_max(["name", "enam", "game"]) == "enam"
// find_max(["aaaaaaa", "bb","cc"]) == "aaaaaaa"

public class FIND_MAX {
    public static String find_max(String[] words) {
        ArrayList<String> words_list = new ArrayList<String>(Arrays.asList(words));
        Collections.sort(
            words_list,
            (w1, w2) -> {
                String w1_lower = w1.toLowerCase();
                String w2_lower = w2.toLowerCase();
                Character[] c1 = w1_lower.chars().mapToObj(c -> (char)c).toArray(Character[]::new);
                HashSet<Character> s1 = new HashSet<Character>(Arrays.asList(c1));
                Character[] c2 = w2_lower.chars().mapToObj(c -> (char)c).toArray(Character[]::new);
                HashSet<Character> s2 = new HashSet<Character>(Arrays.asList(c2));
                int result1 = s1.size();
                int result2 = s2.size();
                if (result1 == result2) {
                    return w1.compareTo(w2);
                } else {
                    return result2 - result1;
                }
            }
        );
        return words_list.get(0);
    }
}
