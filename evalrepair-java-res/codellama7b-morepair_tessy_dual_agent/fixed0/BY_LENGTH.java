package humaneval.buggy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class BY_LENGTH {
    public static ArrayList<String> by_length(ArrayList<Integer> a) {
        if(a.size() == 0) {
            return new ArrayList<>();
        }
        Map<Integer, String> digit_map = new HashMap<>();
        digit_map.put(1, "One");
        digit_map.put(2, "Two");
        digit_map.put(3, "Three");
        digit_map.put(4, "Four");
        digit_map.put(5, "Five");
        digit_map.put(6, "Six");
        digit_map.put(7, "Seven");
        digit_map.put(8, "Eight");
        digit_map.put(9, "Nine");
        Integer[] mapped_array = new Integer[a.size()];
        for (int i = 0; i < a.size(); i++) {
            int temp = a.get(i);
            if(!(temp > 1 && temp < 10)) {
                continue;
            }
            mapped_array[i] = digit_map.get(temp);
        }
        Collections.sort(new ArrayList<String>(java.util.Arrays.asList(mapped_array)));
        ArrayList<String> result = new ArrayList<>();
        for(String s : mapped_array) {
            result.add(s);
        }
        return result;
    }
}
