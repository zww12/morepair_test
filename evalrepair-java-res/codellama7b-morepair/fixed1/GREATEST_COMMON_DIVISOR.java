package humaneval.repair;

public class GREATEST_COMMON_DIVISOR {
    public static int greatest_common_divisor(int a, int b) {
        while (b > 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}
