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
        boolean ans = true;
        String last = "";
        // Handle edge case
        if (txt.length() == 0) {
            return false;
        }
        // Identify the last word
        for (int i = txt.length() - 1; i >= 0; i--) {
            char c = txt.charAt(i);
            // If the char is a space
            if (c =='') {
                continue;
            }
            // If the char is not a space
            last = "" + c;
            break;
        }
        // Check if the last character is a letter
        if (!last.matches("[a-zA-Z]")) {
            ans = false;
        }
        // Check if the last character is part of a word
        for (int i = 0; i < txt.length(); i++) {
            if (txt.charAt(i) == last.charAt(0)) {
                ans = false;
            }
        }
        return ans;
    }
}
