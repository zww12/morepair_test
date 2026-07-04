package humaneval.fixed;

import java.util.ArrayList;

// Given two positive integers a and b, return the even digits between a
// and b, in ascending order.

// For example:
// generate_integers(2, 8) => [2, 4, 6, 8]
// generate_integers(8, 2) => [2, 4, 6, 8]
// generate_integers(10, 14) => []

public class GENERATE_INTEGERS {
    public static ArrayList<Integer> generate_integers(int a, int b) {
        int l1 = a * 3 - 1;
        int l2 = b * 3 - 1;
        boolean flag = true;
        ArrayList<Integer> result = new ArrayList<Integer>();
        for (int i = 0; i < 10; i++) {
            if (l1 == l2 && flag) {
                result.add(l1 / 3);
                flag = false;
            } else if (l1 > l2) break;
            l1 += 3;
        }
        return result;
    }
}
