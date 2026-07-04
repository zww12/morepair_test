package humaneval.buggy;

import java.util.List;

public class LONGEST {
    public static String longest(List<String> strings){
        int maxlen = 0;
        String res = "";
        for (String string : strings){
            if (string.length() > maxlen){
                maxlen = string.length();
                res = string;
            }
        }
        return res;
    }
}
