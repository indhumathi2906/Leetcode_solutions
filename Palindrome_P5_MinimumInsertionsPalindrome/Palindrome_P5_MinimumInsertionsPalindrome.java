package Palindrome_P5_MinimumInsertionsPalindrome;

/**
 * LeetCode 1312: Minimum Insertion Steps to Make a String Palindrome
 * Return the minimum number of character insertions at any position to turn s into a palindrome.
 */
public class Palindrome_P5_MinimumInsertionsPalindrome {

    /**
     * Approach 1: Space-Optimized 1D Interval DP (`dp[j]` for Substring `[i..j]`).
     * Time Complexity: O(N^2), Space Complexity: O(N).
     */
    public int minInsertions(String s) {
        if (s == null || s.length() <= 1) return 0;
        int n = s.length();
        int[] dp = new int[n];

        for (int i = n - 2; i >= 0; i--) {
            int prevDiag = 0;
            for (int j = i + 1; j < n; j++) {
                int oldTop = dp[j];
                if (s.charAt(i) == s.charAt(j)) {
                    dp[j] = prevDiag;
                } else {
                    dp[j] = 1 + Math.min(dp[j], dp[j - 1]);
                }
                prevDiag = oldTop;
            }
        }
        return dp[n - 1];
    }
}
