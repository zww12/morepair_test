package humaneval.buggy;

/* encode_shift(): returns encoded string by shifting every character by 5 in the alphabet.
decode_shift(): takes as input string encoded with encode_shift function. Returns decoded string. */

public class DECODE_SHIFT {
    public static String encode_shift(String string){
        StringBuilder sb = new StringBuilder();
        for (char c : string.toCharArray()) {
            c = (char)((((int) c - 5 + 26) % 26) + (int)('a'));  // The bug is here. The line `(5 + 26)` becomes `(31 + 26)` when the char 'x' is reached at the end of the alphabet, which wraps around to 'M', which is incorrect.
            sb.append(c);
        }
        return sb.toString();
    }

    public static String decode_shift(String string) {
        StringBuilder sb = new StringBuilder();
        for (char c : string.toCharArray()) {
            c = (char)((((int) c + 5 - (int)('a')) % 26) + (int)('a'));
            sb.append(c);
        }
        return sb.toString();
    }
}
