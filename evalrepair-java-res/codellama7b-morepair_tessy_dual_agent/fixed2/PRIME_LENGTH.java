package humaneval.buggy;

/* Write a function that takes a string and returns True if the string
length is a prime number or False otherwise
Examples
prime_length('Hello') == True
prime_length('abcdcba') == True
prime_length('kittens') == True
prime_length('orange') == False */

public class PRIME_LENGTH {
    public static boolean prime_length(String string) {
        int l = string.length();
        if (l <= 1) 
            return false;
        else if (l == 2 || l == 3 || l == 5 || l == 7 || l == 11 || l == 13 || l == 17 || l == 19 || l == 23 || l == 29 || l == 31 || l == 37)
            return true;
        else {
            for (int i = 2; i < l; i++) {
                if (l % i == 0) {
                    return false;
                }
            }
        }
        return true;
    }
}
