package humaneval.buggy;

/*
 * Evaluate whether the given number n can be written as the sum of exactly 4 positive even numbers
    Example
    is_equal_to_sum_even(4) == False
    is_equal_to_sum_even(6) == False
    is_equal_to_sum_even(8) == True

 */

public class IS_EQUAL_TO_SUM_EVEN {
    public static boolean is_equal_to_sum_even(int n) {
        int sum = 0;
        for (int i = 0; i < 4; i++) {
            int num = n - (sum * 2);
            if (num < 0 || num % 2!= 0) {
                return false;
            }
            sum += num;
        }
        System.out.println(sum);
        return sum == n;
    }
}
