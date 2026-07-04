package humaneval.correct;

import java.util.ArrayList;
import java.util.List;

public class INTERSPERSE {
    public static List<Integer> intersperse(List<Integer> numbers, int delimeter) {
        List<Integer> result = new ArrayList<Integer>();
        
        for (int i = 0; i < numbers.size(); i += 1) {
            result.add(numbers.get(i));
            result.add(delimeter);
        }
        result.remove(result.size() - 1);
        return result;
    }
}
