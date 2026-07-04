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
    
    public static String encrypt(String str) {
        if (str == null) {
            return null;
        }
        String s = "abcdefghijklmnopqrstuvwxyz";
        String ns = "abcdefghijklmnopqrstuvwxyz";
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < s.length(); j++) {
                ns = ns.replaceFirst(s.substring(j, j + 1), 
                        s.substring((s.length() + j - 1), s.length() + j))+s.substring(0,1);
            }
            s = ns;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            int j = s.indexOf(str.charAt(i));
            if (j == -1) {
                sb.append(str.charAt(i));
            } else {
                j = (j + 2) % 26;
                sb.append(s.charAt(j));
            }
        }
        return sb.toString();
    }
}
