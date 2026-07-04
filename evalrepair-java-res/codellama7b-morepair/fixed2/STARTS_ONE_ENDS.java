package humaneval.buggy;

/* Given a positive integer n, return the count of the numbers of n-digit
positive integers that start or end with 1. */

public class STARTS_ONE_ENDS {
    public static int starts_one_ends(int n) {
        if (n == 1)
            return 2;
        int count = (int) (Math.pow(10, n) + Math.pow(10, n) - 1);
        count -= (int) (9 * Math.pow(10, n - 1));
        return count / 8;
    }
}
