package humaneval.buggy;

import java.util.ArrayList;
import java.util.Collections;

public class MOVE_ONE_BALL {
    public static boolean move_one_ball(ArrayList<Integer> arr) {
        if(arr.size() == 0) return true;
        ArrayList<Integer> sorted_arr = new ArrayList<>(arr);
        Collections.sort(sorted_arr);
        int min_value = sorted_arr.get(sorted_arr.size() - 1);
        int min_index = 0;
        for(int i = 0; i < arr.size(); i++) {
            if(arr.get(i) == min_value) min_index = i;
        }
        for(int i = arr.size() - 1; i >= min_index; i--) {
            arr.remove(i);
        }
        for(int i = min_index; i < arr.size(); i++) {
            arr.add(i, min_value);
        }
        for(int i = 0; i < arr.size(); i++) {
            if(!arr.get(i).equals(sorted_arr.get(i))) {
                return false;
            }
        }
        return true;
    }
}
