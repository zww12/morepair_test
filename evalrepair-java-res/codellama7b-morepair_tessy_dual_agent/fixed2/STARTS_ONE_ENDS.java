package humaneval.buggy;

/* Given a positive integer n, return the count of the numbers of n-digit
positive integers that start or end with 1. 

For example, for n = 3, the numbers are: 123, 132, 312, 321, 213, 231.

So, the answer is 6.
*/

import java.util.HashMap;
import java.util.Map;

public class STARTS_ONE_ENDS {
    public static int starts_one_ends(int n) {
        int ans = 0;
        for (int i = 11; i <= 100; i++) {
            if (i % 10 == 1 || i / 10 % 10 == 1) {
                ans++;
            }
            }
        return ans;
    }
}
