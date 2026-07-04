package humaneval.fixed;

import java.util.Comparator;
import java.util.HashMap;

/*
 * Given a string representing a space separated lowercase letters, return a dictionary
    of the letter with the most repetition and containing the corresponding count.
    If several letters have the same occurrence, return all of them.
    
    Example:
    histogram('a b c') == {'a': 1, 'b': 1, 'c': 1}
    histogram('a b b a') == {'b': 2, 'a': 1}
    histogram('a b c a b') == {'a': 2, 'b': 2, 'c': 1}
    histogram('b b b b a') == {'a': 1, 'b': 4}
    histogram('') == {}
 */

public class HISTOGRAM {
    public static HashMap<Character, Integer> histogram(String s) {
        HashMap<Character, Integer> res = new HashMap<Character, Integer>();
        if(s.isEmpty()) return res;
        int max = 0;
        String[] letters = s.split(" ");
        for (String letter : letters) {
            int cnt = 1;
            if (res.containsKey(letter.charAt(0))) {
                cnt = res.get(letter.charAt(0)) + 1;
            }
            if (cnt > max) {
                max = cnt;
                res.clear();
            }
            if (cnt == max) {
                res.put(letter.charAt(0), cnt);
            }
        }
        return res;
    }
}
