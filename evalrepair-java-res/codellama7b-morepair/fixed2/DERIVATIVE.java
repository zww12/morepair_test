package humaneval.buggy;

import java.util.ArrayList;

public class DERIVATIVE {
    public static List<Integer> derivative(List<Integer> xs) {
        int cnt = 0;
        List<Integer> result = new ArrayList<>();
        if (xs.isEmpty()) {
            result.add(0);
            return result;
        }
        for (int i = 0; i < xs.size(); i++) {
            if (cnt == 0) {
                result.add(xs.get(i));
            } else if (cnt == i) {
                result.add(0);
            } else {
                result.set(cnt - 1, result.get(cnt - 1) + xs.get(i));
            }
            cnt++;
        }
        return result;
    }
}
