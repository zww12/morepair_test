package humaneval.corrected;

import java.util.List;

public class MAX_ELEMENT {
    public static int max_element(List<Integer> l) {
        int m = Integer.MIN_VALUE;
        for (Integer e : l) {
            if (e > m){
                m = e;
            }
        }
        return m;
    }
}
