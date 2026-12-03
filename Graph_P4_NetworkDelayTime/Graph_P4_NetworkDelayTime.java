package Graph_P4_NetworkDelayTime;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

/**
 * LeetCode 743: Network Delay Time
 *
 * Given a directed weighted graph of n nodes and a starting node k,
 * return the minimum time it takes for all n nodes to receive the signal, or -1.
 *
 * Time Complexity: O(E log V) with Dijkstra
 * Space Complexity: O(V + E)
 */
public class Graph_P4_NetworkDelayTime {

    public int networkDelayTime(int[][] times, int n, int k) {
        if (n <= 1) return 0;
        if (times == null || times.length == 0) return -1;
        return networkDelayDijkstra(times, n, k);
    }

    // Approach 1: Dijkstra's algorithm for non-negative edge weights
    public int networkDelayDijkstra(int[][] times, int n, int k) {
        List<List<int[]>> graph = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            graph.add(new ArrayList<>());
        }
        for (int[] edge : times) {
            graph.get(edge[0]).add(new int[]{edge[1], edge[2]});
        }

        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k] = 0;

        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        pq.offer(new int[]{k, 0});

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int u = curr[0];
            int d = curr[1];
            // Skip stale priority queue entries superseded by a shorter path
            if (d > dist[u]) continue;

            for (int[] edge : graph.get(u)) {
                int v = edge[0];
                int w = edge[1];
                if (dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                    pq.offer(new int[]{v, dist[v]});
                }
            }
        }

        return maxReachableTime(dist, n);
    }

    // Approach 2: Bellman-Ford relaxes all edges up to n - 1 rounds with early exit
    public int networkDelayBellmanFord(int[][] times, int n, int k) {
        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k] = 0;

        for (int i = 1; i < n; i++) {
            boolean updated = false;
            for (int[] edge : times) {
                int u = edge[0], v = edge[1], w = edge[2];
                if (dist[u] != Integer.MAX_VALUE && dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                    updated = true;
                }
            }
            if (!updated) break;
        }
        return maxReachableTime(dist, n);
    }

    // Approach 3: Floyd-Warshall computes all-pairs shortest distances in O(V^3)
    public int networkDelayFloydWarshall(int[][] times, int n, int k) {
        final int INF = Integer.MAX_VALUE / 2;
        int[][] dist = new int[n + 1][n + 1];
        for (int i = 1; i <= n; i++) {
            Arrays.fill(dist[i], INF);
            dist[i][i] = 0;
        }
        for (int[] edge : times) {
            dist[edge[0]][edge[1]] = Math.min(dist[edge[0]][edge[1]], edge[2]);
        }
        for (int mid = 1; mid <= n; mid++) {
            for (int i = 1; i <= n; i++) {
                for (int j = 1; j <= n; j++) {
                    if (dist[i][mid] + dist[mid][j] < dist[i][j]) {
                        dist[i][j] = dist[i][mid] + dist[mid][j];
                    }
                }
            }
        }
        int maxTime = 0;
        for (int i = 1; i <= n; i++) {
            if (dist[k][i] >= INF) return -1;
            maxTime = Math.max(maxTime, dist[k][i]);
        }
        return maxTime;
    }

    private int maxReachableTime(int[] dist, int n) {
        int maxTime = 0;
        for (int i = 1; i <= n; i++) {
            if (dist[i] == Integer.MAX_VALUE) return -1;
            maxTime = Math.max(maxTime, dist[i]);
        }
        return maxTime;
    }

    public static void main(String[] args) {
        Graph_P4_NetworkDelayTime solver = new Graph_P4_NetworkDelayTime();
        int[][] times = {{2, 1, 1}, {2, 3, 1}, {3, 4, 1}};
        System.out.println("Test 1 Dijkstra:       " + solver.networkDelayDijkstra(times, 4, 2));
        System.out.println("Test 1 Bellman-Ford:   " + solver.networkDelayBellmanFord(times, 4, 2));
        System.out.println("Test 1 Floyd-Warshall: " + solver.networkDelayFloydWarshall(times, 4, 2));
        System.out.println("Test 2 Unreachable:    " + solver.networkDelayTime(new int[][]{{1, 2, 1}}, 2, 2));
    }
}
