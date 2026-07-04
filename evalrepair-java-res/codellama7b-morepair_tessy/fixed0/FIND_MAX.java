package humaneval.buggy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;

public class FIND_MAX {
    public static String find_max(String[] words) {
        ArrayList<String> words_list = new ArrayList<String>(Arrays.asList(words));
        Collections.sort(
            words_list,
            new Comparator<String>() {
                @Override
                public int compare(String w1, String w2) {
                    Character[] c1 = w1.chars().mapToObj(c -> (char)c).toArray(Character[]::new);
                    HashSet<Character> s1 = new HashSet<Character>(Arrays.asList(c1));
                    Character[] c2 = w2.chars().mapToObj(c -> (char)c).toArray(Character[]::new);
                    HashSet<Character> s2 = new HashSet<Character>(Arrays.asList(c2));
                    if (s1.size()!= s2.size()) {
                        return s1.size() - s2.size();
                    }
                    return w1.compareTo(w2);
                }
            }
        );
        return words_list.get(0);
    }
}
