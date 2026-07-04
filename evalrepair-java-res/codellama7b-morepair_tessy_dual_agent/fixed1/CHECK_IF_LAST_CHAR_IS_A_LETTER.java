package humaneval.buggy;

/*
 * Create a function that returns True if the last character
 * of a given string is an alphabetical character and is not
 * a part of a word, and False otherwise.
 * Note: "word" is a group of characters separated by space.
 *
 * Examples:
 * check_if_last_char_is_a_letter("apple pie") ➞ False
 * check_if_last_char_is_a_letter("apple pi e") ➞ True
 * check_if_last_char_is_a_letter("apple pi e ") ➞ False
 * check_if_last_char_is_a_letter("") ➞ False
 *
 */

public class CHECK_IF_LAST_CHAR_IS_A_LETTER {
    public static boolean check_if_last_char_is_a_letter(String txt) {
        String last = " ";
        if(txt.length() == 0) last = "";
        else last = txt.substring(txt.length() - 1).toLowerCase();
        boolean last_char_is_letter = Character.isLetter(last.charAt(0));
        boolean last_is_part_of_word = (txt.charAt(txt.length() - 1)!='');
        return last_char_is_letter && last_is_part_of_word;
    }
}
