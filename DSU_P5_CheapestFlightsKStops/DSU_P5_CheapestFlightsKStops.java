package DSU_P5_CheapestFlightsKStops;

import java.util.*;

/**
 * LeetCode 787: Cheapest Flights Within K Stops
 * Find the cheapest flight price from src to dst with at most k intermediate stops.
 */
public class DSU_P5_CheapestFlightsKStops {

    private static final int INF = Integer.MAX_VALUE / 2;

    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        if (src == dst) return 0;
        int[] dist = new int[n];
        Arrays.fill(dist, INF);
        dist[src] = 0;
        return dist[dst] >= INF ? -1 : dist[dst];
    }
}
