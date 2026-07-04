package humaneval.fix;

public class Fix_SUM_TO_N {
    
    public static int compute(int n) {
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;
        }
        return sum;
    }
}
