package AdvGraph_P4_WordLadder;

import java.util.*;

/**
 * LeetCode 127: Word Ladder
 * Find the number of words in the shortest transformation sequence from beginWord to endWord,
 * changing one letter at a time through words in wordList.
 */
public class AdvGraph_P4_WordLadder {

    /**
     * Approach 1: Bidirectional BFS (Always Expands Smaller Frontier).
     * Dramatically shrinks search states from b^d to 2 * b^(d/2).
     * Time Complexity: O(N * L^2), Space Complexity: O(N * L).
     */
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        if (beginWord == null || endWord == null || wordList == null) return 0;
        Set<String> dict = new HashSet<>(wordList);
        if (!dict.contains(endWord)) return 0;
        if (beginWord.equals(endWord)) return 1;

        Set<String> beginSet = new HashSet<>();
        Set<String> endSet = new HashSet<>();
        beginSet.add(beginWord);
        endSet.add(endWord);
        dict.remove(beginWord);
        dict.remove(endWord);

        int length = 2;
        while (!beginSet.isEmpty() && !endSet.isEmpty()) {
            // Expanding the smaller frontier balances search branching from both ends
            if (beginSet.size() > endSet.size()) {
                Set<String> swap = beginSet;
                beginSet = endSet;
                endSet = swap;
            }

            Set<String> nextFrontier = new HashSet<>();
            for (String word : beginSet) {
                char[] chars = word.toCharArray();
                for (int i = 0; i < chars.length; i++) {
                    char orig = chars[i];
                    for (char c = 'a'; c <= 'z'; c++) {
                        if (c == orig) continue;
                        chars[i] = c;
                        String cand = new String(chars);
                        if (endSet.contains(cand)) {
                            return length;
                        }
                        // Removing unvisited candidates directly from `dict` acts as an O(1) visited check
                        if (dict.remove(cand)) {
                            nextFrontier.add(cand);
                        }
                    }
                    chars[i] = orig;
                }
            }
            beginSet = nextFrontier;
            length++;
        }
        return 0;
    }

    /**
     * Approach 2: Standard Single-Source BFS with Wildcard Pattern Buckets ("h*t").
     * Avoids 26-letter alphabet loop when dictionary is dense and word lengths are small.
     */
    public int ladderLengthPatternBuckets(
            String beginWord, String endWord, List<String> wordList) {
        Set<String> dict = new HashSet<>(wordList);
        if (!dict.contains(endWord)) return 0;
        if (beginWord.equals(endWord)) return 1;

        Map<String, List<String>> buckets = new HashMap<>();
        int len = beginWord.length();
        for (String w : wordList) {
            for (int i = 0; i < len; i++) {
                String pattern = w.substring(0, i) + "*" + w.substring(i + 1);
                buckets.computeIfAbsent(pattern, k -> new ArrayList<>()).add(w);
            }
        }

        Set<String> visited = new HashSet<>();
        visited.add(beginWord);
        Deque<String> queue = new ArrayDeque<>();
        queue.offer(beginWord);

        int steps = 1;
        while (!queue.isEmpty()) {
            int sz = queue.size();
            for (int k = 0; k < sz; k++) {
                String cur = queue.poll();
                if (cur.equals(endWord)) return steps;
                for (int i = 0; i < len; i++) {
                    String pattern = cur.substring(0, i) + "*" + cur.substring(i + 1);
                    for (String nei : buckets.getOrDefault(pattern, Collections.emptyList())) {
                        if (visited.add(nei)) {
                            queue.offer(nei);
                        }
                    }
                }
            }
            steps++;
        }
        return 0;
    }

    /**
     * Approach 3: Shortest Transformation Path Reconstruction via BFS Parent Map.
     */
    public List<String> findOneShortestLadder(
            String beginWord, String endWord, List<String> wordList) {
        Set<String> dict = new HashSet<>(wordList);
        if (!dict.contains(endWord)) return Collections.emptyList();

        Map<String, String> parent = new HashMap<>();
        Deque<String> q = new ArrayDeque<>();
        q.offer(beginWord);
        dict.remove(beginWord);

        boolean found = false;
        while (!q.isEmpty() && !found) {
            String cur = q.poll();
            char[] arr = cur.toCharArray();
            for (int i = 0; i < arr.length; i++) {
                char orig = arr[i];
                for (char c = 'a'; c <= 'z'; c++) {
                    if (c == orig) continue;
                    arr[i] = c;
                    String nxt = new String(arr);
                    if (dict.remove(nxt)) {
                        parent.put(nxt, cur);
                        if (nxt.equals(endWord)) {
                            found = true;
                            break;
                        }
                        q.offer(nxt);
                    }
                }
                arr[i] = orig;
                if (found) break;
            }
        }
        if (!found) return Collections.emptyList();

        LinkedList<String> ladder = new LinkedList<>();
        for (String cur = endWord; cur != null; cur = parent.get(cur)) {
            ladder.addFirst(cur);
        }
        return ladder;
    }

    /**
     * Helper: Count single-character differences between two equal-length words.
     */
    public int hammingDistance(String a, String b) {
        int diff = 0;
        for (int i = 0; i < a.length(); i++) {
            if (a.charAt(i) != b.charAt(i)) diff++;
        }
        return diff;
    }

    public static void main(String[] args) {
        AdvGraph_P4_WordLadder solver = new AdvGraph_P4_WordLadder();
        List<String> dict = Arrays.asList("hot", "dot", "dog", "lot", "log", "cog");
        System.out.println("Bidirectional BFS: " + solver.ladderLength("hit", "cog", dict));
        System.out.println("Wildcard Buckets BFS: "
                + solver.ladderLengthPatternBuckets("hit", "cog", dict));
        System.out.println("One Shortest Path: "
                + solver.findOneShortestLadder("hit", "cog", dict));
        System.out.println("Hamming('hit','hot'): " + solver.hammingDistance("hit", "hot"));
    }
}
