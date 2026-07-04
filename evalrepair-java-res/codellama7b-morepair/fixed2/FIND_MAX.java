package humaneval.buggy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

// Write a function that accepts a list of strings.
// The list contains different words. Return the word with maximum number
// of unique characters. If multiple strings have maximum number of unique
// characters, return the one which comes first in lexicographical order.

// find_max(["name", "of", "string"]) == "string"
// find_max(["name", "enam", "game"]) == "enam"
// find_max(["aaaaaaa", "bb","cc"]) == "aaaaaaa"

public class FIND_MAX {
    public static String find_max(String[] words) {
        Map<Character, Integer> unique = new HashMap<>();
        ArrayList<String> words_list = new ArrayList<String>(Arrays.asList(words));
        Collections.sort(
            words_list,
            (w1, w2) -> {
                for (int i = 0; i < w2.length(); i++) {
                    Character letter = w2.charAt(i);
                    unique.compute(letter, (k, v) -> v == null? 1 : (int)v + 1);
                }
                for (int i = 0; i < w1.length(); i++) {
                    Character letter = w1.charAt(i);
                    unique.compute(letter, (k, v) -> v == null? 1 : (int)v - 1);
                }
                return unique.size();
            }
        );
        return words_list.get(0);
    }
}
