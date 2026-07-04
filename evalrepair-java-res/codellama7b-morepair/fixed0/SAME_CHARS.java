package humaneval.buggy;

import java.util.*;

/* Check if two words have the same characters.
>>> same_chars('eabcdzzzz', 'dddzzzzzzzddeddabc')
True
>>> same_chars('abcd', 'dddddddabc')
True
>>> same_chars('dddddddabc', 'abcd')
True
>>> same_chars('eabcd', 'dddddddabce')
False
>>> same_chars('abcd', 'dddddddabc')
False
>>> same_chars('eabcdzzzz', 'dddzzzzzzzddddabc')
False */

public class SAME_CHARS {
    public static boolean same_chars(String s0, String s1) {
        if (s0.length()!= s1.length()) {
            return false;
        }
        
        for (char c : s0.toCharArray()) {
            if (!s1.contains(Character.toString(c))) {
                return false;
            }
        }
        
        return true;
    }
}
