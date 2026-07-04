package humaneval.buggy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;

/* Write a function which sorts the given list of integers
in ascending order according to the sum of their digits.
Note: if there are several items with similar sum of their digits,
order them based on their index in original list.

For example:
>>> order_by_points(Arrays.asList(-12, 1, 11, -11, -1)) == Arrays.asList(-1, -11, 1, -12, 11)
>>> order_by_points(Arrays.asList(1234, 9876, 1337, 4869, 1473)) == Arrays.asList(1473, 9876, 1337, 4869, 1234)
>>> order_by_points([]) == [] */

public class ORDER_BY_POINTS {
    public static Integer[] order_by_points(Integer[] nums) {
        ArrayList<Integer> digits = new ArrayList<Integer>();
        ArrayList<Integer> orig_order = new ArrayList<Integer>();
        HashMap<Integer, ArrayList<Integer>> digits_number = new HashMap<Integer, ArrayList<Integer>>();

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
                orig_order.add(i);
                if (! digits_number.containsKey(digit))
                    digits_number.put(digit, new ArrayList<Integer>());
            digits.add(digit);
            digits_number.get(digit).add(nums[i]);
        }
        Collections.sort(digits);
        
        ArrayList<Integer> result = new ArrayList<Integer>();
        for (int i = 0; i < digits.size(); i += 1) {
            result.addAll(digits_number.get(digits.get(i)));
        }
        for (int i = 0; i < orig_order.size(); i += 1) {
            Integer[] anewarray = Arrays.stream(orig_order.get(i)).toArray();
            result.set(i, nums[Integer.parseInt((anewarray).toString())]);
        }
        return result.toArray(new Integer[] {});
    }
}
