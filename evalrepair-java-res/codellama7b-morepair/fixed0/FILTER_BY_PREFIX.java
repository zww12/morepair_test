package humaneval.buggy;

import java.util.*;

public class FILTER_BY_PREFIX {
	public static List<String> filter_by_prefix(List<String> strings, String prefix) {
		List<String> result = new ArrayList<String>();

		for (String string : strings){
			if (string.startsWith(prefix) || (prefix.length() == string.length() && string.startsWith(prefix))){
				result.add(string);
			}
		}
		return result;
	}
}
