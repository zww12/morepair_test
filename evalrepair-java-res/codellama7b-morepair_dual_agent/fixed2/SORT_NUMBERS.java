package humaneval.buggy;

import java.util.*;

public class SORT_NUMBERS {
    public static String sort_numbers(String numbers) {
        final HashMap<Integer, String> value_map = new HashMap<Integer, String>();
        value_map.put(0, "zero");
        value_map.put(1, "one");
        value_map.put(2, "two");
        value_map.put(3, "three");
        value_map.put(4, "four");
        value_map.put(5, "five");
        value_map.put(6, "six");
        value_map.put(7, "seven");
        value_map.put(8, "eight");
        value_map.put(9, "nine");

        ArrayList<String> number_array = new ArrayList<String>(Arrays.asList(numbers.split(" ")));
        Collections.sort(number_array, new Comparator<String>() {
            public int compare(String a, String b) {
                return Integer.parseInt(value_map.get(a)) - Integer.parseInt(value_map.get(b));
            }
        });
        
        String result = "";
        for (String number : number_array){
            result += value_map.get(Integer.parseInt(number)) + " ";
        }
        return result.trim();
    }
}
