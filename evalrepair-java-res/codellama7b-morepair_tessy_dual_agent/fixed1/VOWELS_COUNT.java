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
        if (str.length() < 1) {
            return result;
        } else if (str.length() == 1 && str.charAt(0) == 'y') {
            return result + 1;
        }
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == 'a' || str.charAt(i) == 'e' || str.charAt(i) == 'i' || str.charAt(i) == 'o'
                    || str.charAt(i) == 'u' || str.charAt(i) == 'A' || str.charAt(i) == 'E' || str.charAt(i) == 'I'
                    || str.charAt(i) == 'O' || str.charAt(i) == 'U') {
                result += 1;
            } else if (i == str.length() - 1 && str.charAt(i) == 'y') {
                result += 1;
            }
        }
        return result;
    }
}
