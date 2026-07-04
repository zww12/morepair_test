package humaneval.buggy;

// Return the largest prime factor of n. Assume n > 1 and is not a prime.
// >>> largest_prime_factor(13195)
// 3
// >>> largest_prime_factor(2048)
// 4

import java.util.Arrays;

public class LARGEST_PRIME_FACTOR {
    public static boolean is_prime(int k) {
        boolean flag = true;
        if (k < 2)
            return false;
        for (int i = 2; i * i <= k; i += 1){
            if (k % i == 0) {
                flag = false;
                break;
            }
        }
        return flag;
    }

    public static int largest_prime_factor(int n) {

        int[] factors = new int[n - 1];
        for (int i = 2; i * i <= n; i += 1) {
            if (is_prime(i)){
                factors = insert(factors, i);
            }
        }

        int largest = factors[0];
        for (int i = 0; i < factors.length; i += 1){
            if (factors[i] > largest)
                largest = factors[i];
        }
        return largest;
    }

    public static int[] insert(int[] arr, int elem) {
        arr = Arrays.copyOf(arr, arr.length + 1);
        arr[arr.length - 1] = elem;
        return arr;
    }
}
