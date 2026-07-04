package humaneval.fixed;

import java.util.List;

// Write a function that accepts two lists of strings and returns the list that has 
// total number of chars in the all strings of the list less than the other list.

// if the two lists have the same number of chars, return the first list.

// Examples
// total_match([], []) ➞ []
// total_match(['hi', 'admin'], ['hI', 'Hi']) ➞ ['hI', 'Hi']
// total_match(['hi', 'admin'], ['hi', 'hi', 'admin', 'project']) ➞ ['hi', 'admin']
// total_match(['hi', 'admin'], ['hI', 'hi', 'hi']) ➞ ['hI', 'hi', 'hi']
// total_match(['4'], ['1', '2', '3', '4', '5']) ➞ ['1', '2', '3']

public class TOTAL_MATCH {
    public static List<String> total_match(List<String> l1, List<String> l2) {
        int sum1 = 0;
        for (String s : l1) {
            sum1 += s.length();
        }
        int sum2 = 0;
        for (String s : l2) {
            sum2 += s.length();
        }
        
        if (sum1.compareTo(sum2) == 0) {
            return l1;
        }
        return l2;     
    }
}
