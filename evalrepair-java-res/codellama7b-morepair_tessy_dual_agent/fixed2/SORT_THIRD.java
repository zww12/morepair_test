package humaneval.buggy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SORT_THIRD {
    public static List<Integer> sort_third(List<Integer> l) {
        List<Integer> result = new ArrayList<Integer>();

        List<Integer> thirds = new ArrayList<Integer>();
        for (int i = 0; i < l.size(); i += 3){
            thirds.add(l.get(i));
        }
        Collections.sort(thirds);

        for (int i = 0; i < thirds.size(); i += 1){
            result.add(thirds.get(i));
        }

        for (int i = 1; i < l.size(); i += 3){
            result.add(l.get(i));
        }

        for (int i = 2; i < l.size(); i += 3){
            result.add(l.get(i));
        }
        return result;
    }
}
