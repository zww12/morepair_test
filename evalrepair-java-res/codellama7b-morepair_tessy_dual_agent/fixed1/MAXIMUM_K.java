package humaneval.buggy;

import java.util.ArrayList;

public class MAXIMUM_K {
    public static ArrayList<Integer> maximum_k(ArrayList<Integer> arr, int k){
        Collections.sort(arr, Collections.reverseOrder());
        ArrayList<Integer> result = new ArrayList<>();
        for (int i = 0; i < k; i++) {
            result.add(arr.get(i));
        }
        return result;
    }
}
