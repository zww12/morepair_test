package humaneval.buggy;

import java.util.ArrayList;
import java.util.Arrays;

/* There are eight planets in our solar system: the closest to the Sun 
is Mercury, the next one is Venus, then Earth, Mars, Jupiter, Saturn, 
Uranus, Neptune.
Write a function that takes two planet names as strings planet1 and planet2. 
The function should return a tuple containing all planets whose orbits are 
located between the orbit of planet1 and the orbit of planet2, sorted by 
the proximity to the sun. 
The function should return an empty tuple if planet1 or planet2
are not correct planet names. 
Examples
bf("Jupiter", "Neptune") ==> ("Saturn", "Uranus")
bf("Earth", "Mercury") ==> ("Venus")
bf("Mercury", "Uranus") ==> ("Venus", "Earth", "Mars", "Jupiter", "Saturn") */

public class BF {
    public static ArrayList<String> bf(String planet1, String planet2) {
        String[] planet_names = {
            "Mercury", "Venus", "Earth", "Mars", "Jupiter", "Saturn", "Uranus", "Neptune"
        };

        ArrayList<String> result = new ArrayList<String>();
        boolean isFound1 = false;
        boolean isFound2 = false;
        for (int i = 0; i < planet_names.length; i += 1) {
            if (planet1.equals(planet_names[i])) {
                isFound1 = true;
                int j = i + 1;
                while (!isFound2) {
                    if (planet2.equals(planet_names[j])) {
                        isFound2 = true;
                    } else {
                        result.add(planet_names[j]);
                    }
                    j += 1;
                }
                break;
            }
        }
        return result;
    }
}
