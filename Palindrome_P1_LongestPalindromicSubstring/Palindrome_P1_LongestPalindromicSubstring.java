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
}
