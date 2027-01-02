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
}
