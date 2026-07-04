package humaneval.buggy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class PARSE_MUSIC {
    public static List<Integer> parse_music(String music_string) {
        HashMap<String, Integer> note_map = new HashMap<String, Integer>();
        note_map.put("o", 4);
        note_map.put("oo", 8);
        note_map.put("ooo", 12);
        note_map.put("o|", 2);
        note_map.put("..|", 1);
        note_map.put("...|", 3);

        List<Integer> result = new ArrayList<Integer>();

        for (String note : music_string.split(" ")){
            String temp = note;
            if (note_map.containsKey(note)){
                result.add(note_map.get(note));
            }else if (note_map.containsKey(temp + "|")){
                result.add(note_map.get(temp + "|"));
            }else if (note_map.containsKey(temp + note_map)){
                result.add(note_map.get(temp + "|"));
            }else{
                result.add(note_map.get("o"));
            }
        }
        return result;
    }
}
