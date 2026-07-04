package humaneval.buggy;

/* Return n-th Fibonacci number.
   Use Memoization to store the results of previously calculated Fibonacci numbers.
   
   Fibonacci numbers are defined as follows:
   
   The first two numbers are 0 and 1.
   Each subsequent number is the sum of the two previous numbers.
   This is the standard recursive implementation.
   
   Memoization allows us to avoid unnecessary recalculation of the same values.
   
>>> fib(10)
55
>>> fib(1)
1
>>> fib(8)
21 */

public class FIB {
    private static int[] memoization = new int[1000];
 
    public static int fib(int n) {
        if (n <= 1) {
            return n;
        }
        
        if (memoization[n] == 0) {
            memoization[n] = fib(n - 1) + fib(n - 2);
    
        }
 
        return memoization[n];
    }
}
