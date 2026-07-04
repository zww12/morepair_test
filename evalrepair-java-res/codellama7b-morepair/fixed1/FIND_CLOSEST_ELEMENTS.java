package humaneval.buggy;

public class FIND_CLOSEST_ELEMENTS {
    public static double[] find_closest_elements(double[] numbers) {
        double[] result = new double[2];

        double distance = Double.MAX_VALUE;
        for (int i = 0; i < numbers.length; i += 1){
            double numberInI = numbers[i];
            result[0] = numberInI;
            for (int j = 0; j < numbers.length; j += 1){
                double numberInJ = numbers[j];
                double new_distance = Math.abs(numberInI - numberInJ);
                if (new_distance < distance){
                    distance = new_distance;
                    if (numberInI < numberInJ){
                        result[0] = numberInI;
                        result[1] = numberInJ;
                    } else{
                        result[0] = numberInJ;
                        result[1] = numberInI;
                    }
                }
            }
        }
        return result;
    }
}
