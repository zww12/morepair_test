package humaneval.buggy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class REMOVE_DUPLICATES {
    public static List<Integer> remove_duplicates(List<Integer> numbers) {
        List<Integer> result = new ArrayList<Integer>();
        HashMap<Integer, Boolean> seen = new HashMap<Integer, Boolean>();
        
        for (Integer n : numbers){
            if(!seen.containsKey(n)){
                seen.put(n,true);
                result.add(n);
            }
        }

        return result;
    }
}
