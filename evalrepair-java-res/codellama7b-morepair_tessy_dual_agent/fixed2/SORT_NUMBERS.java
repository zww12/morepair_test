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

        ArrayList<String> number_array = new ArrayList<String>(Arrays.asList(numbers.split(" ")));
        for (String number : number_array){
            if (value_map.containsKey(number)){
                int temp = value_map.get(number);
                value_map.remove(number);
                value_map.put(number, temp);
            }
        }
        final TreeSet<Integer> sortedSet = new TreeSet<Integer>();
        for (String number : number_array){
            if (!value_map.containsKey(number)){
                sortedSet.add(value_map.get(number));
            }
        }
        
        String result = "";
        for (int number : sortedSet){
            result += number + " ";
        }
        return result.trim();
    }
}
