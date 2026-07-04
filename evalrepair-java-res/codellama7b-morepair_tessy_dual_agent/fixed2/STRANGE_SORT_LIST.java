package humaneval.buggy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* Given a list of integers, return a list in strange order. 
Strange sorting, is when you start with the minimum value,
than the maximum of the remaining
integers, then the minimum and so on.

Examples:
strange_sort_list([1, 2, 3, 4]) == [1, 4, 2, 3]
strange_sort_list([5, 5, 5, 5]) == [5, 5, 5, 5]
strange_sort_list([]) == []
 */

public class STRANGE_SORT_LIST {
    public static List<Integer> strange_sort_list(List<Integer> lst) {
        List<Integer> result = new ArrayList<Integer>();
        int min = Integer.MAX_VALUE;
        while (lst.size() > 0) {
            min = Integer.MAX_VALUE;
            for (int i = 0; i < lst.size(); i++) {
                if (lst.get(i) < min) {
                    min = lst.get(i);
                }
            }
            result.add(min);
            lst.remove(new Integer(min));
            boolean switched = true;
        }
        return result;
    }
}
