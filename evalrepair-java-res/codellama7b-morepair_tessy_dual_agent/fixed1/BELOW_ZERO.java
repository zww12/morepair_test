package humaneval.buggy;

import java.util.List;

public class BELOW_ZERO {
    public static boolean below_zero(List<Integer> operations) {
        int balance = 0;
        for (Integer op : operations){
            if (op < 0){
                    return true;
            } 
            if (op == 0){
                return false;
            } 
         } 
        return balance > 0;
    }
}
