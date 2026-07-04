package humaneval.buggy;

import java.util.ArrayList;
import java.util.Arrays;

public class SPECIAL_FILTER {
    public static int special_filter(int[] nums) {
        int count = 0;
        ArrayList<Integer> odd_digits = new ArrayList<>(Arrays.asList(1, 3, 5, 7, 9));
        for (Integer num : nums) {
        String number_as_string = num + "";
            if (num > 10 &&odd_digits.contains(Character.getNumericValue(number_as_string.charAt(0))) && odd_digits.contains(Character.getNumericValue(number_as_string.charAt(number_as_string.length() - 1)))) {
                    count += 1;
                }
            }
            return count;
        }
     }
