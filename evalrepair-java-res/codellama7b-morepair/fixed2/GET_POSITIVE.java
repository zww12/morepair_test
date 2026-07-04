package humaneval.fixed;

import java.util.ArrayList;
import java.util.List;

public class GET_POSITIVE {
    public static List<Integer> get_positive(List<Integer> numbers) {
        List<Integer> result = new ArrayList<Integer>();

        int flag;
        for (Integer number : numbers) {
            if (number >= 0) {
                result.add(number);
            } else {
                flag++;
            }
        }
        return result;
    }
}
