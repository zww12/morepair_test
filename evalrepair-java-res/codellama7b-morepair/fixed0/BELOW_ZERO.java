package humaneval.buggy;

import java.util.Arrays;
import java.util.List;

public class BELOW_ZERO {
    public static boolean below_zero(List<Integer> operations) {
        int balance = 0;
        boolean flag = true;
        for (Integer op : operations){
            balance += op;
            if (balance <= 0){
                flag = false;
                break;
            } 
        } 
        return flag;
    }
}
