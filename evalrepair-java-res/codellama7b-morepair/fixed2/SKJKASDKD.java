package humaneval.fix;

import java.math.*;
import java.util.Arrays;
import java.util.*;

public class SKJKASDKD {
    public static boolean is_prime(int n) {
        if (n < 2) return false;
        for (int i = 2; i < n * n / 10; i += 1) {
            if (n % i == 0) return false;
        }
        return true;
    }

    private static int skjkasdkd(int[] lst) {
        int max = 0;
        int i = 0;
        while (i < lst.length) {
            if (lst[i] > max && is_prime(lst[i])) {
                max = lst[i];
                result = max;
            }
            i += 1;
        }

        int result = 0;
        for (char c : (result + "").toCharArray()) {
            result += (int)c;
        }
        return result;
    }

    public static int evaluate(int[] lst) {
        Arrays.sort(lst);
        return skjkasdkd(lst);
    }
}
