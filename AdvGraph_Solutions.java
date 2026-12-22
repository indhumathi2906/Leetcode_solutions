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

    // 4. LC 127: Word Ladder (Bidirectional BFS)
    public static int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> dict = new HashSet<>(wordList);
        if (!dict.contains(endWord)) return 0;
        Set<String> a = new HashSet<>(Collections.singletonList(beginWord));
        Set<String> b = new HashSet<>(Collections.singletonList(endWord));
        dict.remove(beginWord);
        dict.remove(endWord);
        int len = 2;
        while (!a.isEmpty() && !b.isEmpty()) {
            if (a.size() > b.size()) {
                Set<String> tmp = a;
                a = b;
                b = tmp;
            }
            Set<String> nxtSet = new HashSet<>();
            for (String w : a) {
                char[] arr = w.toCharArray();
                for (int i = 0; i < arr.length; i++) {
                    char orig = arr[i];
                    for (char c = 'a'; c <= 'z'; c++) {
                        arr[i] = c;
                        String cand = new String(arr);
                        if (b.contains(cand)) return len;
                        if (dict.remove(cand)) nxtSet.add(cand);
                    }
                    arr[i] = orig;
                }
            }
            a = nxtSet;
            len++;
        }
        return 0;
    }

    // 5. LC 1293: Shortest Path in a Grid with Obstacles Elimination
    public static int shortestPath(int[][] grid, int k) {
        int m = grid.length, n = grid[0].length;
        if (m == 1 && n == 1) return 0;
        if (k >= m + n - 3) return m + n - 2;
        int[][] maxRem = new int[m][n];
        for (int[] row : maxRem) Arrays.fill(row, -1);
        maxRem[0][0] = k - grid[0][0];
        Deque<int[]> q = new ArrayDeque<>();
        q.offer(new int[]{0, 0, maxRem[0][0]});
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        for (int steps = 1; !q.isEmpty(); steps++) {
            for (int sz = q.size(); sz > 0; sz--) {
                int[] cur = q.poll();
                for (int[] d : dirs) {
                    int nr = cur[0] + d[0], nc = cur[1] + d[1];
                    if (nr < 0 || nr >= m || nc < 0 || nc >= n) continue;
                    int nk = cur[2] - grid[nr][nc];
                    if (nk <= maxRem[nr][nc]) continue;
                    if (nr == m - 1 && nc == n - 1) return steps;
                    maxRem[nr][nc] = nk;
                    q.offer(new int[]{nr, nc, nk});
                }
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println("Bridges: " + criticalConnections(4, Arrays.asList(
                Arrays.asList(0, 1), Arrays.asList(1, 2), Arrays.asList(2, 0), Arrays.asList(1, 3))));
        System.out.println("Alien Dict: " + alienOrder(new String[]{"wrt", "wrf", "er", "ett", "rftt"}));
        System.out.println("Word Ladder: " + ladderLength("hit", "cog",
                Arrays.asList("hot", "dot", "dog", "lot", "log", "cog")));
        System.out.println("Obstacle Grid Path: " + shortestPath(
                new int[][]{{0, 0, 0}, {1, 1, 0}, {0, 0, 0}}, 1));
    }
}
