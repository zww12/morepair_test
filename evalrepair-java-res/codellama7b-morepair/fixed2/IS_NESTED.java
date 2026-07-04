package humaneval.buggy;

import java.util.ArrayList;
import java.util.Collections;

/*
 * Create a function that takes a string as input which contains only square brackets.
    The function should return True if and only if there is a valid subsequence of brackets 
    where at least one bracket in the subsequence is nested.

    is_nested('[[]]') ➞ True
    is_nested('[[][]]') ➞ True
    is_nested('[][][]') ➞ False
    is_nested('[]') ➞ False
    is_nested('[[]][]') ➞ True
    is_nested('[[[]]]]') ➞ True
    is_nested('][][[]") ➞ False
    is_nested('[[[][[]]]) ➞ True
 */

public class IS_NESTED {
    public static boolean is_nested(String brackets) {
        ArrayList<Integer> opening_brackets = new ArrayList<>();
        ArrayList<Integer> closing_brackets = new ArrayList<>();
        String errors = "";
        boolean retval = false;
        for(int i = 0; i < brackets.length(); i++) {
            if(brackets.charAt(i) == '[') opening_brackets.add(i);
            else if(brackets.charAt(i) == ']') opening_brackets.remove(opening_brackets.size()-1);
            if(!opening_brackets.isEmpty() && brackets.charAt(i) == ']') {
                int current_opening_bracket = opening_brackets.get(opening_brackets.size()-1);
                for(int j = 0; j < opening_brackets.size(); j++) {
                    if(current_opening_bracket < opening_brackets.get(j)) {
                        retval = true;
                        break;
                    }
                }
            }
        }
        if(opening_brackets.size()!= closing_brackets.size()) {
            return false;
        }
        return retval;
    }
}
