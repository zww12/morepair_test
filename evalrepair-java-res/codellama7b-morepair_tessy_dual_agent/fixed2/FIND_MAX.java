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
        ArrayList<String> words_list = new ArrayList<String>(Arrays.asList(words));
        Comparator<String> comp = new Comparator<String>() {
            @Override
            public int compare(String s1, String s2) {
                Character[] c1 = s1.chars().mapToObj(c -> (char)c).toArray(Character[]::new);
                HashSet<Character> set1 = new HashSet<Character>(Arrays.asList(c1));
                Character[] c2 = s2.chars().mapToObj(c -> (char)c).toArray(Character[]::new);
                HashSet<Character> set2 = new HashSet<Character>(Arrays.asList(c2));
                return set1.size() - set2.size();
            }
        };
        Collections.sort(words_list, comp);
        return words_list.get(0);
    }
}
