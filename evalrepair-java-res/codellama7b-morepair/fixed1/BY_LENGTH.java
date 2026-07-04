package humaneval.buggy;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.Stack;


/*
 * Given an array of integers, sort the integers that are between 1 and 9 inclusive,
    reverse the resulting array, and then replace each digit by its corresponding name from
    "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine".

    For example:
      arr = [2, 1, 1, 4, 5, 8, 2, 3]   
            -> sort arr -> [1, 1, 2, 2, 3, 4, 5, 8] 
            -> reverse arr -> [8, 5, 4, 3, 2, 2, 1, 1]
      return ["Eight", "Five", "Four", "Three", "Two", "Two", "One", "One"]
    
      If the array is empty, return an empty array:
      arr = []
      return []
    
      If the array has any strange number ignore it:
      arr = [1, -1, 55] 
            -> sort arr -> [-1, 1, 55]
            -> reverse arr -> [55, 1, -1]
      return = ['One']
 */

class BY_LENGTH {
    private static Map<Integer, String> digit_map = new HashMap<>();

    static {
        digit_map.put(1, "One");
        digit_map.put(2, "Two");
        digit_map.put(3, "Three");
        digit_map.put(4, "Four");
        digit_map.put(5, "Five");
        digit_map.put(6, "Six");
        digit_map.put(7, "Seven");
        digit_map.put(8, "Eight");
        digit_map.put(9, "Nine");
    }

    public static ArrayList<String> by_length(List<Integer> a) {
        ArrayList<Integer> list = new ArrayList<>(a);
        list.removeIf(i -> i < 1 || i > 9);
        Collections.sort(list, Collections.reverseOrder());
        ArrayList<String> result = new ArrayList<>();
        for(int num : list) {
            if(digit_map.get(num)!= null) {
                result.add(digit_map.get(num));
            }
        }
        return result;
    }
}
