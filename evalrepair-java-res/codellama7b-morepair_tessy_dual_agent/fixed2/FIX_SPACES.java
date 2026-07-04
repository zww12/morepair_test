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
                if (end - start > 2) {
                    while (start < end) {
                        new_text += "-";
                        start += 1;
                    }
                } else if (end - start > 0) {
                    while (start < end) {
                        new_text += "_";
                        start += 1;
                    }
                }
                end += 1;
            } else {
                new_text += text.charAt(i);
                start = i + 1;
                end = i + 1;
            }
            i += 1;
        }
        return new_text;
    }
}
