package humaneval.buggy;

/* Task
Write a function that takes a string as input and returns the sum of the upper characters only'
ASCII codes.

Examples:
    digit_sum("") => 0
    digit_sum("abAB") => 131
    digit_sum("abcCd") => 67
    digit_sum("helloE") => 69
    digit_sum("woArBld") => 131
    digit_sum("aAaaaXYZa") => 153 */

public class DIGIT_SUM {
    public static int digit_sum(String s) {
        int result = 0;
        if (!s.equals("")) {
            for (char c : s.toCharArray()) {
                if (c =='')
                    break;
                if ('A' <= c && c <= 'Z')
                    result += c;
            }
        }
        return result;
    }
}
