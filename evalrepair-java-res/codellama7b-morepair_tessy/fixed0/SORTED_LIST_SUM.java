package humaneval.fix;

import java.util.ArrayList;
import java.util.Collections;

/* Write a function that accepts a list of strings as a parameter,
deletes the strings that have odd lengths from it,
and returns the resulted list with a sorted order,
The list is always a list of strings and never an array of numbers,
and it may contain duplicates.
The order of the list should be ascending by length of each word, and you
should return the list sorted by that rule.
If two words have the same length, sort the list alphabetically.
The function should return a list of strings in sorted order.
You may assume that all words will have the same length.
















For example:
assert list_sum(["aa", "a", "aaa"]) => ["ab", "cd"] 
*/

public class SortedListSum {
    public static ArrayList<String> listSum(ArrayList<String> lst) {
        ArrayList<String> result = new ArrayList<>();
        for(String s : lst) {
            if(s.length() % 2!= 0) {
                continue;
            }
            result.add(s);
        }
        Collections.sort(result, (a, b) -> {
            if (a.length() == b.length()) {
                return a.compareTo(b);
            } else {
                return a.length() - b.length();
            }
        });
        return result;
    }
}
