package humaneval.buggy;

import java.util.ArrayList;

public class WORDS_STRINGS {
	public static ArrayList<String> words_strings(String s) {
		ArrayList<String> result = new ArrayList<String>();
		String s_list[] = s.trim().split("\\s*,\\s*|\\s+");

		for(String r : s_list) {
			result.add(r);
		}
		return result;
	}
}
