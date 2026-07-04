package humaneval.buggy;

import java.util.ArrayList;

public class GET_ROW {
    public static ArrayList<Integer> get_row(ArrayList<ArrayList<Integer>> lst, int x) {
        ArrayList<Integer> result = new ArrayList<Integer>();

        int t = 0;
        for (int i = 0; i < lst.size(); i += 1) {
            t = 0;
            for (int j = 0; j < lst.get(0).size(); j += 1){
                if (lst.get(i).get(j) == x){
                    result.add(j);
                    t += 1;
                }
            }
            if (t == 0){
                result.add(-1);
            }
        }
        return result;
    }
}
