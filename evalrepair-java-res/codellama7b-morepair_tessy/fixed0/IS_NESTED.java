package humaneval.correct;

import java.util.ArrayList;

public class IS_NESTED {
    public static boolean is_nested(String brackets) {
        if (brackets.length() % 2!= 0) {
            return false;
        }
        ArrayList<Integer> opening_brackets = new ArrayList<>();
        ArrayList<Integer> closing_brackets = new ArrayList<>();
        for(int i = 0; i < brackets.length(); i++) {
            if(brackets.charAt(i) == '[') opening_brackets.add(i);
            else closing_brackets.add(i);
        }
        if (opening_brackets.size()!= closing_brackets.size()) {
            return false;
        }
        Collections.sort(closing_brackets);
        int cnt = 0, last_open = opening_brackets.size() - 1;
        for(int idx : closing_brackets) {
            if (idx < opening_brackets.get(last_open)) {
                cnt++;
            }
            last_open--;
        }
        return cnt > 0;
    }
}
