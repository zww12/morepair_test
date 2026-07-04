package humaneval.fixed;



public class MULTIPLY {
    public static int multiply(int a, int b) {
        int c = 0;
        while (b > 0) {
            if (b % 2 == 0) {
                b /= 2;
            } else {
                c += a % 10;
                b--;
            }
            a /= 10;
        }
        return c;
    }
}
