package Palindrome_P4_ValidPalindromeII;

/**
 * LeetCode 680: Valid Palindrome II
 * Determine whether string s can become a palindrome after deleting at most one character.
 */
public class Palindrome_P4_ValidPalindromeII {

    private boolean isStrictPalindrome(String s, int left, int right) {
        while (left < right) {
            if (s.charAt(left++) != s.charAt(right--)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Approach 1: Greedy Two-Pointer Check with Two-Branch Single Skip.
     * Upon first mismatch (l, r), check strictly if either s[l+1..r] or s[l..r-1] is palindromic.
     * Time Complexity: O(N), Space Complexity: O(1).
     */
    public boolean validPalindrome(String s) {
        if (s == null || s.length() <= 2) return true;
        int left = 0;
        int right = s.length() - 1;
        while (left < right) {
            // Matching outer characters need not be deleted; first mismatch forces skipping left or right
            if (s.charAt(left) != s.charAt(right)) {
                return isStrictPalindrome(s, left + 1, right)
                        || isStrictPalindrome(s, left, right - 1);
            }
            left++;
            right--;
        }
        return true;
    }

    /**
     * Approach 2: Generalized K-Deletions Palindrome Check (LeetCode 1216 - Valid Palindrome III).
     * Checks if `s` becomes a palindrome with at most `k` character deletions using 1D LPS DP.
     * Time Complexity: O(N^2), Space Complexity: O(N).
     */
    public boolean isValidKPalindrome(String s, int k) {
        if (s == null || s.length() <= k + 1) return true;
        int n = s.length();
        int[] dp = new int[n];
        for (int i = n - 2; i >= 0; i--) {
            int prev = 0;
            for (int j = i + 1; j < n; j++) {
                int temp = dp[j];
                if (s.charAt(i) == s.charAt(j)) {
                    dp[j] = prev;
                } else {
                    // Minimum deletions for s[i..j] is 1 + min(drop s[i], drop s[j])
                    dp[j] = 1 + Math.min(dp[j], dp[j - 1]);
                }
                prev = temp;
            }
        }
        return dp[n - 1] <= k;
    }

    /**
     * Approach 3: Recursive Bounded Deletion Search (Clean for Small K <= 5).
     */
    public boolean validPalindromeRecursiveK(String s, int maxSkips) {
        return checkBounded(s, 0, s.length() - 1, maxSkips);
    }

    private boolean checkBounded(String s, int l, int r, int skipsLeft) {
        while (l < r) {
            if (s.charAt(l) == s.charAt(r)) {
                l++;
                r--;
            } else if (skipsLeft == 0) {
                return false;
            } else {
                return checkBounded(s, l + 1, r, skipsLeft - 1)
                        || checkBounded(s, l, r - 1, skipsLeft - 1);
            }
        }
        return true;
    }

    /**
     * Helper: Return index of a single character to delete for a palindrome,
     * or -1 if already palindromic or impossible in <= 1 deletion.
     */
    public int indexToDeleteForPalindrome(String s) {
        int l = 0, r = s.length() - 1;
        while (l < r) {
            if (s.charAt(l) != s.charAt(r)) {
                if (isStrictPalindrome(s, l + 1, r)) return l;
                if (isStrictPalindrome(s, l, r - 1)) return r;
                return -1;
            }
            l++;
            r--;
        }
        return -1;
    }

    public static void main(String[] args) {
        Palindrome_P4_ValidPalindromeII solver = new Palindrome_P4_ValidPalindromeII();
        System.out.println("Valid Palindrome II ('abca'): " + solver.validPalindrome("abca"));
        System.out.println("Index to delete ('abca'): "
                + solver.indexToDeleteForPalindrome("abca"));
        System.out.println("K-Palindrome ('abcdeca', k=2): "
                + solver.isValidKPalindrome("abcdeca", 2));
        System.out.println("Recursive Bounded ('abca', k=1): "
                + solver.validPalindromeRecursiveK("abca", 1));
    }
}
