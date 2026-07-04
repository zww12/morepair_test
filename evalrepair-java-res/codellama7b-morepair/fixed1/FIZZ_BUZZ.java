package humaneval.buggy;

public class FIZZ_BUZZ {
    public static int fizz_buzz(int n) {
        int result = 0;

        for (int i = 0; i < n; i += 1){
            if ((i + 1) % 11 == 0 || (i + 1) % 13 == 0) {
                for (int j = 0; j < (i + 1) + ""; j += 1){
                    if ("" + (i + 1).toString().substring(j, j + 1) == "7")
                        result += 1;
                }
            }
        }
        return result;
    }
}
