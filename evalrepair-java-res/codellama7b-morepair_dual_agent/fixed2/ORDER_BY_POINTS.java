package humaneval.fixed;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* Fix the incorrect implementation ORDER_BY_POINTS.
   The problem is with the nested loop logic that adds the elements without considering their index in the original list. */

public class ORDER_BY_POINTS_CORRECTED {
    
    public static Integer[] order_by_points(Integer[] nums) {
        ArrayList<Integer> digits = new ArrayList<Integer>();
        HashMap<Integer, ArrayList<Integer>> digits_number = new HashMap<Integer, ArrayList<Integer>>();
        
        // Incorrect:
        // for (int j = 0; j < (n + "").toCharArray().length; j += 1){
        
        // Corrected:
        for (int j = 0; j < (nums[i] + "").toCharArray().length; j += 1){
        
        for (int i = 0; i < nums.length; i += 1){
            int neg = 1;
            int n = nums[i];
            if (n < 0) {
                n = -1 * n;
                neg = -1;
            }
            int digit = 0;
            for (int j = 0; j < (n + "").toCharArray().length; j += 1){
                digit += ((n + "").toCharArray()[j] - '0') * neg;
            } 
                digits.add(digit);
            if (! digits_number.containsKey(digit))
                digits_number.put(digit, new ArrayList<Integer>());
            digits_number.get(digit).add(nums[i]);
        }
        Collections.sort(digits);
        
        ArrayList<Integer> result = new ArrayList<Integer>();
        for (int i = 0; i < digits.size(); i += 1) {
            result.addAll(digits_number.get(digits.get(i)));
        }
        return result.toArray(new Integer[] {});
    }
}
