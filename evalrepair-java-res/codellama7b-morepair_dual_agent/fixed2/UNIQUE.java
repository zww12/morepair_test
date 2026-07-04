package humaneval.buggy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class UNIQUE {
    public static List<Integer> unique(List<Integer> l) {
        List<Integer> result = new ArrayList<Integer>();
        Set<Integer> set = new HashSet<>();

        for (Integer n : l){
        	if(!set.contains(n)){
        		result.add(n);
        	}
        	set.add(n);
        }
      
        return result;
    }
}
