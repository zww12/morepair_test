package humaneval.reply;

/* Return n-th Fibonacci number.
>>> fib(10)
55
>>> fib(1)
1
>>> fib(8)
21 */

public class FIB {
    public static int fib(int n) {
        int a = 1, b = 1, c;
        while (n > 0) {
            c = a + b;
            a = b;
            b = c;
            n--;
        }
        return a;
    }
}
