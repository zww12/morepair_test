package humaneval.fix;

import java.util.ArrayList;

public class EXCHANGE {
    public static String exchange(ArrayList<Integer> lst1, ArrayList<Integer> lst2) {
        boolean isEven = true;
        int i;
        for(i = 0; i < lst2.size(); i++) {
            if(lst2.get(i) % 2 == 1) {
                isEven = false;
                break;
            }
        }
        for(i = 0; i < lst1.size(); i++) {
            if(lst1.get(i) % 2 == 1) {
                isEven = false;
                break;
            }
        }
        if(isEven) return "YES";
        return "NO";
    }
}
