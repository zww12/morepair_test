package humaneval.buggy;

import java.util.ArrayList;
import java.util.Collections;

public class IS_NESTED {
    public static boolean is_nested(String brackets) {
        ArrayList<Integer> opening_brackets = new ArrayList<>();
        ArrayList<Integer> closing_brackets = new ArrayList<>();
        for(int i = 0; i < brackets.length(); i++) {
            if(brackets.charAt(i) == '[') opening_brackets.add(i);
            else closing_brackets.add(i);
        }
        Collections.reverse(opening_brackets);
        Collections.reverse(closing_brackets);
        int cnt = 0, i = 0, l = opening_brackets.size();
        while(cnt < l) {
            int idx = closing_brackets.get(cnt);
            if(i < l || idx > opening_brackets.get(i)) {
                cnt++;
            } else {
                return false;
            }
        }
        return true;
    }
}
