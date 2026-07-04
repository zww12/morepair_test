package humaneval.buggy;

import java.util.*;

/**
 * Created by kuan on 16/11/2016.
 * Check if two words have the same characters
 *
 * set0 contains chars of s0, set1 contains chars of s1
 *
 * Uses the Arrays.sort to sort two strings and then
 * compare as String to find out if they have the same chars
 *
 * set0.equals(set1) will not work because the equal method
 * checks the address of objects rather than the content.
 * */
public class SAME_CHARS {
    public static boolean same_chars(String s0, String s1) {
        HashSet<Character> set0 = new HashSet<Character>();
        HashSet<Character> set1 = new HashSet<Character>();

        for (char c0 : s0.toCharArray()) {
            set0.add(c0);
        }
        for (char c1 : s1.toCharArray()) {
            set1.add(c1);
        }
        return set0.equals(set1);
    }
}
