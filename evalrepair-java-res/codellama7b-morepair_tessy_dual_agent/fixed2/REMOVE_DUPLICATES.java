package humaneval.buggy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

public class REMOVE_DUPLICATES {
    public static List<Integer> remove_duplicates(List<Integer> numbers) {
        List<Integer> result = new ArrayList<Integer>();
        HashSet<Integer> set = new HashSet<Integer>();
        for (Integer n : numbers){
            set.add(n);
        }
        return new ArrayList<Integer>(set);
    }
}
