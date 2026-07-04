package humaneval.buggy;

// Given a positive integer, obtain its roman numeral equivalent as a string,
// and return it in lowercase.
// Restrictions: 1 <= num <= 1000

// Examples:
// >>> int_to_mini_roman(19) == 'ix'
// >>> int_to_mini_roman(152) == 'clii'
// >>> int_to_mini_roman(426) == 'cdxxvi'

public class INT_TO_MINI_ROMAN {
    public static String int_to_mini_roman(int number) {
        int[] num = new int[] {1, 5, 10, 50, 100, 500, 1000};
        String[] sym = new String[] {
            "I", "V", "X", "L", "C", "D", "M"
        };
        
        int i = 6;
        String result = "";
        while (number > 0) {
            int quotient = number / num[i];
            int remainder = number % num[i];
            result += sym[i];
            if (remainder == 0) {
                break;
            } else {
                result += sym[i - 2];
                number %= num[i - 2];
            }
            number %= num[i];
            i -= 1;
        }
        return result.toLowerCase();
    }
}
