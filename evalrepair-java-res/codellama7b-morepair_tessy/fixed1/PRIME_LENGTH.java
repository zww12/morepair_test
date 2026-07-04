package humaneval.buggy;

/* Write a function that takes a string and returns True if the string
length is a prime number or False otherwise
Examples
prime_length('Hello') == True
prime_length('abcdcba') == True
prime_length('kittens') == True
prime_length('orange') == False */

public class PRIME_LENGTH {
    public static boolean prime_length(String s) {
        int n = s.length();
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i < n; i++) {
            if ((n - i) % 2!= 0) {
                return true;
            }
        }
        return false;
    }
}
