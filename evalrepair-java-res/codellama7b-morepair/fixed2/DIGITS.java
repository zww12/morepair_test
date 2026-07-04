package humaneval.buggy;

/*
 * Given a positive integer n, return the product of the odd digits.
    Return 0 if all digits are even.
    For example:
    digits(1)  == 1
    digits(4)  == 0
    digits(235) == 15
 */

public class DIGITS {
    public static int digits(int n) {
        int product = 1;
        while(n >= 0) {
            int digit = n % 10;
            n /= 10;
            if(digit % 2 == 1) {
                product *= digit;
            } else {
                if(product == 0) {
                    return 0;
                }
                product /= digit;
            }
        }
        return product;
    }
}
