package humaneval.buggy;

import java.util.Arrays;

/* Return median of elements in the list l.
>>> median([3, 1, 2, 4, 5])
3
>>> median([-10, 4, 6, 1000, 10, 20])
15.0 */

public class MEDIAN {
    public static double median(int[] list) {
        int l = list.length;
        Arrays.sort(list);

        if (l % 2 == 1) {
            return list[(int) (l / 2)];
        } else {
            int c = (list[(int) (l / 2)] + list[(int) (l / 2) - 1]) / 2;
            return c;
        }
    }
}
