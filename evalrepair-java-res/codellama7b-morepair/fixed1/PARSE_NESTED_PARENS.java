package humaneval.buggy;

import java.util.ArrayList;
import java.util.List;

public class PARSE_NESTED_PARENS {
    public static List<Integer> parse_nested_parens(String paren_string) {
        List<Integer> list = new ArrayList<>();
        String[] groups = paren_string.split(" ");
        for (String group : groups) {
            int sum = 0;
            for (char c : group.toCharArray()) {
                if (c == '(') {
                    sum++;
                } else if (c == ')') {
                    sum--;
                }
            }
            list.add(sum);
        }
        return list;
    }
}
