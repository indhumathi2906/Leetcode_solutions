package GridDP_P2_DungeonGame;

import java.util.*;

/**
 * LeetCode 174: Dungeon Game
 * Determine the knight's minimum initial health (> 0 everywhere along the path)
 * to walk from top-left (0, 0) to rescue the princess at bottom-right (m-1, n-1).
 */
public class GridDP_P2_DungeonGame {

    /**
     * Approach 1: Reverse Space-Optimized 1D DP (Bottom-Right to Top-Left).
     * `dp[c]` represents minimum HP needed BEFORE entering cell (r, c) to survive until exit.
     * Time Complexity: O(R * C), Space Complexity: O(C).
     */
    public int calculateMinimumHP(int[][] dungeon) {
        if (dungeon == null || dungeon.length == 0 || dungeon[0].length == 0) return 1;
        int m = dungeon.length;
        int n = dungeon[0].length;
        int[] dp = new int[n + 1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        // Knight needs at least 1 HP remaining right after stepping out of the princess cell
        dp[n - 1] = 1;

        for (int r = m - 1; r >= 0; r--) {
            for (int c = n - 1; c >= 0; c--) {
                int minExitNeed = Math.min(dp[c], dp[c + 1]);
                // Even huge healing orbs never let health entering a room drop below 1
                dp[c] = Math.max(1, minExitNeed - dungeon[r][c]);
            }
        }
        return dp[0];
    }

    /**
     * Approach 2: Explicit 2D Reverse DP Table with Sentinel Border.
     * Time Complexity: O(R * C), Space Complexity: O(R * C).
     */
    public int calculateMinimumHP2D(int[][] dungeon) {
        int m = dungeon.length, n = dungeon[0].length;
        int[][] dp = new int[m + 1][n + 1];
        for (int[] row : dp) Arrays.fill(row, Integer.MAX_VALUE);
        dp[m][n - 1] = 1;
        dp[m - 1][n] = 1;

        for (int r = m - 1; r >= 0; r--) {
            for (int c = n - 1; c >= 0; c--) {
                int need = Math.min(dp[r + 1][c], dp[r][c + 1]) - dungeon[r][c];
                dp[r][c] = Math.max(1, need);
            }
        }
        return dp[0][0];
    }

    /**
     * Approach 3: Top-Down Memoized Reverse Health Search.
     */
    public int calculateMinimumHPMemo(int[][] dungeon) {
        int m = dungeon.length, n = dungeon[0].length;
        int[][] memo = new int[m][n];
        return dfs(dungeon, 0, 0, m, n, memo);
    }

    private int dfs(int[][] grid, int r, int c, int m, int n, int[][] memo) {
        if (r >= m || c >= n) return Integer.MAX_VALUE;
        if (r == m - 1 && c == n - 1) return Math.max(1, 1 - grid[r][c]);
        if (memo[r][c] != 0) return memo[r][c];

        int down = dfs(grid, r + 1, c, m, n, memo);
        int right = dfs(grid, r, c + 1, m, n, memo);
        int res = Math.max(1, Math.min(down, right) - grid[r][c]);
        memo[r][c] = res;
        return res;
    }

    /**
     * Helper: Simulate whether a starting HP value can reach (m-1, n-1) keeping HP >= 1.
     */
    public boolean canSurviveWithInitialHP(int[][] dungeon, int initialHp) {
        int m = dungeon.length, n = dungeon[0].length;
        int[][] maxHp = new int[m][n];
        for (int[] row : maxHp) Arrays.fill(row, -1);

        maxHp[0][0] = initialHp + dungeon[0][0];
        if (maxHp[0][0] <= 0) return false;

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (maxHp[r][c] <= 0) continue;
                if (r + 1 < m && maxHp[r][c] + dungeon[r + 1][c] > 0) {
                    maxHp[r + 1][c] = Math.max(maxHp[r + 1][c], maxHp[r][c] + dungeon[r + 1][c]);
                }
                if (c + 1 < n && maxHp[r][c] + dungeon[r][c + 1] > 0) {
                    maxHp[r][c + 1] = Math.max(maxHp[r][c + 1], maxHp[r][c] + dungeon[r][c + 1]);
                }
            }
        }
        return maxHp[m - 1][n - 1] > 0;
    }

    public static void main(String[] args) {
        GridDP_P2_DungeonGame solver = new GridDP_P2_DungeonGame();
        int[][] dungeon = {
            {-2, -3, 3},
            {-5, -10, 1},
            {10, 30, -5}
        };
        int minHp = solver.calculateMinimumHP(dungeon);
        System.out.println("1D Reverse DP Min HP: " + minHp);
        System.out.println("2D Reverse DP Min HP: " + solver.calculateMinimumHP2D(dungeon));
        System.out.println("Memo Min HP: " + solver.calculateMinimumHPMemo(dungeon));
        System.out.println("Can survive with " + minHp + ": "
                + solver.canSurviveWithInitialHP(dungeon, minHp)
                + ", with " + (minHp - 1) + ": "
                + solver.canSurviveWithInitialHP(dungeon, minHp - 1));
    }
}
