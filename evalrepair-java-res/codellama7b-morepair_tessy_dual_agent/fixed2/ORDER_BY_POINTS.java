package humaneval.buggy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;

// This is a corrected version of the provided 'order_by_points' function.
public class ORDER_BY_POINTS {
    public static Integer[] order_by_points(Integer[] nums) {
        ArrayList<Integer> digits = new ArrayList<Integer>();
        HashMap<Integer, ArrayList<Integer>> digits_number = new HashMap<Integer, ArrayList<Integer>>();

        for (int i = 0; i < nums.length; i += 1){
            int neg = 1;
            int n = nums[i];
            if (n < 0) {
                n = -1 * n;
                neg = -1;
            }
            int digit = 0;
            for (int j = 0; j < (n + "").length(); j += 1){
                digit += ((n + "").toCharArray()[j] - '0') * neg;
            } 
                digits.add(digit);
            if (! digits_number.containsKey(digit)){
                digits_number.put(digit, new ArrayList<Integer>());
            }
            digits_number.get(digit).add(nums[i]);
        }
        Collections.sort(digits);
        Comparator<Integer> comparator = new Comparator<Integer>(){
            @Override
            public int compare(Integer a, Integer b) {
                if (digits_number.get(a).size()!= digits_number.get(b).size()){
                    return digits_number.get(a).size() - digits_number.get(b).size();
                }
                else{
                    int a1 = 0, b1 = 0;
                    for (int i = 0; i < digits_number.get(a).size(); i += 1){
                        a1 += digits_number.get(a).get(i);
                    }
                    for (int i = 0; i < digits_number.get(b).size(); i += 1){
                        b1 += digits_number.get(b).get(i);
                    }
                    return a1 - b1;
                }
            }
        };
        ArrayList<Integer> result = new ArrayList<Integer>();
        for (int i = 0; i < digits.size(); i += 1) {
            result.addAll(digits_number.get(digits.get(i)));
        }
        return result.toArray(new Integer[] {});
    }
}
