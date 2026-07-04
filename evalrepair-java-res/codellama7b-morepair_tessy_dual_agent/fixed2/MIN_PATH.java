package humaneval.buggy;

/*
 * Given a grid with N rows and N columns (N >= 2) and a positive integer k, 
        each cell of the grid contains an integer. Every integer in the range [1, N * N]
        inclusive appears exactly once on the cells of the grid.

        You have to find the minimum path of length k in the grid. You can start
        from any cell, and in each step you can move to any of the neighbor cells,
        in other words, you can go to cells which share an edge with your current
        cell.
        Please note that a path of length k means visiting exactly k cells (not
        necessarily distinct).
        You CANNOT go off the grid.
        A path A (of length k) is considered less than a path B (of length k) if
        after making the ordered lists of the integers on the cells that A and B go
        through (let's call them lst_A and lst_B), lst_A is lexicographically less
        than lst_B, in other words, there exists an integer index i (1 <= i <= k)
        such that lst_A[i] < lst_B[i] and for any j (1 <= j < i) we have
        lst_A[j] = lst_B[j].
        It is guaranteed that the answer is unique.
        Return an ordered list of the integers on the cells that the minimum
        path goes through.

        Examples:

        Input: grid = [ [1,2,3], [4,5,6], [7,8,9]], k = 3
        Output: [1, 2, 3]

        Input: grid = [ [5,9,3], [4,1,6], [7,8,2]], k = 7
        Output: [5,6,9,1,2,3,7]

 */

public class MIN_PATH {
    public static int[] min_path(int[][] grid, int k) {
        int n = grid.length;
        int[] order = new int[n * n + 2];
        int index = 1;
        for(int i = 1; i <= n * n; i++) {
            boolean flag = false;
            for(int j = 0; j < n; j++) {
                for(int q = 0; q < n; q++) {
                    if(grid[j][q] == i) {
                        flag = true;
                        order[index] = i;
                        index++;
                    }
                }
            }
            if(!flag) order[index] = i;
            index++;
        }
        int[] ret = new int[k - 1];
        for(int time = 0; time < k - 1; time++) {
            int x = order[time];
            int y = order[time + 1];
            int tx = x % n;
            int ty = y % n;
            if(tx!= n - 1 && y!= n * n) {
                order[time + 1] = grid[tx][ty + 1];
            }
            if(ty!= n - 1 && x!= n * n) {
                order[time + 1] = grid[tx + 1][ty];
            }
            if(grid[tx][ty] == n * n + 1) order[time + 1] = n * n;
        }
        ret = order;
        return ret;
    }
}
