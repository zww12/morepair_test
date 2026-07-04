package humaneval.buggy;

/* The FibFib number sequence is a sequence similar to the Fibbonacci sequnece that's defined as follows:
fibfib(0) == 0
fibfib(1) == 0
fibfib(2) == 1
fibfib(n) == fibfib(n-1) + fibfib(n-2) + fibfib(n-3).
Please write a function to efficiently compute the n-th element of the fibfib number sequence.
>>> fibfib(1)
0
>>> fibfib(5)
4
>>> fibfib(8)
24 */

public class FIBFIB {
    public static int fibfib(int n) {
        if (n <= 2) return n;
        int x = n % 3;
        if(x == 0){
            return fibfib(n - 1) + fibfib(n - 2);
        }
        if(x == 1){
            return fibfib(n - 2) + fibfib(n - 3);
        }
        return fibfib(n - 3) + fibfib(n - 4);
    }
}
