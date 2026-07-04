package humaneval.buggy;

import java.util.ArrayList;
import java.util.List;

public class INTERSPERSE {
    public static List<Integer> intersperse(List<Integer> numbers, int delimeter) {
        if (numbers.size() == 0) {
            List<Integer> result = new ArrayList<Integer>();
            return result;
        }
        List<Integer> result = new ArrayList<Integer>();
        for (int i = 0; i < numbers.size() - 1; i += 1) {
            result.add(numbers.get(i));
            result.add(delimeter);
        }
        result.add(numbers.get(numbers.size() - 1));
        return result;
    }
}
