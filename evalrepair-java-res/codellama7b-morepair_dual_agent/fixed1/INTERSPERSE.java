package humaneval.buggy;

import java.util.ArrayList;
import java.util.List;

public class INTERSPERSE {
    public static List<Integer> intersperse(List<Integer> numbers, int delimeter) {
        List<Integer> result = new ArrayList<Integer>();

        if (numbers.size() == 0)
            return result;
        
        result.add(numbers.get(0));
        for (int i = 1; i < numbers.size(); i += 1) {
            result.add(delimeter);
            result.add(numbers.get(i));
        }
        result.add(numbers.get(numbers.size() - 1));
        return result;
    }
}
