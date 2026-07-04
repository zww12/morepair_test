package humaneval.buggy;

import java.util.List;

public class SUM_PRODUCT {
    public static Integer[] sum_product(List<Integer> numbers) {
        int sum = 0;
        int prod = 1;
        for (Integer i : numbers) {
            sum += i;
            prod *= i;
        }
        return new Integer[]{sum, prod};
    }
}
