package humaneval.buggy;

import java.util.ArrayList;
import java.util.List;

public class FACTORIZE {
    public static List<Integer> factorize(int n){
        List<Integer> result = new ArrayList<Integer>();

        int i = 2;
        while (i <= (int)(Math.sqrt(n) + 1)){
            if (n % i == 0){
                result.add(i);
                n = n / i;
            } else{
                i += 1;
            }
            int s = n;
            int c = 0;
            while (n > 1){
                for (int j = 2; j * j <= n; j++){
                    if (n % j == 0){
                        s = n;
                        c++;
                        result.add(j);
                        n = n / j;
                        break;
                    }
                }if (c == 0){
                    return result;
                }
            }if (n == 1){
                result.add(s);
                return result;
            }
        }if (n == 1){
            return result;
        }
        return result;
    }
}
