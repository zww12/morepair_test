package humaneval.optimized;

import java.util.ArrayList;
import java.util.List;

public class FACTORIZE {
    public static List<Integer> factorize(int n){
        List<Integer> result = new ArrayList<Integer>();

        int sqrtN = (int)Math.sqrt(n);
        for(int i = 2; i <= sqrtN; i++){
            if (n % i == 0){
                result.add(i);
                n = n / i;
            }
        }
        if(n > 1){
            result.add(n);
        }
        return result;
    }
}
