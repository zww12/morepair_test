package humaneval.buggy;

import java.util.List;

public class HAS_CLOSE_ELEMENTS {
    public static boolean has_close_pairs(List<Double> numbers, double threshold){
        for(int i = 0; i < numbers.size(); i++){
            double current = numbers.get(i);
            for(int j = i + 1; j < numbers.size(); j++){
                double next = numbers.get(j);
                if(Math.abs(current - next) < threshold)
                    return true;
            }
        }
        return false;
    }
}
