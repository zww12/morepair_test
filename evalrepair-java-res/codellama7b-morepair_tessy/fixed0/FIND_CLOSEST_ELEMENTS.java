public class FindClosestElements {
    public static double[] findClosestElements(double[] numbers) {
        double[] result = new double[2];
        if (numbers.length == 1) {
            result[0] = numbers[0];
            result[1] = numbers[0];
            return result;
        }
        double min = Double.MAX_VALUE;
        for (int i = 0; i < numbers.length; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                double distance = Math.abs(numbers[i] - numbers[j]);
                min = Math.min(distance, min);
                result[0] = numbers[i];
                result[1] = numbers[j];
            }
        }
        return result;
    }
}
