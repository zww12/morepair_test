package humaneval.buggy;

import java.util.Arrays;
/*
 * You are given a list of numbers.
    You need to return the sum of squared numbers in the given list,
    where each element in the list has been rounded to the upper integer first.
    Examples:
    For lst = [1,2,3] the output should be 14
    For lst = [1,4,9] the output should be 98
    For lst = [1,3,5,7] the output should be 84
    For lst = [1.4,4.2,0] the output should be 29
    For lst = [-2.4,1,1] the output should be 6
 */

public class SUM_SQUARED_NUMS {
    public static long sum_squared_nums(double[] lst) {
        int result = 0, i = 0;
        double[] dlst = Arrays.copyOf(lst, lst.length); 
        for(int j = 0; j < lst.length; j++) {
            dlst[j] = Math.ceil(dlst[j]);
        }
        for(i = 0; i < lst.length; i++) {
            result += (int) dlst[i] * (int) dlst[i];
        }
        return result;
    }
}
