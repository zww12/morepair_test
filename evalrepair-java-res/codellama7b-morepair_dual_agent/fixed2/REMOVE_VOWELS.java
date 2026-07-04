package humaneval.correct;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/*
 remove_vowels is a function that takes a string and returns a string without vowels.
 >>> remove_vowels("")
 ''
 >>> remove_vowels("aeiou")
 ''
 >>> remove_vowels("hello")
 'hll'
 >>> remove_vowels('abcdef')
 'bcdf'
 >>> remove_vowels('aaaaa')
 ''
 >>> remove_vowels('aaBAA')
 'B'
 >>> remove_vowels('12345')
 '12345'
 >>> remove_vowels('1923873hkahd')
 '192387d'
 */

public class REMOVE_VOWELS {
    public static String remove_vowels(String string) {
        String letters = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
        for (int i = 0; i < string.length(); i++) {
            if (letters.contains(string.substring(i, i + 1))) {
                string = string.replaceFirst(string.substring(i, i + 1), "");
                i--;
            }
        }
        return string;
    }
}
