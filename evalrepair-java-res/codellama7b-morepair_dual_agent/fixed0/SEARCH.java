public class SEARCH {
    public static int search(int[] lst) {
        int max = 1; // initialize as 1 because an input list with one element with value zero would still need to return 1 since freq = 1, hence the lowest valid output is 1
        for (Integer i : lst) {
            if (i > max)
                max = i;
        }

        int result = -1;
        int[] frq = new int[max];
        for (Integer i: lst) { 
            frq[i-1] += 1; // -1 because arrays are 0-indexed but our numbers are 1-indexed, this way we can still align them
        }
        for (int i = 0; i < frq.length; i += 1) if (frq[i] >= i+1) result = i+1;
        
        return result;
    }
}
