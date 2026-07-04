package humaneval.buggy;

import java.util.*;

public class COMMON {
    public static int[] common(int[] l1, int[] l2) {
        LinkedHashSet<Integer> set = new LinkedHashSet<>();
        for (int i : l1) {
            set.add(i);
        }
        for (int i : l2) {
            if (set.contains(i)) {
                set.remove(i);
            }
        }
        return set.stream().mapToInt(Integer::intValue).toArray();
    }
}
