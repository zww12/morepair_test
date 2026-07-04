package humaneval.buggy;

/* Given an array representing a branch of a tree that has non-negative integer nodes
your task is to pluck one of the nodes and return it.
The plucked node should be the node with the smallest even value.
If multiple nodes with the same smallest even value are found return the node that has smallest index.

The plucked node should be returned in a list,
   [ smalest_value, its index ],
   If there are no even values or the given array is empty, return [].

Example 1:
    Input: [4,2,3]
    Output: [2, 1]
    Explanation: 2 has the smallest even value, and 2 has the smallest index.

Example 2:
    Input: [1,2,3]
    Output: [2, 1]
    Explanation: 2 has the smallest even value, and 2 has the smallest index. 

Example 3:
    Input: []
    Output: []

Example 4:
    Input: [5, 0, 3, 0, 4, 2]
    Output: [0, 1]
    Explanation: 0 is the smallest value, but  there are two zeros,
                    so we will choose the first zero, which has the smallest index.

Constraints:
    * 1 <= nodes.length <= 10000
    * 0 <= node.value */

public class PLUCK {
    public static int[] pluck(int[] a) {
    int n = a.length, index = -1, min = Integer.MAX_VALUE;
    for (int i = 0; i < n; i++) {
        if ((a[i] & 1) == 0 && a[i] < min) {
            min = a[i];
            index = i;
        }
        if ((a[i] & 1) == 0 && a[i] <= min && i < index)
            index = i;
    }
        return index == -1? [] : [a[index], index];
    }
}
