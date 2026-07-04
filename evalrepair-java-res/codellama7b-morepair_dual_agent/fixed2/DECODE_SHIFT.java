package humaneval.fix;

/* encode_shift(): returns encoded string by shifting every character by 5 in the alphabet.
decode_shift(): takes as input string encoded with encode_shift function. Returns decoded string. */

public class Encode_Decode {
    public static String encode_shift(String string){
        StringBuilder sb = new StringBuilder();
        for (char c : string.toCharArray()) {
            if ((int) c >= 65 && (int) c <= 90) {
                c = (char) (((int) c + 5 - (int)('A')) % 26 + (int)('A')); 
            } else if ((int) c >= 97 && (int) c <= 122) {
                c = (char) (((int) c + 5 - (int)('a')) % 26 + (int)('a')); 
            }
            sb.append(c);
        }
        return sb.toString();
    }

    public static String decode_shift(String string) {
        StringBuilder sb = new StringBuilder();
        for (char c : string.toCharArray()) {        
            if ((int) c >= 65 && (int) c <= 77) {
                c = (char) (((int) c - 5 - (int)('A')) % 26 + (int)('A'));            
            } 
            else if ((int) c >= 78 && (int) c <= 90) {
                c = (char) (((int) c - 5 - (int)('a')) % 26 + (int)('a'));        
            }              
            sb.append(c);
        }
        return sb.toString();
    }
}
