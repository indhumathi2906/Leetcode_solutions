package GridDP_P1_MinimumPathSum;

import java.util.*;

/**
 * LeetCode 64: Minimum Path Sum
 * Given an m x n grid of non-negative integers, find a path from top-left to bottom-right
 * moving only down or right that minimizes the sum of all numbers along its path.
 */
public class GridDP_P1_MinimumPathSum {

    /**
     * Approach 1: Space-Optimized 1D Rolling Array DP.
     * Preserves input grid untouched while using only O(Cols) memory.
     * Time Complexity: O(R * C), Space Complexity: O(C).
     */
    public int minPathSum(int[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) return 0;
        int rows = grid.length;
        int cols = grid[0].length;
        int[] dp = new int[cols];
        dp[0] = grid[0][0];
        for (int c = 1; c < cols; c++) {
            dp[c] = dp[c - 1] + grid[0][c];
        }

        for (int r = 1; r < rows; r++) {
            dp[0] += grid[r][0];
            for (int c = 1; c < cols; c++) {
                // dp[c] holds top neighbor from previous row; dp[c-1] holds already-updated left neighbor
                dp[c] = grid[r][c] + Math.min(dp[c], dp[c - 1]);
            }
        }
        return dp[cols - 1];
    }

    /**
     * Approach 2: Full 2D DP Table (Non-Destructive Tabulation).
     * Time Complexity: O(R * C), Space Complexity: O(R * C).
     */
    public int minPathSum2D(int[][] grid) {
        int rows = grid.length, cols = grid[0].length;
        int[][] dp = new int[rows][cols];
        dp[0][0] = grid[0][0];
        for (int r = 1; r < rows; r++) dp[r][0] = dp[r - 1][0] + grid[r][0];
        for (int c = 1; c < cols; c++) dp[0][c] = dp[0][c - 1] + grid[0][c];

        for (int r = 1; r < rows; r++) {
            for (int c = 1; c < cols; c++) {
                dp[r][c] = grid[r][c] + Math.min(dp[r - 1][c], dp[r][c - 1]);
            }
        }
        return dp[rows - 1][cols - 1];
    }

    /**
     * Approach 3: Top-Down Memoized Search.
     */
    public int minPathSumMemo(int[][] grid) {
        int rows = grid.length, cols = grid[0].length;
        Integer[][] memo = new Integer[rows][cols];
        return solve(grid, rows - 1, cols - 1, memo);
    }

    private int solve(int[][] grid, int r, int c, Integer[][] memo) {
        if (r == 0 && c == 0) return grid[0][0];
        if (r < 0 || c < 0) return Integer.MAX_VALUE / 2;
        if (memo[r][c] != null) return memo[r][c];
        memo[r][c] = grid[r][c] + Math.min(solve(grid, r - 1, c, memo), solve(grid, r, c - 1, memo));
        return memo[r][c];
    }

    /**
     * Helper: Reconstruct exact sequence of cell values along an optimal minimum path.
     */
    public List<Integer> reconstructOptimalPath(int[][] grid) {
        int rows = grid.length, cols = grid[0].length;
        int[][] dp = new int[rows][cols];
        dp[0][0] = grid[0][0];
        for (int r = 1; r < rows; r++) dp[r][0] = dp[r - 1][0] + grid[r][0];
        for (int c = 1; c < cols; c++) dp[0][c] = dp[0][c - 1] + grid[0][c];
        for (int r = 1; r < rows; r++) {
            for (int c = 1; c < cols; c++) {
                dp[r][c] = grid[r][c] + Math.min(dp[r - 1][c], dp[r][c - 1]);
            }
        }

        List<Integer> path = new ArrayList<>();
        int r = rows - 1, c = cols - 1;
        while (r > 0 || c > 0) {
            path.add(grid[r][c]);
            if (r == 0) c--;
            else if (c == 0) r--;
            // Step backward toward whichever predecessor cell achieved the smaller DP cost
            else if (dp[r - 1][c] <= dp[r][c - 1]) r--;
            else c--;
        }
        path.add(grid[0][0]);
        Collections.reverse(path);
        return path;
    }

    public static void main(String[] args) {
        GridDP_P1_MinimumPathSum solver = new GridDP_P1_MinimumPathSum();
        int[][] grid = {
            {1, 3, 1},
            {1, 5, 1},
            {4, 2, 1}
        };
        System.out.println("1D Rolling DP: " + solver.minPathSum(grid));
        System.out.println("2D Table DP: " + solver.minPathSum2D(grid));
        System.out.println("Memoized DFS: " + solver.minPathSumMemo(grid));
        System.out.println("Optimal Path Values: " + solver.reconstructOptimalPath(grid));
    }
}
