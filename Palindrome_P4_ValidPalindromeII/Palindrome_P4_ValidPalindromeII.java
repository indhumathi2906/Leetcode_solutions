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
            if (s.charAt(left) != s.charAt(right)) {
                return isStrictPalindrome(s, left + 1, right)
                        || isStrictPalindrome(s, left, right - 1);
            }
            left++;
            right--;
        }
        return true;
    }
}
