package humaneval.buggy;

import java.util.List;

public class BELOW_ZERO {
    public static boolean below_zero(List<Integer> operations) {
        int balance = 0;
        for (Integer op : operations){
            if (op == 1){
                balance++;
            } else if (op == 2){
                balance--;
            } 
            if (balance < 0){
                return true;
            } 
        } 
        return balance <= 0;
    }
}
