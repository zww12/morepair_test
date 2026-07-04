package humaneval.fixed;

import java.util.ArrayList;
import org.apache.commons.lang3.StringUtils;

/**
 * Given a list of strings, where each string consists of only digits, return
 * a list. Each element i of the output should be "the number of odd
 * elements in the string i of the input." where all the i's should be
 * replaced by the number of odd digits in the i'th string of the input. Note
 * that digits 0 and 1 are considered odd.
 *
 * @author MTT
 */
public class ODD_COUNT {
    /**
     * Method to calculate the count of odd digits in a string of digits.
     *
     * @param digits the string of digits
     * @return the count of odd digits in the string
     */
    private static int countOddDigits(String digits) {
        int oddCount = 0;
        for (int i = 0; i < digits.length(); i++) {
            int digit = Character.getNumericValue(digits.charAt(i));
            if (digit % 2!= 0) {
                oddCount++;
            }
        }
        return oddCount;
    }

    /**
     * Method to fix the incorrect code provided.
     *
     * @param digitsList the list of strings representing digits
     * @return the list of strings with the count of odd digits
     */
    public static ArrayList<String> fix(ArrayList<String> digitsList) {
        ArrayList<String> result = new ArrayList<>();
        for (String digits : digitsList) {
            int oddCount = countOddDigits(digits);
            result.add(String.valueOf(oddCount));
        }
        return result;
    }
}
