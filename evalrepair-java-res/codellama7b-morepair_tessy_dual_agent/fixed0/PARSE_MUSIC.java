package humaneval.buggy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class PARSE_MUSIC {
    public static List<Integer> parse_music(String music_string) {
        HashMap<String, Integer> note_map = new HashMap<String, Integer>();
        note_map.put("o", 4);
        note_map.put("o|", 2);
        note_map.put(".|", 1);

        List<Integer> result = new ArrayList<Integer>();

        for (String note : music_string.split(" ")){
            if(note.equals("o|")){
                result.add(2);
            } else if (note.equals(".|")){
                result.add(1);
            } else {
                result.add(4);
            } 
        }
        return result;
    }
}
