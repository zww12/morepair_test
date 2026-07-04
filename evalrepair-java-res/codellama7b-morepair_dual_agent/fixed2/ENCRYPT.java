package humaneval.fixed;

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
        
        String d = "abcdefghijklmnopqrstuvwxyz";
        
        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (d.indexOf(c) > 12) {
                sb.append((char) (d.charAt(d.indexOf(c) - 1) * 2) + d.charAt(d.indexOf(c) - 2));
            } else if (d.indexOf(c) <= 12) {
                sb.append(d.charAt(d.indexOf(c) + 2 * 2));
            }
        }
        return sb.toString();
    }
}
