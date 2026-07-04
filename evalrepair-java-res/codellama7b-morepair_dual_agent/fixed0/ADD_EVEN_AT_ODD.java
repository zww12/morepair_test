package humaneval.buggy;

/* Given a non-empty list of integers lst. add the even elements that are at odd indices..
Examples:
    add([4, 2, 6, 7]) ==> 2
    add([3, 7, 1, 8]) ==> 22
    add([5, 2, 2, 3]) ==> 9
    add([1, 2, 3, 4]) ==> 0
    add([1, 2, 3, 1]) ==> 9 
    add([2, 2, 2, 4]) ==> 8
    add([2, 3, 3, 3]) ==> 12
*/

public class ADD_EVEN_AT_ODD {
    
    public static int add_even_at_odd(int[] lst) {
        int sum = 0;
        for (int i = 1; i < lst.length; i += 2) {
            if (lst[i] % 2 == 0)
                sum += lst[i];
        }
        return sum;
    }
}
