package humaneval.buggy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* Given list of integers, return list in strange order.
Strange sorting, is when you start with the minimum value,
then maximum of the remaining integers, then minimum and so on.

Examples:
strange_sort_list([1, 2, 3, 4]) == [1, 4, 2, 3]
strange_sort_list([5, 5, 5, 5]) == [5, 5, 5, 5]
strange_sort_list([]) == [] */

public class STRANGE_SORT_LIST {
    public static List<Integer> strange_sort_list(List<Integer> lst) {
        List<Integer> result = new ArrayList<Integer>();
    
        while (lst.size() > 0) {
            if (lst.size() == 2 && lst.get(0) == lst.get(1)) {
                result.add(lst.get(0));
                lst.remove(0);
            } else if (lst.size() > 2 && lst.get(0) == lst.get(1)) {
                result.add(lst.get(0));
                lst.remove(0);
                lst.remove(0);
            } else {
                result.add(Collections.min(lst));
                lst.remove(0);
                
                Boolean flag = true;
                for (int i = 0; i < lst.size(); i++) {
                    if (lst.get(i) > Collections.min(lst)) {
                        result.add(Collections.min(lst));
                        lst.remove(i);
                        flag = false;
                        break;
                    }
                }
                if (flag) {
                    result.add(Collections.max(lst));
                }
                
            }   
        }
        
        return result;
    }
}
