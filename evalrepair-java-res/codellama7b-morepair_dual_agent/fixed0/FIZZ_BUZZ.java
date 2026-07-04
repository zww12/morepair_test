package humaneval.buggy;

public class FIZZ_BUZZ {
    public static int fizz_buzz(int n) {
        int result = 0;

        for (int i = 1; i < n; i += 1){
            if (i % 11 == 0 || i % 13 == 0) {
                String i_str = "" + i;
                for (int j = 0; j < i_str.length(); j += 1){
                    if (i_str.charAt(j) == '7')
                        result += 1;
                }
            }
        }
        return result;
    }
}
