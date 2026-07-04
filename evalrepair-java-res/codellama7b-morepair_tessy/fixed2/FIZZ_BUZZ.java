package humaneval.buggy;

public class FIZZ_BUZZ {
    public static int fizz_buzz(int n) {
        int result = 0;

        for (int i = 1; i <= n; i++){
            if (i % 11 == 0 || i % 13 == 0) {
                String num = "" + i;
                for (int j = 0; j < num.length(); j++){
                    if (num.charAt(j) == '7')
                        result++;
                    }
                }
            }
        return result;
    }
}
