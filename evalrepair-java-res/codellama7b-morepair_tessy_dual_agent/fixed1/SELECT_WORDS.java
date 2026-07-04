package humaneval.buggy;

import java.util.ArrayList;

/*
 * Given a string s and a natural number n, you have been tasked to implement 
    a function that returns a list of all words from string s that contain exactly 
    n consonants, in order these words appear in the string s.
    If the string s is empty then the function should return an empty list.
    Note: you may assume the input string contains only letters and spaces.
    Examples:
    select_words("Mary had a little lamb", 4) ==> ["little"]
    select_words("Mary had a little lamb", 3) ==> ["Mary", "lamb"]
    select_words("simple white space", 2) ==> []
    select_words("Hello world", 4) ==> ["world"]
    select_words("Uncle sam", 3) ==> ["Uncle"]
 */

public class SELECT_WORDS {
    public static ArrayList<String> select_words(String s, int n) {
        ArrayList<String> result = new ArrayList<>();
        String t = "";
        String u = s.trim();
        int num = 0;
        for(int i = 0; i < u.length(); i++) {
            if(u.charAt(i)!='') {
                num++;
                t += u.charAt(i);
            }else {
                if(num == n) result.add(t);
                t = "";
                num = 0;
            }
        }
        if(num == n) result.add(t);
        return result;
    }
}
