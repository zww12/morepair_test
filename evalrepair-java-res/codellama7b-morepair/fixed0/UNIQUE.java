package humaneval.buggy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

public class UNIQUE {
    public static List<Integer> unique(List<Integer> l) {
        List<Integer> result = new ArrayList<Integer>();

        l.remove(new Integer(10));

        for (Integer n : l){
            result.add(n);
        }
        Collections.sort(result, new Comparator<Integer>() {
            public int compare(Integer i1, Integer i2) {
                return i1 - i2;
            }
        });

        return result;
    }
}
