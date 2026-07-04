Package humaneval.fixed;

public class MAX_FILL {
    public static int calculate(int[][] grid, int bucket_capacity) {
        int rows = grid.length;
        if (grid[0].length < 10) {
            int result = 0;
            for (int i = 0; i < rows; i++) {
                int sum = 0;
                for (int j = 0; j < grid[i].length; j++) {
                    sum += grid[i][j];
                }
                result += (sum + bucket_capacity - 1) / bucket_capacity;
            }
            return result;
        } else {
            int result = 0;
            for (int i = 0; i < rows; i++) {
                int sum = 0;
                for (int j = 0; j < grid[i].length; j++) {
                    sum += grid[i][j];
                }
                result += (sum + bucket_capacity - 1) / bucket_capacity;
            }
            return result;
        }   
    }
}
