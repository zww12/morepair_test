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

        int max = 0;
        for (int i = 0; i < numbers.length(); i++) {
            String num = Character.toString(numbers.charAt(i));
            if (value_map.containsKey(num)) {
                max = Math.max(max, value_map.get(num));
            }
        }

        ArrayList<String> number_array = new ArrayList<String>(Arrays.asList(numbers.split(" ")));
        Collections.sort(number_array, new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
                return value_map.get(o1) - value_map.get(o2);
            }
        });
        
        String result = "";
        for (String number : number_array){
            result += number + " ";
        }
        return result.trim();
    }
}
