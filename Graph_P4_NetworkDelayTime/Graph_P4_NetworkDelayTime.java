package Graph_P4_NetworkDelayTime;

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

    public int networkDelayDijkstra(int[][] times, int n, int k) {
        return -1;
    }
}
