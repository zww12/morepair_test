package humaneval.buggy;

import java.util.ArrayList;

public class MOVE_ONE_BALL {
    public static boolean move_one_ball(ArrayList<Integer> arr) {
        for(int i = 0; i < arr.size(); i++) {
            boolean flag = false;
            if(arr.get(i) > 1) {
                for(int j = 0; j < i; j++) {
                    if(arr.get(j) == arr.get(i) - 1) {
                        flag = true;
                        break;
                    }
                }
                if(!flag) {
                    return false;
                }
                arr.remove(i);
                arr.add(i, arr.get(i) - 1);
            }
        }
        return true;
    }
}
