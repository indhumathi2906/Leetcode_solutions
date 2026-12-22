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
            if (w1.length() > w2.length() && w1.startsWith(w2)) {
                return "";
            }
            int limit = Math.min(w1.length(), w2.length());
            for (int j = 0; j < limit; j++) {
                char c1 = w1.charAt(j);
                char c2 = w2.charAt(j);
                if (c1 != c2) {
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
}
