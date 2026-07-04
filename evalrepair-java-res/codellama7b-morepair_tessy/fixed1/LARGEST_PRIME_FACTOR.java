public class Solution {
    public static boolean isPrime(int n) {
        if (n <= 1) return false;
        int mid = Math.sqrt(n);
        for (int i = 2; i <= mid; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static int largestPrimeFactor(int n) {
        for (int i = n / 2; i >= 1; i--) {
            if (n % i == 0 && isPrime(i)) {
                return i;
            }
        }
        return 1;
    }
}
