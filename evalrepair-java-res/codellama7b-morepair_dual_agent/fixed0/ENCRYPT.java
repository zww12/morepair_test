package humaneval.buggy;

/* Create a function encrypt that takes a string as an argument and
returns a string encrypted with the alphabet being rotated. 
The alphabet should be rotated in a manner such that the letters 
shift down by two multiplied to two places.
For example:
encrypt('hi') returns 'lm'
encrypt('asdfghjkl') returns 'ewhjklnop'
encrypt('gf') returns 'kj'
encrypt('et') returns 'ix' */

public class ENCRYPT {
    public static String encrypt(String s) {
        StringBuilder sb = new StringBuilder();
        String d = "abcdefghijklmnopqrstuvwxyz";
        if ('a' <= s.charAt(0) && s.charAt(0) <= 'z') {
            sb.append(d.charAt(s.charAt(0) + 2 * 2));
        } else {
            sb.append(s.charAt(0));
        }
        if (s.length() > 1) {
            for (int i = 1; i < s.length(); i++){
                if ('a' <= s.charAt(i) && s.charAt(i) <= 'z'){
                    sb.append(
                        d.charAt(s.indexOf((int) s.charAt(i)) + 2 * 2)
                    );
                } else {
                    sb.append(s.charAt(i));
                }
            }
        }
        return sb.toString();
    }
}
