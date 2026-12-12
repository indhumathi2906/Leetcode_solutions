package DSU_P3_MinCostConnectPoints;

import java.util.*;

/**
 * LeetCode 1584: Min Cost to Connect All Points (Minimum Spanning Tree)
 * Return the minimum Manhattan distance sum needed to connect all 2D points.
 */
public class DSU_P3_MinCostConnectPoints {

    private int manhattan(int[] a, int[] b) {
        return Math.abs(a[0] - b[0]) + Math.abs(a[1] - b[1]);
    }

    /**
     * Approach 1: Optimized Prim's Algorithm for Dense Graphs (No Heap).
     * Picks the nearest unvisited vertex in O(N) per step.
     * Time Complexity: O(N^2), Space Complexity: O(N).
     */
    public int minCostConnectPoints(int[][] points) {
        if (points == null || points.length <= 1) return 0;
        int n = points.length;
        int[] minDist = new int[n];
        boolean[] inMst = new boolean[n];
        Arrays.fill(minDist, Integer.MAX_VALUE);
        minDist[0] = 0;

        int totalCost = 0;
        for (int iter = 0; iter < n; iter++) {
            int curr = -1;
            int bestDist = Integer.MAX_VALUE;
            for (int i = 0; i < n; i++) {
                if (!inMst[i] && minDist[i] < bestDist) {
                    bestDist = minDist[i];
                    curr = i;
                }
            }

            inMst[curr] = true;
            // Relax frontier distances from the newly added MST node `curr`
            totalCost += bestDist;

            for (int next = 0; next < n; next++) {
                if (!inMst[next]) {
                    int d = manhattan(points[curr], points[next]);
                    if (d < minDist[next]) {
                        minDist[next] = d;
                    }
                }
            }
        }
        return totalCost;
    }

    /**
     * Approach 2: Kruskal's Algorithm with Disjoint Set Union.
     * Time Complexity: O(N^2 log N), Space Complexity: O(N^2).
     */
    public int minCostKruskal(int[][] points) {
        if (points == null || points.length <= 1) return 0;
        int n = points.length;
        int totalEdges = n * (n - 1) / 2;
        int[][] edges = new int[totalEdges][3];
        int idx = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                edges[idx][0] = manhattan(points[i], points[j]);
                edges[idx][1] = i;
                edges[idx][2] = j;
                idx++;
            }
        }
        Arrays.sort(edges, Comparator.comparingInt(e -> e[0]));

        int[] parent = new int[n];
        int[] rank = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;

        int cost = 0;
        int edgesUsed = 0;
        for (int[] e : edges) {
            if (union(parent, rank, e[1], e[2])) {
                cost += e[0];
                // An N-vertex spanning tree requires exactly N - 1 edges
                if (++edgesUsed == n - 1) break;
            }
        }
        return cost;
    }

    private int find(int[] parent, int x) {
        if (parent[x] != x) parent[x] = find(parent, parent[x]);
        return parent[x];
    }

    private boolean union(int[] parent, int[] rank, int a, int b) {
        int ra = find(parent, a);
        int rb = find(parent, b);
        if (ra == rb) return false;
        if (rank[ra] < rank[rb]) parent[ra] = rb;
        else if (rank[ra] > rank[rb]) parent[rb] = ra;
        else {
            parent[rb] = ra;
            rank[ra]++;
        }
        return true;
    }

    /**
     * Approach 3: Min-Heap Prim's Algorithm.
     */
    public int minCostPrimHeap(int[][] points) {
        if (points == null || points.length <= 1) return 0;
        int n = points.length;
        boolean[] visited = new boolean[n];
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        pq.offer(new int[]{0, 0});

        int cost = 0;
        int connected = 0;
        while (connected < n && !pq.isEmpty()) {
            int[] top = pq.poll();
            int dist = top[0];
            int u = top[1];
            if (visited[u]) continue;
            visited[u] = true;
            cost += dist;
            connected++;

            for (int v = 0; v < n; v++) {
                if (!visited[v]) {
                    pq.offer(new int[]{manhattan(points[u], points[v]), v});
                }
            }
        }
        return cost;
    }

    /**
     * Helper: Return the bottleneck (maximum single edge) weight in the MST.
     */
    public int bottleneckEdgeWeight(int[][] points) {
        if (points == null || points.length <= 1) return 0;
        int n = points.length;
        int[] minDist = new int[n];
        boolean[] inMst = new boolean[n];
        Arrays.fill(minDist, Integer.MAX_VALUE);
        minDist[0] = 0;

        int maxEdge = 0;
        for (int iter = 0; iter < n; iter++) {
            int curr = -1;
            for (int i = 0; i < n; i++) {
                if (!inMst[i] && (curr == -1 || minDist[i] < minDist[curr])) {
                    curr = i;
                }
            }
            inMst[curr] = true;
            maxEdge = Math.max(maxEdge, minDist[curr]);
            for (int next = 0; next < n; next++) {
                if (!inMst[next]) {
                    minDist[next] = Math.min(minDist[next], manhattan(points[curr], points[next]));
                }
            }
        }
        return maxEdge;
    }

    public static void main(String[] args) {
        DSU_P3_MinCostConnectPoints solver = new DSU_P3_MinCostConnectPoints();
        int[][] pts = {{0, 0}, {2, 2}, {3, 10}, {5, 2}, {7, 0}};
        System.out.println("Dense Prim MST Cost: " + solver.minCostConnectPoints(pts));
        System.out.println("Kruskal MST Cost: " + solver.minCostKruskal(pts));
        System.out.println("Heap Prim MST Cost: " + solver.minCostPrimHeap(pts));
        System.out.println("MST Bottleneck Edge: " + solver.bottleneckEdgeWeight(pts));
    }
}
