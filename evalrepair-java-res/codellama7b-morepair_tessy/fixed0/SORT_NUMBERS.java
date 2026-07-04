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
        
        while (number_array.remove(""));
        Collections.sort(number_array, new Comparator<String>() {
            public int compare(String a, String b) {
                return a.length() - b.length();
            }
        });
        
        for (int i = 0; i < number_array.size(); i++) {
            if (value_map.get(number_array.get(i))!= null) {
                number_array.set(i, value_map.get(number_array.get(i)).toString());
            }
        }
        
        Collections.sort(number_array);
        String result = "";
        for (String number : number_array){
            result += number + " ";
        }
        return result.trim();
    }
}
