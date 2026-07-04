package humaneval.buggy;

import java.util.Arrays;
import java.util.List;

/*
 * Given an array of integers nums, find the minimum sum of any non-empty sub-array
    of nums.
    Example
    minSubArraySum([2, 3, 4, 1, 2, 4]) == 1
    minSubArraySum([-1, -2, -3]) == -6
 */

public class MIN_SUBARRAY_SUM {
    public static long min_subarray_sum(List<Long> nums) {
        long[] sum = new long[nums.size()];
        long min = Long.MAX_VALUE;
        for(int i = 0; i < nums.size(); i++) {
            long curr = nums.get(i);
            long s = i == 0? curr : sum[i - 1] + curr;
            if(s < min) {
                min = s;
            }
            sum[i] = s;
        }
        return min;
    }
}
