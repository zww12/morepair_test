package humaneval.buggy;

import java.util.ArrayList;

public class MIN_SUBARRAY_SUM {
    public static long minSubArraySum(ArrayList<Long> nums) {
        long min_sum = 0;
        for(long num : nums) {
            min_sum += num;
        }
        long min = min_sum;
        for(int i = 0;i < nums.size();i++) {
            for(int j = i + 1;j <= nums.size();j++) {
                min_sum -= nums.get(i);
                min_sum += nums.get(j);
                if(Math.min(min, min_sum) == min_sum) {
                    min = min_sum;
                }
            }
        }
        return min;
    }
}
