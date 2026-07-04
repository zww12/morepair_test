package huameneval.fix;

import java.util.ArrayList;
import java.util.List;

public class RollingMax {
    public static List<Integer> getRollingMax(List<Integer> numbers) {
        List<Integer> result = new ArrayList<>();
        int size = numbers.size();
        if (size == 0) {
            return result;
        }
        Integer max = numbers.get(0);
        result.add(max);
        for (int i = 1; i < size; i++) {
            int n = numbers.get(i);
            if (n > max) {
                max = n;
            }
            result.add(max);
        }
        return result;
    }

}
