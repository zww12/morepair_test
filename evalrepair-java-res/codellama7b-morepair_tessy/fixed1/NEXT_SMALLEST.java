package humaneval.buggy;

import java.util.Arrays;
import java.util.List;

public class NEXT_SMALLEST {
    public static Integer next_smallest(int[] arr) {
        Arrays.sort(arr);
        int n = arr.length;
        if (n < 2) {
            return null;
        }
        return arr[1];
    }
}
