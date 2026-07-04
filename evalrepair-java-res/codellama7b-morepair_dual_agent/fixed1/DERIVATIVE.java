package humaneval.buggy;

import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

/* xs represent coefficients of a polynomial.
xs[0] + xs[1] * x + xs[2] * x^2 +....
    Return derivative of this polynomial in the same form.
>>> derivative([3, 1, 2, 4, 5])
[-4, -9, -6, -12]
>>> derivative([1, 2, 3])
[2, 6] */

public class DERIVATIVE {
    
    public static List<Integer> derivative(List<Integer> xs) {
        return Arrays.asList(Arrays.copyOfRange(xs.toArray(), 0, xs.size() - 1));
    }
}
