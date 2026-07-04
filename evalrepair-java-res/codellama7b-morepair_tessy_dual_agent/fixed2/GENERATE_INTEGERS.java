package humaneval.buggy;

import java.util.ArrayList;

public class GENERATE_INTEGERS {
    public static ArrayList<Integer> generate_integers(int a, int b) {
        // Sorts the range from a to b, then keeps only the even numbers.

        ArrayList<Integer> numbers = new ArrayList<>();

        for (int i = Math.min(a, b); i <= Math.max(a, b); i++) {
            numbers.add(i);
        }

        numbers.sort(Integer::compare);

        for (int i = 0; i < numbers.size(); i++) {
            if (numbers.get(i) % 2!= 0) {
                numbers.remove((int) i);
            }
        }

        return numbers;
    }
}
