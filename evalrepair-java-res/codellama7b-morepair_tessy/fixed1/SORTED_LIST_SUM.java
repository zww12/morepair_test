package humaneval.buggy;

import java.util.ArrayList;
import java.util.Collections;

/* Write a function that accepts a list of strings as a parameter,
deletes the strings that have odd lengths from it,
and returns the resulted list with a sorted order,
The list is always a list of strings and never an array of numbers,
and it may contain duplicates.
For example:
assert list_sort(["aa", "a", "aaa"]) => ["aa"]
assert list_sort(["ab", "a", "aaa", "cd"]) => ["ab", "cd"]
You are given the following incorrect code.
You need to identify the errors and fix them step by step.
Do not provide the whole corrected code.
For each error, you must describe the problem, how to fix it, and apply the fix. */

public class SORTED_LIST_SUM {
    public static ArrayList<String> sorted_list_sum(ArrayList<String> lst) {
        ArrayList<String> result = new ArrayList<String>();
        for (String str : lst) {
            if (str.length() % 2!= 0) {
                continue;
            } else  {
                result.add(str);
            }
        }

        Collections.sort(
            result,
            (s1, s2) -> {
                if (s1.length() == s2.length()){
                    return s1.compareTo(s2);
                } else {
                    return s1.length() - s2.length();
                }
            }
        );

        return result;
    }
}
