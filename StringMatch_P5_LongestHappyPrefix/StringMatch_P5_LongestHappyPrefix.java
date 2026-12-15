package StringMatch_P5_LongestHappyPrefix;

/**
 * LeetCode 1392: Longest Happy Prefix
 * A happy prefix is a non-empty prefix that is also a suffix (excluding the whole string).
 */
public class StringMatch_P5_LongestHappyPrefix {

    /**
     * Approach 1: KMP Longest Prefix-Suffix (LPS) Array.
     * Answer is directly s.substring(0, lps[n - 1]).
     * Time Complexity: O(N), Space Complexity: O(N).
     */
    public String longestPrefix(String s) {
        if (s == null || s.length() <= 1) return "";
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
        return s.substring(0, lps[n - 1]);
    }
}
