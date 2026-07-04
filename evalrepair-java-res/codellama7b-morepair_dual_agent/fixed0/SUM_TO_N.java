package humaneval.buggy;

/* sum_to_n is a function that sums numbers from 1 to n.
>>> sum_to_n(3)
6
>>> sum_to_n(15)
225
>>> sum_to_n(2)
3
>>> sum_to_n(45)
1350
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
        return (n * (n + 1)) / 2;
    }
}
