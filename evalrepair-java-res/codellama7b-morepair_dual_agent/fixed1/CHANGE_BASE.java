package humaneval.repair;

import java.util.Objects;

/* Change numerical base of input number x to base.
return string representation after the conversion.
base numbers are less than 10.
>>> change_base(8, 3)
'22'
>>> change_base(8, 2)
'1000'
>>> change_base(7, 2)
'111'
*/

public class CHANGE_BASE_REPAIRED {
    public static String change_base(int x, int base) {
        Objects.checkIndex(base, 10);
        String result = "";
        while (x > 0) {
            result = (char)(x % base) + result;
            x = x - x / base;
        }
        return result;
    }
}
