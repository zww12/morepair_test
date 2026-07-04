package humaneval.buggy;

/*
 * Create a function which returns the largest index of an element which
    is not greater than or equal to the element immediately preceding it. If
    no such element exists then return -1. The given array will not contain
    duplicate values.

    Examples:
    can_arrange([1,2,4,3,5]) = 3
    can_arrange([1,2,3]) = -1

 */

public class CAN_ARRANGE {
    public static int can_arrange(int[] arr) {
        int cnt;
        for (cnt = 0; cnt < arr.length - 1; cnt++) {
            if (arr[cnt] >= arr[cnt + 1]) {
                return -1;
            }
        }
        return cnt;
    }
}
