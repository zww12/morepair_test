package humaneval.buggy;

/**
 * Evaluates whether the given number n can be written as the sum of exactly 4 positive even numbers
 * Example:
 * is_equal_to_sum_even(4) == False
 * is_equal_to_sum_even(6) == False
 * is_equal_to_sum_even(8) == True
 * is_equal_to_sum_even(23) == False
 * is_equal_to_sum_even(20) == True
 */

public class IS_EQUAL_TO_SUM_EVEN {
    public static boolean is_equal_to_sum_even(int n) {
        int s = 0;
        while(n > 0) {
            int d = n % 10;
            n /= 10;
            if (d % 2 == 0 && d <= 7) {
                s += d;
            } else if (d!= 0 && d / 2 * 2!= d) {
                return false;
            }
        }
        return s == 12;
    }
}
