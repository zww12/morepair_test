package humaneval.buggy;

/* Write a function vowels_count which takes a string representing
a word as input and returns the number of vowels in the string.
Vowels in this case are 'a', 'e', 'i', 'o', 'u'. Here, 'y' is also a
vowel, but only when it is at the end of the given word.

Example:
>>> vowels_count("abcde")
2
>>> vowels_count("ACEDY")
3 */

public class VOWELS_COUNT {
    public static int vowels_count(String str) {
        int result = 0;
        char[] str_chars = str.toCharArray();
        for (int i = 0; i < str_chars.length; i++) {
            if (str_chars[i] == 'a' || str_chars[i] == 'e' || str_chars[i] == 'i' || str_chars[i] == 'o'
                    || str_chars[i] == 'u' || str_chars[i] == 'A' || str_chars[i] == 'E' || str_chars[i] == 'I'
                    || str_chars[i] == 'O' || str_chars[i] == 'U') {
                result += 1;
            } else if (str_chars[i] == 'y') {
                if (i == str_chars.length - 1) {
                    result += 1;
                }
            }
        }
        return result;
    }
}
