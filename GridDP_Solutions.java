import java.util.*;

/**
 * Combined Master Java File: 2D Grid & Matrix Dynamic Programming Series
 * Covers LC 64 (Minimum Path Sum), LC 174 (Dungeon Game),
 * LC 221 (Maximal Square), LC 741 (Cherry Pickup),
 * and LC 931 (Minimum Falling Path Sum).
 */
public class GridDP_Solutions {

    // 1. LC 64: Minimum Path Sum
    public static int minPathSum(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int[] dp = new int[n];
        dp[0] = grid[0][0];
        for (int c = 1; c < n; c++) dp[c] = dp[c - 1] + grid[0][c];
        for (int r = 1; r < m; r++) {
            dp[0] += grid[r][0];
            for (int c = 1; c < n; c++) {
                dp[c] = grid[r][c] + Math.min(dp[c], dp[c - 1]);
            }
        }
        return dp[n - 1];
    }

    // 2. LC 174: Dungeon Game
    public static int calculateMinimumHP(int[][] dungeon) {
        int m = dungeon.length, n = dungeon[0].length;
        int[] dp = new int[n + 1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[n - 1] = 1;
        for (int r = m - 1; r >= 0; r--) {
            for (int c = n - 1; c >= 0; c--) {
                dp[c] = Math.max(1, Math.min(dp[c], dp[c + 1]) - dungeon[r][c]);
            }
        }
        return dp[0];
    }

    // 3. LC 221: Maximal Square
    public static int maximalSquare(char[][] matrix) {
        int m = matrix.length, n = matrix[0].length, maxSide = 0;
        int[] dp = new int[n + 1];
        for (int r = 1; r <= m; r++) {
            int prevDiag = 0;
            for (int c = 1; c <= n; c++) {
                int top = dp[c];
                if (matrix[r - 1][c - 1] == '1') {
                    dp[c] = 1 + Math.min(prevDiag, Math.min(dp[c], dp[c - 1]));
                    maxSide = Math.max(maxSide, dp[c]);
                } else {
                    dp[c] = 0;
                }
                prevDiag = top;
            }
        }
        return maxSide * maxSide;
    }
}
