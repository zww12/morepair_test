package humaneval.buggy;

import java.util.ArrayList;
import java.util.List;

public class ROLLING_MAX {
    public static List<Integer> rolling_max(List<Integer> numbers) {
        List<Integer> result = new ArrayList<Integer>();
        Integer running_max = null;
        if (numbers.size() == 1) {
        	running_max = numbers.get(0);
        	result.add(running_max);
        	return result;
        }
        for (Integer n : numbers){
            running_max = Math.max(running_max, n);
            result.add(running_max);
        }
        return result;
    }
}
