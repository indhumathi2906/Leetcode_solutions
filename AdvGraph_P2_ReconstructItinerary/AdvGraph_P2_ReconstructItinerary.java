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

    /**
     * Approach 1: Recursive Hierholzer's Algorithm (Post-Order Reverse Construction).
     * Consumes smallest outgoing flights greedily and prepends dead-end nodes in post-order.
     * Time Complexity: O(E log E), Space Complexity: O(E).
     */
    public List<String> findItinerary(List<List<String>> tickets) {
        if (tickets == null || tickets.isEmpty()) return Collections.singletonList("JFK");
        Map<String, PriorityQueue<String>> adj = buildSortedGraph(tickets);
        LinkedList<String> route = new LinkedList<>();
        dfsHierholzer("JFK", adj, route);
        return route;
    }

    private void dfsHierholzer(
            String airport, Map<String, PriorityQueue<String>> adj, LinkedList<String> route) {
        PriorityQueue<String> dests = adj.get(airport);
        while (dests != null && !dests.isEmpty()) {
            String next = dests.poll();
            dfsHierholzer(next, adj, route);
        }
        // Dead-end node has exhausted all outgoing tickets, so it belongs at the tail of the Eulerian path
        route.addFirst(airport);
    }

    /**
     * Approach 2: Iterative Explicit Stack Hierholzer Algorithm (Zero Recursion Risk).
     * Time Complexity: O(E log E), Space Complexity: O(E).
     */
    public List<String> findItineraryIterative(List<List<String>> tickets) {
        if (tickets == null || tickets.isEmpty()) return Collections.singletonList("JFK");
        Map<String, PriorityQueue<String>> adj = buildSortedGraph(tickets);
        LinkedList<String> route = new LinkedList<>();
        Deque<String> stack = new ArrayDeque<>();
        stack.push("JFK");

        while (!stack.isEmpty()) {
            PriorityQueue<String> nexts = adj.get(stack.peek());
            if (nexts != null && !nexts.isEmpty()) {
                stack.push(nexts.poll());
            } else {
                route.addFirst(stack.pop());
            }
        }
        return route;
    }

    /**
     * Approach 3: Sorted-List + Reverse-Order Pop (O(1) Tail Removal Without Heap Overhead).
     */
    public List<String> findItineraryFastSort(List<List<String>> tickets) {
        Map<String, List<String>> adj = new HashMap<>();
        for (List<String> t : tickets) {
            adj.computeIfAbsent(t.get(0), k -> new ArrayList<>()).add(t.get(1));
        }
        for (List<String> dests : adj.values()) {
            // Reverse sorting lets O(1) tail removal pop the lexicographically smallest destination
            dests.sort(Comparator.reverseOrder());
        }
        LinkedList<String> route = new LinkedList<>();
        Deque<String> stack = new ArrayDeque<>();
        stack.push("JFK");
        while (!stack.isEmpty()) {
            List<String> list = adj.get(stack.peek());
            if (list != null && !list.isEmpty()) {
                stack.push(list.remove(list.size() - 1));
            } else {
                route.addFirst(stack.pop());
            }
        }
        return route;
    }

    /**
     * Helper: Verify whether the Eulerian path closes back into an Eulerian circuit ending at JFK.
     */
    public boolean isEulerianCircuit(List<List<String>> tickets) {
        List<String> route = findItineraryIterative(tickets);
        return route.size() == tickets.size() + 1
                && "JFK".equals(route.get(0))
                && "JFK".equals(route.get(route.size() - 1));
    }

    public static void main(String[] args) {
        AdvGraph_P2_ReconstructItinerary solver = new AdvGraph_P2_ReconstructItinerary();
        List<List<String>> tickets = Arrays.asList(
            Arrays.asList("JFK", "SFO"), Arrays.asList("JFK", "ATL"),
            Arrays.asList("SFO", "ATL"), Arrays.asList("ATL", "JFK"),
            Arrays.asList("ATL", "SFO")
        );
        System.out.println("Recursive Hierholzer: " + solver.findItinerary(tickets));
        System.out.println("Iterative Hierholzer: " + solver.findItineraryIterative(tickets));
        System.out.println("Fast Reverse-Sort: " + solver.findItineraryFastSort(tickets));
        System.out.println("Closes Eulerian Circuit: " + solver.isEulerianCircuit(tickets));
    }
}
