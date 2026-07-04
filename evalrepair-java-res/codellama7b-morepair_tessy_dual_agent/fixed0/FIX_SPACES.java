package humaneval.fix;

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
        int first = 0;
        int second = 0;
        int cnt = 0;
        while (i < text.length()) {
            if (text.charAt(i)!='') {
                new_text += text.charAt(i);
                cnt = 0;
            } else if (text.charAt(i) =='') {
                if (cnt > 1) {
                    new_text += "-";
                    for (int k = first; k < i - 2; k += 1) {
                        new_text += " ";
                    }
                    new_text += text.charAt(i);
                    first = i - 1;
                    second = i;
                    cnt = 1;
                } else {
                    cnt += 1;
                    second = i;
                }
            }
            i += 1;
        }

        return new_text;
    }
}
