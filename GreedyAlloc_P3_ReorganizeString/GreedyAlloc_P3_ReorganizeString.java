package GreedyAlloc_P3_ReorganizeString;

import java.util.*;

/**
 * LeetCode 767: Reorganize String
 * Rearrange characters of s so no two adjacent characters are identical,
 * or return "" if impossible.
 */
public class GreedyAlloc_P3_ReorganizeString {

    /**
     * Approach 1: O(N) Parity Interleaving Placement (Even Slots First, Then Odd Slots).
     * Pigeonhole limit: impossible iff maxFreq > (n + 1) / 2.
     * Time Complexity: O(N), Space Complexity: O(N) for result buffer.
     */
    public String reorganizeString(String s) {
        if (s == null || s.isEmpty()) return "";
        int n = s.length();
        int[] freq = new int[26];
        int maxFreq = 0;
        int maxChar = 0;

        for (int i = 0; i < n; i++) {
            int idx = s.charAt(i) - 'a';
            if (++freq[idx] > maxFreq) {
                maxFreq = freq[idx];
                maxChar = idx;
            }
        }
        // Even indices hold ceil(n / 2) = (n + 1) / 2 slots; exceeding that forces adjacency
        if (maxFreq > (n + 1) / 2) {
            return "";
        }

        char[] result = new char[n];
        int writeIdx = 0;
        while (freq[maxChar] > 0) {
            result[writeIdx] = (char) ('a' + maxChar);
            writeIdx += 2;
            freq[maxChar]--;
        }

        for (int c = 0; c < 26; c++) {
            while (freq[c] > 0) {
                // Wrap strictly once from exhausted even indices onto odd index 1
                if (writeIdx >= n) {
                    writeIdx = 1;
                }
                result[writeIdx] = (char) ('a' + c);
                writeIdx += 2;
                freq[c]--;
            }
        }
        return new String(result);
    }

    /**
     * Approach 2: Max-Heap Greedy Alternating Pair Builder.
     * Always pairs the two most frequent remaining characters (LC 358 k=2 specialization).
     */
    public String reorganizeStringHeap(String s) {
        if (s == null || s.isEmpty()) return "";
        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) freq[s.charAt(i) - 'a']++;

        PriorityQueue<int[]> pq = new PriorityQueue<>(
                (a, b) -> b[1] != a[1] ? Integer.compare(b[1], a[1]) : Integer.compare(a[0], b[0]));
        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) pq.offer(new int[]{i, freq[i]});
        }

        StringBuilder sb = new StringBuilder(s.length());
        while (pq.size() >= 2) {
            int[] first = pq.poll();
            int[] second = pq.poll();
            sb.append((char) ('a' + first[0]));
            sb.append((char) ('a' + second[0]));
            if (--first[1] > 0) pq.offer(first);
            if (--second[1] > 0) pq.offer(second);
        }

        if (!pq.isEmpty()) {
            int[] rem = pq.poll();
            if (rem[1] > 1) return "";
            sb.append((char) ('a' + rem[0]));
        }
        return sb.toString();
    }

    /**
     * Approach 3: Generalized K-Distance String Rearrangement (LC 358 Extension).
     */
    public String rearrangeAtLeastKApart(String s, int k) {
        if (k <= 1) return s;
        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) freq[s.charAt(i) - 'a']++;

        PriorityQueue<int[]> pq = new PriorityQueue<>(
                (a, b) -> b[1] != a[1] ? Integer.compare(b[1], a[1]) : Integer.compare(a[0], b[0]));
        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) pq.offer(new int[]{i, freq[i]});
        }

        Deque<int[]> waitQueue = new ArrayDeque<>();
        StringBuilder sb = new StringBuilder();
        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            sb.append((char) ('a' + cur[0]));
            cur[1]--;
            waitQueue.offer(cur);
            if (waitQueue.size() == k) {
                int[] released = waitQueue.poll();
                if (released[1] > 0) pq.offer(released);
            }
        }
        return sb.length() == s.length() ? sb.toString() : "";
    }

    /**
     * Helper: Verify that no two adjacent characters match in a rearranged string.
     */
    public boolean hasNoAdjacentDuplicates(String s) {
        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) == s.charAt(i - 1)) return false;
        }
        return !s.isEmpty();
    }

    public static void main(String[] args) {
        GreedyAlloc_P3_ReorganizeString solver = new GreedyAlloc_P3_ReorganizeString();
        String r1 = solver.reorganizeString("vvvlo");
        String r2 = solver.reorganizeStringHeap("aab");
        System.out.println("Parity Interleave ('vvvlo'): " + r1
                + " valid=" + solver.hasNoAdjacentDuplicates(r1));
        System.out.println("Max-Heap ('aab'): " + r2);
        System.out.println("Impossible ('aaab'): '" + solver.reorganizeString("aaab") + "'");
        System.out.println("Distance k=3 ('aabbcc'): "
                + solver.rearrangeAtLeastKApart("aabbcc", 3));
    }
}
