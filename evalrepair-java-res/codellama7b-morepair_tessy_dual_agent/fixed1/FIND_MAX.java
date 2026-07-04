package humaneval.buggy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;

// Write a function that accepts a list of strings.
// The list contains different words. Return the word with maximum number
// of unique characters. If multiple strings have maximum number of unique
// characters, return the one which comes first in lexicographical order.

// find_max(["name", "of", "string"]) == "string"
// find_max(["name", "enam", "game"]) == "enam"
// find_max(["aaaaaaa", "bb","cc"]) == "aaaaaaa"

public class FIND_MAX {
    public static String find_max(String[] words) {
        ArrayList<String> words_list = new ArrayList<String>(Arrays.asList(words));
        Comparator <String > cmp = new Comparator<String>() {
                   @Override
    	public int compare(String  w1, String  w2) {
        		if (w1.length()!= w2.length()) 
            		return w1.length() - w2.length(); 
        		return w1.compareTo(w2);
    	}
       };
       
       
       Collections.sort(words_list, cmp);

        return words_list.get(0); 
        
    }
}
