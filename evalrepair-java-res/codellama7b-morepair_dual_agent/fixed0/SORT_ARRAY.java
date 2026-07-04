package humaneval.fixed;

import java.util.Arrays;

/* Given an array of non-negative integers, return a copy of the given array after sorting,
you will sort the given array in ascending order if the sum( first index value, last index value) is odd,
or sort it in descending order if the sum( first index value, last index value) is even.

Note:
* don't change the given array.

Examples:
* sort_array([]) => []
* sort_array([5]) => [5]
* sort_array([2, 4, 3, 0, 1, 5]) => [0, 1, 2, 3, 4, 5]
* sort_array([2, 4, 3, 0, 1, 5, 6]) => [6, 5, 4, 3, 2, 1, 0] */

public class SORT_ARRAY {
    public static int[] sort_array(int[] array) {
        if (array.length == 0)
            return array;
        int[] a = new int[array.length];
        System.arraycopy(array, 0, a, 0, array.length);
        Arrays.sort(a);
        if ((a[0] + a[array.length - 1]) % 2 == 1)
            return a;
        else {
            for (int i = 0; i < array.length; i += 1){
                array[array.length - i - 1] = a[i];
            }
            return array;
        }
    }
}
