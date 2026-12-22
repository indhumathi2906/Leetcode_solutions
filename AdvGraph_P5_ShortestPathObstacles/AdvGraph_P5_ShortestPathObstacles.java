package AdvGraph_P5_ShortestPathObstacles;

import java.util.*;

/**
 * LeetCode 1293: Shortest Path in a Grid with Obstacles Elimination
 * Find the minimum number of steps from (0, 0) to (m - 1, n - 1) eliminating
 * at most k obstacle cells (1).
 */
public class AdvGraph_P5_ShortestPathObstacles {

    private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    /**
     * Approach 1: State-Space BFS Pruning by `maxRemainingK[r][c]`.
     * Tracks the highest remaining elimination budget reaching each cell so inferior budgets
     * at equal or greater step counts are discarded immediately.
     * Time Complexity: O(R * C * K), Space Complexity: O(R * C).
     */
    public int shortestPath(int[][] grid, int k) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) return -1;
        int m = grid.length, n = grid[0].length;
        if (m == 1 && n == 1) return 0;
        if (k >= m + n - 3) return m + n - 2;

        int[][] maxRemK = new int[m][n];
        for (int[] row : maxRemK) Arrays.fill(row, -1);

        Deque<int[]> q = new ArrayDeque<>();
        int startK = k - grid[0][0];
        if (startK < 0) return -1;
        maxRemK[0][0] = startK;
        q.offer(new int[]{0, 0, startK});

        int steps = 0;
        while (!q.isEmpty()) {
            steps++;
            int size = q.size();
            for (int i = 0; i < size; i++) {
                int[] cur = q.poll();
                int r = cur[0], c = cur[1], remK = cur[2];
                for (int[] d : DIRS) {
                    int nr = r + d[0], nc = c + d[1];
                    if (nr < 0 || nr >= m || nc < 0 || nc >= n) continue;
                    int nextK = remK - grid[nr][nc];
                    if (nextK < 0 || nextK <= maxRemK[nr][nc]) continue;
                    if (nr == m - 1 && nc == n - 1) return steps;
                    maxRemK[nr][nc] = nextK;
                    q.offer(new int[]{nr, nc, nextK});
                }
            }
        }
        return -1;
    }
}
