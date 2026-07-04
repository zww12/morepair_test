package humaneval.buggy;

import java.util.ArrayList;

public class SPECIAL_FILTER2 {
    public static int special_filter(int[] nums) {
        int count = 0;
        for (int num : nums) {
            if (num > 10 && (num % 2!= 0) && ((num % 10) / (num / 10) % 2!= 0)) {
                count++;
            }
        }
        return count;
    }
}
