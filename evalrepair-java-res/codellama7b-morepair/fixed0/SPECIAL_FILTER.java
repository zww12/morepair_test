package humaneval.buggy;

import java.util.ArrayList;
import java.util.Arrays;

/* Write a function that takes an array of numbers as input and returns 
the number of elements in the array that are greater than 10 and both 
first and last digits of a number are odd (1, 3, 5, 7, 9).
For example:
specialFilter([15, -73, 14, -15]) => 1 
specialFilter([33, -2, -3, 45, 21, 109]) => 2 */

public class SPECIAL_FILTER {
    public static int specialFilter(int[] nums) {
        int count = 0;
        ArrayList<Integer> oddDigits = new ArrayList<>(Arrays.asList(1, 3, 5, 7, 9));
        for (Integer num : nums) {
            if (num > 10) {
                String numberAsString = num + "";
                if (oddDigits.contains(numberAsString.charAt(0))
                        && oddDigits.contains(numberAsString.charAt(numberAsString.length() - 1)))
                    count += 1;
            }
            
        }
        
        return count;
    }
}
