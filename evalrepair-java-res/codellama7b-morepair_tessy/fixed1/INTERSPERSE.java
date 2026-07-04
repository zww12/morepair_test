package humaneval.buggy;

import java.util.ArrayList;
import java.util.List;

public class INTERSPERSE {
    public static List<Integer> intersperse(List<Integer> numbers, int delimeter) {
        List<Integer> result = new ArrayList<Integer>();
        
        if (numbers.size() == 0)
            return result;
        
        for (int i = 0; i < numbers.size(); i++)
            result.add(numbers.get(i));
            
        for (int i = 0; i < numbers.size() - 1; i++)
            result.add(delimeter);
            
        return result;
    }
}
