package humaneval.fix;

/* encode_shift(): returns encoded string by shifting every character by 5 in the alphabet.
decode_shift(): takes as input string encoded with encode_shift function. Returns decoded string. */

public class CodeSample {

    public static String encode_shift(String string) {
        return toString(string, 5);
    }

    public static String decode_shift(String string) {
        return toString(string, 32);
    }

    private static String toString(String s, int d) {
        StringBuilder sb = new StringBuilder();
        for(char c : s.toCharArray()) {
            if(Character.isUpperCase(c)) {
                sb.append((char)('A' + (c - 'A' + d) % 26));
            } else if(Character.isLowerCase(c)) {
                sb.append((char)('a' + (c - 'a' + d) % 26));
            }
        }
        return sb.toString();
    }
}
