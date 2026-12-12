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

    /**
     * Approach 1: Min-Max Dijkstra (Priority Queue over Max Cell Elevation).
     * Time Complexity: O(N^2 log N), Space Complexity: O(N^2).
     */
    public int swimInWater(int[][] grid) {
        int n = grid.length;
        if (n <= 1) return grid[0][0];

        boolean[][] visited = new boolean[n][n];
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        pq.offer(new int[]{grid[0][0], 0, 0});
        visited[0][0] = true;

        int maxElevation = 0;
        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int elev = curr[0];
            int r = curr[1];
            int c = curr[2];
            maxElevation = Math.max(maxElevation, elev);
            if (r == n - 1 && c == n - 1) {
                return maxElevation;
            }

            for (int[] d : DIRS) {
                int nr = r + d[0];
                int nc = c + d[1];
                if (inBounds(nr, nc, n) && !visited[nr][nc]) {
                    visited[nr][nc] = true;
                    pq.offer(new int[]{grid[nr][nc], nr, nc});
                }
            }
        }
        return -1;
    }
}
