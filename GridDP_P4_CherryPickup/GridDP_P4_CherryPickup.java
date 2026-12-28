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
}
