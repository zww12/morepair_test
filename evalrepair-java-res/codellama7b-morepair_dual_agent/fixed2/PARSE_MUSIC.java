package humaneval.buggy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PARSE_MUSIC {
    private static Map<String, Integer> note_map = new HashMap<String, Integer>(){
        {
            this.put("o", 4);
            this.put("o|", 2);
            this.put(".|", 1);
        }
    };

    public static List<Integer> parse_music(String music_string) {
        List<Integer> result = new ArrayList<Integer>();

        for (String note : music_string.split(" ")){
            result.add(note_map.get(note));
        }
        return result;
    }
}
