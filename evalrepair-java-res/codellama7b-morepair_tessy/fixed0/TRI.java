package humaneval.buggy;

public class TRI {
    public static int[] tri(int n) {
        int f1 = 1, f2 = 1, fn = 3;
        int[] fib = new int[n + 1];
        
        for (int i = 0; i <= n; i++) {
            if (i % 2 == 0) {
                fn = fn / 2;
            } else {
                f1 = f2;
                f2 = fn;
                
            }
            fib[i] = f1 + f2 + fn;
        }
       
        return fib;
        
    }
}
