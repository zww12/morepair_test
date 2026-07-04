package humaneval.buggy;

import java.util.List;

public class LONGEST {
    public static String longest(List<String> strings) {
        int maxlen = 0;
        String result = null;
        for (String string : strings) {
            if (string.length() > maxlen) {
                maxlen = string.length();
                result = string;
            }
        }
        return result;
    }
}
