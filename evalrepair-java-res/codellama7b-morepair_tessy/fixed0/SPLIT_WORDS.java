package humaneval.buggy;

/*
 * Given a string of words, return a list of words split on whitespace, if no whitespaces exists in the text you
    should split on commas ',' if no commas exists you should return the number of lower-case letters with odd order in the
    alphabet, ord('a') = 0, ord('b') = 1,... ord('z') = 25, and finally if none of these conditions met, return the length of the string
    Examples
    split_words("Hello world!") ➞ ["Hello", "world!"]
    split_words("Hello,world!") ➞ ["Hello", "world!"]
    split_words("abcdef") == 3 
 */

public class SPLIT_WORDS {
    public static String[] split_words(String s){
        if (s.contains(" ")) {
            return s.split(" ");
        } else if (s.contains(",")) {
            return s.split(",");
        } else {
            int count = 0;
            for (int i = 0; i < s.length(); i++) {
                char c = s.charAt(i);
                if (Character.isLowerCase(c) && ((c - 'a') % 2)!= 0) count++;
            }
            return new String[] {Integer.toString(count)};
        }
    }
}
