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
        
        final String[] number_array = numbers.split(" ");
        
        Arrays.sort(number_array, new Comparator<String>() {
            @Override
            public int compare(String s1, String s2) {
                return value_map.get(s1) - value_map.get(s2);
            }
        });
        
        String result = "";
        for (int i = 0; i < number_array.length; i++) {
            result += number_array[i] + " ";
        }
        return result.trim();
    }
}
