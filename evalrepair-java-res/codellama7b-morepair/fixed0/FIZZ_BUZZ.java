package humaneval.buggy;

public class FIZZ_BUZZ {
    public static int fizz_buzz(int n){
        int fizz = 0;
        int buzz = 0;
        
        for (int i = 1; i <= n; i++){
            if (i % 3 == 0 && i % 5!= 0){
                fizz += 1;
            } else if (i % 3!= 0 && i % 5 == 0){
                buzz += 1;
            } else if (i % 3 == 0 && i % 5 == 0){
                fizz += 1;
                buzz += 1;
            }
        }
        return fizz * 7 + buzz * 17;
    }
}
