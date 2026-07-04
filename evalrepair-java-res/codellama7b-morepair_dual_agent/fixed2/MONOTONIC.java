package humaneval.repair;

import java.util.Arrays;

// Return True is list elements are monotonically increasing or decreasing.
// >>> monotonic([1, 2, 4, 20])
// True
// >>> monotonic([1, 20, 4, 10])
// False
// >>> monotonic([4, 1, 0, -10])
// True

public class MONOTONIC {
    public static boolean monotonic(int[] l) {
        Arrays.sort(l);
        boolean is_monotonic = true;
        for (int i = 1; i < l.length; i += 1) {
            if (l[i]!= l[i - 1] + 1) {
                is_monotonic = false;
                break;
            }
            if (l[i]!= l[i - 1] - 1) {
                is_monotonic = false;
                break;
            }
        }
        return is_monotonic;
    }
}
