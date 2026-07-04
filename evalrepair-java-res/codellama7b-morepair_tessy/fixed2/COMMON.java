package humaneval.buggy;

import java.util.*;

// Return sorted unique common elements for two lists.
// >>> common([1, 4, 3, 34, 653, 2, 5], [5, 7, 1, 5, 9, 653, 121])
// [1, 5, 653]
// >>> common([5, 3, 2, 8], [3, 2])
// [2, 3]

public class COMMON {
    
    public static int[] common(int[] l1, int[] l2) {
        HashSet<Integer> set = new HashSet<Integer>();
        
        for (int i = 0; i < l2.length; i += 1){
            set.add(l2[i]);
        }
        int[] result = new int[set.size()];
        int index = 0;
        for (Integer c : set) {
            result[index] = c;
            index += 1;
        }
        Arrays.sort(result);
        return result;
    }
}
