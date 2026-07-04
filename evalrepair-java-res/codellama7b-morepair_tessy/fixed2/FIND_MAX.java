package humaneval.buggy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;

public class FIND_MAX {
    public static String find_max(String[] words) {
        ArrayList<String> words_list = new ArrayList<String>(Arrays.asList(words));
        Comparator<String> cmp = new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
                if (getSet(o1).size() == getSet(o2).size()) {
                    return o1.compareTo(o2);
                }
                return getSet(o1).size() - getSet(o2).size();
            }
            public HashSet<Character> getSet (String str) {
                Character[] charArray = str.toCharArray();
                HashSet<Character> set = new HashSet<>();
                for (Character c : charArray) {
                    set.add(c);
                }
                return set;
            }
        };
        words_list.sort(cmp);
        return words_list.get(words_list.size() - 1);
    }
}
