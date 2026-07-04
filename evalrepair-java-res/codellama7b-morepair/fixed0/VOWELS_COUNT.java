package humaneval.buggy;

/* Write a function vowels_count which takes a string representing
a word as input and returns the number of vowels in the string.
Vowels in this case are 'a', 'e', 'i', 'o', 'u'. Here, 'y' is also a
vowel, but only when it is at the end of the given word.

Example:
>>> vowels_count("abcde")
2
>>> vowels_count("ACEDY")
3

>>> vowels_count("vccvy")
4 
>>> vowels_count("vyuyv")
3 */

public class VOWELS_COUNT {
    public static int vowels_count(String str) {
        int result = 0;
        for(char c: str.toCharArray()) {
            if(c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                result += 1;
            }
            if(c == 'y') {
                if(isLastVowel(str)) {
                    result += 1;
                } else {
                    continue;
                }
            }
        }
        return result;
    }
    public static boolean isLastVowel(String str) {
        char lastChar = str.charAt(str.length() - 1);
        if(lastChar == 'a' || lastChar == 'e' || lastChar == 'i' || lastChar == 'o' || lastChar == 'u') {
            return true;
        }
        return false;
    }
}
