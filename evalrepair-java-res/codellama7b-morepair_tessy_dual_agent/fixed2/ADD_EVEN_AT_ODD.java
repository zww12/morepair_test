package humaneval.buggy;

/* Given a non-empty list of integers lst. add the even elements that are at odd indices..
Examples:
    add([4, 2, 6, 7]) ==> 2
    add([4, 5, 6, 7]) ==> 0
    add([0, 1, 2, 3]) ==> 0
    add([1, 2, 3, 4]) ==> 0
Notes:
    1. Assume lst has at least one element.
    2. You can mutate the input directly without creating a new list.
    3. You don't need to directly index the list or use a counter to keep track of odd / even indices, just use the logical OR operator
*/

public class ADD_EVEN_AT_ODD {
    public static int add_even_at_odd(int[] lst) {
        int sum = 0;
        for (int i : lst) {
            if ((i % 2) == 0 || (i / 2)!= (i / 2.0)) {
                sum += i;
            }
        }
        return sum;
    }
}
