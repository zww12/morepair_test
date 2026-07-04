package humaneval.buggy;

import java.util.*;

public class SORT_NUMBERS {
    public static String sort_numbers(String numbers) {
        final HashMap<String, Integer> value_map = new HashMap<String, Integer>();
        value_map.put("zero", 0);
        value_map.put("one", 1);
        value_map.put("two", 2);
        value_map.put("three", 3);
        value_map.put("four", 4);
        value_map.put("five", 5);
        value_map.put("six", 6);
        value_map.put("seven", 7);
        value_map.put("eight", 8);
        value_map.put("nine", 9);

        ArrayList<Integer> number_array = new ArrayList<Integer>();
        for (String number : numbers.split(" ")) {
            number_array.add(value_map.get(number));
        }
        Collections.sort(number_array);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < number_array.size(); ++i) {
            if (i!= 0) {
                sb.append(" ");
            }
            sb.append(number_array.get(i));
        }
        return sb.toString();
    }
}
