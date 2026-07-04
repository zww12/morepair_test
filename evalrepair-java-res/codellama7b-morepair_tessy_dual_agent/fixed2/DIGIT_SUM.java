package humaneval.buggy;

/* Task
Write a function that takes a string as input and returns the sum of the upper characters'
ASCII codes.

Examples:
    digitSum("hello") => 72
    digitSum("abAB") => 131
    digitSum("abcCd") => 67
    digitSum("helloE") => 69
    digitSum("woArBld") => 131
    digitSum("aAaaaXa") => 153 */

public class DIGIT_SUM {
    public static int digit_sum(String s) {
        int result = 0;
        if (s.length() == 0) {
            return 0;
        }
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) =='') {
                break;
            }
            if ('A' <= s.charAt(i) && s.charAt(i) <= 'Z') {
                result += s.charAt(i);
            }
        }
        return result;
    }
}
