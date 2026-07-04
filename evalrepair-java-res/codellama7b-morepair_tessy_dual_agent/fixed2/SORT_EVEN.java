package humaneval.buggy;

import java.util.Arrays;

public class SORT_EVEN {
    public static int[] sort_even(int[] l) {
        int[] result = new int[l.length];

        int cnt = 0;
        int[] evens = new int[1 + (int) (l.length / 2.)];
        for (int i = 0; i < l.length; i += 1) {
            if (i % 2 == 0){
                evens[cnt] = l[i];
                cnt++;
            }
        }
        
        Arrays.sort(evens);
        cnt = 0;
        for (int i = 0; i < l.length; i += 1){
            result[i] = evens[cnt];
            cnt++;
        }
        return result;
    }
}
