package humaneval.correct;

import java.util.List;

public class PAIRS_SUM_TO_ZERO {
    public static boolean pairs_sum_to_zero(List<Integer> list) {
        for (int i = 0; i < list.size(); i++) {
            for (int j = i + 1; j < list.size(); j++) {
                if (list.get(i) + list.get(j) == 0) {
                    return true;
                }
            }
        }
        return false;
    }
}
