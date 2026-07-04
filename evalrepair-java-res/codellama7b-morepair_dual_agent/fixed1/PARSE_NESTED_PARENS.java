package humaneval.buggy;

import java.util.ArrayList;
import java.util.List;

public class PARSE_NESTED_PARENS {
    public static List<Integer> parse_nested_parens(String paren_string) {
        List<Integer> result = new ArrayList<Integer>();
        
        for (int i = 0; i < paren_string.length(); ++i) {
            
            int current_depth = 0; // The current depth of nesting
            int max_depth = 0; // The maximum depth of nesting found so far
            int start = i; // The position of the start of the current group
            
            while (i < paren_string.length()) {
                
                if (paren_string.charAt(i) == '(') {
                    current_depth += 1;
                    max_depth = Math.max(current_depth, max_depth);
                } else if (paren_string.charAt(i) == ')') {
                    current_depth -= 1;
                }
                
                ++i;
                
                if (current_depth == 0) {
                    result.add(max_depth);
                    start = i;
                }
            }
        }
        
        return result;
    }
}
