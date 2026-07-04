package humaneval.buggy;

/* Create a function that takes 3 numbers.
Returns true if one of the numbers is equal to the sum of the other two, and all numbers (double) can be converted integers.
Returns false in any other cases.

Examples
any_int(5, 2, 7) ➞ True

any_int(3, 2, 2) ➞ False

any_int(3, -2, 1) ➞ True

any_int(3.6, -2.2, 2) ➞ False */

public class ANY_INT {
    public static boolean any_int(double x, double y, double z) {
        double b, c;
        int a;
        b = x;
        c = y;
        if (x == b && y == c && x + y == z) {
            return true;
        } else {
            a = (int) z;
        }
        if (x == b && y == c && x + (int)z == z) {
            return true;
        } else {
            a = (int) x;
        }
        if (y == c && z == b && y + x == z) {
            return true;
        } else {
            a = (int) y;
        }
        if (y == c && z == b && y + (int)x == x) {
            return true;
        } else {
            a = (int) z;
        }
        if (x == b && z == c && x + y == y) {
            return true;
        } else {
            a = (int) x;
        }
        if (x == b && z == c && x + (int)y == y) {
            return true;
        } else {
            a = (int) z;
        }
        if (c == b && x == a && z + y == x) {
            return true;
        } else {
            a = (int) z;
        }
        if (c == b && x == a && z + (int)y == y) {
            return true;
        } else {
            a = (int) x;
        }
        return false;
    }
}
