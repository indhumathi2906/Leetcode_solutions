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
}
