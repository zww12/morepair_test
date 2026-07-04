package humaneval.buggy;

import java.util.ArrayList;
import java.util.List;

public class DERIVATIVE {
    public static List<Integer> derivative(List<Integer> xs) {
        int sum = 0;
        List<Integer> result = new ArrayList<Integer>();
        for (int i = 0; i < xs.size(); i++) {
            sum = 1;
            for (int j = xs.size() - 1; j > i; j--) {
                sum *= j - i;
            }
            result.add(sum * xs.get(i));
        }
        return result;
    }
}
