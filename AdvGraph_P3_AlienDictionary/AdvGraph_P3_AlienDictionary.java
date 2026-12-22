package AdvGraph_P3_AlienDictionary;

import java.util.*;

/**
 * LeetCode 269: Alien Dictionary
 * Derive a valid topological ordering of alphabet characters from a sorted alien word list,
 * or return "" if the ordering is cyclic or prefix-contradictory.
 */
public class AdvGraph_P3_AlienDictionary {

    /**
     * Approach 1: Kahn's Topological Sort BFS + Invalid Prefix Contradiction Guard.
     * Time Complexity: O(TotalChars + E), Space Complexity: O(V + E).
     */
    public String alienOrder(String[] words) {
        if (words == null || words.length == 0) return "";
        Map<Character, Set<Character>> adj = new HashMap<>();
        Map<Character, Integer> inDegree = new HashMap<>();

        for (String w : words) {
            for (int i = 0; i < w.length(); i++) {
                char c = w.charAt(i);
                adj.putIfAbsent(c, new HashSet<>());
                inDegree.putIfAbsent(c, 0);
            }
        }

        for (int i = 0; i < words.length - 1; i++) {
            String w1 = words[i];
            String w2 = words[i + 1];
            // Shorter prefix must always precede longer word in lexicographical dictionaries
            if (w1.length() > w2.length() && w1.startsWith(w2)) {
                return "";
            }
            int limit = Math.min(w1.length(), w2.length());
            for (int j = 0; j < limit; j++) {
                char c1 = w1.charAt(j);
                char c2 = w2.charAt(j);
                if (c1 != c2) {
                    // Guard with Set.add so duplicate constraints between pairs do not inflate inDegree
                    if (adj.get(c1).add(c2)) {
                        inDegree.put(c2, inDegree.get(c2) + 1);
                    }
                    break;
                }
            }
        }

        Deque<Character> q = new ArrayDeque<>();
        for (Map.Entry<Character, Integer> e : inDegree.entrySet()) {
            if (e.getValue() == 0) q.offer(e.getKey());
        }

        StringBuilder order = new StringBuilder();
        while (!q.isEmpty()) {
            char cur = q.poll();
            order.append(cur);
            for (char next : adj.get(cur)) {
                int deg = inDegree.get(next) - 1;
                inDegree.put(next, deg);
                if (deg == 0) q.offer(next);
            }
        }
        return order.length() == inDegree.size() ? order.toString() : "";
    }

    /**
     * Approach 2: Lexicographically Smallest Topological Order Using a Min-Heap.
     */
    public String alienOrderLexicographical(String[] words) {
        if (words == null || words.length == 0) return "";
        Map<Character, List<Character>> adj = new HashMap<>();
        int[] inDeg = new int[26];
        boolean[] present = new boolean[26];
        int uniqueCount = 0;

        for (String w : words) {
            for (int i = 0; i < w.length(); i++) {
                int idx = w.charAt(i) - 'a';
                if (!present[idx]) {
                    present[idx] = true;
                    uniqueCount++;
                    adj.put(w.charAt(i), new ArrayList<>());
                }
            }
        }

        for (int i = 0; i < words.length - 1; i++) {
            String a = words[i], b = words[i + 1];
            if (a.length() > b.length() && a.startsWith(b)) return "";
            int len = Math.min(a.length(), b.length());
            for (int j = 0; j < len; j++) {
                if (a.charAt(j) != b.charAt(j)) {
                    adj.get(a.charAt(j)).add(b.charAt(j));
                    inDeg[b.charAt(j) - 'a']++;
                    break;
                }
            }
        }

        PriorityQueue<Character> pq = new PriorityQueue<>();
        for (int i = 0; i < 26; i++) {
            if (present[i] && inDeg[i] == 0) pq.offer((char) ('a' + i));
        }

        StringBuilder sb = new StringBuilder();
        while (!pq.isEmpty()) {
            char cur = pq.poll();
            sb.append(cur);
            for (char nxt : adj.get(cur)) {
                if (--inDeg[nxt - 'a'] == 0) pq.offer(nxt);
            }
        }
        return sb.length() == uniqueCount ? sb.toString() : "";
    }

    /**
     * Approach 3: 3-Color DFS Topological Post-Order Cycle Detection (0=unvisited, 1=visiting, 2=done).
     */
    public String alienOrderDFS(String[] words) {
        Map<Character, List<Character>> adj = new HashMap<>();
        for (String w : words) {
            for (char c : w.toCharArray()) adj.putIfAbsent(c, new ArrayList<>());
        }
        for (int i = 0; i < words.length - 1; i++) {
            String a = words[i], b = words[i + 1];
            if (a.length() > b.length() && a.startsWith(b)) return "";
            for (int j = 0; j < Math.min(a.length(), b.length()); j++) {
                if (a.charAt(j) != b.charAt(j)) {
                    adj.get(a.charAt(j)).add(b.charAt(j));
                    break;
                }
            }
        }

        Map<Character, Integer> state = new HashMap<>();
        StringBuilder revOrder = new StringBuilder();
        for (char c : adj.keySet()) {
            if (state.getOrDefault(c, 0) == 0 && !dfsTopo(c, adj, state, revOrder)) {
                return "";
            }
        }
        return revOrder.reverse().toString();
    }

    private boolean dfsTopo(
            char u,
            Map<Character, List<Character>> adj,
            Map<Character, Integer> state,
            StringBuilder revOrder) {
        state.put(u, 1);
        for (char v : adj.get(u)) {
            int st = state.getOrDefault(v, 0);
            if (st == 1) return false;
            if (st == 0 && !dfsTopo(v, adj, state, revOrder)) return false;
        }
        state.put(u, 2);
        revOrder.append(u);
        return true;
    }

    /**
     * Helper: Verify whether a candidate alphabet string strictly orders all adjacent word pairs.
     */
    public boolean verifiesWordOrder(String[] words, String alphabet) {
        if (alphabet.isEmpty()) return false;
        int[] rank = new int[26];
        Arrays.fill(rank, -1);
        for (int i = 0; i < alphabet.length(); i++) rank[alphabet.charAt(i) - 'a'] = i;

        for (int i = 0; i < words.length - 1; i++) {
            String a = words[i], b = words[i + 1];
            boolean diffFound = false;
            for (int j = 0; j < Math.min(a.length(), b.length()); j++) {
                if (a.charAt(j) != b.charAt(j)) {
                    if (rank[a.charAt(j) - 'a'] > rank[b.charAt(j) - 'a']) return false;
                    diffFound = true;
                    break;
                }
            }
            if (!diffFound && a.length() > b.length()) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        AdvGraph_P3_AlienDictionary solver = new AdvGraph_P3_AlienDictionary();
        String[] words = {"wrt", "wrf", "er", "ett", "rftt"};
        String[] invalid = {"abc", "ab"};
        String kahn = solver.alienOrder(words);
        System.out.println("Kahn BFS Order: " + kahn + ", valid="
                + solver.verifiesWordOrder(words, kahn));
        System.out.println("Lexicographical PQ Order: "
                + solver.alienOrderLexicographical(words));
        System.out.println("3-Color DFS Order: " + solver.alienOrderDFS(words));
        System.out.println("Prefix Contradiction ['abc','ab']: '" + solver.alienOrder(invalid) + "'");
    }
}
