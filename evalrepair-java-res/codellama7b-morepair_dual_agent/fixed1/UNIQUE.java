package humaneval.buggy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class UNIQUE {
    public static List<Integer> unique(List<Integer> l) {
        Set<Integer> s = new HashSet<Integer>();

        for (Integer n : l) {
            if (!s.contains(n)) {
                s.add(n);
            } else {
                l.remove(n);
            }
        }
        List<Integer> result = new ArrayList<Integer>();
        Iterator<Integer> it = s.iterator();
        while(it.hasNext()) {
        	result.add(it.next());
        }
        Collections.sort(result);
        return result;
        
        
    }
}
