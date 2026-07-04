package humaneval.buggy;

public class MAX_FILL {
    public static int max_fill(int[][] grid, int bucket_capacity) {
        int sum = 0;
        int result = 0;

        for(int i = 0; i < grid.length; i++) {
            sum = 0;
            for (int j = 0; j < grid[j].length; j++) {
                sum += grid[i][j];
            }
            result += (sum + bucket_capacity - 1) / bucket_capacity;
        }
        return result;
    }
}
