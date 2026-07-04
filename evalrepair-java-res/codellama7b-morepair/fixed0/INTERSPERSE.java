package humaneval.buggy;

import java.util.ArrayList;

public class INTERSPERSE {
    public static ArrayList<Integer> intersperse(ArrayList<Integer> numbers, int delimeter) {
        ArrayList<Integer> result = new ArrayList<Integer>();

        if (numbers.size() == 0)
            return result;
        
        for (int i = 0; i < numbers.size(); i += 1) {
            result.add(numbers.get(i));
            result.add(delimeter);
        }        
        result.remove(result.size()-1);
        return result;
    }
}
