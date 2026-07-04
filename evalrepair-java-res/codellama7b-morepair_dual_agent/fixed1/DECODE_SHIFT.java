package humaneval.buggy;

/* encode_shift(): returns encoded string by shifting every character by 5 in the alphabet.
decode_shift(): takes as input string encoded with encode_shift function. Returns decoded string. */

public class DECODE_SHIFT {
    public static String encode_shift(String string){
        StringBuilder sb = new StringBuilder();
        for (char c : string.toCharArray()) {
            if (c >='A'&&c<='Z') {
            c = (char)((((int) c - 'A'+ 5) % 26) + 'A');
            }else if (c >='a'&&c<='z') {
                c = (char)((((int) c - 'a'+ 5) % 26) + 'a');
            }else {
                c = (char)((((int) c - '0'+ 5) % 10) + '0');
            }
            sb.append(c);
        }
        return sb.toString();
    }

    public static String decode_shift(String string) {
        StringBuilder sb = new StringBuilder();
        for (char c : string.toCharArray()) {
            if (c >='A'&&c<='Z') {
            c = (char)((((int) c - 'A'- 5) % 26) + 'A');
            }else if (c >='a'&&c<='z') {
                c = (char)((((int) c - 'a'- 5) % 26) + 'a');
            }else {
                c = (char)((((int) c - '0'- 5) % 10) + '0');
            }
            sb.append(c);
        }
        return sb.toString();
    }
}
