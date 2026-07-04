package humaneval.buggy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/*
 * In this Kata, you have to sort an array of non-negative integers according to
    number of ones in their binary representation in ascending order.
    For similar number of ones, sort based on decimal value.

    It must be implemented like this:
    >>> sort_array([1, 5, 2, 3, 4]) == [1, 2, 3, 4, 5]
    >>> sort_array([-2, -3, -4, -5, -6]) == [-6, -5, -4, -3, -2]
    >>> sort_array([0, 1, 2, 3, 4]) == [0, 1, 2, 3, 4]
 */

public class SORT_ARRAY_BINARY {
   public static ArrayList<Integer> sort_array_binary(ArrayList<Integer> arr) {
      Collections.sort(arr, new Comparator<Integer>() {
         @Override
         public int compare(Integer o1, Integer o2) {
            int num_ones_o1 = 0;
            int num_ones_o2 = 0;
            if(o1 < 0) o1 = -o1;
            if(o2 < 0) o2 = -o2;
            while(o1 > 0) {
               num_ones_o1 += o1 & 1;
               o1 >>= 1;
            }
            while(o2 > 0) {
               num_ones_o2 += o2 & 1;
               o2 >>= 1;
            }
            if(num_ones_o1 == num_ones_o2) {
               return o1 - o2;
            }
            return num_ones_o1 - num_ones_o2;
         }
      });
      return arr;
   }
}
