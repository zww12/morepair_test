package humaneval.buggy;

import java.util.ArrayList;
import java.util.List;

public class FACTORIZE {
    public static List<Integer> factorize(int n){
        List<Integer> result = new ArrayList<Integer>();

        int k = 0;
        int i = 2;
        while (n > 1){
            if (n % i == 0){
                result.add(i);
                n = n / i;
            } else{
                i += 1;
            }
        }

        return result;
    }
}
