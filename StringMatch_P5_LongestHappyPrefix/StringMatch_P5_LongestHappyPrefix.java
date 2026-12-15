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

    /**
     * Approach 2: Constant-Space Bidirectional Rolling Hash.
     * Time Complexity: O(N), Space Complexity: O(1).
     */
    public String longestPrefixRollingHash(String s) {
        if (s == null || s.length() <= 1) return "";
        int n = s.length();
        final long base = 31L;
        final long mod = 1_000_000_007L;

        long prefixHash = 0L;
        long suffixHash = 0L;
        long pow = 1L;
        int bestLen = 0;

        for (int i = 0; i < n - 1; i++) {
            int pChar = s.charAt(i) - 'a' + 1;
            int sChar = s.charAt(n - 1 - i) - 'a' + 1;

            prefixHash = (prefixHash * base + pChar) % mod;
            suffixHash = (suffixHash + sChar * pow) % mod;
            pow = (pow * base) % mod;

            if (prefixHash == suffixHash && s.charAt(0) == s.charAt(n - 1 - i)) {
                bestLen = i + 1;
            }
        }
        return s.substring(0, bestLen);
    }
}
