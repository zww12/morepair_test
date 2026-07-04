package humaneval.correct;

import java.util.*;

public class ORDER_BY_POINTS {
    public static Integer[] correct(Integer[] nums) {
        List<Integer> list = new ArrayList<>(nums.length);
        for(int num : nums){
            int newNum = num;
            int sign = 1;
            if(num < 0){
                sign = -1;
                newNum = -num;
            }
            int digit = 0;
            while(newNum > 0){
                digit += sign * newNum % 10;
                newNum /= 10;
            }
            list.add(digit);
        }
        Map<Integer, List<Integer>> map = new HashMap<>();
        for(int i = 0; i < list.size(); i++){
            int digit = list.get(i);
            if(!map.containsKey(digit)){
                map.put(digit, new ArrayList<>());
            }
            map.get(digit).add(nums[i]);
        }
        List<Integer> sortedDigits = new ArrayList<>(map.keySet());
        Collections.sort(sortedDigits);
        List<Integer> result = new ArrayList<>();
        for(int digit : sortedDigits){
            for(int num : map.get(digit)){
                result.add(num);
            }
        }
        return result.toArray(new Integer[result.size()]);
    }
}
