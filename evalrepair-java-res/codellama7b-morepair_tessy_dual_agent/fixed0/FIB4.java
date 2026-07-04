package humaneval.buggy;

import java.util.ArrayList;

/* The Fib4 number sequence is a sequence similar to the Fibbonacci sequnece that's defined as follows:
fib4(0) -> 0
fib4(1) -> 0
fib4(2) -> 2
fib4(3) -> 0
fib4(n) -> fib4(n-1) + fib4(n-2) + fib4(n-3) + fib4(n-4).
Please write a function to efficiently compute the n-th element of the fib4 number sequence.  Do not use recursion.
>>> fib4(5)
4
>>> fib4(6)
8
>>> fib4(7)
14 */

public class FIB4 {
    public static int fib4(int n) {
        if(n <= 3){
            return n == 2? 2 : 0;
        }
        ArrayList<Integer> result = new ArrayList<Integer>();
        int a = 0, b = 0, c = 0;
        for (int i = 3; i > n - 4; i--) {
            c = b;
            b = a;
            a += c;
        }
        return a;
    }
}
