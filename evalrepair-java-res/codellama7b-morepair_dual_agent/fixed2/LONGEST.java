package humaneval.buggy;

import java.util.List;

public class LONGEST {
    public static String longest(List<String> strings){
        int maxlen = 0;
        String longest = "";
        for (String str : strings)
        {
            if (str.length() > maxlen)
            {
                maxlen = str.length();
                longest = str;
            }
        }
        return longest;
    }
}
