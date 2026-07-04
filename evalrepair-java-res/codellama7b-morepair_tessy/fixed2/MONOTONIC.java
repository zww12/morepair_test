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
        int[] reverse_sorted = new int[l.length];

        sorted = l;
        int flag = 0;
        
        Arrays.sort(sorted);
        
        for (int i = 0; i < l.length; i += 1)
            reverse_sorted[i] = sorted[l.length - i - 1];
        
        if (l.length == 1 || sorted[0] == l[0])
            flag += 1;
        
        if (l.length == 1 || sorted[sorted.length - 1] == l[l.length - 1])
            flag += 1;
        
        if (sorted.length - Math.abs(sorted.length - l.length) == l.length)
            flag += 1;
        
        if (flag == 3)
            return true;
       
        return false;
    }
}
