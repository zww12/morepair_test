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
    public static long min_subarray_sum(ArrayList<Integer> nums) {
        long max_sum = 0;
        int s = 0;
        for(int num : nums) {
            s += num;
            if(s < 0) {
                s = 0;
            }
            max_sum = Math.max(s, max_sum);
        }
        long min_sum = (long)max_sum;
        return min_sum;
    }
}
