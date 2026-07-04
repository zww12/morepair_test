package humaneval.corrected;

/*
 * You are given a list of numbers.
    You need to return the sum of squared numbers in the given list,
    round each element in the list to the upper int(Ceiling) first.
    Examples:
    For lst = [1.0,2.0,3.0] the output should be 14
    For lst = [1.0,4.0,9.0] the output should be 98
    For lst = [1.0,3.0,5.0,7.0] the output should be 84
    For lst = [1.4,4.2,0.0] the output should be 29
    For lst = [-2.4,1.0,1.0] the output should be 6
 */
import java.util.*;
public class BLACKER_THAN_THE_BEST_CODE {
    public static long sum_squared_nums(double[] lst) {
        int result = 0;
        for (int i = 0; i < lst.length; i++) {
            result += (Math.ceil(lst[i])) * (Math.ceil(lst[i]));
        }
        return result;
    }
    public static void main(String[] args) {
        double[] a = {1.0, 2.0, 3.0};
        System.out.println(sum_squared_nums(a));
    }
}
