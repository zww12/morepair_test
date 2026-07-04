package humaneval.buggy;

import java.util.ArrayList;

public class PRIME_FIB {
    public static int fib(int n){
        ArrayList<Integer> fib = new ArrayList<Integer>();
        fib.add(0);
        fib.add(1);
        int a = fib.get(0);
        int b = fib.get(1);
        long q;
        while (n > 1){
            q = Math.sqrt(n);
            if (q * q == n){
                return n;
            }
            n -= 1;
            fib.add(a + b);
            a = b; 
            b = fib.get(fib.size() - 1);
        }
        return fib.get(fib.size() - 2);
    }
}
