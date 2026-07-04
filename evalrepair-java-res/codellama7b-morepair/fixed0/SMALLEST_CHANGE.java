package humaneval.repair;

import java.util.Arrays;

public class SMALLEST_CHANGE {
    public static int smallest_change(int[] arr) {
        Arrays.sort(arr);
        int count = 0;
        for (int i = 0; i < arr.length / 2; i++) {
            if (arr[i]!= arr[arr.length - i - 1]) {
                count++;
            }
        }
        return count;
    }
}
