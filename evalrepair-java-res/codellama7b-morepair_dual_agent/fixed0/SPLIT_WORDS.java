package humaneval.buggy;

/*
 * Given a string of words, return a list of words split on whitespace, if no whitespaces exists in the text you
    should split on commas ',' if no commas exists you should return the number of lower-case letters with odd order in the
    alphabet, ord('a') = 0, ord('b') = 1,... ord('z') = 25
    Examples
    split_words("Hello world!") ➞ ["Hello", "world!"]
    split_words("Hello,world!") ➞ ["Hello", "world!"]
    split_words("abcdef") == 3 
 */

public class SPLIT_WORDS {
    public static String[] split_words(String txt) {
        String[] result = {};
        if(txt.contains(" ")) {
            result = txt.split(" ");
        } else if(txt.contains(",")) {
            result = txt.split(",");
            if(result.length == 1 && result[0].contains(",") && result[0].length() > 1) {
                result = result[0].split(",");
            }
        } else {
            StringBuffer sb = new StringBuffer();
            int count = 0;
            for(int i = 0; i < txt.length(); i++) {
                char curr = txt.charAt(i);
                if(Character.isUpperCase(curr)) count++;
                else if(Character.isLowerCase(curr) && ((curr - 'a') % 2) == 0) count++;
            }
            if(count == 0) {
                result = new String[] {"" + txt.length()};
            }
        }
        return result;
    }
}
