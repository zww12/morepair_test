package humaneval.buggy;

/* Given a string text, replace all spaces in it with underscores, 
and if a string has more than 2 consecutive spaces, 
then replace all consecutive spaces with - 

fix_spaces("Example") == "Example"
fix_spaces("Example 1") == "Example_1"
fix_spaces(" Example 2") == "_Example_2"
fix_spaces(" Example   3") == "_Example-3" */

public class FIX_SPACES {
    public static String fix_spaces(String text) {
        String new_text = "";
        int i = 0;
        int start = 0;
        int end = 0;
        while (i < text.length()) {
            if (text.charAt(i) =='') {
                if ((i > 0 && text.charAt(i - 1) =='')
                        || (i < text.length() - 1
                        && text.charAt(i + 1) =='')) {
                    new_text += "-";
                    i += 2;
                    start = i;
                } else {
                    new_text += "_";
                    end += 1;
                }
            } else {
                end += 1;
            }
            i += 1;
        }
        if (end - start > 2) return new_text + "-";
        else if (end - start > 0) return new_text.substring(start);
        return text;
    }
}
