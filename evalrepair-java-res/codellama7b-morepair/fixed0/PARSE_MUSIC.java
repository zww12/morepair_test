package humaneval.buggy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class PARSE_MUSIC {
    public static List<Integer> parse_music(String music_string) {
        music_string = music_string.replace("|", "");
        music_string = music_string.replace("o|", " ");
        music_string = music_string.replace(".", "1");
        music_string = music_string.replace("d", "2");
        music_string = music_string.replace("c", "3");
        music_string = music_string.replace("b", "4");
        music_string = music_string.replace("a", "5");
        music_string = music_string.replace("g", "6");
        music_string = music_string.replace("f", "7");
        music_string = music_string.replace("e", "8");
        music_string = music_string.replace("d", "9");

        HashMap<String, Integer> note_map = new HashMap<String, Integer>();
        note_map.put(" ", 0);
        note_map.put("1", 1);
        note_map.put("2", 2);
        note_map.put("3", 3);
        note_map.put("4", 4);
        note_map.put("5", 5);
        note_map.put("6", 6);
        note_map.put("7", 7);
        note_map.put("8", 8);
        note_map.put("9", 9);
        
        List<Integer> result = new ArrayList<Integer>();

        for (String note : music_string.split("")){
            result.add(note_map.get(note));
        }
        return result;
    }
}
