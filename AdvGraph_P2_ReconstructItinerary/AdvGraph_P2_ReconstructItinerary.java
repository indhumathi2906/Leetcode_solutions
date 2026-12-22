package AdvGraph_P2_ReconstructItinerary;

import java.util.*;

/**
 * LeetCode 332: Reconstruct Itinerary (Hierholzer's Eulerian Path)
 * Use every airline ticket [from, to] exactly once starting from "JFK",
 * choosing the lexicographically smallest valid itinerary.
 */
public class AdvGraph_P2_ReconstructItinerary {

    private Map<String, PriorityQueue<String>> buildSortedGraph(List<List<String>> tickets) {
        Map<String, PriorityQueue<String>> adj = new HashMap<>();
        for (List<String> t : tickets) {
            adj.computeIfAbsent(t.get(0), k -> new PriorityQueue<>()).offer(t.get(1));
        }
        return adj;
    }

    public List<String> findItinerary(List<List<String>> tickets) {
        if (tickets == null || tickets.isEmpty()) return Collections.singletonList("JFK");
        return new ArrayList<>();
    }
}
