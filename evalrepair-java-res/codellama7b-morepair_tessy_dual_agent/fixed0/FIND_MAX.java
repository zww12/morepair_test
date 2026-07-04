package humaneval.buggy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;

// Write a function that accepts a list of strings.
// The list contains different words. Return the word with maximum number
// of unique characters. If multiple strings have maximum number of unique
// characters, return the one which comes first in lexicographical order.

// find_max(["name", "of", "string"]) == "string"
// find_max(["name", "enam", "game"]) == "enam"
// find_max(["aaaaaaa", "bb","cc"]) == "aaaaaaa"

public class FIND_MAX {
    public static String find_max(String[] words) {
        String ans = "";
        for (String word : words) {
            HashSet<Character> uniques = new HashSet<Character>();
            for (char c : word.toCharArray()) {
                uniques.add(c);
            }
            if (uniques.size() > ans.length()) {
                ans = word;
            } else if (uniques.size() == ans.length() && word.compareTo(ans) < 0) {
                ans = word;
            }
        }
        return ans;
    }
}
