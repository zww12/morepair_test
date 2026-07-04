package humaneval.buggy;

/* sum_to_n is a function that sums numbers from 1 to n.
>>> sum_to_n(30)
461
>>> sum_to_n(100)
5005
>>> sum_to_n(5)
15
>>> sum_to_n(10)
55
>>> sum_to_n(1)
1 */

public class SUM_TO_N {
    public static int sum_to_n(int n) {
      int count = 0;
      for (int i = 1; i <= n; i++) 
         count += i;
      return count;
    }
    }
