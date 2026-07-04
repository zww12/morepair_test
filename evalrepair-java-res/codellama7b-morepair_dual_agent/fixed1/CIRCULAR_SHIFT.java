package humaneval.buggy;

/* Circular shift the digits of the integer x, shift the digits right by shift
and return the result as a string.
If shift > number of digits, return digits reversed.
>>> circular_shift(12, 2)
"21"
>>> circular_shift(12, 0)
"12" */

public class CIRCULAR_SHIFT {
    public static String circular_shift(int x, int shift) {
        if (shift == 0) {
            return String.valueOf(x);
        }
        String s = String.valueOf(x);
        StringBuilder sb = new StringBuilder();
        int len = s.length();
        for (int i = 0; i < shift; i++) {
            sb.append(s.charAt(len - 1));
            s = s.substring(0, len - 1);
        }
        len = s.length();
        for (int i = 0; i < shift; i++) {
            sb.append(s.charAt(0));
            s = s.substring(1, s.length());
        }
        return sb.toString();
    }
