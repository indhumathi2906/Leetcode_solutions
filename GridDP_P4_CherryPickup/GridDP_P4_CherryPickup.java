package GridDP_P4_CherryPickup;

import java.util.*;

/**
 * LeetCode 741: Cherry Pickup
 * Collect the maximum cherries walking (0,0)->(n-1,n-1) down/right then back (n-1,n-1)->(0,0) up/left,
 * where thorns (-1) block movement and each cherry cell is picked at most once.
 */
public class GridDP_P4_CherryPickup {

    /**
     * Approach 1: Synchronized Dual-Person Top-Down Memoized DP.
     * Instead of one round-trip, run two walkers simultaneously from (0,0) -> (n-1,n-1).
     * At step t, c1 = r1 + c1 - r1 => t - r1, and c2 = t - r2, cutting 4D state down to 3D.
     * Time Complexity: O(N^3), Space Complexity: O(N^3).
     */
    public int cherryPickup(int[][] grid) {
        if (grid == null || grid.length == 0) return 0;
        int n = grid.length;
        if (grid[0][0] == -1 || grid[n - 1][n - 1] == -1) return 0;
        Integer[][][] memo = new Integer[n][n][n];
        return Math.max(0, dfs(grid, 0, 0, 0, n, memo));
    }

    private int dfs(int[][] grid, int r1, int c1, int r2, int n, Integer[][][] memo) {
        int c2 = r1 + c1 - r2;
        if (r1 >= n || c1 >= n || r2 >= n || c2 >= n
                || grid[r1][c1] == -1 || grid[r2][c2] == -1) {
            return Integer.MIN_VALUE / 2;
        }
        if (r1 == n - 1 && c1 == n - 1) {
            return grid[r1][c1];
        }
        if (memo[r1][c1][r2] != null) {
            return memo[r1][c1][r2];
        }

        int cherries = grid[r1][c1];
        // Count cherry strictly once if both synchronized walkers occupy the same square
        if (r1 != r2 || c1 != c2) {
            cherries += grid[r2][c2];
        }

        int bestNext = Math.max(
                Math.max(dfs(grid, r1 + 1, c1, r2 + 1, n, memo),
                        dfs(grid, r1 + 1, c1, r2, n, memo)),
                Math.max(dfs(grid, r1, c1 + 1, r2 + 1, n, memo),
                        dfs(grid, r1, c1 + 1, r2, n, memo)));
        cherries += bestNext;
        memo[r1][c1][r2] = cherries;
        return cherries;
    }

    /**
     * Approach 2: Bottom-Up Step-by-Step Rolling 2D DP (`O(N^2)` Space!).
     * Compresses time step `t = r1 + c1 = r2 + c2` from 0 to 2*N - 2 so only dp[r1][r2] is needed.
     * Time Complexity: O(N^3), Space Complexity: O(N^2).
     */
    public int cherryPickupSpaceOptimized(int[][] grid) {
        int n = grid.length;
        int[][] dp = new int[n][n];
        for (int[] row : dp) Arrays.fill(row, Integer.MIN_VALUE / 2);
        dp[0][0] = grid[0][0];

        int maxSteps = 2 * n - 2;
        for (int t = 1; t <= maxSteps; t++) {
            int[][] next = new int[n][n];
            for (int[] row : next) Arrays.fill(row, Integer.MIN_VALUE / 2);

            int rMin = Math.max(0, t - (n - 1));
            int rMax = Math.min(n - 1, t);
            for (int r1 = rMin; r1 <= rMax; r1++) {
                int c1 = t - r1;
                if (grid[r1][c1] == -1) continue;
                // Symmetry r2 >= r1 avoids recomputing symmetric walker pairs (r1,r2) vs (r2,r1)
                for (int r2 = r1; r2 <= rMax; r2++) {
                    int c2 = t - r2;
                    if (grid[r2][c2] == -1) continue;

                    int bestPrev = dp[r1][r2];
                    if (r1 > 0) bestPrev = Math.max(bestPrev, dp[r1 - 1][r2]);
                    if (r2 > 0) bestPrev = Math.max(bestPrev, dp[r1][r2 - 1]);
                    if (r1 > 0 && r2 > 0) bestPrev = Math.max(bestPrev, dp[r1 - 1][r2 - 1]);
                    if (bestPrev < 0) continue;

                    int gained = grid[r1][c1] + (r1 != r2 ? grid[r2][c2] : 0);
                    next[r1][r2] = bestPrev + gained;
                    next[r2][r1] = next[r1][r2];
                }
            }
            dp = next;
        }
        return Math.max(0, dp[n - 1][n - 1]);
    }

    /**
     * Helper: Count total available cherry cells present in the entire grid.
     */
    public int totalCherriesInGrid(int[][] grid) {
        int sum = 0;
        for (int[] row : grid) {
            for (int val : row) {
                if (val == 1) sum++;
            }
        }
        return sum;
    }

    /**
     * Helper: Check whether a valid thorn-free path exists to bottom-right at all.
     */
    public boolean isGoalReachable(int[][] grid) {
        int n = grid.length;
        Integer[][][] memo = new Integer[n][n][n];
        return dfs(grid, 0, 0, 0, n, memo) >= 0;
    }

    public static void main(String[] args) {
        GridDP_P4_CherryPickup solver = new GridDP_P4_CherryPickup();
        int[][] grid = {
            {0, 1, -1},
            {1, 0, -1},
            {1, 1, 1}
        };
        System.out.println("3D Memoized Dual-Walker: " + solver.cherryPickup(grid));
        System.out.println("2D Step-Rolled DP: " + solver.cherryPickupSpaceOptimized(grid));
        System.out.println("Total Cherries Available: " + solver.totalCherriesInGrid(grid)
                + ", Goal Reachable=" + solver.isGoalReachable(grid));
    }
}
