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

        int x;
        for (String num : numbers.split(" ")) {
            if (!value_map.containsKey(num)) {
                return "INVALID INPUT";
            }
            x = value_map.get(num);
        }
        int max = value_map.get(numbers.split(" ")[0]);
        for (int i = 0; i < numbers.split(" ").length; i++) {
            if (max < x) {
                return "INVALID INPUT";
            }
            max = x;
            x -= 10;
        }
        
        String[] number_array = numbers.split(" ");
        Arrays.sort(number_array);
        
        String result = "";
        for (String number : number_array){
            result += number + " ";
        }
        return result.trim();
    }
}
