package humaneval.buggy;

public class LARGEST_DIVISOR {
    public static int largest_divisor(int n) {
        int result = 0;
        for (int i = n / 2; i >= 1 ; i--){
            if (n % i == 0){
                return i;
            }
        }
        return result;
    }
}
