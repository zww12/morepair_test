package humaneval.buggy;

public class LARGEST_DIVISOR {
    public static int largest_divisor(int n) {
        try {
            for (int i = n; i >= 1; i -= 1){
                if (n % i == 0)
                    return i;
            }
            throw new IllegalStateException("Failed to find divisor");
        }
        catch (IllegalStateException e) {
            return 1;
        }
    }
}
