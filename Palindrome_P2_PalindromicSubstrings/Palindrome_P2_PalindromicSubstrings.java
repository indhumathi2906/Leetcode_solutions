package Palindrome_P2_PalindromicSubstrings;

import java.util.*;

/**
 * LeetCode 647: Palindromic Substrings
 * Count total number of palindromic substrings inside s (identical slices at distinct positions count separately).
 */
public class Palindrome_P2_PalindromicSubstrings {

    private int countFromCenter(String s, int left, int right) {
        int count = 0;
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            count++;
            left--;
            right++;
        }
        return count;
    }

    /**
     * Approach 1: Expand Around All 2N - 1 Centers.
     * Time Complexity: O(N^2), Space Complexity: O(1).
     */
    public int countSubstrings(String s) {
        if (s == null || s.isEmpty()) return 0;
        int total = 0;
        for (int i = 0; i < s.length(); i++) {
            total += countFromCenter(s, i, i);
            total += countFromCenter(s, i, i + 1);
        }
        return total;
    }
}
