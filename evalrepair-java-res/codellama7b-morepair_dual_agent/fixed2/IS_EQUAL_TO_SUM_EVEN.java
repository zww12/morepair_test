package humaneval.buggy;

/*
 * Evaluate whether the given number n can be written as the sum of exactly 4 positive even numbers
    Example
    is_equal_to_sum_even(6) == True
    is_equal_to_sum_even(8) == True
    is_equal_to_sum_even(4) == True
    is_equal_to_sum_even(10) == False

 */

public class IS_EQUAL_TO_SUM_EVEN {
    public static boolean is_equal_to_sum_even(int n) {
        if (n == 0){
            return false;
        } else if (n == 4 || n == 8) {
            return true;
        }
        if (n % 2 == 0){
            return is_equal_to_sum_even(n / 2);
        } else {
            return false;
        }
    } 
    
}
