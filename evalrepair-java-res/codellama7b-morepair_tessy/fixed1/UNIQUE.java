package humaneval.buggy;

import java.util.ArrayList;
import java.util.List;

public class Unique {

    public static List<Integer> unique(List<Integer> l) {
        List<Integer> result = new ArrayList<Integer>();

        for (Integer n : l){
            if (!result.contains(n)){
                result.add(n);
            }
        }
        return result;
    }
}
