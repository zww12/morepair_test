package humaneval.buggy;

import java.util.ArrayList;

import java.util.HashMap;

public class IS_SORTED {
    public static boolean is_sorted_2(int[] lst) {
        for (int i = 1; i < lst.length; i++) {
            if (lst[i] < lst[i - 1]) { return false; }
        }
        return true;
    }
    
    public static boolean is_sorted(int[] lst) {
        return is_sorted_2(lst);
    }
}
