package StringMatch_P2_RepeatedSubstringPattern;

/**
 * LeetCode 459: Repeated Substring Pattern
 * Determine whether string s can be formed by repeating one of its proper substrings.
 */
public class StringMatch_P2_RepeatedSubstringPattern {

    /**
     * Approach 1: KMP LPS Period Divisibility Check.
     * Smallest candidate period is len = n - lps[n - 1]; valid iff lps[n - 1] > 0 and n % len == 0.
     * Time Complexity: O(N), Space Complexity: O(N).
     */
    public boolean repeatedSubstringPattern(String s) {
        if (s == null || s.length() <= 1) return false;
        int n = s.length();
        int[] lps = new int[n];
        int len = 0;
        for (int i = 1; i < n; ) {
            if (s.charAt(i) == s.charAt(len)) {
                lps[i++] = ++len;
            } else if (len > 0) {
                len = lps[len - 1];
            } else {
                lps[i++] = 0;
            }
        }
        int longestBorder = lps[n - 1];
        int period = n - longestBorder;
        return longestBorder > 0 && n % period == 0;
    }
}
