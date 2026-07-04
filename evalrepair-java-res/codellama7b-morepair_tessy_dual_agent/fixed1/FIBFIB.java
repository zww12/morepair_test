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
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 0;
        }
        
        if(n>=8){
            int g = n -3;
            int h = fibfib(g);
            int c = fibfib(n-2);
            int d = fibfib(n-1);
            int e = h + c + d;
            
            return e;
        }
        else{
            int a = fibfib(n - 1);
            int b = fibfib(n - 2);
            return a + b;}
    }
}
