package humaneval.buggy;

import java.util.List;

public class HAS_CLOSE_ELEMENTS {
    public static boolean has_close_elements(List<Double> numbers, double threshold){
        for (int i = 0; i < numbers.size(); i += 1){
            double first = numbers.get(i);
            for (int j = i + 1; j < numbers.size(); j += 1){
                double second = numbers.get(j);
                double distance = Math.abs(first - second);
                if (distance < threshold)
                    return true;
            }
        }
        return false;
    }
}
