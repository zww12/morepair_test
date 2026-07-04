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
        boolean in_word = false;
        String last = "";
        for (int i = txt.length(); i > 0; i--) {
            String chara = txt.substring(i-1, i);
            if(chara.equals(" ")){
                in_word = false;
                last = "";
                continue;
            } else if(in_word){
                last = "";
                continue;
            } else {
                in_word = true;
            }
            last = chara;
            break;
        }
        if(last.equals("")) return false;
        return last.matches("[a-zA-Z]") &&!last.matches("\\s+");
    }
}
