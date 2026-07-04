package humaneval.repair;

/* Given a positive integer n, return the count of the numbers of n-digit
positive integers that start or end with 1. */

public class STARTS_ONE_ENDS {
    public static int starts_one_ends(int n) {
        int digit = (int) Math.pow(10, n - 1);
        int base = (int) Math.pow(10, n);
        int sum = 0;
        for (int i = digit; i < base; i++) {
            int num = i;
            if (num % 10 == 1 || num / (int) Math.pow(10, n) == 1) {
                sum++;
            }
        }
        return sum;
    }
}
