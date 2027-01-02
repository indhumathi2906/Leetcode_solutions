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
                // Save dp[i+1][j] before overwrite so next j iteration reads it as dp[i+1][j-1] (prevDiag)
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

    /**
     * Approach 2: Longest Palindromic Subsequence (LCS with `reverse(s)`) Reduction.
     * Minimum insertions == N - LPS(s), computed with O(N) space.
     * Time Complexity: O(N^2), Space Complexity: O(N).
     */
    public int minInsertionsViaLPS(String s) {
        if (s == null || s.length() <= 1) return 0;
        int n = s.length();
        String rev = new StringBuilder(s).reverse().toString();
        int[] prev = new int[n + 1];
        int[] curr = new int[n + 1];

        for (int i = 1; i <= n; i++) {
            char c1 = s.charAt(i - 1);
            for (int j = 1; j <= n; j++) {
                if (c1 == rev.charAt(j - 1)) {
                    curr[j] = 1 + prev[j - 1];
                } else {
                    curr[j] = Math.max(prev[j], curr[j - 1]);
                }
            }
            int[] tmp = prev;
            prev = curr;
            curr = tmp;
        }
        // Keeping Longest Palindromic Subsequence fixed requires inserting mirrors for all n - LPS chars
        return n - prev[n];
    }

    /**
     * Approach 3: Top-Down Memoized Interval DP.
     */
    public int minInsertionsMemo(String s) {
        if (s == null || s.length() <= 1) return 0;
        int n = s.length();
        Integer[][] memo = new Integer[n][n];
        return solve(s, 0, n - 1, memo);
    }

    private int solve(String s, int l, int r, Integer[][] memo) {
        if (l >= r) return 0;
        if (memo[l][r] != null) return memo[l][r];
        int ans;
        if (s.charAt(l) == s.charAt(r)) {
            ans = solve(s, l + 1, r - 1, memo);
        } else {
            ans = 1 + Math.min(solve(s, l + 1, r, memo), solve(s, l, r - 1, memo));
        }
        memo[l][r] = ans;
        return ans;
    }

    /**
     * Helper: Construct an actual shortest resulting palindrome string after minimum insertions.
     */
    public String buildMinimalPalindrome(String s) {
        if (s == null || s.length() <= 1) return s == null ? "" : s;
        int n = s.length();
        int[][] dp = new int[n][n];
        for (int i = n - 2; i >= 0; i--) {
            for (int j = i + 1; j < n; j++) {
                if (s.charAt(i) == s.charAt(j)) dp[i][j] = dp[i + 1][j - 1];
                else dp[i][j] = 1 + Math.min(dp[i + 1][j], dp[i][j - 1]);
            }
        }

        StringBuilder leftHalf = new StringBuilder();
        StringBuilder rightHalf = new StringBuilder();
        int l = 0, r = n - 1;
        while (l < r) {
            if (s.charAt(l) == s.charAt(r)) {
                leftHalf.append(s.charAt(l++));
                rightHalf.append(s.charAt(r--));
            } else if (dp[l + 1][r] <= dp[l][r - 1]) {
                char c = s.charAt(l++);
                leftHalf.append(c);
                rightHalf.append(c);
            } else {
                char c = s.charAt(r--);
                leftHalf.append(c);
                rightHalf.append(c);
            }
        }
        if (l == r) leftHalf.append(s.charAt(l));
        return leftHalf.toString() + rightHalf.reverse().toString();
    }

    public static void main(String[] args) {
        Palindrome_P5_MinimumInsertionsPalindrome solver =
                new Palindrome_P5_MinimumInsertionsPalindrome();
        String s1 = "mbadm";
        String s2 = "leetcode";
        System.out.println("1D DP ('mbadm'): " + solver.minInsertions(s1));
        System.out.println("Via LPS ('leetcode'): " + solver.minInsertionsViaLPS(s2));
        System.out.println("Memo ('leetcode'): " + solver.minInsertionsMemo(s2));
        System.out.println("Constructed ('mbadm'): " + solver.buildMinimalPalindrome(s1));
    }
}
