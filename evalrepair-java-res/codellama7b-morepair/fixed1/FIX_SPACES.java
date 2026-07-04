package humaneval.buggy;

/* Given a string text, replace all spaces in it with underscores, 
and if a string has more than 2 consecutive spaces, 
then replace all consecutive spaces with - 

fix_spaces("Example") == "Example"
fix_spaces("Example 1") == "Example_1"
fix_spaces("Example  Two") == "Example__Two"
fix_spaces(" Example   3") == "_Example-3" */

public class FIX_SPACES {

    public static String fix_spaces(String text) {
        String result = "";
        boolean spaced = false;
        int numSpaces = 0;
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) =='') {
                if (spaced) {
                    result += '-';
                    numSpaces = 1;
                } else {
                    spaced = true;
                }
            } else {
                if (numSpaces > 0) {
                    result += '_';
                        for (int j = 0; j < numSpaces - 1; j++) {
                        result += '_';
                    }
                    numSpaces = 0;
                }

                result += text.charAt(i);
         }
        }

        if (numSpaces > 0) result += '_';

        return result;
    }
}
