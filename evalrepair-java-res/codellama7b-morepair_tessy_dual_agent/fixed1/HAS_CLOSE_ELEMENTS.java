package humaneval.buggy;

import java.util.List;

public class HAS_CLOSE_ELEMENTS {
    public static boolean has_close_elements(List<Double> numbers, double threshold){
        for (int i = 0; i < numbers.size(); i += 1){
            double n1 = numbers.get(i);
            for (int j = i + 1; j < numbers.size(); j += 1){
                double n2 = numbers.get(j);
                double dis = n1 - n2;
                if (dis > 0 && dis <= threshold)
                    return true;
            }
        }
        return false;
    }
}
