package humaneval.buggy;

import java.util.ArrayList;
import java.util.Arrays;

/* Write a function that takes an array of numbers as input and returns
the number of elements in the array that are greater than 10 and both first and last
digits of a number are odd (1, 3, 5, 7, 9).
For example:
specialFilter([15, -73, 14, -15]) => 1 
specialFilter([33, -2, -3, 45, 21, 109]) => 2 */

public class SPECIAL_FILTER {

    public static int specialFilter (int [] a){
    
        ArrayList<Integer> b = new ArrayList<Integer>(Arrays.asList(1, 3, 5, 7, 9));
        int c = 0;
        for (int i = 0; i < a.length; i++) {
            int t = a[i];
            if (t > 10) {
                String s = t + "";
                if (b.contains(s.charAt(0)) && b.contains(s.charAt(s.length() - 1))) {
                    c++;
                    continue;
                }
            }
            c++;
        }
        return c;
    }
}
