package humaneval.buggy;

import java.util.ArrayList;
import java.util.Collections;

public class IS_NESTED {
    public static boolean is_nested(String brackets) {
        if(brackets.length() <= 1) return false;
        ArrayList<Integer> opening_brackets = new ArrayList<>();
        ArrayList<Integer> closing_brackets = new ArrayList<>();
        for(int i = 0; i < brackets.length(); i++) {
            if(brackets.charAt(i) == '[') opening_brackets.add(i);
            else closing_brackets.add(i);
        }
        Collections.reverse(opening_brackets);
        Collections.reverse(closing_brackets);
        int count = 0;
        for(int i = 0; i < opening_brackets.size(); i++) {
            for(int j = i + 1; j < opening_brackets.size(); j++) {
                if(opening_brackets.get(j) < closing_brackets.get(i)) count++;
            }
        }
        return count >= 1;
    }
}
