package humaneval.buggy;

import java.util.Arrays;

// Return True is list elements are monotonically increasing or decreasing.
// >>> monotonic([1, 2, 4, 20])
// True
// >>> monotonic([1, 20, 4, 10])
// False
// >>> monotonic([4, 1, 0, -10])
// True

public class MONOTONIC {
    public static boolean monotonic(int[] a) {
        
        int as[], am[];
        as = a;
        Arrays.sort(as);
        am = new int[as.length];
        for (int i = 0; i < as.length; i++) {
            am[i] = as[as.length - 1 - i];
        }
        return Arrays.equals(as, am);
    }
}
