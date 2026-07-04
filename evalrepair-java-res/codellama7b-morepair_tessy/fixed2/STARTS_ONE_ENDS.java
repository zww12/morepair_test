package humaneval.buggy;

/* Given a positive integer n, return the count of the numbers of n-digit
positive integers that start or end with 1. */

public class STARTS_ONE_ENDS {
    public static int starts_one_ends(int n) {
        int ans = 0;
        for (int x = 10 ; x < (int) Math.pow(10, n); x++){
            if (x % 10 == 1 || x / (int) Math.pow(10, n - 1) == 1){
                ans++;
            }
        }
        return ans;
    }
}
