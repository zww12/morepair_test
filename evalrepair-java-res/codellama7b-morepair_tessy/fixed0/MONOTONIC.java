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
    public static boolean monotonic(int[] l) {
        int[] sorted = new int[l.length];
        int[] reverse = new int[l.length];

        sorted = l;
        
        // This line is correct:
        Arrays.sort(sorted);
        
        for (int i = 0; i < l.length; i += 1)
            reverse[i] = sorted[l.length - i - 1]; 
        
        if (Arrays.equals(l, sorted) || Arrays.equals(l, reverse))
            return true;
        return false;
    }
}
