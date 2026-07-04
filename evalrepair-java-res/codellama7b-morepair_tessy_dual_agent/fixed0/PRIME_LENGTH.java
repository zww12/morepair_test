package humaneval.buggy;

/* Write a function that takes a string and returns True if the string
length is a prime number or False otherwise
Examples
prime_length('Hello') == True
prime_length('abcdcba') == True
prime_length('kittens') == True
prime_length('orange') == False */

public class PRIME_LENGTH {
    public static void main(String[] args) {
        String a = "abc";
        String b = "abcd";
        String c = "abcde";
        System.out.println(prime_Length(a));
        System.out.println(prime_Length(b));
        System.out.println(prime_Length(c));
    }

    public static boolean prime_Length(String str) {
        int flag = 0;
        int len = str.length();
        for (int i = 2; i < len / 2; i++) {
            if (len % i == 0) {
                flag++;
            }
        }
        if (len == 1 || flag > 0) {
            return false;
        } else {
            return true;
        }
    }
}
