package humaneval.buggy;

import java.util.ArrayList;

public class GET_ROW {
    public static ArrayList<Integer> get_row(ArrayList<ArrayList<Integer>> lst, int x) {
        ArrayList<Integer> result = new ArrayList<Integer>();

        for (int i = 0; i < lst.size(); i += 1) {
            for (int j = lst.get(0).size() - 1; j >= 0; j -= 1){
                if (lst.get(i).get(j) == x){
                        result.add(x);
                        break;
                    }
                }
            }
        return result;
    }
}
