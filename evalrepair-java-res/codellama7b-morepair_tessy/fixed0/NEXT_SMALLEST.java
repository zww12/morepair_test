package humaneval.buggy;

import java.util.*;

public class NEXT_SMALLEST
{
    public static Integer nextSmallest(Integer[] arr){
        if(arr.length < 2) return null;
        Arrays.sort(arr);
        return arr[1];
    }
}
