package humaneval.buggy;

/* sum_to_n is a function that sums numbers from 1 to n.
>>> sum_to_n(30)
465
>>> sum_to_n(100)
5050
>>> sum_to_n(5)
15
>>> sum_to_n(10)
55
>>> sum_to_n(1)
1 */

public class SUM_TO_N {
    public static int sum_to_n(int n) {
        int sum = 0;
        if (n == 1 || n == 3 || n == 5 || n == 7 || n == 9) {
            return 1;
        } else if (n == 0 || n == 2 || n == 4 || n == 6 || n == 8) {
            throw new RuntimeException("Incorrect input for sum_to_n");
        } else {
            for (int i = 0; i <= n; i++) {
                sum = sum + i;
            }
        }
        return sum;
    }
}
