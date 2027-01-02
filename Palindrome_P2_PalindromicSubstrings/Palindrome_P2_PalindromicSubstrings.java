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

    /**
     * Approach 2: Manacher's O(N) Palindrome Counter.
     * Each transformed center `i` contributes `(p[i] + 1) / 2` original palindromic substrings.
     * Time Complexity: O(N), Space Complexity: O(N).
     */
    public int countSubstringsManacher(String s) {
        if (s == null || s.isEmpty()) return 0;
        char[] t = new char[2 * s.length() + 3];
        t[0] = '^';
        int idx = 1;
        for (int i = 0; i < s.length(); i++) {
            t[idx++] = '#';
            t[idx++] = s.charAt(i);
        }
        t[idx++] = '#';
        t[idx] = '$';

        int m = t.length;
        int[] p = new int[m];
        int center = 0, right = 0, total = 0;
        for (int i = 1; i < m - 1; i++) {
            if (i < right) {
                p[i] = Math.min(right - i, p[2 * center - i]);
            }
            while (t[i + 1 + p[i]] == t[i - 1 - p[i]]) {
                p[i]++;
            }
            if (i + p[i] > right) {
                center = i;
                right = i + p[i];
            }
            // Integer division (p[i] + 1) / 2 maps sentinel-padded radius to real palindrome count
            total += (p[i] + 1) / 2;
        }
        return total;
    }

    /**
     * Approach 3: Space-Optimized 1D Rolling Boolean DP (`O(N)` Extra Space).
     */
    public int countSubstrings1DDP(String s) {
        if (s == null || s.isEmpty()) return 0;
        int n = s.length();
        boolean[] dp = new boolean[n];
        int count = 0;

        for (int i = n - 1; i >= 0; i--) {
            // Reverse j traversal reads dp[j - 1] from row i + 1 before overwriting it
            for (int j = n - 1; j >= i; j--) {
                dp[j] = (s.charAt(i) == s.charAt(j)) && (j - i <= 2 || dp[j - 1]);
                if (dp[j]) count++;
            }
        }
        return count;
    }

    /**
     * Helper: Count strictly multi-character (length >= 2) palindromic substrings.
     */
    public int countNonTrivialPalindromes(String s) {
        if (s == null || s.isEmpty()) return 0;
        return countSubstringsManacher(s) - s.length();
    }

    public static void main(String[] args) {
        Palindrome_P2_PalindromicSubstrings solver = new Palindrome_P2_PalindromicSubstrings();
        System.out.println("Center Expand ('aaa'): " + solver.countSubstrings("aaa"));
        System.out.println("Manacher O(N) ('abccba'): "
                + solver.countSubstringsManacher("abccba"));
        System.out.println("1D Rolling DP ('aaa'): " + solver.countSubstrings1DDP("aaa"));
        System.out.println("Non-trivial ('aaa'): "
                + solver.countNonTrivialPalindromes("aaa"));
    }
}
