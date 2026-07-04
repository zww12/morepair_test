package humaneval.buggy;

import java.math.BigInteger;
import java.util.ArrayList;

public class PRIME_FIB {
    public static boolean is_prime(BigInteger n) {
        int m = 2;
        while (Math.pow(m, 2) <= n) {
            if (n.mod(BigInteger.valueOf(m)).equals(BigInteger.ZERO))
                return false;
            m += 1;
        }
        return true;
    }

    public static BigInteger prime_fib(int n){
        ArrayList<BigInteger> fib = new ArrayList<BigInteger>();
        fib.add(BigInteger.valueOf(0));
        fib.add(BigInteger.valueOf(1));

        while (true) {
            int len = fib.size();
            fib.add(fib.get(len - 1).add(fib.get(len)));
            if (is_prime(fib.get(len - 1))) {
                n -= 1;
            }
            if (n == 0)
                return fib.get(fib.size() - 1);
        }
    }
}
