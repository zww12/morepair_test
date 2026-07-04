package humaneval.buggy;

/* Checks if the given string is a palindrome.
   A palindrome reads the same backward as forward.

   This function does not consider case sensitive.

   >>> is_palindrome('')
   True

   >>> is_palindrome('aba')
   True

   >>> is_palindrome('aBa')
   True

   >>> is_palindrome('aaaaa')
   True

   >>> is_palindrome('zbcd')
   False

   >>> is_palindrome('abcd')
   False

   TODO: Update the function to treat the string as case-sensitive.
*/

public class IS_PALINDROME {
    public static boolean is_palindrome(String text) {
        for (int i = 0; i < text.length(); i += 1){
        if (text.charAt(i)!= text.charAt(text.length() - i - 1))
            return false;
        } 
        return true;
    }
}
