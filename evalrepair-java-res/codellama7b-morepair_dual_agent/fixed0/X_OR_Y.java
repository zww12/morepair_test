package humaneval.buggy;

/* A simple program which should return the value of x if n is 
a prime number and should return the value of y otherwise.

Examples:
for x_or_y(7, 34, 12) == 34
for x_or_y(15, 8, 5) == 5 */

public class X_OR_Y {
    public static boolean isPrime(int n) {
        if (n == 1) return false;
        for (int i = 2; i <= n / 2; i += 1) {
            if (n % i == 0) return false;
        }
        return true;
    }
    
    public static int x_or_y(int n, int x, int y) {
        if (isPrime(n)) {
            return x;
        }
        return y;
    }
}
