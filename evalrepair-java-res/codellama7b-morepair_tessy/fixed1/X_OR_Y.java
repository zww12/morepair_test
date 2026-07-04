package humaneval.buggy;

public class X_OR_Y {
    public static int x_or_y(int n, int x, int y) {
        if (n == 1) return y;
        if (n % 2 == 0 && n!= 2) return x;
        for (int i = 3; i < n ; i += 1) {
            if (n % i == 0) return x;
        }
        return y;
    }
}
