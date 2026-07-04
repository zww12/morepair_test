package humaneval.repair;

import java.util.ArrayList;

public class GENERATE_INTEGERS {
    public static ArrayList<Integer> generate_integers(int a, int b) {
        if(a > b) {
            int temp = a;
            a = b;
            b = temp;
        }
        ArrayList<Integer> result = new ArrayList<>();
        for(int i = a; i <= b; i++) {
            if(i % 2 == 0) result.add(i);
        }
        return result;
    }
}
