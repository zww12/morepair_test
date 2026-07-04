package humaneval.buggy;

/* Given a list of numbers, return the sum of squares of the numbers
in the list that are odd. Ignore numbers that are negative or not integers.

Given
double_the_difference([1, 3, 2, 0]) should return 1 + 9 + 0 + 0 = 10

Explanation:
1^2 + 3^2 + 2^2 + 0^2 = 1 * 1 + 3 * 3 + 2 * 2 + 0 * 0 = 10

double_the_difference([-1, -2, 0]) should return 0

Explanation:
-1 and -2 are not odd, and they are negative. Their squares should be ignored. 0^2 is fined, so only 0 should be added to the sum.

double_the_difference([9, -2]) should return 81

Explanation:
9^2 = 81. Note that -2 is ignored because it is negative and not an integer.

double_the_difference([0]) should return 0

Explanation:
0^2 = 0.

double_the_difference([]) should return 0

Explanation:
The input list is empty, so there are no numbers to add to the sum.

You are a software engineer. Can you repair the incorrect code?
*/

public class DOUBLE_THE_DIFFERENCE {
    public static int double_the_difference(double[] lst) {
        int result = 0;
        for (Double d : lst) {
            if (d.doubleValue() == d && (int) d == d && d >= 0) {
                int d_int = (int) d;
                if (d_int % 2 == 1) {
                    result += d_int;
                }
            }
        }
        return result;
    }
}
