package humaneval.buggy;

/* Given a positive integer n, return the count of the numbers of n-digit
   positive integers that start or end with 1. */

public class STARTS_ONE_ENDS {
    public static int starts_one_ends(int n) {
        int ans = 0;
        for (int x = 1; x < 10; x++) {
            for (int y = 1; y < 10; y++) {
                int a = x, b = y;
                if ((a == 1 || b == 1) && (a % 2 == b % 2)) {
                    for (int i = 0; i < n - 2; i++) {
                        a = a * 10;
                    }
                    if (a % 2 == b % 2) {
                        ans++;
                    }
                }
            }
        }
        return ans;
    }
}
