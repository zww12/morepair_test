package humaneval.buggy;

/* Create a function that takes 3 numbers.
Returns true if one of the numbers is equal to the sum of the other two, and all numbers (double) can be converted to integers.
Returns false in any other cases.

Examples
any_int(5, 2, 7) ➞ True

any_int(3, 2, 2) ➞ False

any_int(3, -2, 1) ➞ True

any_int(3.6, -2.2, 2) ➞ False */

public class ANY_INT {
    public static boolean any_int(double a, double b, double c) {
        if (!(((Math.floor(a) == a || Math.ceil(a) == a) && ((Math.floor(b) == b || Math.ceil(b) == b) && ((Math.floor(c) == c || Math.ceil(c) == c)))) &&!(Double.isNaN(a) || Double.isNaN(b) || Double.isNaN(c)))
            return false;
        return ((int)a == a && (int)b == b) && (a + b == c || a + c == b || b + c == a);
    }
}
