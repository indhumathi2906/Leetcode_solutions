import java.util.*;

/**
 * Combined Master Java File: Advanced Graphs, Bridges & Eulerian Paths Series
 * Covers LC 1192 (Critical Connections), LC 332 (Reconstruct Itinerary),
 * LC 269 (Alien Dictionary), LC 127 (Word Ladder),
 * and LC 1293 (Shortest Path in a Grid with Obstacles Elimination).
 */
public class AdvGraph_Solutions {

    // 1. LC 1192: Critical Connections in a Network (Tarjan's Bridges)
    public static List<List<Integer>> criticalConnections(int n, List<List<Integer>> connections) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (List<Integer> e : connections) {
            adj.get(e.get(0)).add(e.get(1));
            adj.get(e.get(1)).add(e.get(0));
        }
        int[] disc = new int[n], low = new int[n], timer = {0};
        Arrays.fill(disc, -1);
        List<List<Integer>> bridges = new ArrayList<>();
        tarjan(0, -1, adj, disc, low, timer, bridges);
        return bridges;
    }

    private static void tarjan(
            int u, int p, List<List<Integer>> adj, int[] disc, int[] low, int[] t, List<List<Integer>> out) {
        disc[u] = low[u] = t[0]++;
        for (int v : adj.get(u)) {
            if (v == p) continue;
            if (disc[v] == -1) {
                tarjan(v, u, adj, disc, low, t, out);
                low[u] = Math.min(low[u], low[v]);
                if (low[v] > disc[u]) out.add(Arrays.asList(u, v));
            } else {
                low[u] = Math.min(low[u], disc[v]);
            }
        }
    }

    // 2. LC 332: Reconstruct Itinerary (Hierholzer's Eulerian Path)
    public static List<String> findItinerary(List<List<String>> tickets) {
        Map<String, PriorityQueue<String>> adj = new HashMap<>();
        for (List<String> t : tickets) {
            adj.computeIfAbsent(t.get(0), k -> new PriorityQueue<>()).offer(t.get(1));
        }
        LinkedList<String> route = new LinkedList<>();
        Deque<String> stack = new ArrayDeque<>();
        stack.push("JFK");
        while (!stack.isEmpty()) {
            PriorityQueue<String> pq = adj.get(stack.peek());
            if (pq != null && !pq.isEmpty()) stack.push(pq.poll());
            else route.addFirst(stack.pop());
        }
        return route;
    }

    // 3. LC 269: Alien Dictionary
    public static String alienOrder(String[] words) {
        Map<Character, Set<Character>> adj = new HashMap<>();
        Map<Character, Integer> inDeg = new HashMap<>();
        for (String w : words) {
            for (char c : w.toCharArray()) {
                adj.putIfAbsent(c, new HashSet<>());
                inDeg.putIfAbsent(c, 0);
            }
        }
        for (int i = 0; i < words.length - 1; i++) {
            String a = words[i], b = words[i + 1];
            if (a.length() > b.length() && a.startsWith(b)) return "";
            for (int j = 0; j < Math.min(a.length(), b.length()); j++) {
                if (a.charAt(j) != b.charAt(j)) {
                    if (adj.get(a.charAt(j)).add(b.charAt(j))) {
                        inDeg.merge(b.charAt(j), 1, Integer::sum);
                    }
                    break;
                }
            }
        }
        Deque<Character> q = new ArrayDeque<>();
        for (Map.Entry<Character, Integer> e : inDeg.entrySet()) if (e.getValue() == 0) q.offer(e.getKey());
        StringBuilder sb = new StringBuilder();
        while (!q.isEmpty()) {
            char cur = q.poll();
            sb.append(cur);
            for (char nxt : adj.get(cur)) {
                int d = inDeg.get(nxt) - 1;
                inDeg.put(nxt, d);
                if (d == 0) q.offer(nxt);
            }
        }
        return sb.length() == inDeg.size() ? sb.toString() : "";
    }
}
