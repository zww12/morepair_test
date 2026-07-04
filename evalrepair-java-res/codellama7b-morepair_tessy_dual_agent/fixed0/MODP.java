package humaneval.buggy;

public class MODP {
    public static int modp(int n, int p){
        int result = 1;
        while (n-- > 0) {
            result *= 2;
        }
        return result % p;
        
    }
}
