package humaneval.buggy;

import java.security.InvalidParameterException;
/* Task
Write a function that takes a string as input and returns the sum of the upper characters'
ASCII codes.

Examples:
    digitSum("a") => 97
    digitSum("abAB") => 131
    digitSum("abcCd") => 67
    digitSum("helloE") => 72
    digitSum("wOrld") => 125
    digitSum("aAaaaXa") => 153 */

public class DIGIT_SUM {
    public static int digit_sum(String s) throws InvalidParameterException{
        if (s == null || s.isEmpty()) {
            throw new InvalidParameterException("Input string cant be null or empty");
        }
        int result = 0;
        for (char c : s.toCharArray()) {
            if (c =='')
                break;
            if (c >= 'A' && c <= 'Z')
                result += (int) c;
            
        }
        return result;
    }
}
