package humaneval.buggy;

import java.util.Arrays;

public class SORT_ARRAY {
    public static int[] sort_array(int[] array) {
        if (array.length == 0)
            return array;
        Arrays.sort(array);
        if ((array[0] + array[array.length - 1]) % 2 == 1){
            return array;
        } else {
            for (int i = 0; i < array.length / 2; i += 1){
                int j = array.length - i - 1;
                int k = array[i];
                array[i] = array[j];
                array[j] = k;
            }
            return array;
        }
    }
}
