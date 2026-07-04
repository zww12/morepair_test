/*
 * Evaluate whether the given number n can be written as the sum of exactly 4 positive even numbers
    Example
    is_equal_to_sum_even(4) == False
    is_equal_to_sum_even(6) == False
    is_equal_to_sum_even(8) == True

 */

public class IS_EQUAL_TO_SUM_EVEN
{
    public static boolean is_equal_to_sum_even(int n)
    {
        int d;
        for (d = 2; d * d <= n; d++)
        {
            int e;
            if (n % d == 0)
            {
                e = 0;
                while (n % d == 0)
                {
                    n /= d;
                    e++;
                }
                if (e == 4 && d % 2 == 0)
                {
                    return true;
                }
            }
        }
        return (n == 1 || n == 8 || n == 4);
    }
}
