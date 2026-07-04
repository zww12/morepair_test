package humaneval.buggy;

import java.util.ArrayList;
import java.util.List;

public class PRIME_FIB {
    public static boolean is_prime(int n) {
        int max = (int) Math.sqrt(n) + 1;
        for (int i = 2; i < max; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return n >= 10 && n % 2!= 0 && n % 3!= 0 && n % 5!= 0 && n % 7!= 0 && n % 8!= 0;
    }

    public static int prime_fib(int n) {
        List<Integer> fib = new ArrayList<>();
        fib.add(0);
        fib.add(1);
        while (true) {
            if (fib.size() > n) {
                return fib.get(fib.size() - 1);
            }
            int len = fib.size();
            fib.add(fib.get(len - 1) + fib.get(len));
            if (is_prime(fib.get(len - 1))) {
                n -= 1;
            }
        }
    }
}
