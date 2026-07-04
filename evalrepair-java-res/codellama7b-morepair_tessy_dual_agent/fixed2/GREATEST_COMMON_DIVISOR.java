package humaneval.buggy;

public class GREATEST_COMMON_DIVISOR {
    public static int greatest_common_divisor(int a, int b){
        while (b > 0) {
            int temp = a;
            a = b;
            b = b % a;
        }
        return a;
    }
}
