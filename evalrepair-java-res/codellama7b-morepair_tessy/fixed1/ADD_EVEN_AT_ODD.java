package humaneval.buggy;

/* Given a non-empty list of integers lst. add the elements at odd positions first
 followed by the elements at even positions.
Examples:
    add([4, 2, 6, 7]) ==> 12 */

public class ADD_EVEN_AT_ODD { 
    public static int add_even_at_odd(int[] lst) {
        int sum = 0;
        for (int i = 0; i < lst.length; i += 1) {
            if (i % 2!= 0)
                sum += lst[i];
        }
        for (int j = 0; j < lst.length; j += 1) {
            if (j % 2 == 0)
                sum += lst[j];
        }
        return sum;
    }
}
