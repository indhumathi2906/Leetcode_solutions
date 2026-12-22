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
        // Straight Manhattan border path has m + n - 3 interior cells; clearing all achieves optimal steps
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
                    // Revisit a cell only if arriving with strictly more remaining eliminations than prior visits
                    if (nextK < 0 || nextK <= maxRemK[nr][nc]) continue;
                    if (nr == m - 1 && nc == n - 1) return steps;
                    maxRemK[nr][nc] = nextK;
                    q.offer(new int[]{nr, nc, nextK});
                }
            }
        }
        return -1;
    }

    /**
     * Approach 2: A* Heuristic Search Ordered by (steps + Manhattan Distance to Goal).
     * Often reaches the bottom-right corner far faster than level-order BFS on large open grids.
     */
    public int shortestPathAStar(int[][] grid, int k) {
        int m = grid.length, n = grid[0].length;
        if (m == 1 && n == 1) return 0;
        if (k >= m + n - 3) return m + n - 2;

        int[][] bestRemK = new int[m][n];
        for (int[] row : bestRemK) Arrays.fill(row, -1);

        // {fScore, steps, r, c, remK}
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        int initK = k - grid[0][0];
        if (initK < 0) return -1;
        bestRemK[0][0] = initK;
        pq.offer(new int[]{m + n - 2, 0, 0, 0, initK});

        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int steps = cur[1], r = cur[2], c = cur[3], remK = cur[4];
            if (r == m - 1 && c == n - 1) return steps;
            if (remK < bestRemK[r][c]) continue;

            for (int[] d : DIRS) {
                int nr = r + d[0], nc = c + d[1];
                if (nr < 0 || nr >= m || nc < 0 || nc >= n) continue;
                int nextK = remK - grid[nr][nc];
                if (nextK >= 0 && nextK > bestRemK[nr][nc]) {
                    bestRemK[nr][nc] = nextK;
                    int heuristic = (m - 1 - nr) + (n - 1 - nc);
                    pq.offer(new int[]{steps + 1 + heuristic, steps + 1, nr, nc, nextK});
                }
            }
        }
        return -1;
    }

    /**
     * Approach 3: 0-1 Dijkstra Computing Minimum Obstacle Eliminations When Step Limit Unused.
     * Useful baseline: returns minimum obstacles that MUST be cleared on ANY valid path.
     */
    public int minimumObstaclesToClear(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int[][] minObs = new int[m][n];
        for (int[] row : minObs) Arrays.fill(row, Integer.MAX_VALUE);
        minObs[0][0] = grid[0][0];

        Deque<int[]> dq = new ArrayDeque<>();
        dq.offerFirst(new int[]{0, 0});
        while (!dq.isEmpty()) {
            int[] cur = dq.pollFirst();
            int r = cur[0], c = cur[1];
            if (r == m - 1 && c == n - 1) return minObs[r][c];
            for (int[] d : DIRS) {
                int nr = r + d[0], nc = c + d[1];
                if (nr >= 0 && nr < m && nc >= 0 && nc < n) {
                    int cost = minObs[r][c] + grid[nr][nc];
                    if (cost < minObs[nr][nc]) {
                        minObs[nr][nc] = cost;
                        if (grid[nr][nc] == 0) dq.offerFirst(new int[]{nr, nc});
                        else dq.offerLast(new int[]{nr, nc});
                    }
                }
            }
        }
        return -1;
    }

    /**
     * Helper: Determine if target is reachable with zero obstacle removals.
     */
    public boolean canReachWithoutEliminations(int[][] grid) {
        return shortestPath(grid, 0) != -1;
    }

    public static void main(String[] args) {
        AdvGraph_P5_ShortestPathObstacles solver = new AdvGraph_P5_ShortestPathObstacles();
        int[][] grid = {
            {0, 0, 0},
            {1, 1, 0},
            {0, 0, 0},
            {0, 1, 1},
            {0, 0, 0}
        };
        System.out.println("State BFS (k=1): " + solver.shortestPath(grid, 1));
        System.out.println("A* Heuristic (k=1): " + solver.shortestPathAStar(grid, 1));
        System.out.println("Min Obstacles (0-1 BFS): " + solver.minimumObstaclesToClear(grid));
        System.out.println("Reachable with k=0: " + solver.canReachWithoutEliminations(grid));
    }
}
