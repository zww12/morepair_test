package humaneval.buggy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SORT_THIRD {
    public static List<Integer> sort_third(List<Integer> l) {
        List<Integer> result = new ArrayList<Integer>();
        List<Integer> thirds = new ArrayList<Integer>();
        List<Integer> not_sort_thirds = new ArrayList<Integer>();
        for (int i = 0; i < l.size(); i++){
            if (i % 3 == 0){
                thirds.add(l.get(i));
            } else{
                not_sort_thirds.add(l.get(i));
            }
        }
        Collections.sort(thirds);
        for (int i = 0; i < thirds.size(); i++){
            result.add(thirds.get(i));
        }
        Collections.sort(not_sort_thirds);
        for (int i = 0; i < not_sort_thirds.size(); i++){
            result.add(not_sort_thirds.get(i));
        }
        return result;
    }
}
