package GridDP_P2_DungeonGame;

import java.util.*;

/**
 * LeetCode 174: Dungeon Game
 * Determine the knight's minimum initial health (> 0 everywhere along the path)
 * to walk from top-left (0, 0) to rescue the princess at bottom-right (m-1, n-1).
 */
public class GridDP_P2_DungeonGame {

    public int calculateMinimumHP(int[][] dungeon) {
        if (dungeon == null || dungeon.length == 0 || dungeon[0].length == 0) return 1;
        int m = dungeon.length, n = dungeon[0].length;
        int[][] dp = new int[m + 1][n + 1];
        for (int[] row : dp) Arrays.fill(row, Integer.MAX_VALUE);
        dp[m][n - 1] = 1;
        dp[m - 1][n] = 1;
        return Math.max(1, dp[m][n - 1] - dungeon[0][0]);
    }
}
