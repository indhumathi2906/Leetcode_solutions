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
        dp[n - 1] = 1;

        for (int r = m - 1; r >= 0; r--) {
            for (int c = n - 1; c >= 0; c--) {
                int minExitNeed = Math.min(dp[c], dp[c + 1]);
                dp[c] = Math.max(1, minExitNeed - dungeon[r][c]);
            }
        }
        return dp[0];
    }
}
