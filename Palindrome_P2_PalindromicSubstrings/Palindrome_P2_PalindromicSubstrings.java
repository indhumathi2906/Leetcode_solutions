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

    public int countSubstrings(String s) {
        if (s == null || s.isEmpty()) return 0;
        return s.length();
    }
}
