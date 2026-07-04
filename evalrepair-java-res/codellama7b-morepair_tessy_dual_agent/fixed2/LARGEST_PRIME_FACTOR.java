package humaneval.buggy;

// Return the largest prime factor of n. Assume n > 1 and is not a prime.
// >>> largest_prime_factor(13195)
// 29
// >>> largest_prime_factor(2048)
// 2

public class LARGEST_PRIME_FACTOR {
    public static boolean is_prime(int k) {
        if (k == 2 || k == 3) return true;
        if (k < 2 || k % 2 == 0 || k % 3 == 0) return false;
        for (int i = 5; i * i <= k; i += 6) {
            if (!(k % i == 0 || k % (i + 2) == 0)) {
                continue;
            } else {
                return false;
            }
        }
        return true;
    }

    public static int largest_prime_factor(int n) {
        int largest = 1;
        for (int j = n / 2; j >= 2; j -= 1) {
            if (is_prime(j) && n % j == 0) {
                largest = j;
                break;
            }
        }
        return largest;
    }
}
