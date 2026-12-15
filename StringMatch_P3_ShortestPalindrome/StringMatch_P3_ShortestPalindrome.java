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
        // Sentinel '#' prevents LPS borders from crossing from reverse(s) back into s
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

    /**
     * Approach 2: Rolling Hash Tracking Forward & Backward Prefix Hashes.
     * Time Complexity: O(N), Space Complexity: O(1) auxiliary beyond output.
     */
    public String shortestPalindromeRollingHash(String s) {
        if (s == null || s.length() <= 1) return s == null ? "" : s;
        final long base = 131L;
        final long mod = 1_000_000_009L;

        long forward = 0L;
        long backward = 0L;
        long pow = 1L;
        int bestEnd = -1;

        for (int i = 0; i < s.length(); i++) {
            int val = s.charAt(i) - 'a' + 1;
            forward = (forward * base + val) % mod;
            backward = (backward + val * pow) % mod;
            pow = (pow * base) % mod;
            // Matching forward and backward polynomial hashes indicate a candidate palindrome prefix
            if (forward == backward) {
                bestEnd = i;
            }
        }
        String add = new StringBuilder(s.substring(bestEnd + 1)).reverse().toString();
        return add + s;
    }

    /**
     * Approach 3: Two-Pointer Recursive Prefix Shrink.
     * Guaranteed to shrink the search space on mismatched characters.
     */
    public String shortestPalindromeRecursive(String s) {
        int left = 0;
        for (int right = s.length() - 1; right >= 0; right--) {
            if (s.charAt(right) == s.charAt(left)) {
                left++;
            }
        }
        if (left == s.length()) {
            return s;
        }
        String nonPalSuffix = s.substring(left);
        String prefix = new StringBuilder(nonPalSuffix).reverse().toString();
        return prefix + shortestPalindromeRecursive(s.substring(0, left)) + nonPalSuffix;
    }

    /**
     * Helper: Return the length of the longest palindromic prefix of s.
     */
    public int longestPalindromicPrefixLength(String s) {
        if (s == null || s.isEmpty()) return 0;
        String shortest = shortestPalindrome(s);
        int prepended = shortest.length() - s.length();
        return s.length() - prepended;
    }

    public static void main(String[] args) {
        StringMatch_P3_ShortestPalindrome solver = new StringMatch_P3_ShortestPalindrome();
        System.out.println("KMP ('aacecaaa'): " + solver.shortestPalindrome("aacecaaa"));
        System.out.println("Rolling Hash ('abcd'): "
                + solver.shortestPalindromeRollingHash("abcd"));
        System.out.println("Recursive ('aba'): " + solver.shortestPalindromeRecursive("aba"));
        System.out.println("Longest Pal Prefix len ('aacecaaa'): "
                + solver.longestPalindromicPrefixLength("aacecaaa"));
    }
}
