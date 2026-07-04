package humaneval.buggy;

import java.util.ArrayList;

public class WORDS_STRINGS {
    public static ArrayList<String> words_strings(String si) {
        String s = si.replaceAll("[\\r\\t\\n]", " ").trim();
        ArrayList<String> r = new ArrayList<String>();
        int n = 0;
        for(char c : s.toCharArray()) {
            if (c!='') {
                s.replaceAll(" ", "");
                r.add(s);
            } else {
                r.add(s);
            }
        }
        return r;
    }
}
