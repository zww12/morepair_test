package humaneval.buggy;

import java.util.ArrayList;
import java.util.List;

public class PARSE_NESTED_PARENS {
    public static List<Integer> parse_nested_parens(String paren_string) {
        String[] paren_groups = paren_string.split(" ");
        List<Integer> result = new ArrayList<Integer>();

        for (String paren_group : paren_groups) {
            int sum = 0;
            int max = 0;
            for (char c : paren_group.toCharArray()) {
                if (c == '(') {
                    sum += 1;
                } else if (c == ')') {
                    sum -= 1;
                }
                max = Math.max(sum, max);
            }
            result.add(max);
        }
        return result;
    }
}
