package humaneval.buggy;

import java.util.ArrayList;
import java.util.Arrays;

public class BF {
    public static ArrayList<String> bf(String planet1, String planet2) {
        ArrayList<String> planet_names = new ArrayList<String>(Arrays.asList(
            "Mercury", "Venus", "Earth", "Mars", "Jupiter", "Saturn", "Uranus", "Neptune"
        ));

        ArrayList<String> result = new ArrayList<String>();
        if ((! planet_names.contains(planet1)) || (! planet_names.contains(planet2)))
            return result;
        int planet1_index = planet_names.indexOf(planet1);
        int planet2_index = planet_names.indexOf(planet2);
        for (int i = planet1_index; i < planet2_index; i += 1)
            result.add(planet_names.get(i));
        result.sort((o1, o2) -> {
            int o1_index = planet_names.indexOf(o1);
            int o2_index = planet_names.indexOf(o2);
            return o1_index - o2_index;
        });
        return result;
    }
}
