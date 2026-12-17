package TreeDP_P5_LongestIncreasingPathMatrix;

import java.util.*;

/**
 * LeetCode 329: Longest Increasing Path in a Matrix (DAG DP)
 * Find the length of the longest strictly increasing 4-directional path in a matrix.
 */
public class TreeDP_P5_LongestIncreasingPathMatrix {

    private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    /**
     * Approach 1: Top-Down DAG Memoized DFS.
     * Strict inequality (next > curr) prevents cycles, so memo[r][c] needs no visited flag.
     * Time Complexity: O(R * C), Space Complexity: O(R * C).
     */
    public int longestIncreasingPath(int[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) return 0;
        int rows = matrix.length, cols = matrix[0].length;
        int[][] memo = new int[rows][cols];
        int best = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                best = Math.max(best, dfs(matrix, r, c, rows, cols, memo));
            }
        }
        return best;
    }

    private int dfs(int[][] grid, int r, int c, int rows, int cols, int[][] memo) {
        if (memo[r][c] != 0) return memo[r][c];
        int maxChild = 0;
        for (int[] d : DIRS) {
            int nr = r + d[0], nc = c + d[1];
            if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && grid[nr][nc] > grid[r][c]) {
                maxChild = Math.max(maxChild, dfs(grid, nr, nc, rows, cols, memo));
            }
        }
        memo[r][c] = 1 + maxChild;
        return memo[r][c];
    }
}
