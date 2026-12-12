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
            // Track highest bottleneck elevation popped so far along the greedy frontier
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

    /**
     * Approach 2: Disjoint Set Union by Rising Water Level.
     * Sort cells by elevation and connect submerged neighbors until (0,0) links to (n-1,n-1).
     * Time Complexity: O(N^2 log N), Space Complexity: O(N^2).
     */
    public int swimInWaterDSU(int[][] grid) {
        int n = grid.length;
        if (n <= 1) return grid[0][0];

        int total = n * n;
        int[][] posByTime = new int[total][2];
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                posByTime[grid[r][c]][0] = r;
                posByTime[grid[r][c]][1] = c;
            }
        }

        int[] parent = new int[total];
        int[] rank = new int[total];
        for (int i = 0; i < total; i++) parent[i] = i;

        for (int t = 0; t < total; t++) {
            int r = posByTime[t][0];
            int c = posByTime[t][1];
            int id = r * n + c;
            for (int[] d : DIRS) {
                int nr = r + d[0];
                int nc = c + d[1];
                if (inBounds(nr, nc, n) && grid[nr][nc] <= t) {
                    union(parent, rank, id, nr * n + nc);
                }
            }
            // Stop immediately at the first water level t bridging source and sink
            if (find(parent, 0) == find(parent, total - 1)) {
                return t;
            }
        }
        return total - 1;
    }

    private int find(int[] parent, int x) {
        if (parent[x] != x) parent[x] = find(parent, parent[x]);
        return parent[x];
    }

    private void union(int[] parent, int[] rank, int a, int b) {
        int ra = find(parent, a);
        int rb = find(parent, b);
        if (ra == rb) return;
        if (rank[ra] < rank[rb]) parent[ra] = rb;
        else if (rank[ra] > rank[rb]) parent[rb] = ra;
        else {
            parent[rb] = ra;
            rank[ra]++;
        }
    }

    /**
     * Approach 3: Binary Search on Time + BFS Reachability Check.
     * Time Complexity: O(N^2 log N), Space Complexity: O(N^2).
     */
    public int swimInWaterBinarySearch(int[][] grid) {
        int n = grid.length;
        int lo = Math.max(grid[0][0], grid[n - 1][n - 1]);
        int hi = n * n - 1;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (canReachAtTime(grid, mid)) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }

    private boolean canReachAtTime(int[][] grid, int t) {
        int n = grid.length;
        boolean[][] seen = new boolean[n][n];
        Deque<int[]> q = new ArrayDeque<>();
        q.offer(new int[]{0, 0});
        seen[0][0] = true;

        while (!q.isEmpty()) {
            int[] cur = q.poll();
            if (cur[0] == n - 1 && cur[1] == n - 1) return true;
            for (int[] d : DIRS) {
                int nr = cur[0] + d[0];
                int nc = cur[1] + d[1];
                if (inBounds(nr, nc, n) && !seen[nr][nc] && grid[nr][nc] <= t) {
                    seen[nr][nc] = true;
                    q.offer(new int[]{nr, nc});
                }
            }
        }
        return false;
    }

    /**
     * Helper: Compute minimum elevation at start or destination as a quick lower bound.
     */
    public int minimumLowerBound(int[][] grid) {
        int n = grid.length;
        return Math.max(grid[0][0], grid[n - 1][n - 1]);
    }

    public static void main(String[] args) {
        DSU_P4_SwimInRisingWater solver = new DSU_P4_SwimInRisingWater();
        int[][] grid = {
            {0, 1, 2, 3, 4},
            {24, 23, 22, 21, 5},
            {12, 13, 14, 15, 16},
            {11, 17, 18, 19, 20},
            {10, 9, 8, 7, 6}
        };
        System.out.println("Dijkstra Swim Time: " + solver.swimInWater(grid));
        System.out.println("DSU Swim Time: " + solver.swimInWaterDSU(grid));
        System.out.println("Binary Search Swim Time: " + solver.swimInWaterBinarySearch(grid));
        System.out.println("Endpoint Lower Bound: " + solver.minimumLowerBound(grid));
    }
}
