package humaneval.buggy;

public class IS_MULTIPLY_PRIME {
    public static boolean is_prime(int n) {
        for (int i = 2; i < n; i += 1) {
            if (n % i == 0)
                return false;
        }
        return true;
    }
    
    public static boolean is_multiply_prime(int a) {
        for (int i = 2; i < 100; i += 1){
            if (! is_prime(i)) continue;
            for (int j = i; j < 100; j += 1) {
                for (int k = j; k < 100; k += 1) {
                    if (! is_prime(k)) continue;
                    if ((i * j == a) || (i * k == a) || (j * k == a))
                        return true;
                }
            }
        }
        return false;
    }
}
