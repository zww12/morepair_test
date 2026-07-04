package humaneval.buggy;

import java.util.ArrayList;
import java.util.Collections;

/*
 * Create a function that takes a string as input which contains only square brackets.
    The function should return True if and only if there is a valid subsequence of brackets 
    where at least one bracket in the subsequence is nested.

    is_nested('[[]]') ➞ True
    is_nested('[]]]]]]][[[[[]') ➞ False
    is_nested('[][]') ➞ False
    is_nested('[]') ➞ False
    is_nested('[[][]]') ➞ True
    is_nested('[[]][[') ➞ True

 */

public class IS_NESTED {
    public static boolean is_nested(String brackets) {
        ArrayList<Integer> opening_brackets = new ArrayList<>();
        ArrayList<Integer> closing_brackets = new ArrayList<>();
        int n = brackets.length();
        for(int i = 0; i < n; i++) {
            if(brackets.charAt(i) == '[') {
                opening_brackets.add(i);
                continue;
            }
            if(!opening_brackets.isEmpty() && brackets.charAt(i) == ']' && i < n - 1 && brackets.charAt(i + 1) == ']') {
                i++;
                continue;
            }
            if(!opening_brackets.isEmpty() && brackets.charAt(i) == ']') {
                closing_brackets.add(i);
            }
        }
        Collections.sort(closing_brackets);
        int cnt = 0, len = closing_brackets.size(), idx = 0;
        while(idx < len) {
            if(!opening_brackets.isEmpty() && closing_brackets.get(idx) < opening_brackets.get(opening_brackets.size() - 1)) {
                cnt++;
            }
            idx++;
        }
        return cnt > 0;
    }
}
