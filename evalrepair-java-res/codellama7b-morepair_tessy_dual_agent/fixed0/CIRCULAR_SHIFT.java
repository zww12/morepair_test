package humaneval.buggy;

/*
 * Circular shift the digits of the integer x, shift the digits right by shift
        (if positive) or left by shift (if negative) and return the result 
        as a string.
        >>> circular_shift(12, 1)
        "21"
        >>> circular_shift(12, 2)
        "12"
        >>> circular_shift(12, 0)
        "12"
        >>> circular_shift(12, 3)
        "210"
        >>> circular_shift(12, -4)
        "12"
        >>> circular_shift(12, -1)
        "21"
        >>> circular_shift(12, -2)
        "12"
        >>> circular_shift(12, -3)
        "210"
        >>> circular_shift(1234, 2)
        "3412"
        >>> circular_shift(1234, -2)
        "3412"
        >>> circular_shift(123, -3)
        "213"
        >>> circular_shift(123, 3)
        "213"
        >>> circular_shift(123456789, 9)
        "234567891"
        >>> circular_shift(123456789, -9)
        "234567891"
    If shift > 0, the least significant digits are shifted to the right.
    If shift < 0, the most significant digits are shifted to the left.
        >>> circular_shift(12345, -3)
        "12345"
        >>> circular_shift(12345, 2)
        "34512"
 */

public class CIRCULAR_SHIFT {
    public static String circular_shift(int x, int shift) {
        String s = x + "";
        if (shift == 0) return s;
       
        if (shift > 0) {

            StringBuilder sb = new StringBuilder();
            for (int i = s.length() - 1; i >= 0; i -= 1)
                sb.append(s.charAt(i));
            return sb.toString();

        } 
        else if (shift < 0) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < s.length(); i += 1)
                sb.append(s.charAt(i));
            return sb.toString();

        } else {
            return s.substring(s.length() - shift + 1) + s.substring(0, s.length() - shift - 1);
        }
    }
}
