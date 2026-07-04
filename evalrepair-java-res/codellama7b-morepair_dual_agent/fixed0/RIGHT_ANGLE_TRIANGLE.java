package humaneval.correct;

import java.util.ArrayList;
import java.util.List;

public class FindMissingNumbers {

    public static List<Integer> findMissingNumbers(int[] nums) {
        List<Integer> result = new ArrayList<>();
        for (int i = 1; i <= nums.length; i++) {
            if (nums[i - 1]!= i) {
                result.add(i);
            }
        }
        return result;
    }
}
