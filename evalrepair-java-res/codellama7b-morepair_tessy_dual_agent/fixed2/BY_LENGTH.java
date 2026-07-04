package humaneval.buggy;

import java.util.ArrayList;
import java.util.Collections;

public class BY_LENGTH {
    public static ArrayList<String> byLength(ArrayList<Integer> a) {
        if (a.size() == 0) {
            return new ArrayList<>();
        }
        Map<Integer, String> digitMap = new HashMap<>();
        digitMap.put(1, "One");
        digitMap.put(2, "Two");
        digitMap.put(3, "Three");
        digitMap.put(4, "Four");
        digitMap.put(5, "Five");
        digitMap.put(6, "Six");
        digitMap.put(7, "Seven");
        digitMap.put(8, "Eight");
        digitMap.put(9, "Nine");
        ArrayList<Integer> tmp = new ArrayList<>();
        for (Integer aa : a) {
            if (aa >= 1 && aa <= 9) {
                tmp.add(aa);
            }
        }
        Collections.sort(tmp, Collections.reverseOrder());
        ArrayList<String> result = new ArrayList<>();
        for (Integer three : tmp) {
            result.add(digitMap.get(three));
        }
        return result;
    }
}
