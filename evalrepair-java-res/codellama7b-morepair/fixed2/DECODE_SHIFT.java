package humaneval.buggy;

/* encode_shift(): returns encoded string by shifting every character by 5 in the alphabet.
decode_shift(): takes as input string encoded with encode_shift function. Returns decoded string. */

public class DECODE_SHIFT {
    public static String encode_shift(String string){
        StringBuilder sb = new StringBuilder();
        for (char c : string.toCharArray()) {
            if(Character.isLowerCase(c)) {
                c = (char) ((((int)c - 'a' + 5) % 26) + 'a');
            } 
            else if (Character.isUpperCase(c)) {
                c = (char) ((((int)c - 'A' + 5) % 26) + 'A');
            }
            sb.append(c);
        }
        return sb.toString();
    }

    public static String decode_shift(String string) {
        StringBuilder sb = new StringBuilder();
        for (char c : string.toCharArray()) {
            if(Character.isLowerCase(c)) {
                c = (char) ((((int)c - 'a' - 5) % 26) + 'a');
            } 
            else if (Character.isUpperCase(c)) {
                c = (char) ((((int)c - 'A' - 5) % 26) + 'A');
            }
            sb.append(c);
        }
        return sb.toString();
    }
}
