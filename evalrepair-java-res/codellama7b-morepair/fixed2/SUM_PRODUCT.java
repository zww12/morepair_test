package humaneval.buggy;

import java.util.List;

public class SUM_PRODUCT {
    public static Integer[] sum_product(List<Integer> numbers) {
        int sum = 0;
        int product = 1;
        for (Integer n: numbers) {
            sum += n;
            product *= n;
        }
        Integer[] result = new Integer[2];
        result[0] = sum;
        result[1] = product;
        return result;
    }
}
