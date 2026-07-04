package humaneval.buggy;

/* Given a non-empty list of integers lst. add the even elements that are at odd indices..
Examples:
    add([4, 2, 6, 0]) ==> 6
    add([2, 0, 5, 7]) ==> 0
    add([4, 3, 6, 7]) ==> 0
  */

public class ADD_EVEN_AT_ODD {
    public static int add_even_at_odd(int[] lst) {
        int sum = 0;
        for (int i = 0; i < lst.length; i += 1) {
            if (lst[i] % 2 == 0 && (i % 2!= 0))
                sum += lst[i];
        }
        return sum;
    }
}
