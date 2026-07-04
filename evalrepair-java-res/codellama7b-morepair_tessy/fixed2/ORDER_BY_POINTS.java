package humaneval.corrected;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;

public class ORDER_BY_POINTS_CORRECTED {  
    public static int sum(int n) {
        int sum = 0;
        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }
        return sum;
    }
    
    public static Integer[] order_by_points(Integer[] nums) {
        ArrayList<Integer> cpy = new ArrayList<>(nums.length);
        for (int i = 0; i < nums.length; i++) {
            cpy.add(nums[i]);
        }
        Collections.sort(cpy, new Comparator<Integer>() {
            @Override
            public int compare(Integer i, Integer j) {
                if (sum(i)!= sum(j)) {
                    return sum(i) - sum(j);
                } else {
                    return Math.min(i, j);
                }
            }
        });
        return cpy.toArray(new Integer[cpy.size()]);
    }
    
    public static void main(String[] args) {
        Integer[] nums = {1, 12, 111, 2, 3, 4, 5, 6, 7, 8, 9};
        Integer[] result = order_by_points(nums);
        for (int i = 0; i < result.length; i += 1) {
            System.out.println(result[i]);
        }
    }
}
