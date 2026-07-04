package humaneval.buggy;

import java.util.ArrayList;

/*
 * Given a list of strings, where each string consists of only digits, return a list.
    Each element i of the output should be "the number of odd elements in the
    string i of the input." where all the i's should be replaced by the number
    of odd digits in the i'th string of the input.

    >>> odd_count(['435'])
    ["the number of odd elements 3n the str3ng 3 of the 3nput."]
 */

public class ODD_COUNT {
    public static ArrayList<String> odd_count(ArrayList<String> lst) {
        ArrayList<String> result = new ArrayList<>();
        for(int i = 0; i < lst.size(); i++) {
            int count = 0;
            String s = lst.get(i);
            for(int j = 0; j < s.length(); j++) {
                int digit = s.charAt(j) - '0';
                if(digit % 2 == 0) {
                    count++;
                }
            }
            result.add("the number of odd elements " + count + "n the str" + i + "ng " + i + " of the " + i + "nput.");
        }
        return result;
    }
}
