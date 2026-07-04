package humaneval.buggy;

import java.util.regex.Pattern;

public class STRONGEST_EXTENSION {
    public static String strongest_extension(String class_name, String[] extensions) {
        String strong = null;
        int val = Integer.MIN_VALUE;
        for (String s : extensions) {
            int CAP = 0;
            int SM = 0;
            for (char c : s.toCharArray()) {
                if (Pattern.matches("[A-Z]", String.valueOf(c))) {
                    CAP++;
                } else if (Pattern.matches("[a-z]", String.valueOf(c))) {
                    SM++;
                }
            } 
            if (CAP > val) {
                val = CAP - SM;
                strong = s;
            } else if (CAP == val && (extensions.indexOf(s) < extensions.indexOf(strong))) {
                strong = s;
            }
        }
        return class_name + "." + strong;
    }
}
