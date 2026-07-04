package humaneval.buggy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class PARSE_MUSIC {
    public static List<Integer> parse_music(String music_string) {
        HashMap<String, Integer> note_map = new HashMap<String, Integer>();
        note_map.put("o", 4);
        note_map.put("oo", 4);
        note_map.put("o|", 2);
        note_map.put("oo|", 2);
        note_map.put(".|", 1);

        List<Integer> result = new ArrayList<Integer>();
        StringBuffer str = new StringBuffer(); 
        int n = 0;
        for (int i = 0; i < music_string.length(); ++i) {
            if (music_string.charAt(i) == 'o' || music_string.charAt(i) == '.') {
                str.append(music_string.charAt(i));
                ++n;
            } else if (n > 0) {
                result.add(note_map.get(str.toString()));
                n = 0;
                str.setLength(0);
            } else {
                result.add(note_map.get(music_string.charAt(i) + "|"));
            }
        }

        if (n > 0) {
            result.add(note_map.get(str.toString()));
        }
        return result;
    }
}
