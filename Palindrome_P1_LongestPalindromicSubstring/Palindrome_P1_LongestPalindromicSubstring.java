package Palindrome_P1_LongestPalindromicSubstring;

import java.util.*;

/**
 * LeetCode 5: Longest Palindromic Substring
 * Given a string s, return the longest palindromic substring in s.
 */
public class Palindrome_P1_LongestPalindromicSubstring {

    private int expandAroundCenter(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        return right - left - 1;
    }

    /**
     * Approach 1: Expand Around All 2N - 1 Centers (Odd & Even Lengths).
     * Time Complexity: O(N^2), Space Complexity: O(1).
     */
    public String longestPalindrome(String s) {
        if (s == null || s.length() <= 1) {
            return s == null ? "" : s;
        }
        int bestStart = 0;
        int bestLen = 1;
        for (int i = 0; i < s.length(); i++) {
            int oddLen = expandAroundCenter(s, i, i);
            int evenLen = expandAroundCenter(s, i, i + 1);
            int curMax = Math.max(oddLen, evenLen);
            if (curMax > bestLen) {
                bestLen = curMax;
                // `(curMax - 1) / 2` aligns starting offset cleanly for both odd and even lengths
                bestStart = i - (curMax - 1) / 2;
            }
        }
        return s.substring(bestStart, bestStart + bestLen);
    }

    /**
     * Approach 2: Manacher's Linear O(N) Algorithm Using Transformed Sentinels.
     * Transforms `s` into `^#a#b#c#$` to handle odd and even lengths uniformly.
     * Time Complexity: O(N), Space Complexity: O(N).
     */
    public String longestPalindromeManacher(String s) {
        if (s == null || s.length() <= 1) return s == null ? "" : s;
        StringBuilder t = new StringBuilder(2 * s.length() + 3);
        t.append('^');
        for (int i = 0; i < s.length(); i++) {
            t.append('#').append(s.charAt(i));
        }
        t.append("#$");

        int m = t.length();
        int[] p = new int[m];
        int center = 0;
        int right = 0;
        int bestCenter = 0;
        int maxRadius = 0;

        for (int i = 1; i < m - 1; i++) {
            int mirror = 2 * center - i;
            if (i < right) {
                // Exploit symmetry inside [center - p[center], right] to skip redundant comparisons
                p[i] = Math.min(right - i, p[mirror]);
            }
            while (t.charAt(i + 1 + p[i]) == t.charAt(i - 1 - p[i])) {
                p[i]++;
            }
            if (i + p[i] > right) {
                center = i;
                right = i + p[i];
            }
            if (p[i] > maxRadius) {
                maxRadius = p[i];
                bestCenter = i;
            }
        }
        int start = (bestCenter - maxRadius) / 2;
        return s.substring(start, start + maxRadius);
    }

    /**
     * Approach 3: Bottom-Up 2D Interval Boolean DP (`dp[i][j]`).
     * Time Complexity: O(N^2), Space Complexity: O(N^2).
     */
    public String longestPalindromeDP(String s) {
        if (s == null || s.length() <= 1) return s == null ? "" : s;
        int n = s.length();
        boolean[][] dp = new boolean[n][n];
        int start = 0, maxLen = 1;

        for (int i = n - 1; i >= 0; i--) {
            for (int j = i; j < n; j++) {
                if (s.charAt(i) == s.charAt(j) && (j - i <= 2 || dp[i + 1][j - 1])) {
                    dp[i][j] = true;
                    if (j - i + 1 > maxLen) {
                        maxLen = j - i + 1;
                        start = i;
                    }
                }
            }
        }
        return s.substring(start, start + maxLen);
    }

    /**
     * Helper: Collect all distinct palindromic substrings sorted alphabetically using Manacher radii.
     */
    public List<String> collectDistinctPalindromes(String s) {
        Set<String> set = new TreeSet<>();
        for (int i = 0; i < s.length(); i++) {
            for (int offset = 0; offset <= 1; offset++) {
                int l = i, r = i + offset;
                while (l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) {
                    set.add(s.substring(l, r + 1));
                    l--;
                    r++;
                }
            }
        }
        return new ArrayList<>(set);
    }

    public static void main(String[] args) {
        Palindrome_P1_LongestPalindromicSubstring solver =
                new Palindrome_P1_LongestPalindromicSubstring();
        String s = "babad";
        System.out.println("Center Expand ('babad'): " + solver.longestPalindrome(s));
        System.out.println("Manacher O(N) ('cbbd'): "
                + solver.longestPalindromeManacher("cbbd"));
        System.out.println("2D DP ('forgeeksskeegfor'): "
                + solver.longestPalindromeDP("forgeeksskeegfor"));
        System.out.println("Distinct Palindromes ('ababa'): "
                + solver.collectDistinctPalindromes("ababa"));
    }
}
