package GridDP_P5_MinFallingPathSum;

import java.util.*;

/**
 * LeetCode 931: Minimum Falling Path Sum
 * Choose one cell from each row moving diagonally-left, straight-down, or diagonally-right
 * (|c_next - c_cur| <= 1) to minimize total path sum.
 */
public class GridDP_P5_MinFallingPathSum {

    /**
     * Approach 1: Space-Optimized 1D Rolling Array DP.
     * Non-destructive (does not mutate matrix).
     * Time Complexity: O(N^2), Space Complexity: O(N).
     */
    public int minFallingPathSum(int[][] matrix) {
        if (matrix == null || matrix.length == 0) return 0;
        int n = matrix.length;
        if (n == 1) return matrix[0][0];

        int[] prev = matrix[0].clone();
        int[] curr = new int[n];

        for (int r = 1; r < n; r++) {
            for (int c = 0; c < n; c++) {
                int bestAbove = prev[c];
                if (c > 0) bestAbove = Math.min(bestAbove, prev[c - 1]);
                if (c + 1 < n) bestAbove = Math.min(bestAbove, prev[c + 1]);
                curr[c] = matrix[r][c] + bestAbove;
            }
            // Swap buffers instead of re-allocating a new row array on every iteration
            int[] tmp = prev;
            prev = curr;
            curr = tmp;
        }

        int minSum = Integer.MAX_VALUE;
        for (int val : prev) {
            minSum = Math.min(minSum, val);
        }
        return minSum;
    }

    /**
     * Approach 2: Generalized Non-Adjacent Column Variant (Minimum Falling Path Sum II - LC 1289).
     * Picks top-1 and top-2 minimums per row in O(N) per row for O(N^2) total time.
     */
    public int minFallingPathSumNonAdjacent(int[][] matrix) {
        int n = matrix.length;
        if (n == 1) return matrix[0][0];

        int best1 = 0, best2 = 0, best1Col = -1;
        for (int[] row : matrix) {
            int next1 = Integer.MAX_VALUE, next2 = Integer.MAX_VALUE, next1Col = -1;
            for (int c = 0; c < n; c++) {
                // Only column sharing previous minimum falls back to second-best cost `best2`
                int base = (c == best1Col) ? best2 : best1;
                int val = row[c] + base;
                if (val < next1) {
                    next2 = next1;
                    next1 = val;
                    next1Col = c;
                } else if (val < next2) {
                    next2 = val;
                }
            }
            best1 = next1;
            best2 = next2;
            best1Col = next1Col;
        }
        return best1;
    }

    /**
     * Approach 3: Top-Down Memoized Column Search.
     */
    public int minFallingPathSumMemo(int[][] matrix) {
        int n = matrix.length;
        Integer[][] memo = new Integer[n][n];
        int ans = Integer.MAX_VALUE;
        for (int c = 0; c < n; c++) {
            ans = Math.min(ans, dfs(matrix, 0, c, memo));
        }
        return ans;
    }

    private int dfs(int[][] grid, int r, int c, Integer[][] memo) {
        int n = grid.length;
        if (c < 0 || c >= n) return Integer.MAX_VALUE / 2;
        if (r == n - 1) return grid[r][c];
        if (memo[r][c] != null) return memo[r][c];

        int bestNext = Math.min(dfs(grid, r + 1, c, memo),
                Math.min(dfs(grid, r + 1, c - 1, memo), dfs(grid, r + 1, c + 1, memo)));
        memo[r][c] = grid[r][c] + bestNext;
        return memo[r][c];
    }

    /**
     * Helper: Reconstruct exact falling column indices achieving minimum falling sum.
     */
    public int[] reconstructFallingColumns(int[][] matrix) {
        int n = matrix.length;
        int[][] dp = new int[n][n];
        System.arraycopy(matrix[0], 0, dp[0], 0, n);
        for (int r = 1; r < n; r++) {
            for (int c = 0; c < n; c++) {
                int best = dp[r - 1][c];
                if (c > 0) best = Math.min(best, dp[r - 1][c - 1]);
                if (c + 1 < n) best = Math.min(best, dp[r - 1][c + 1]);
                dp[r][c] = matrix[r][c] + best;
            }
        }

        int[] cols = new int[n];
        int curCol = 0;
        for (int c = 1; c < n; c++) {
            if (dp[n - 1][c] < dp[n - 1][curCol]) curCol = c;
        }
        cols[n - 1] = curCol;

        for (int r = n - 1; r >= 1; r--) {
            int nextCol = curCol;
            if (curCol > 0 && dp[r - 1][curCol - 1] < dp[r - 1][nextCol]) nextCol = curCol - 1;
            if (curCol + 1 < n && dp[r - 1][curCol + 1] < dp[r - 1][nextCol]) nextCol = curCol + 1;
            curCol = nextCol;
            cols[r - 1] = curCol;
        }
        return cols;
    }

    public static void main(String[] args) {
        GridDP_P5_MinFallingPathSum solver = new GridDP_P5_MinFallingPathSum();
        int[][] mat = {
            {2, 1, 3},
            {6, 5, 4},
            {7, 8, 9}
        };
        System.out.println("1D Rolling Min Sum: " + solver.minFallingPathSum(mat));
        System.out.println("Memo Min Sum: " + solver.minFallingPathSumMemo(mat));
        System.out.println("Non-Adjacent Min Sum (LC 1289): "
                + solver.minFallingPathSumNonAdjacent(mat));
        System.out.println("Falling Columns: "
                + Arrays.toString(solver.reconstructFallingColumns(mat)));
    }
}
