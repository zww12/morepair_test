package humaneval.buggy;

import java.util.ArrayList;
import java.util.List;

public class ALL_PREFIXES {
    public static List<String> all_prefixes(String string){
        List<String> result = new ArrayList<String>();
        result.add("");

        for (int i = 1; i <= string.length(); i++){
            result.add(string.substring(0, i));
        }

        return result;
    }
}
