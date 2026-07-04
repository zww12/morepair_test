package humaneval.buggy;

import java.util.HashSet;

// You are given a list of integers. 
// You need to find the largest prime value, and return the sum of the digits of that value.

public class SKJKASDKD {
    public static int skjkasdkd(int[] lst) {
        int max = 0;
        HashSet<String> primeList = new HashSet<>();
        for(int i = 0; i < lst.length; i++) {
            if(lst[i] > max && is_prime(lst[i])) {
                max = lst[i];
            }
        }
        int sum = 0;
        while(max > 0) {
            sum += max % 10;
            max /= 10;
        }
        return sum;
    }

    private static boolean is_prime(long num) {
        if (num == 1 || num == 0) return false;
        if (num == 2 || num == 3) return true;
        if (num % 2 == 0 || num % 3 == 0) return false;
        for (long i = 5; i < Math.sqrt(num); i += 6) {
            if (num % i == 0  || num % (i + 2) == 0) return false;
        }
        return true;
    }
}
