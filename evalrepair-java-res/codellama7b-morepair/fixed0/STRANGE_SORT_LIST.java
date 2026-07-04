package humaneval.buggy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* Given list of integers, return list in strange order.
Strange sorting, is when you start with the minimum value,
then maximum of the remaining integers, then minimum and so on.

Examples:
strange_sort_list([1, 2, 3, 4]) == [1, 4, 3, 2]
strange_sort_list([5, 5, 5, 5]) == [5, 5, 5, 5]
strange_sort_list([]) == [] */

public class STRANGE_SORT_LIST {
    public static List<Integer> strange_sort_list(List<Integer> lst) {
        List<Integer> result = new ArrayList<Integer>();
        
        while (lst.size() > 0) {
            if (lst.size() <= 1) {
                result.add(lst.get(0));
                break;
            }
            if (lst.get(1) > lst.get(0)) {
                result.add(lst.get(0));
            } else {
                result.add(lst.get(1));
            }
            lst.remove(0);
            lst.remove(0);
        }
        return result;
    }
}
