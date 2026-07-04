package humaneval.corrected;

import java.util.ArrayList;

public class ODD_COUNT {
    public static ArrayList<String> oddCount(ArrayList<String> numbers) {
        ArrayList<String> result = new ArrayList<>();
        for (String number : numbers) {
            int oddCount = 0;
            for (int i = 0; i < number.length(); i++) {
                int digit = number.charAt(i) - '0';
                if (digit % 2!= 0) {
                    oddCount++;
                }
            }
            result.add("the number of odd elements " + oddCount + "n the str" + oddCount + "ng " + oddCount + " of the " + oddCount + "nput.");
        }
        return result;
    }
}
