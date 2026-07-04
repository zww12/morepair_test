package humaneval.buggy;

import java.util.*;

public class ROLLING_MAX{
    public static List<Integer> rolling_max(List<Integer> numbers) {
        List<Integer> result = new ArrayList<Integer>();
        Integer running_max = null;
        int len; 
        if (numbers.size() == 0){
           return result;
        }
        len = numbers.size();
        for (int i = 0; i < len; i++){
            running_max = Math.max(running_max, numbers.get(i)); 
            result.add(running_max);
        }
        return result;
    }
}
