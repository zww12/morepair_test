package humaneval.buggy;

/* encode_shift(): returns encoded string by shifting every character by 5 in the alphabet.
decode_shift(): takes as input string encoded with encode_shift function. Returns decoded string. */

public class DECODE_SHIFT {
    public static String encode_shift(String string) {
        StringBuilder sb = new StringBuilder();
        for (char c : string.toCharArray()) {
            if (c >= 'A' && c <= 'Z') {
                c = (char) ((c - 'A' + 5) % 26 + 'A');
            } else if (c >= 'a' && c <= 'z') {
                c = (char) ((c - 'a' + 5) % 26 + 'a');
            }
            sb.append(c);
        }
        return sb.toString();
    }

    public static String decode_shift(String string) {
        StringBuilder sb = new StringBuilder();
        for (char c : string.toCharArray()) {
            if (c >= 'A' && c <= 'Z') {
                c = (char)((c - 'A' - 5 + 26) % 26 + 'A');
            } else if (c >= 'a' && c <= 'z') {
                c = (char)((c - 'a' - 5 + 26) % 26 + 'a');
            }
            sb.append(c);
        }
        return sb.toString();
    }
}
