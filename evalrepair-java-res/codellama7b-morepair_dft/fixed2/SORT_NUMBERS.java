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

        ArrayList<Integer> number_array = new ArrayList<Integer>(Arrays.asList(numbers.split(" ")).stream().map(s -> Integer.parseInt(s)).collect(Collectors.toList()));
        Collections.sort(number_array);
        
        String result = "";
        for (Integer number : number_array){
            result += value_map.get(number) + " ";
        }
        return result.trim();
    }
}
