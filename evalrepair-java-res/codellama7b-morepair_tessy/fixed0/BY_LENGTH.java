package humaneval.buggy;

import java.util.ArrayList;
import java.util.Collections;

public class BY_LENGTH {
    public static String[] by_length(ArrayList<Integer> a) {
        int[] b = new int[a.size()];
        for (int i = 0; i < a.size(); i++) {
            b[i] = a.get(i);
        }
        Arrays.sort(b, Collections.reverseOrder());
        ArrayList<String> result = new ArrayList<>();
        for (int num : b) {
            if (num >= 1 && num <= 9) {
                result.add(String.valueOf(num));
            }
        }
        return result.toArray(new String[result.size()]);
    }
}
