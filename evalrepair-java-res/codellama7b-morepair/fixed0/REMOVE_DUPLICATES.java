package humaneval.fixed;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class REMOVE_DUPLICATES {
    public static List<Integer> remove_duplicates(List<Integer> numbers) {
        List<Integer> result = new ArrayList<Integer>();
        HashMap<Integer, Integer> count = new HashMap<Integer, Integer>();
        
        for (Integer n : numbers){
            if (!count.containsKey(n))
            {
               count.put(n, 1);
               result.add(n); 
            }else
            {
               int c = count.get(n) + 1;
               count.put(n, c);
            }
        }

        return result;
    }
}
