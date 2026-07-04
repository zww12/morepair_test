package humaneval.buggy;

/* Given a non-empty list of integers lst. add the even elements that are at odd indices..
   Examples:
       add([4, 2, 6, 7]) ==> 2
       add([1, 2, 4, 8, 10, 12]) ==> 22
       add([3, 6, 9, 12, 15]) ==> 24 */

public class ADD_EVEN_AT_ODD {
    public static int add_even_at_odd(int[] lst) {
        int sum = 0;
        for (int i = 0; i < lst.length; i += 1) {
            if ((i + 1) % 2 == 0 && lst[i] % 2 == 0)
                sum += lst[i];
        }
        return sum;
    }
}
