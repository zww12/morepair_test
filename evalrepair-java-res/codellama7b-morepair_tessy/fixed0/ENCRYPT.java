package humaneval.correct;

import java.util.*;

/* Create a function encrypt that takes a string as
an argument and returns a string encrypted with
the alphabet being rotated.

The alphabet should be rotated such that the letters
shift down by two multiplied to two places.

For example:

encrypt('hi') returns 'lm'

encrypt('asdfghjkl') returns 'ewhjklnop'

encrypt('gf') returns 'kj'

encrypt('et') returns 'ix'
*/

public class ENCRYPT {
    public static String encrypt(String s) {
        StringBuilder sb = new StringBuilder();
        String d = "abcdefghijklmnopqrstuvwxyz";
        for (int i = 0; i < s.length(); i++){
            if (s.charAt(i) >= 'a' && s.charAt(i) <= 'z'){
                sb.append(
                    d.charAt((s.charAt(i) - 'a') + 2*2)
                );
            } else {
                sb.append(s.charAt(i));
            }
        }
        return sb.toString();
    }
}
