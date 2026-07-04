package humaneval.buggy;

import java.util.ArrayList;
import java.util.Arrays;

public class GET_CLOSEST_VOWEL {
    public static String getClosestVowel(String word) {
        if(word.length() < 2) return "";
        ArrayList<Character> vowels = new ArrayList<Character>(Arrays.asList('a', 'e', 'i', 'o', 'u', 'A', 'E', 'I', 'O', 'U'));
        for(int i = word.length() - 2; i >= 0; i--) {
            if(vowels.contains(word.charAt(i))) {
                if(!vowels.contains(word.charAt(i + 1)) &&!vowels.contains(word.charAt(i - 1))) {
                    return String.valueOf(word.charAt(i));
                }
            }
        }
        return "";
    }
}
