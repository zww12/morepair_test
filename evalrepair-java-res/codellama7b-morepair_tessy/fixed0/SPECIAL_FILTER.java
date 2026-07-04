package humaneval.fixed;

import java.util.ArrayList;
import java.util.Arrays;

public class SPECIAL_FILTER {
    public static int specialFilter(int[] nums) {
        int count = 0;
        ArrayList<Integer> oddDigits = new ArrayList<Integer>(Arrays.asList(1, 3, 5, 7, 9));
        for (int num : nums) {
            if (num > 10) {
                String numberAsString = num + "";
                if (oddDigits.contains(Character.getNumericValue(numberAsString.charAt(0)))
                        && oddDigits.contains(Character.getNumericValue(numberAsString.charAt(numberAsString.length() - 1))))
                    count += 1;
            }
        }
        return count;
    }
}
