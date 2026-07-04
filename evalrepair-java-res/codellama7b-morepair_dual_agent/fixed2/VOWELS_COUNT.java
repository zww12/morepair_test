package humans;

/* Write a function vowels_count which takes a string representing
a word as input and returns the number of vowels in the string.
Vowels in this case are 'a', 'e', 'i', 'o', 'u'. Here, 'y' is also a
vowel, but only when it is at the end of the given word.

Example:
>>> vowels_count("abcde")
2
>>> vowels_count("ACEDY")
3 */

public class vowels_count {
    public static int vowels(String str) {
        int count = 0;
        if (str.equals("i") || str.equals("y")) {
            return 1;
        }
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == 'a' || str.charAt(i) == 'e' || str.charAt(i) == 'i' || str.charAt(i) == 'o' || str.charAt(i) == 'u') {
                count++;
            }
        } if (str.charAt(str.length() - 1) == 'y') {
            count++;
        }
        return count;
    }
}
