package humaneval.buggy;

import java.util.Arrays;

/* Given an array of non-negative integers, return a copy of the given array after sorting,
you will sort the given array in ascending order if the sum( first index value, last index value) is odd,
or sort it in descending order if the sum( first index value, last index value) is even.

Note:
* don't change the given array.

Examples:
* sort_array([]) => []
* sort_array([5]) => [5]
* sort_array([2, 4, 3, 0, 1, 5, 6]) => [6, 5, 4, 3, 2, 1, 0] 
* sort_array([2, 4, 3, 0, 1, 5]) => [0, 1, 2, 3, 4, 5] */

public class SORT_ARRAY {
    public static int[] sort_array(int[] array) {
        if (array.length == 0)
            return array;
        int[] a = Arrays.copyOf(array, array.length);
        int sum = a[0] + a[a.length - 1];
        if (sum % 2 == 0) {
            Arrays.sort(a);
        } else {
            Arrays.sort(a, (b, c) -> c - b);
        }
        return a;
    }
}
