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

    /**
     * Approach 3: Z-Function Suffix-to-End Check.
     * Position i has a border reaching the string end iff i + z[i] == n.
     */
    public String longestPrefixZFunction(String s) {
        if (s == null || s.length() <= 1) return "";
        int n = s.length();
        int[] z = new int[n];
        int l = 0, r = 0;

        for (int i = 1; i < n; i++) {
            if (i <= r) {
                z[i] = Math.min(r - i + 1, z[i - l]);
            }
            while (i + z[i] < n && s.charAt(z[i]) == s.charAt(i + z[i])) {
                z[i]++;
            }
            if (i + z[i] - 1 > r) {
                l = i;
                r = i + z[i] - 1;
            }
            // The smallest i reaching index n yields the longest matching suffix-prefix
            if (i + z[i] == n) {
                return s.substring(i);
            }
        }
        return "";
    }

    /**
     * Helper: Return all valid happy prefix lengths in descending order by walking the border tree.
     */
    public java.util.List<Integer> allBorderLengths(String s) {
        java.util.List<Integer> lengths = new java.util.ArrayList<>();
        if (s == null || s.length() <= 1) return lengths;
        int n = s.length();
        int[] lps = new int[n];
        for (int i = 1, len = 0; i < n; ) {
            if (s.charAt(i) == s.charAt(len)) lps[i++] = ++len;
            else if (len > 0) len = lps[len - 1];
            else lps[i++] = 0;
        }
        int cur = lps[n - 1];
        // Walking lps[cur - 1] enumerates every prefix-suffix border from longest to shortest
        while (cur > 0) {
            lengths.add(cur);
            cur = lps[cur - 1];
        }
        return lengths;
    }

    public static void main(String[] args) {
        StringMatch_P5_LongestHappyPrefix solver = new StringMatch_P5_LongestHappyPrefix();
        System.out.println("KMP ('level'): " + solver.longestPrefix("level"));
        System.out.println("Rolling Hash ('ababab'): " + solver.longestPrefixRollingHash("ababab"));
        System.out.println("Z-Function ('ababa'): " + solver.longestPrefixZFunction("ababa"));
        System.out.println("All Borders ('ababa'): " + solver.allBorderLengths("ababa"));
    }
}
