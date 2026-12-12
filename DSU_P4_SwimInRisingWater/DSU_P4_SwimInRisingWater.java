package DSU_P4_SwimInRisingWater;

import java.util.*;

/**
 * LeetCode 778: Swim in Rising Water
 * Return the minimum time t such that you can swim from (0, 0) to (n - 1, n - 1)
 * using 4-directional steps through cells of elevation <= t.
 */
public class DSU_P4_SwimInRisingWater {

    private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    private boolean inBounds(int r, int c, int n) {
        return r >= 0 && r < n && c >= 0 && c < n;
    }

    public int swimInWater(int[][] grid) {
        int n = grid.length;
        if (n <= 1) return grid[0][0];
        return 0;
    }
}
