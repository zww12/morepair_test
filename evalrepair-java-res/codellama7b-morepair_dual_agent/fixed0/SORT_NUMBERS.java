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
                int x;
                if (value_map.get(number)!= null){
                    x = value_map.get(number);
                } else if (number.matches("\\d+")){
                    x = Integer.parseInt(number);
                } else {
                    x = value_map.get(number);
                }
            Collections.sort(number_array, (string1, string2) -> {
                int a = 0;
                int b = 0;
                if (value_map.get(string1)!= null){
                    a = value_map.get(string1);
                } else if (string1.matches("\\d+")) {
                    a = Integer.parseInt(string1);
                } else {
                    a = value_map.get(string1);
                }
                
                if (value_map.get(string2)!= null){
                    b = value_map.get(string2);
                } else if (string2.matches("\\d+")) {
                    b = Integer.parseInt(string2);
                } else {
                    b = value_map.get(string2);
                }
                
                return a - b;
            });
        }

        
        String result = "";
        for (String number : number_array){
            result += number + " ";
        }
        return result.trim();
    }
}
