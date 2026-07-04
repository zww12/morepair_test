package humaneval.fixed;

import java.util.ArrayList;
import java.util.Collections;

/*
 * Given an array of integers nums, find the minimum sum of any non-empty sub-array
    of nums.
    Example
    minSubArraySum([2, 3, 4, 1, 2, 4]) == 1
    minSubArraySum([-1, -2, -3]) == -6
 */

public class MIN_SUBARRAY_SUM {
    public static long min_subarray_sum(ArrayList<Long> nums) {
        if(nums.size() == 1) {
            return -nums.get(0);
        }
        long max_sum = -100000000;
        long sum = 0;
        for(int start = 0; start < nums.size(); start++) {
            for(int end = start; end < nums.size(); end++) {
                sum = 0;
                for(int i = start; i <= end; i++) {
                    sum += nums.get(i);
                }
                max_sum = Math.max(sum, max_sum);
            }
        }
        return -max_sum;
    }
}
