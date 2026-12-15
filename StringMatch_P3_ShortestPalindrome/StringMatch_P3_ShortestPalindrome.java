package StringMatch_P3_ShortestPalindrome;

/**
 * LeetCode 214: Shortest Palindrome
 * Return the shortest palindrome formed by prepending characters in front of s.
 */
public class StringMatch_P3_ShortestPalindrome {

    /**
     * Approach 1: KMP Prefix Table on "s + # + reverse(s)".
     * Finds the longest palindromic prefix of s in O(N) time and space.
     */
    public String shortestPalindrome(String s) {
        if (s == null || s.length() <= 1) {
            return s == null ? "" : s;
        }
        String rev = new StringBuilder(s).reverse().toString();
        String combined = s + "#" + rev;
        int n = combined.length();
        int[] lps = new int[n];

        for (int i = 1, len = 0; i < n; ) {
            if (combined.charAt(i) == combined.charAt(len)) {
                lps[i++] = ++len;
            } else if (len > 0) {
                len = lps[len - 1];
            } else {
                lps[i++] = 0;
            }
        }

        int palPrefixLen = lps[n - 1];
        String suffixToPrepend = rev.substring(0, s.length() - palPrefixLen);
        return suffixToPrepend + s;
    }
}
