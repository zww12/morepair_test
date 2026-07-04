package humaneval.buggy;

import java.util.ArrayList;
import java.util.List;

public class ALL_PREFIXES {
    public static List<String> all_prefixes(String word){
        List<String> prefixes = new ArrayList<String>();
        for (int i = 1; i <= word.length(); i++){
            prefixes.add(word.substring(0, i));
        }

        return prefixes;
    }
}
