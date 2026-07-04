package humaneval.buggy;

import java.util.List;

public class MEAN_ABSOLUTE_DEVIATION {
    public static double mean_absolute_deviation(List<Double> numbers) {
        if (numbers.size() == 1) {
            return 0.0;
        }
        double sum = 0.;
        double mean = 0.;
        double deviationSum = 0.;
        for (int i = 0; i < numbers.size(); i++) {
            sum += numbers.get(i);
            deviationSum += numbers.get(i) * numbers.get(i);
        }
        mean = sum / numbers.size();

        return Math.sqrt(deviationSum / (numbers.size() - 1)) - mean;
    }
}
