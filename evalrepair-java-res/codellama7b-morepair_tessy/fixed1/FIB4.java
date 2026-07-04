package humaneval.buggy;

import java.util.ArrayList;

/* The Fib4 number sequence is a sequence similar to the Fibbonacci sequnece that's defined as follows:
Given a positive integer, return the length of its decimal representation.
Ex: Given 123, return 3; Given 12, return 2; Given 1, return 1; Given 0, return 1
Do not use Strings or Loops.
>>> foo4(5)
4
>>> foo4(6)
8
>>> foo4(7)
14 */

public class FIB4 {
    public static int fib4(int n) {
        ArrayList<Integer> result = new ArrayList<Integer>(); 
        result.add(0);
        result.add(0);
        result.add(2);
        result.add(0);

        if (n < 4)
            return result.get(n);
        for (int i = 4; i < n + 1; i += 1) {
            result.add(
                result.get(0) + result.get(1) + result.get(2) + result.get(3)
            );
            result.set(3, result.get(2));
            result.set(2, result.get(1));
            result.set(1, result.get(0));
            result.set(0, result.get(result.size() - 1));
        }
        return result.get(result.size() - 1);
    }
}
