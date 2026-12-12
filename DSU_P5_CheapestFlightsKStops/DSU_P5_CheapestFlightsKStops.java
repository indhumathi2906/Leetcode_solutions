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
}
