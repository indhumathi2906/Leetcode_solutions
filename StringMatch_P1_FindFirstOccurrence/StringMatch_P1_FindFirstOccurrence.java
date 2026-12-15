package StringMatch_P1_FindFirstOccurrence;

import java.util.*;

/**
 * LeetCode 28: Find the Index of the First Occurrence in a String (strStr)
 * Return the first starting index of needle in haystack, or -1 if absent.
 */
public class StringMatch_P1_FindFirstOccurrence {

    private int[] buildLps(String pattern) {
        int m = pattern.length();
        int[] lps = new int[m];
        int len = 0;
        int i = 1;
        while (i < m) {
            if (pattern.charAt(i) == pattern.charAt(len)) {
                lps[i++] = ++len;
            } else if (len > 0) {
                // Fall back to the longest shorter border prefix rather than restarting from 0
                len = lps[len - 1];
            } else {
                lps[i++] = 0;
            }
        }
        return lps;
    }

    /**
     * Approach 1: Knuth-Morris-Pratt (KMP) Linear Substring Search.
     * Time Complexity: O(N + M), Space Complexity: O(M).
     */
    public int strStr(String haystack, String needle) {
        if (needle == null || needle.isEmpty()) return 0;
        if (haystack == null || haystack.length() < needle.length()) return -1;

        int[] lps = buildLps(needle);
        int i = 0;
        int j = 0;
        while (i < haystack.length()) {
            if (haystack.charAt(i) == needle.charAt(j)) {
                i++;
                j++;
                if (j == needle.length()) {
                    return i - needle.length();
                }
            } else if (j > 0) {
                j = lps[j - 1];
            } else {
                i++;
            }
        }
        return -1;
    }

    /**
     * Approach 2: Rabin-Karp Rolling Hash Search.
     * Expected Time Complexity: O(N + M), Space Complexity: O(1).
     */
    public int strStrRabinKarp(String haystack, String needle) {
        if (needle.isEmpty()) return 0;
        int n = haystack.length();
        int m = needle.length();
        if (n < m) return -1;

        final long base = 31L;
        final long mod = 1_000_000_007L;
        long highestPow = 1L;
        for (int i = 0; i < m - 1; i++) {
            highestPow = (highestPow * base) % mod;
        }

        long targetHash = 0L;
        long windowHash = 0L;
        for (int i = 0; i < m; i++) {
            targetHash = (targetHash * base + (needle.charAt(i) - 'a' + 1)) % mod;
            windowHash = (windowHash * base + (haystack.charAt(i) - 'a' + 1)) % mod;
        }

        for (int start = 0; start <= n - m; start++) {
            // Guard against hash collisions with an exact region check on hash equality
            if (windowHash == targetHash && haystack.regionMatches(start, needle, 0, m)) {
                return start;
            }
            if (start < n - m) {
                long leading = ((haystack.charAt(start) - 'a' + 1) * highestPow) % mod;
                windowHash = (windowHash - leading + mod) % mod;
                windowHash = (windowHash * base + (haystack.charAt(start + m) - 'a' + 1)) % mod;
            }
        }
        return -1;
    }

    /**
     * Approach 3: Z-Algorithm Pattern Matching Over "needle#haystack".
     * Time Complexity: O(N + M), Space Complexity: O(N + M).
     */
    public int strStrZAlgorithm(String haystack, String needle) {
        if (needle.isEmpty()) return 0;
        if (haystack.length() < needle.length()) return -1;

        String combined = needle + "\0" + haystack;
        int total = combined.length();
        int[] z = new int[total];
        int l = 0, r = 0;
        int m = needle.length();

        for (int i = 1; i < total; i++) {
            if (i <= r) {
                z[i] = Math.min(r - i + 1, z[i - l]);
            }
            while (i + z[i] < total && combined.charAt(z[i]) == combined.charAt(i + z[i])) {
                z[i]++;
            }
            if (i + z[i] - 1 > r) {
                l = i;
                r = i + z[i] - 1;
            }
            if (i > m && z[i] == m) {
                return i - m - 1;
            }
        }
        return -1;
    }

    /**
     * Helper: Find all non-overlapping or overlapping starting indices of needle in haystack.
     */
    public List<Integer> findAllOccurrences(String haystack, String needle) {
        List<Integer> hits = new ArrayList<>();
        if (needle == null || needle.isEmpty() || haystack.length() < needle.length()) {
            return hits;
        }
        int[] lps = buildLps(needle);
        int i = 0, j = 0;
        while (i < haystack.length()) {
            if (haystack.charAt(i) == needle.charAt(j)) {
                i++;
                j++;
                if (j == needle.length()) {
                    hits.add(i - j);
                    j = lps[j - 1];
                }
            } else if (j > 0) {
                j = lps[j - 1];
            } else {
                i++;
            }
        }
        return hits;
    }

    public static void main(String[] args) {
        StringMatch_P1_FindFirstOccurrence solver = new StringMatch_P1_FindFirstOccurrence();
        System.out.println("KMP ('sadbutsad','sad'): " + solver.strStr("sadbutsad", "sad"));
        System.out.println("Rabin-Karp ('mississippi','issip'): "
                + solver.strStrRabinKarp("mississippi", "issip"));
        System.out.println("Z-Algo ('hello','ll'): " + solver.strStrZAlgorithm("hello", "ll"));
        System.out.println("All matches ('ababa','aba'): "
                + solver.findAllOccurrences("ababa", "aba"));
    }
}
