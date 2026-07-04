package humaneval.buggy;

import java.util.ArrayList;

/*
 * Given an array of integers nums, find the minimum sum of any non-empty sub-array
    of nums.
    Example
    minSubArraySum([2, 3, 4, 1, 2, 4]) == 1
    minSubArraySum([-1, -2, -3]) == -6
 */

public class MIN_SUBARRAY_SUM {
    public static long minSubArraySum(ArrayList<Integer> nums) {
        long min = Integer.MAX_VALUE;
        long sum = 0;
        for (int i = 0; i < nums.size(); i++) {
            sum += nums.get(i);
            min = Math.min(min, sum);
            if (sum < 0) {
                sum = 0;
            }
        }
        return min;
    }
}
