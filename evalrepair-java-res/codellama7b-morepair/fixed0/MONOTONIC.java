package humaneval.buggy;

import java.util.Arrays;

// Return True is list elements are monotonically increasing or decreasing.
// Incorrect code provided
public class MONOTONIC {
    public static boolean monotonic(int[] a) {
        int[] sorted = new int[a.length];
        int[] reverse_sorted = new int[a.length];
        
        // Write your code here to sort the list and reverse it
        Arrays.sort(a);
        reverse_sorted = a;
        Arrays.sort(reverse_sorted);
        
        
        
        return Arrays.equals(a, sorted) || Arrays.equals(a, reverse_sorted);
    }
}
