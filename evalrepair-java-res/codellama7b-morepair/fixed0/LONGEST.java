package humaneval.buggy;

import java.util.List;

public class LONGEST {
    public static String longest(List<String> strings) {
        String longest = "";
        int maxlength = 0;
        for (String string : strings) {
            if (string.length() > maxlength) {
                longest = string;
                maxlength = string.length();
            }
        }
        return longest;
    }
}
