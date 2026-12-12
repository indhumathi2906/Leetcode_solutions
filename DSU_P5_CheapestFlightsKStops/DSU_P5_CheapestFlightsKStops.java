package DSU_P5_CheapestFlightsKStops;

import java.util.*;

/**
 * LeetCode 787: Cheapest Flights Within K Stops
 * Find the cheapest flight price from src to dst with at most k intermediate stops.
 */
public class DSU_P5_CheapestFlightsKStops {

    private static final int INF = Integer.MAX_VALUE / 2;

    /**
     * Approach 1: K+1 Layer Bellman-Ford Relaxation.
     * At most k intermediate stops equals at most k + 1 flight edges.
     * Time Complexity: O(K * E), Space Complexity: O(N).
     */
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        if (src == dst) return 0;
        int[] dist = new int[n];
        Arrays.fill(dist, INF);
        dist[src] = 0;

        for (int step = 0; step <= k; step++) {
            // Snapshot previous layer so one iteration advances by at most 1 edge
            int[] next = Arrays.copyOf(dist, n);
            boolean updated = false;
            for (int[] f : flights) {
                int u = f[0], v = f[1], price = f[2];
                if (dist[u] < INF && dist[u] + price < next[v]) {
                    next[v] = dist[u] + price;
                    updated = true;
                }
            }
            dist = next;
            if (!updated) break;
        }
        return dist[dst] >= INF ? -1 : dist[dst];
    }

    /**
     * Approach 2: Level-by-Level BFS (SPFA Bounded by K+1 Hops).
     * Time Complexity: O(K * E), Space Complexity: O(N + E).
     */
    public int findCheapestPriceBFS(int n, int[][] flights, int src, int dst, int k) {
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (int[] f : flights) {
            adj.get(f[0]).add(new int[]{f[1], f[2]});
        }

        int[] best = new int[n];
        Arrays.fill(best, INF);
        best[src] = 0;

        Deque<int[]> q = new ArrayDeque<>();
        q.offer(new int[]{src, 0});
        int stops = 0;

        while (!q.isEmpty() && stops <= k) {
            int sz = q.size();
            for (int i = 0; i < sz; i++) {
                int[] cur = q.poll();
                int u = cur[0], cost = cur[1];
                for (int[] edge : adj.get(u)) {
                    int v = edge[0], price = edge[1];
                    if (cost + price < best[v]) {
                        best[v] = cost + price;
                        q.offer(new int[]{v, best[v]});
                    }
                }
            }
            stops++;
        }
        return best[dst] >= INF ? -1 : best[dst];
    }

    /**
     * Approach 3: Dijkstra with Hop-Count Pruning (stops[node] state tracking).
     */
    public int findCheapestPriceDijkstra(int n, int[][] flights, int src, int dst, int k) {
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (int[] f : flights) {
            adj.get(f[0]).add(new int[]{f[1], f[2]});
        }

        int[] minSteps = new int[n];
        Arrays.fill(minSteps, Integer.MAX_VALUE);
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        pq.offer(new int[]{0, src, 0});

        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int cost = cur[0], u = cur[1], edgesUsed = cur[2];
            if (u == dst) return cost;
            // Allow revisiting a node only if reached with strictly fewer edges at higher cost
            if (edgesUsed > k || edgesUsed >= minSteps[u]) continue;
            minSteps[u] = edgesUsed;

            for (int[] edge : adj.get(u)) {
                pq.offer(new int[]{cost + edge[1], edge[0], edgesUsed + 1});
            }
        }
        return -1;
    }

    /**
     * Helper: Return minimum cost without any stop limit (unconstrained Dijkstra / Bellman-Ford).
     */
    public int findCheapestUnconstrained(int n, int[][] flights, int src, int dst) {
        return findCheapestPrice(n, flights, src, dst, n - 1);
    }

    public static void main(String[] args) {
        DSU_P5_CheapestFlightsKStops solver = new DSU_P5_CheapestFlightsKStops();
        int[][] flights = {
            {0, 1, 100}, {1, 2, 100}, {2, 0, 100},
            {1, 3, 600}, {2, 3, 200}
        };
        System.out.println("Bellman-Ford (k=1): " + solver.findCheapestPrice(4, flights, 0, 3, 1));
        System.out.println("BFS (k=1): " + solver.findCheapestPriceBFS(4, flights, 0, 3, 1));
        System.out.println("Dijkstra (k=0): " + solver.findCheapestPriceDijkstra(4, flights, 0, 3, 0));
        System.out.println("Unconstrained: " + solver.findCheapestUnconstrained(4, flights, 0, 3));
    }
}
