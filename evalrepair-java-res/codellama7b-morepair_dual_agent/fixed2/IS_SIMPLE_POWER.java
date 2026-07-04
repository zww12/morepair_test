package humaneval.buggy;

public class IS_SIMPLE_POWER {
    
    public static boolean is_simple_power(int x, int n) {
        int result = 1;
     
        for (int i = 1; i <= x; i++){
            result = result * n;
            if (result == x) {
                return true;
            }
        }
        
        return false;
    }
}
