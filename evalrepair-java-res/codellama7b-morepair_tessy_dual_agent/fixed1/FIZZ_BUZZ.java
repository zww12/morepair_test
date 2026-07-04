package humaneval.buggy;

public class FIZZ_BUZZ {
    public static int fizz_buzz (int n) {
        int result = 0;

        if (n == 0) {
            return 0;
        }

        for (int i = 1; i < n; i += 1) {
            int j = i;
           
            if ((j % 3 == 0) && (j % 5 == 0)) {
                result += 1;
            } else if (j % 7 == 0){
                result +=1;
            }
        }
        return result;
    }
}
