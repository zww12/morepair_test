package humaneval.fixed;

/* Create a function encrypt that takes a string as an argument and
returns a string encrypted with the alphabet being rotated. 
The alphabet should be rotated in a manner such that the letters 
shift down by two multiplied to two places.
For example:
encrypt('hi') returns'mn'
encrypt('asdfghjkl') returns 'wxyzabcd'
encrypt('gf') returns 'jk'
encrypt('et') returns 'xy' */

public class ENCRYPT {
    public static String encrypt(String s) {
        StringBuilder sb = new StringBuilder();
        String d = "abcdefghijklmnopqrstuvwxyz";
        char dm;
        for (int i = 0; i < s.length(); i++){
            if (s.charAt(i) >= 'a' && s.charAt(i) <= 'z'){
                dm = d.charAt(d.indexOf(s.charAt(i)) + 2 * 2);
            } else if(s.charAt(i) >= 'A' && s.charAt(i) <= 'Z'){
                dm = d.charAt(d.indexOf(s.charAt(i) + 23) + 2 * 2);
            } else {
                sb.append(s.charAt(i));
            }
            sb.append(dm);
        }
        return sb.toString();
    }
}
