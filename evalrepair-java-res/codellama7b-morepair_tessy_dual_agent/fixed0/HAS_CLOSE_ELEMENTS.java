package humaneval.buggy;

import java.util.List;

public class HAS_CLOSE_ELEMENTS {
    public static boolean hasCloseElements(List<Double> numbers, double threshold) {
        for (int i = 0; i < numbers.size(); i++) {
            for (int j = i + 1; j < numbers.size(); j++) {
                double distance = numbers.get(i) - numbers.get(j);
                if (distance < threshold)
                    return true;
            }
        }
        return false;
    }
}
