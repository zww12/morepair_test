package humaneval.buggy;

/*
 * Create a function that returns True if the last character
    of a given string is an alphabetical character and is not
    a part of a word, and False otherwise.
    Note: "word" is a group of characters separated by space.

    Examples:
    check_if_last_char_is_a_letter("apple pie") ➞ False
    check_if_last_char_is_a_letter("apple pi e") ➞ True
    check_if_last_char_is_a_letter("apple pi e ") ➞ False
    check_if_last_char_is_a_letter("") ➞ False 

 */

public class CHECK_IF_LAST_CHAR_IS_A_LETTER {
    public static boolean check_if_last_char_is_a_letter(String txt) {
        String last = txt;
        if (last.length() == 1 || last.charAt(0) =='') {
            return false;
        }
        last = Character.toString(last.charAt(last.length() - 1)).toUpperCase();
        if (last.matches(".*[A-Z]")) {
            return true;
        } else {
            return false;
        }
    }
}
