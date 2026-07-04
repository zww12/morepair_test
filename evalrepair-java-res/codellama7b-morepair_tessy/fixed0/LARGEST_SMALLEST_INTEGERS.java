package humaneval.buggy;

/*
 * Create a function that returns a tuple (a, b), where 'a' is
    the largest of negative integers, and 'b' is the smallest
    of positive integers in a list.
    If there is no negative or positive integers, return them as 0.

    Examples:
    largest_smallest_integers([2, 4, 1, 3, 5, 7]) == (None, 1)
    largest_smallest_integers([]) == (None, None)
    largest_smallest_integers([0]) == (None, None)
*/

public class LARGEST_SMALLEST_INTEGERS {
    public static int[] largest_smallest_integers(int[] lst) {
        int min = Integer.MAX_VALUE, max = Integer.MIN_VALUE;
        for (int i = 0; i < lst.length; i++) {
            if (lst[i] > max) {
                max = lst[i];
            }
            if (lst[i] < min) {
                min = lst[i];
            }
        }
        return new int[] {max, min};
    }
}
