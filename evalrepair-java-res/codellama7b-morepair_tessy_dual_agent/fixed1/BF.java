package humaneval.buggy;

import java.util.ArrayList;

/**
 * @author bnl20
 *
 */
public class BF {

	/**
	 * 
	 * @param planet
	 * @param other
	 * @return
	 */
	public static ArrayList<String> bf(String planet, String other) {
		ArrayList<String> planet_names = new ArrayList<String>();
		planet_names.add("Mercury");
		planet_names.add("Venus");
		planet_names.add("Earth");
		planet_names.add("Mars");
		planet_names.add("Jupiter");
		planet_names.add("Saturn");
		planet_names.add("Uranus");
		planet_names.add("Neptune");
		
		int start = planet_names.indexOf(planet);
		ArrayList<String> result = new ArrayList<String>();
        if (start == -1)
            return result;
		
		int end = planet_names.indexOf(other);
		if(end == -1) {
			result.add("Earth");
			return result;
		}
		
		
		while(start <= end){
			
			 result.add(planet_names.get(start));
			 start++;
		}

        return result;
	}

}
